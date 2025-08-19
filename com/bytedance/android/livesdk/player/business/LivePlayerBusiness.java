package com.bytedance.android.livesdk.player.business;

import O.O;
import X.C01VX;
import X.C0ZZ2;
import X.C0ZZG;
import X.C0ZZQ;
import android.content.Context;
import com.bytedance.android.live.player.api.LivePlayer;
import com.bytedance.android.livesdkapi.host.ILivePlayerHostService;
import com.bytedance.android.livesdkapi.model.PlayerFeatureConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.ttvideoengine.TTVideoEngineMonitor;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class LivePlayerBusiness implements C0ZZG {
    public static final LivePlayerBusiness INSTANCE = new LivePlayerBusiness();
    public static volatile boolean isInited;

    @Override // X.C0ZZG
    public void onHostInit() {
        initTTVideoEngineMixedAudioCheck();
        listenerTTVideoEnginePlay();
    }

    private final void initTTVideoEngineMixedAudioCheck() {
        ILivePlayerHostService iLivePlayerHostServiceHostService;
        Context context;
        try {
            C0ZZQ c0zzq = (C0ZZQ) LivePlayer.playerService().getConfig(C0ZZQ.class);
            if (c0zzq != null && c0zzq.LJ() && (iLivePlayerHostServiceHostService = LivePlayer.playerService().hostService()) != null && (context = iLivePlayerHostServiceHostService.context()) != null) {
                TTVideoEngineMonitor.enableCrosstalkCheck(context, true);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.pl.bu.liv220", "inttviengmix2auch", "java/lang/Throwable", ProfileManager.VERSION);
            C0ZZ2.LIZIZ(O.C("initTTVideoEngineMixedAudioCheck error : ", th.getMessage()));
        }
    }

    private final void listenerTTVideoEnginePlay() {
        if (isInited) {
            return;
        }
        isInited = true;
        try {
            PlayerFeatureConfig playerFeatureConfig = (PlayerFeatureConfig) LivePlayer.playerService().getConfig(PlayerFeatureConfig.class);
            if (playerFeatureConfig != null && playerFeatureConfig.getListenTTVideoEnginePlayer()) {
                C0ZZ2.LIZIZ("listenerTTVideoEnginePlay");
                C01VX.LIZ().addGlobalPlayListener(new OnUIPlayListener() { // from class: X.0a8s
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
                    public final void onPlayCompleted(String str) {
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
                    public final void onPreparePlay(String str, PlayerEvent playerEvent) {
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
                        OnUIPlayListener.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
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

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final void onPlayStop(String str) {
                        C0ZZU c0zzuTtVideoEnginePlayListener = LivePlayer.playerService().ttVideoEnginePlayListener();
                        if (str == null) {
                            str = "";
                        }
                        c0zzuTtVideoEnginePlayListener.onPlayStop(str);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final void onPausePlay(String str, PlayerEvent playerEvent) {
                        C0ZZU c0zzuTtVideoEnginePlayListener = LivePlayer.playerService().ttVideoEnginePlayListener();
                        if (str == null) {
                            str = "";
                        }
                        c0zzuTtVideoEnginePlayListener.onPausePlay(str);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final void onResumePlay(String str, PlayerEvent playerEvent) {
                        C0ZZU c0zzuTtVideoEnginePlayListener = LivePlayer.playerService().ttVideoEnginePlayListener();
                        if (str == null) {
                            str = "";
                        }
                        c0zzuTtVideoEnginePlayListener.onResumePlay(str);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
                        boolean zIsMute;
                        C0ZZU c0zzuTtVideoEnginePlayListener = LivePlayer.playerService().ttVideoEnginePlayListener();
                        if (str == null) {
                            str = "";
                        }
                        if (playerFirstFrameEvent != null) {
                            zIsMute = playerFirstFrameEvent.isMute();
                        } else {
                            zIsMute = true;
                        }
                        c0zzuTtVideoEnginePlayListener.LIZ(str, zIsMute);
                    }
                });
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.pl.bu.liv220", "listtviengpl", "java/lang/Throwable", ProfileManager.VERSION);
            C0ZZ2.LIZIZ(O.C("listenerTTVideoEnginePlay error : ", th.getMessage()));
        }
    }
}
