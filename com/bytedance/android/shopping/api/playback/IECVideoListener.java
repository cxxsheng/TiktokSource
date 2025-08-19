package com.bytedance.android.shopping.api.playback;

/* loaded from: classes36.dex */
public interface IECVideoListener {

    /* loaded from: classes7.dex */
    public static final class DefaultImpls {
        public static void onBuffering(IECVideoListener iECVideoListener) {
        }

        public static void onError(IECVideoListener iECVideoListener, Integer num, String str) {
        }

        public static void onPaused(IECVideoListener iECVideoListener) {
        }

        public static void onPlayCompleted(IECVideoListener iECVideoListener) {
        }

        public static void onPlaying(IECVideoListener iECVideoListener) {
        }

        public static void onPreparing(IECVideoListener iECVideoListener) {
        }

        public static void onProgressUpdate(IECVideoListener iECVideoListener, int i, int i2) {
        }

        public static void onRelease(IECVideoListener iECVideoListener) {
        }

        public static void onRenderStart(IECVideoListener iECVideoListener) {
        }

        public static void onVideoSizeChanged(IECVideoListener iECVideoListener, int i, int i2) {
        }
    }

    void onBuffering();

    void onError(Integer num, String str);

    void onPaused();

    void onPlayCompleted();

    void onPlaying();

    void onPreparing();

    void onProgressUpdate(int i, int i2);

    void onRelease();

    void onRenderStart();

    void onVideoSizeChanged(int i, int i2);
}
