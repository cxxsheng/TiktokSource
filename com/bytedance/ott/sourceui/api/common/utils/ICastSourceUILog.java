package com.bytedance.ott.sourceui.api.common.utils;

/* loaded from: classes44.dex */
public interface ICastSourceUILog {

    public static final class DefaultImpls {
        public static void dumpLog(ICastSourceUILog iCastSourceUILog) {
        }

        public static boolean isDebugMode(ICastSourceUILog iCastSourceUILog) {
            return false;
        }
    }

    void d(String str, String str2);

    void dumpLog();

    void e(String str, String str2);

    void i(String str, String str2);

    boolean isDebugMode();

    void v(String str, String str2);

    void w(String str, String str2);
}
