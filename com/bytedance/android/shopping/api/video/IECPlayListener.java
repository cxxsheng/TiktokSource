package com.bytedance.android.shopping.api.video;

import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public interface IECPlayListener {

    /* loaded from: classes38.dex */
    public static final class DefaultImpls {
        public static void onBufferedPercent(IECPlayListener iECPlayListener, String str, long j, int i) {
        }

        public static void onBufferedTimeMs(IECPlayListener iECPlayListener, String str, long j) {
        }

        public static void onBuffering(IECPlayListener iECPlayListener, String str, boolean z) {
        }

        @Deprecated(message = "")
        public static void onBuffering(IECPlayListener iECPlayListener, boolean z) {
        }

        public static void onCompleteLoaded(IECPlayListener iECPlayListener, String str, boolean z) {
        }

        public static void onDecoderBuffering(IECPlayListener iECPlayListener, String str, boolean z) {
        }

        @Deprecated(message = "")
        public static void onDecoderBuffering(IECPlayListener iECPlayListener, boolean z) {
        }

        public static void onPausePlay(IECPlayListener iECPlayListener, String str) {
        }

        public static void onPlayCompleted(IECPlayListener iECPlayListener, String str) {
        }

        public static void onPlayCompleted(IECPlayListener iECPlayListener, String str, int i) {
        }

        public static void onPlayCompletedFirstTime(IECPlayListener iECPlayListener, String str) {
        }

        @Deprecated(message = "")
        public static void onPlayFailed(IECPlayListener iECPlayListener, Integer num) {
        }

        public static void onPlayFailed(IECPlayListener iECPlayListener, String str, Integer num) {
        }

        public static void onPlayPause(IECPlayListener iECPlayListener, String str) {
        }

        public static void onPlayPrepare(IECPlayListener iECPlayListener, String str) {
        }

        @Deprecated(message = "")
        public static void onPlayProgressChange(IECPlayListener iECPlayListener, float f) {
        }

        public static void onPlayProgressChange(IECPlayListener iECPlayListener, String str, long j, long j2) {
        }

        public static void onPlayRelease(IECPlayListener iECPlayListener, String str) {
        }

        public static void onPlayStop(IECPlayListener iECPlayListener, String str) {
        }

        public static void onPlayStop(IECPlayListener iECPlayListener, String str, JSONObject jSONObject) {
        }

        public static void onPlayerInternalEvent(IECPlayListener iECPlayListener, String str, int i, JSONObject jSONObject) {
        }

        public static void onPlaying(IECPlayListener iECPlayListener, String str) {
        }

        public static void onPreparePlay(IECPlayListener iECPlayListener, String str) {
        }

        @Deprecated(message = "")
        public static void onRenderFirstFrame(IECPlayListener iECPlayListener, String str) {
        }

        @Deprecated(message = "")
        public static void onRenderFirstFrameFromResume(IECPlayListener iECPlayListener, String str) {
        }

        @Deprecated(message = "")
        public static void onRenderReady(IECPlayListener iECPlayListener, String id) {
            Intrinsics.checkNotNullParameter(id, "id");
        }

        public static void onResumePlay(IECPlayListener iECPlayListener, String str) {
        }

        @Deprecated(message = "")
        public static void onRetryOnError(IECPlayListener iECPlayListener, Integer num) {
        }

        public static void onRetryOnError(IECPlayListener iECPlayListener, String str, Integer num) {
        }

        public static void onSeekEnd(IECPlayListener iECPlayListener, String str, boolean z) {
        }

        public static void onSeekStart(IECPlayListener iECPlayListener, String str, int i, float f) {
        }

        public static void onVideoBitrateChanged(IECPlayListener iECPlayListener, String str, String str2, int i) {
        }

        public static void onVideoSizeChanged(IECPlayListener iECPlayListener, String str, int i, int i2) {
        }
    }

    void onBufferedPercent(String str, long j, int i);

    void onBufferedTimeMs(String str, long j);

    void onBuffering(String str, boolean z);

    @Deprecated(message = "")
    void onBuffering(boolean z);

    void onCompleteLoaded(String str, boolean z);

    void onDecoderBuffering(String str, boolean z);

    @Deprecated(message = "")
    void onDecoderBuffering(boolean z);

    void onPausePlay(String str);

    void onPlayCompleted(String str);

    void onPlayCompleted(String str, int i);

    void onPlayCompletedFirstTime(String str);

    @Deprecated(message = "")
    void onPlayFailed(Integer num);

    void onPlayFailed(String str, Integer num);

    void onPlayPause(String str);

    void onPlayPrepare(String str);

    @Deprecated(message = "")
    void onPlayProgressChange(float f);

    void onPlayProgressChange(String str, long j, long j2);

    void onPlayRelease(String str);

    void onPlayStop(String str);

    void onPlayStop(String str, JSONObject jSONObject);

    void onPlayerInternalEvent(String str, int i, JSONObject jSONObject);

    void onPlaying(String str);

    void onPreparePlay(String str);

    @Deprecated(message = "")
    void onRenderFirstFrame(String str);

    @Deprecated(message = "")
    void onRenderFirstFrameFromResume(String str);

    @Deprecated(message = "")
    void onRenderReady(String str);

    void onResumePlay(String str);

    @Deprecated(message = "")
    void onRetryOnError(Integer num);

    void onRetryOnError(String str, Integer num);

    void onSeekEnd(String str, boolean z);

    void onSeekStart(String str, int i, float f);

    void onVideoBitrateChanged(String str, String str2, int i);

    void onVideoSizeChanged(String str, int i, int i2);
}
