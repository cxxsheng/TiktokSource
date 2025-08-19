package com.bytedance.vcloud.strategy;

/* loaded from: classes4.dex */
public interface IPlaySessionRef {

    /* renamed from: com.bytedance.vcloud.strategy.IPlaySessionRef$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static void $default$strategyConfigFloatOption(IPlaySessionRef iPlaySessionRef, int i, int i2, float f) {
        }

        public static void $default$strategyConfigIntOption(IPlaySessionRef iPlaySessionRef, int i, int i2, int i3) {
        }

        public static void $default$strategyConfigStringOption(IPlaySessionRef iPlaySessionRef, int i, int i2, String str) {
        }

        public static float $default$strategyFetchFloatOption(IPlaySessionRef iPlaySessionRef, int i, int i2, float f) {
            return f;
        }

        public static int $default$strategyFetchIntOption(IPlaySessionRef iPlaySessionRef, int i, int i2, int i3) {
            return i3;
        }

        public static String $default$strategyFetchStringOption(IPlaySessionRef iPlaySessionRef, int i, int i2, String str) {
            return str;
        }

        public static void $default$strategyOnEvent(IPlaySessionRef iPlaySessionRef, int i, int i2, String str, String str2) {
        }
    }

    void strategyConfigFloatOption(int i, int i2, float f);

    void strategyConfigIntOption(int i, int i2, int i3);

    void strategyConfigStringOption(int i, int i2, String str);

    float strategyFetchFloatOption(int i, int i2, float f);

    int strategyFetchIntOption(int i, int i2, int i3);

    String strategyFetchStringOption(int i, int i2, String str);

    void strategyOnEvent(int i, int i2, String str, String str2);
}
