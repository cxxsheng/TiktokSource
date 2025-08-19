package com.ss.android.ugc.aweme.player.sdk.api;

import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public interface OnUIPlayListener {
    public static final OnUIPlayListener Empty = new OnUIPlayListener() { // from class: X.0Xvr
        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ OnUIPlayListener getWrapperedListener() {
            return OnUIPlayListener.CC.$default$getWrapperedListener(this);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onBufferedPercent(String str, long j, int i) {
            OnUIPlayListener.CC.$default$onBufferedPercent(this, str, j, i);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onBufferedTimeMs(String str, long j) {
            OnUIPlayListener.CC.$default$onBufferedTimeMs(this, str, j);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onBuffering(String str, boolean z) {
            OnUIPlayListener.CC.$default$onBuffering(this, str, z);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onBuffering(String str, boolean z, PlayerEvent playerEvent) {
            OnUIPlayListener.CC.$default$onBuffering(this, str, z, playerEvent);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onBuffering(boolean z) {
            OnUIPlayListener.CC.$default$onBuffering(this, z);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onCompleteLoaded(String str, boolean z) {
            OnUIPlayListener.CC.$default$onCompleteLoaded(this, str, z);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onDecoderBuffering(String str, boolean z) {
            OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onDecoderBuffering(String str, boolean z, PlayerEvent playerEvent) {
            OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z, playerEvent);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onDecoderBuffering(boolean z) {
            OnUIPlayListener.CC.$default$onDecoderBuffering(this, z);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onFrameAboutToBeRendered(int i, long j, long j2, Map map) {
            OnUIPlayListener.CC.$default$onFrameAboutToBeRendered(this, i, j, j2, map);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
            OnUIPlayListener.CC.$default$onManualResolutionChanged(this, str, manualResolution, i);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onMaskInfoCallback(String str, BarrageMaskData barrageMaskData) {
            OnUIPlayListener.CC.$default$onMaskInfoCallback(this, str, barrageMaskData);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPausePlay(String str) {
            OnUIPlayListener.CC.$default$onPausePlay(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
            OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayCompleted(String str) {
            OnUIPlayListener.CC.$default$onPlayCompleted(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayCompleted(String str, int i) {
            OnUIPlayListener.CC.$default$onPlayCompleted(this, str, i);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayCompletedFirstTime(String str) {
            OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayCompletedFirstTime(String str, PlayerEvent playerEvent) {
            OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str, playerEvent);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayFailed(MediaError mediaError) {
            OnUIPlayListener.CC.$default$onPlayFailed(this, mediaError);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError) {
            OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError, PlayerEvent playerEvent) {
            OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError, playerEvent);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayPause(String str) {
            OnUIPlayListener.CC.$default$onPlayPause(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayPrepare(String str) {
            OnUIPlayListener.CC.$default$onPlayPrepare(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayPrepared(String str) {
            OnUIPlayListener.CC.$default$onPlayPrepared(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayProgressChange(float f) {
            OnUIPlayListener.CC.$default$onPlayProgressChange(this, f);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2) {
            OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2, boolean z) {
            OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2, z);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayRelease(String str) {
            OnUIPlayListener.CC.$default$onPlayRelease(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayStop(String str) {
            OnUIPlayListener.CC.$default$onPlayStop(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject) {
            OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject, PlayerEvent playerEvent) {
            OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject, playerEvent);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayStop(String str, boolean z) {
            OnUIPlayListener.CC.$default$onPlayStop(this, str, z);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
            OnUIPlayListener.CC.$default$onPlayerInternalEvent(this, str, i, jSONObject);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlaying(String str) {
            OnUIPlayListener.CC.$default$onPlaying(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPlaying(String str, PlayerEvent playerEvent) {
            OnUIPlayListener.CC.$default$onPlaying(this, str, playerEvent);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPreRenderSessionMissed(String str) {
            OnUIPlayListener.CC.$default$onPreRenderSessionMissed(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPreparePlay(String str) {
            OnUIPlayListener.CC.$default$onPreparePlay(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onPreparePlay(String str, PlayerEvent playerEvent) {
            OnUIPlayListener.CC.$default$onPreparePlay(this, str, playerEvent);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
            OnUIPlayListener.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
            OnUIPlayListener.CC.$default$onRenderFirstFrame(this, str, playerFirstFrameEvent);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onRenderFirstFrameFromResume(String str) {
            OnUIPlayListener.CC.$default$onRenderFirstFrameFromResume(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onRenderReady(PlayerEvent playerEvent) {
            OnUIPlayListener.CC.$default$onRenderReady(this, playerEvent);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onResumePlay(String str) {
            OnUIPlayListener.CC.$default$onResumePlay(this, str);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onResumePlay(String str, PlayerEvent playerEvent) {
            OnUIPlayListener.CC.$default$onResumePlay(this, str, playerEvent);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onRetryOnError(MediaError mediaError) {
            OnUIPlayListener.CC.$default$onRetryOnError(this, mediaError);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError) {
            OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError, PlayerEvent playerEvent) {
            OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError, playerEvent);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onSeekEnd(String str, boolean z) {
            OnUIPlayListener.CC.$default$onSeekEnd(this, str, z);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onSeekStart(String str, int i, float f) {
            OnUIPlayListener.CC.$default$onSeekStart(this, str, i, f);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onSpeedChanged(String str, float f) {
            OnUIPlayListener.CC.$default$onSpeedChanged(this, str, f);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
            OnUIPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final /* synthetic */ void onVideoSizeChanged(String str, int i, int i2) {
            OnUIPlayListener.CC.$default$onVideoSizeChanged(this, str, i, i2);
        }
    };

    /* renamed from: com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener$-CC, reason: invalid class name */
    /* loaded from: classes15.dex */
    public final /* synthetic */ class CC {
        public static OnUIPlayListener $default$getWrapperedListener(OnUIPlayListener onUIPlayListener) {
            return null;
        }

        public static void $default$onBufferedPercent(OnUIPlayListener onUIPlayListener, String str, long j, int i) {
        }

        public static void $default$onBufferedTimeMs(OnUIPlayListener onUIPlayListener, String str, long j) {
        }

        public static void $default$onBuffering(OnUIPlayListener onUIPlayListener, String str, boolean z) {
        }

        public static void $default$onBuffering(OnUIPlayListener onUIPlayListener, String str, boolean z, PlayerEvent playerEvent) {
        }

        public static void $default$onBuffering(OnUIPlayListener onUIPlayListener, boolean z) {
        }

        public static void $default$onCompleteLoaded(OnUIPlayListener onUIPlayListener, String str, boolean z) {
        }

        public static void $default$onDecoderBuffering(OnUIPlayListener onUIPlayListener, String str, boolean z) {
        }

        public static void $default$onDecoderBuffering(OnUIPlayListener onUIPlayListener, String str, boolean z, PlayerEvent playerEvent) {
        }

        public static void $default$onDecoderBuffering(OnUIPlayListener onUIPlayListener, boolean z) {
        }

        public static void $default$onFrameAboutToBeRendered(OnUIPlayListener onUIPlayListener, int i, long j, long j2, Map map) {
        }

        public static void $default$onManualResolutionChanged(OnUIPlayListener onUIPlayListener, String str, ManualResolution manualResolution, int i) {
        }

        public static void $default$onMaskInfoCallback(OnUIPlayListener onUIPlayListener, String str, BarrageMaskData barrageMaskData) {
        }

        public static void $default$onPausePlay(OnUIPlayListener onUIPlayListener, String str) {
        }

        public static void $default$onPausePlay(OnUIPlayListener onUIPlayListener, String str, PlayerEvent playerEvent) {
        }

        public static void $default$onPlayCompleted(OnUIPlayListener onUIPlayListener, String str) {
        }

        public static void $default$onPlayCompleted(OnUIPlayListener onUIPlayListener, String str, int i) {
        }

        public static void $default$onPlayCompletedFirstTime(OnUIPlayListener onUIPlayListener, String str) {
        }

        public static void $default$onPlayCompletedFirstTime(OnUIPlayListener onUIPlayListener, String str, PlayerEvent playerEvent) {
        }

        public static void $default$onPlayFailed(OnUIPlayListener onUIPlayListener, MediaError mediaError) {
        }

        public static void $default$onPlayFailed(OnUIPlayListener onUIPlayListener, String str, MediaError mediaError) {
        }

        public static void $default$onPlayFailed(OnUIPlayListener onUIPlayListener, String str, MediaError mediaError, PlayerEvent playerEvent) {
        }

        public static void $default$onPlayPause(OnUIPlayListener onUIPlayListener, String str) {
        }

        public static void $default$onPlayPrepare(OnUIPlayListener onUIPlayListener, String str) {
        }

        public static void $default$onPlayPrepared(OnUIPlayListener onUIPlayListener, String str) {
        }

        public static void $default$onPlayProgressChange(OnUIPlayListener onUIPlayListener, float f) {
        }

        public static void $default$onPlayProgressChange(OnUIPlayListener onUIPlayListener, String str, long j, long j2) {
        }

        public static void $default$onPlayProgressChange(OnUIPlayListener onUIPlayListener, String str, long j, long j2, boolean z) {
        }

        public static void $default$onPlayRelease(OnUIPlayListener onUIPlayListener, String str) {
        }

        public static void $default$onPlayStop(OnUIPlayListener onUIPlayListener, String str) {
        }

        public static void $default$onPlayStop(OnUIPlayListener onUIPlayListener, String str, JSONObject jSONObject) {
        }

        public static void $default$onPlayStop(OnUIPlayListener onUIPlayListener, String str, JSONObject jSONObject, PlayerEvent playerEvent) {
        }

        public static void $default$onPlayStop(OnUIPlayListener onUIPlayListener, String str, boolean z) {
        }

        public static void $default$onPlayerInternalEvent(OnUIPlayListener onUIPlayListener, String str, int i, JSONObject jSONObject) {
        }

        public static void $default$onPlaying(OnUIPlayListener onUIPlayListener, String str) {
        }

        public static void $default$onPlaying(OnUIPlayListener onUIPlayListener, String str, PlayerEvent playerEvent) {
        }

        public static void $default$onPreRenderSessionMissed(OnUIPlayListener onUIPlayListener, String str) {
        }

        public static void $default$onPreparePlay(OnUIPlayListener onUIPlayListener, String str) {
        }

        public static void $default$onPreparePlay(OnUIPlayListener onUIPlayListener, String str, PlayerEvent playerEvent) {
        }

        public static void $default$onRenderFirstFrame(OnUIPlayListener onUIPlayListener, PlayerFirstFrameEvent playerFirstFrameEvent) {
        }

        public static void $default$onRenderFirstFrame(OnUIPlayListener onUIPlayListener, String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
        }

        public static void $default$onRenderFirstFrameFromResume(OnUIPlayListener onUIPlayListener, String str) {
        }

        public static void $default$onRenderReady(OnUIPlayListener onUIPlayListener, PlayerEvent playerEvent) {
        }

        public static void $default$onResumePlay(OnUIPlayListener onUIPlayListener, String str) {
        }

        public static void $default$onResumePlay(OnUIPlayListener onUIPlayListener, String str, PlayerEvent playerEvent) {
        }

        public static void $default$onRetryOnError(OnUIPlayListener onUIPlayListener, MediaError mediaError) {
        }

        public static void $default$onRetryOnError(OnUIPlayListener onUIPlayListener, String str, MediaError mediaError) {
        }

        public static void $default$onRetryOnError(OnUIPlayListener onUIPlayListener, String str, MediaError mediaError, PlayerEvent playerEvent) {
        }

        public static void $default$onSeekEnd(OnUIPlayListener onUIPlayListener, String str, boolean z) {
        }

        public static void $default$onSeekStart(OnUIPlayListener onUIPlayListener, String str, int i, float f) {
        }

        public static void $default$onSpeedChanged(OnUIPlayListener onUIPlayListener, String str, float f) {
        }

        public static void $default$onVideoBitrateChanged(OnUIPlayListener onUIPlayListener, String str, IResolution iResolution, int i) {
        }

        public static void $default$onVideoSizeChanged(OnUIPlayListener onUIPlayListener, String str, int i, int i2) {
        }
    }

    OnUIPlayListener getWrapperedListener();

    void onBufferedPercent(String str, long j, int i);

    void onBufferedTimeMs(String str, long j);

    void onBuffering(String str, boolean z);

    void onBuffering(String str, boolean z, PlayerEvent playerEvent);

    void onBuffering(boolean z);

    void onCompleteLoaded(String str, boolean z);

    void onDecoderBuffering(String str, boolean z);

    void onDecoderBuffering(String str, boolean z, PlayerEvent playerEvent);

    void onDecoderBuffering(boolean z);

    void onFrameAboutToBeRendered(int i, long j, long j2, Map<Integer, String> map);

    void onManualResolutionChanged(String str, ManualResolution manualResolution, int i);

    void onMaskInfoCallback(String str, BarrageMaskData barrageMaskData);

    void onPausePlay(String str);

    void onPausePlay(String str, PlayerEvent playerEvent);

    void onPlayCompleted(String str);

    void onPlayCompleted(String str, int i);

    void onPlayCompletedFirstTime(String str);

    void onPlayCompletedFirstTime(String str, PlayerEvent playerEvent);

    void onPlayFailed(MediaError mediaError);

    void onPlayFailed(String str, MediaError mediaError);

    void onPlayFailed(String str, MediaError mediaError, PlayerEvent playerEvent);

    void onPlayPause(String str);

    void onPlayPrepare(String str);

    void onPlayPrepared(String str);

    void onPlayProgressChange(float f);

    void onPlayProgressChange(String str, long j, long j2);

    void onPlayProgressChange(String str, long j, long j2, boolean z);

    void onPlayRelease(String str);

    void onPlayStop(String str);

    void onPlayStop(String str, JSONObject jSONObject);

    void onPlayStop(String str, JSONObject jSONObject, PlayerEvent playerEvent);

    void onPlayStop(String str, boolean z);

    void onPlayerInternalEvent(String str, int i, JSONObject jSONObject);

    void onPlaying(String str);

    void onPlaying(String str, PlayerEvent playerEvent);

    void onPreRenderSessionMissed(String str);

    void onPreparePlay(String str);

    void onPreparePlay(String str, PlayerEvent playerEvent);

    void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent);

    void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent);

    void onRenderFirstFrameFromResume(String str);

    void onRenderReady(PlayerEvent playerEvent);

    void onResumePlay(String str);

    void onResumePlay(String str, PlayerEvent playerEvent);

    void onRetryOnError(MediaError mediaError);

    void onRetryOnError(String str, MediaError mediaError);

    void onRetryOnError(String str, MediaError mediaError, PlayerEvent playerEvent);

    void onSeekEnd(String str, boolean z);

    void onSeekStart(String str, int i, float f);

    void onSpeedChanged(String str, float f);

    void onVideoBitrateChanged(String str, IResolution iResolution, int i);

    void onVideoSizeChanged(String str, int i, int i2);
}
