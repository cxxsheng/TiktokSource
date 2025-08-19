package com.bytedance.ott.cast.entity.api;

/* loaded from: classes50.dex */
public interface IInitCallback {
    public static final Companion Companion = Companion.LIZJ;

    public static final class DefaultImpls {
        public static void onFail(IInitCallback iInitCallback, int i, String str) {
        }

        public static void onInitFinished(IInitCallback iInitCallback, int i, int i2) {
        }

        public static void onInitStart(IInitCallback iInitCallback, Integer num, String str) {
        }

        public static void onResult(IInitCallback iInitCallback, CastSDKName castSDKName, int i, String str) {
        }

        public static void onSuccess(IInitCallback iInitCallback) {
        }
    }

    void onFail(int i, String str);

    void onInitFinished(int i, int i2);

    void onInitStart(Integer num, String str);

    void onResult(CastSDKName castSDKName, int i, String str);

    void onSuccess();

    public static final class Companion {
        public static int LIZ;
        public static int LIZIZ;
        public static final /* synthetic */ Companion LIZJ = new Companion();

        public final int getCastNumByte() {
            return LIZ;
        }

        public final int getCastNumLebo() {
            return LIZIZ;
        }

        public final void setCastNumByte(int i) {
            LIZ = i;
        }

        public final void setCastNumLebo(int i) {
            LIZIZ = i;
        }
    }
}
