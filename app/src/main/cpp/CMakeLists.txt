cmake_minimum_required(VERSION 3.22.1)
project(ng_egl_proxy C)

add_library(ng_egl SHARED ng_egl_proxy.c)
target_link_libraries(ng_egl EGL dl log)
