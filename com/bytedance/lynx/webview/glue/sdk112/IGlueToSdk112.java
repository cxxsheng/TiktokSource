package com.bytedance.lynx.webview.glue.sdk112;

import X.C21704119q8;
import com.bytedance.lynx.webview.glue.sdk111.IGlueToSdk111;
import com.bytedance.lynx.webview.internal.TTWebContext;

/* loaded from: classes41.dex */
public abstract class IGlueToSdk112 extends IGlueToSdk111 {
    public static void onEffectiveConnectionTypeChanged(int i) {
    }

    public static void onRTTOrThroughputEstimatesComputed(long j, long j2, int i) {
    }

    public static String getIsolateDirectorySuffix() {
        return TTWebContext.LJIIIIZZ();
    }

    public static boolean hasInitializeNative() {
        return TTWebContext.getInstance().LJII.get();
    }

    public static boolean setInitializeNative() {
        TTWebContext.getInstance().LJII.set(true);
        return true;
    }

    public static boolean isEnableSelectMenu(boolean z) {
        return TTWebContext.LJIJ;
    }

    public static void LogD(String str, String str2) {
        C21704119q8.LIZ(str, str2);
    }

    public static void LogE(String str, String str2) {
        C21704119q8.LIZIZ(str, str2);
    }

    public static void LogI(String str, String str2) {
        C21704119q8.LIZLLL(str, str2);
    }
}
