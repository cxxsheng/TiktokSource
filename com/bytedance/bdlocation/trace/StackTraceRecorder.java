package com.bytedance.bdlocation.trace;

/* loaded from: classes41.dex */
public class StackTraceRecorder {
    public static volatile String sColdBootStackTrace = "";

    public static String getColdBootStackTrace() {
        return sColdBootStackTrace;
    }

    public static void setColdBootStackTrace(String str) {
        sColdBootStackTrace = str;
    }
}
