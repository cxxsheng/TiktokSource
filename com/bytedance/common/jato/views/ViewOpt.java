package com.bytedance.common.jato.views;

/* loaded from: classes42.dex */
public class ViewOpt {
    public static boolean sIsDebug = false;
    public static boolean sIsDispatchGlobalLayout = true;
    public static boolean sIsStrictMode;

    public static boolean isDebug() {
        return sIsDebug;
    }

    public static boolean isDispatchGlobalLayout() {
        return sIsDispatchGlobalLayout;
    }

    public static boolean isIsStrictMode() {
        return sIsStrictMode;
    }

    public static void setIsDebug(boolean z) {
        sIsDebug = z;
    }

    public static void setIsDispatchGlobalLayout(boolean z) {
        sIsDispatchGlobalLayout = z;
    }

    public static void setIsStrictMode(boolean z) {
        sIsStrictMode = z;
    }
}
