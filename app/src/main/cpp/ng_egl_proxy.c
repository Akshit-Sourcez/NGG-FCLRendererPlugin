#include <dlfcn.h>
#include <string.h>
#include <android/log.h>

#define LOG_TAG "NG_EGL_PROXY"
#define LOGI(...) __android_log_print(ANDROID_LOG_INFO, LOG_TAG, __VA_ARGS__)

typedef void (*__eglMustCastToProperFunctionPointerType)(void);
typedef __eglMustCastToProperFunctionPointerType (*eglGetProcAddress_t)(const char *);

static void *ng_handle = NULL;
static eglGetProcAddress_t real_eglGetProcAddress = NULL;

static void init_proxy(void) {
    if (!ng_handle) {
        ng_handle = dlopen("libng_gl4es.so", RTLD_NOW | RTLD_NOLOAD);
        if (!ng_handle) {
            ng_handle = dlopen("libng_gl4es.so", RTLD_NOW | RTLD_GLOBAL);
        }
        LOGI("libng_gl4es.so handle=%p", ng_handle);
    }
    if (!real_eglGetProcAddress) {
        void *egl_handle = dlopen("/system/lib64/libEGL.so", RTLD_LAZY);
        if (egl_handle) {
            real_eglGetProcAddress = (eglGetProcAddress_t)dlsym(egl_handle, "eglGetProcAddress");
        }
    }
}

__attribute__((visibility("default")))
__eglMustCastToProperFunctionPointerType eglGetProcAddress(const char *procname) {
    if (!ng_handle || !real_eglGetProcAddress) {
        init_proxy();
    }
    if (procname && ng_handle && strncmp(procname, "gl", 2) == 0) {
        void *sym = dlsym(ng_handle, procname);
        if (sym) {
            return (__eglMustCastToProperFunctionPointerType)sym;
        }
    }
    return real_eglGetProcAddress ? real_eglGetProcAddress(procname) : NULL;
}
