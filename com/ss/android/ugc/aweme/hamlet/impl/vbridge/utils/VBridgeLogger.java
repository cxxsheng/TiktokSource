package com.ss.android.ugc.aweme.hamlet.impl.vbridge.utils;

import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;

/* loaded from: classes35.dex */
public class VBridgeLogger {
    public static boolean DEBUG;

    public static void d(String str) {
        LogUtil.LIZ("VBridge", str);
    }

    public static void i(String str) {
        LogUtil.LIZLLL("VBridge", str);
    }

    public static void w(String str) {
        LogUtil.LJI("VBridge", str);
    }

    public static void e(String str) {
        LogUtil.LIZIZ("VBridge", str);
    }

    public static void e(String str, Throwable th) {
        LogUtil.LIZJ("VBridge", str, th);
    }
}
