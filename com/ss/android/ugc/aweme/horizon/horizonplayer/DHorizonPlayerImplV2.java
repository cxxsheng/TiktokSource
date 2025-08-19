package com.ss.android.ugc.aweme.horizon.horizonplayer;

import X.C018G;
import X.C09DR;
import X.C13SG;
import X.C13TW;
import X.C13ZU;
import X.C13ZW;
import X.C1684210tou;
import X.C20070313Yc;
import X.C20072213Yv;
import X.C20086313bm;
import X.C20106213ez;
import X.C20112113fw;
import X.C20120013hD;
import X.C20180913r2;
import X.C3112012l;
import X.InterfaceC1662220tFR;
import X.InterfaceC1684230tow;
import X.InterfaceC1685040tqF;
import X.InterfaceC1689750txq;
import X.InterfaceC20076613aD;
import X.InterfaceC20091213cZ;
import X.InterfaceC20120813hL;
import X.InterfaceC20176913qO;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewParent;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.horizon.ab.HorizonReleaseSurfaceOpt;
import com.ss.android.ugc.aweme.horizon.experiment.SlidesSurfaceViewExperiment;
import com.ss.android.ugc.aweme.horizon.horizonplayer.DHorizonPlayerImplV2;
import com.ss.android.ugc.aweme.o.common.logger.DPlayerLogger;
import com.ss.android.ugc.aweme.o.oplayer.DPlayerScene;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig;
import com.ss.android.ugc.aweme.o.oplayer.experiment.DPlayerResumeCheckExp;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.video.PlayRequest;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayerService;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.AFLambdaS398S0000000_40;
import kotlin.jvm.internal.AFLambdaS467S0000000_53;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class DHorizonPlayerImplV2 implements InterfaceC1662220tFR {
    public final InterfaceC1684230tow LIZ;
    public final boolean LIZIZ = C3112012l.LIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final C20112113fw LJ;
    public final WeakHashMap<View, String> LJFF;
    public InterfaceC20076613aD LJI;
    public VideoSurfaceHolderImpl LJII;
    public boolean LJIIIIZZ;
    public final DHorizonPlayerImplV2$retryPlayListener$1 LJIIIZ;
    public final C20120013hD LJIIJ;

    @Override // X.InterfaceC1662220tFR
    public final void LJ(List<? extends InterfaceC20076613aD> list) {
    }

    @Override // X.InterfaceC1662220tFR
    public final void LJFF(List<? extends InterfaceC20076613aD> list) {
    }

    @Override // X.InterfaceC1662220tFR
    public final void LJII(InterfaceC20120813hL renderInfo) {
        Intrinsics.checkNotNullParameter(renderInfo, "renderInfo");
    }

    @Override // X.InterfaceC1662220tFR
    public final boolean LIZJ() {
        InterfaceC1684230tow interfaceC1684230tow = this.LIZ;
        if (interfaceC1684230tow == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
            interfaceC1684230tow = null;
        }
        return interfaceC1684230tow.getPlayer().LJLJJL();
    }

    @Override // X.InterfaceC1662220tFR
    public final ISimPlayer.IVideoInfoProvider LJI() {
        InterfaceC1684230tow interfaceC1684230tow = this.LIZ;
        if (interfaceC1684230tow == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
            interfaceC1684230tow = null;
        }
        return interfaceC1684230tow.getPlayer().getVideoInfoProvider();
    }

    @Override // X.InterfaceC1662220tFR
    public final ISimPlayer.IPlayState LJIILIIL() {
        InterfaceC1684230tow interfaceC1684230tow = this.LIZ;
        if (interfaceC1684230tow == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
            interfaceC1684230tow = null;
        }
        return interfaceC1684230tow.getPlayer().LLII();
    }

    @Override // X.InterfaceC1662220tFR
    public final long getCurrentPosition() {
        InterfaceC1684230tow interfaceC1684230tow = this.LIZ;
        if (interfaceC1684230tow == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
            interfaceC1684230tow = null;
        }
        return interfaceC1684230tow.getPlayer().getCurrentPosition();
    }

    @Override // X.InterfaceC1662220tFR
    public final boolean isLoading() {
        InterfaceC1684230tow interfaceC1684230tow = this.LIZ;
        if (interfaceC1684230tow == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
            interfaceC1684230tow = null;
        }
        return interfaceC1684230tow.getPlayer().LJJLIIIJJIZ();
    }

    @Override // X.InterfaceC1662220tFR
    public final boolean isPaused() {
        InterfaceC1684230tow interfaceC1684230tow = this.LIZ;
        if (interfaceC1684230tow == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
            interfaceC1684230tow = null;
        }
        return interfaceC1684230tow.getPlayer().LLD();
    }

    @Override // X.InterfaceC1662220tFR
    public final boolean isPlaying() {
        InterfaceC1684230tow interfaceC1684230tow = this.LIZ;
        if (interfaceC1684230tow == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
            interfaceC1684230tow = null;
        }
        return interfaceC1684230tow.getPlayer().LJJLIIIJL();
    }

    @Override // X.InterfaceC1662220tFR
    public final void mute() {
        InterfaceC1684230tow interfaceC1684230tow = this.LIZ;
        if (interfaceC1684230tow == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
            interfaceC1684230tow = null;
        }
        interfaceC1684230tow.getPlayer().mute();
    }

    @Override // X.InterfaceC1662220tFR
    public final void pause() {
        InterfaceC1684230tow interfaceC1684230tow = this.LIZ;
        if (interfaceC1684230tow == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
            interfaceC1684230tow = null;
        }
        interfaceC1684230tow.getPlayer().pause();
    }

    @Override // X.InterfaceC1662220tFR
    public final void resume() {
        InterfaceC1684230tow interfaceC1684230tow = this.LIZ;
        if (interfaceC1684230tow == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
            interfaceC1684230tow = null;
        }
        interfaceC1684230tow.getPlayer().resume();
    }

    @Override // X.InterfaceC1662220tFR
    public final void stop() {
        InterfaceC1684230tow interfaceC1684230tow = this.LIZ;
        if (interfaceC1684230tow == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
            interfaceC1684230tow = null;
        }
        interfaceC1684230tow.getPlayer().stop();
    }

    @Override // X.InterfaceC1662220tFR
    public final void unMute() {
        InterfaceC1684230tow interfaceC1684230tow = this.LIZ;
        if (interfaceC1684230tow == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
            interfaceC1684230tow = null;
        }
        interfaceC1684230tow.getPlayer().unMute();
    }

    @Override // X.InterfaceC1662220tFR
    public final void release() {
        InterfaceC1684230tow interfaceC1684230tow = null;
        this.LJI = null;
        this.LJII = null;
        this.LJ.a = null;
        InterfaceC1684230tow interfaceC1684230tow2 = this.LIZ;
        if (interfaceC1684230tow2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
            interfaceC1684230tow2 = null;
        }
        interfaceC1684230tow2.getPlayer().LLF();
        InterfaceC1684230tow interfaceC1684230tow3 = this.LIZ;
        if (interfaceC1684230tow3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
        } else {
            interfaceC1684230tow = interfaceC1684230tow3;
        }
        interfaceC1684230tow.release();
        if (this.LIZLLL) {
            Iterator<Map.Entry<View, String>> it = this.LJFF.entrySet().iterator();
            while (it.hasNext()) {
                View key = it.next().getKey();
                if (key instanceof TextureView) {
                    Object tag = key.getTag();
                    if (tag instanceof VideoSurfaceHolderImpl) {
                        VideoSurfaceHolderImpl videoSurfaceHolderImpl = (VideoSurfaceHolderImpl) tag;
                        videoSurfaceHolderImpl.release();
                        videoSurfaceHolderImpl.LJII(this.LJIIJ);
                    }
                } else if (key != null) {
                }
                ViewExtensionsKt.LJIIIZ(key);
            }
            this.LJFF.clear();
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [com.ss.android.ugc.aweme.horizon.horizonplayer.DHorizonPlayerImplV2$retryPlayListener$1] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.13hD] */
    public DHorizonPlayerImplV2() {
        boolean z;
        boolean z2 = C018G.LIZ;
        this.LIZJ = z2;
        if (!HorizonReleaseSurfaceOpt.LIZ() && !SlidesSurfaceViewExperiment.LIZ()) {
            z = true;
        } else {
            z = false;
        }
        this.LIZLLL = z;
        this.LJ = new C20112113fw();
        this.LJFF = new WeakHashMap<>();
        this.LJIIIZ = new InterfaceC1689750txq() { // from class: com.ss.android.ugc.aweme.horizon.horizonplayer.DHorizonPlayerImplV2$retryPlayListener$1
            @Override // X.InterfaceC1689750txq
            public final void LJIILL() {
            }

            @Override // X.InterfaceC1689750txq
            public final void LJIJ() {
            }

            @Override // X.InterfaceC1689750txq
            public final void LJJZZIII(boolean z3) {
            }

            @Override // X.InterfaceC1689750txq
            public final void LJLLJ(float f) {
            }

            @Override // X.InterfaceC1689750txq
            public final void LJLLLLLL(float f, int i) {
            }

            @Override // X.InterfaceC1689750txq
            public final void LLILZ(long j, long j2) {
            }

            @Override // X.InterfaceC1689750txq
            public final void O0(BarrageMaskData barrageMaskData) {
            }

            @Override // X.InterfaceC1689750txq
            public final void X0() {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ OnUIPlayListener getWrapperedListener() {
                return OnUIPlayListener.CC.$default$getWrapperedListener(this);
            }

            @Override // X.InterfaceC1689750txq
            public final void j1() {
            }

            @Override // X.InterfaceC1689750txq
            public final void jr(int i, long j) {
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
            public final /* synthetic */ void onBuffering(String str, boolean z3) {
                OnUIPlayListener.CC.$default$onBuffering(this, str, z3);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBuffering(String str, boolean z3, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onBuffering(this, str, z3, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBuffering(boolean z3) {
                OnUIPlayListener.CC.$default$onBuffering(this, z3);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onCompleteLoaded(String str, boolean z3) {
                OnUIPlayListener.CC.$default$onCompleteLoaded(this, str, z3);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(String str, boolean z3) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z3);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(String str, boolean z3, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z3, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(boolean z3) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, z3);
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

            @Override // X.InterfaceC1689750txq
            public final void onPause() {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPausePlay(String str) {
                OnUIPlayListener.CC.$default$onPausePlay(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
            }

            @Override // X.InterfaceC1689750txq
            public final void onPlayCompleted() {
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
            public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2, boolean z3) {
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2, z3);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayRelease(String str) {
                OnUIPlayListener.CC.$default$onPlayRelease(this, str);
            }

            @Override // X.InterfaceC1689750txq
            public final void onPlayStop() {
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
            public final /* synthetic */ void onPlayStop(String str, boolean z3) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str, z3);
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

            @Override // X.InterfaceC1689750txq
            public final void onPreRenderReady(String str) {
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

            @Override // X.InterfaceC1689750txq
            public final void onPrepared() {
            }

            @Override // X.InterfaceC1689750txq
            public final void onPreparing() {
            }

            @Override // X.InterfaceC1689750txq
            public final void onRenderFirstFrame() {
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

            @Override // X.InterfaceC1689750txq
            public final void onReplay() {
            }

            @Override // X.InterfaceC1689750txq
            public final void onResume() {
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
            public final /* synthetic */ void onSeekEnd(String str, boolean z3) {
                OnUIPlayListener.CC.$default$onSeekEnd(this, str, z3);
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

            @Override // X.InterfaceC1689750txq
            public final void Ya(DPlayerState newState) {
                Intrinsics.checkNotNullParameter(newState, "newState");
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayFailed(String str, MediaError error) {
                String key;
                PlayRequest playRequestLJ;
                Surface surface;
                VideoUrlModel playAddrH264;
                Surface surface2;
                Surface surface3;
                Intrinsics.checkNotNullParameter(error, "error");
                if (str != null && str.length() != 0) {
                    InterfaceC20076613aD interfaceC20076613aD = this.a.LJI;
                    InterfaceC1684230tow interfaceC1684230tow = null;
                    if (interfaceC20076613aD != null) {
                        key = interfaceC20076613aD.getKey();
                    } else {
                        key = null;
                    }
                    if (Intrinsics.areEqual(key, str)) {
                        DHorizonPlayerImplV2 dHorizonPlayerImplV2 = this.a;
                        if (dHorizonPlayerImplV2.LIZIZ) {
                            InterfaceC20076613aD interfaceC20076613aD2 = dHorizonPlayerImplV2.LJI;
                            if (interfaceC20076613aD2 instanceof C13TW) {
                                C13TW c13tw = (C13TW) interfaceC20076613aD2;
                                if (c13tw != null) {
                                    if (error.isDash && c13tw.a.hasValidDash()) {
                                        InterfaceC1685040tqF interfaceC1685040tqFLIZJ = InterfaceC1685040tqF.LIZIZ.LIZJ(c13tw.getKey(), c13tw.a, new ALambdaS924S0100000_40(c13tw, 153));
                                        if (dHorizonPlayerImplV2.LIZJ) {
                                            InterfaceC1684230tow interfaceC1684230tow2 = dHorizonPlayerImplV2.LIZ;
                                            if (interfaceC1684230tow2 == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
                                                interfaceC1684230tow2 = null;
                                            }
                                            C09DR player = interfaceC1684230tow2.getPlayer();
                                            VideoSurfaceHolderImpl videoSurfaceHolderImpl = dHorizonPlayerImplV2.LJII;
                                            if (videoSurfaceHolderImpl != null) {
                                                surface3 = videoSurfaceHolderImpl.getSurface();
                                            } else {
                                                surface3 = null;
                                            }
                                            player.setSurface(surface3);
                                            InterfaceC1684230tow interfaceC1684230tow3 = dHorizonPlayerImplV2.LIZ;
                                            if (interfaceC1684230tow3 == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
                                                interfaceC1684230tow3 = null;
                                            }
                                            interfaceC1684230tow3.getPlayer().LJJI();
                                        }
                                        InterfaceC1684230tow interfaceC1684230tow4 = dHorizonPlayerImplV2.LIZ;
                                        if (interfaceC1684230tow4 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
                                        } else {
                                            interfaceC1684230tow = interfaceC1684230tow4;
                                        }
                                        interfaceC1684230tow.getPlayer().LJJLJ(interfaceC1685040tqFLIZJ);
                                        return;
                                    }
                                    if (1 != error.codecType || (playAddrH264 = c13tw.a.getPlayAddrH264()) == null) {
                                        return;
                                    }
                                    c13tw.a.setRationAndSourceId(c13tw.getKey());
                                    playAddrH264.setBitRate(null);
                                    C20106213ez c20106213ezLIZLLL = InterfaceC1685040tqF.LIZIZ.LIZLLL(playAddrH264, null);
                                    if (dHorizonPlayerImplV2.LIZJ) {
                                        InterfaceC1684230tow interfaceC1684230tow5 = dHorizonPlayerImplV2.LIZ;
                                        if (interfaceC1684230tow5 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
                                            interfaceC1684230tow5 = null;
                                        }
                                        C09DR player2 = interfaceC1684230tow5.getPlayer();
                                        VideoSurfaceHolderImpl videoSurfaceHolderImpl2 = dHorizonPlayerImplV2.LJII;
                                        if (videoSurfaceHolderImpl2 != null) {
                                            surface2 = videoSurfaceHolderImpl2.getSurface();
                                        } else {
                                            surface2 = null;
                                        }
                                        player2.setSurface(surface2);
                                        InterfaceC1684230tow interfaceC1684230tow6 = dHorizonPlayerImplV2.LIZ;
                                        if (interfaceC1684230tow6 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
                                            interfaceC1684230tow6 = null;
                                        }
                                        interfaceC1684230tow6.getPlayer().LJJI();
                                    }
                                    InterfaceC1684230tow interfaceC1684230tow7 = dHorizonPlayerImplV2.LIZ;
                                    if (interfaceC1684230tow7 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
                                    } else {
                                        interfaceC1684230tow = interfaceC1684230tow7;
                                    }
                                    interfaceC1684230tow.getPlayer().LJJLJ(c20106213ezLIZLLL);
                                    return;
                                }
                                return;
                            }
                        }
                        if (1 != error.codecType || (playRequestLJ = C13ZU.LJ(C13ZU.LIZ(dHorizonPlayerImplV2.LJI, null))) == null) {
                            return;
                        }
                        InterfaceC1684230tow interfaceC1684230tow8 = this.a.LIZ;
                        if (interfaceC1684230tow8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
                            interfaceC1684230tow8 = null;
                        }
                        C09DR player3 = interfaceC1684230tow8.getPlayer();
                        VideoSurfaceHolderImpl videoSurfaceHolderImpl3 = this.a.LJII;
                        if (videoSurfaceHolderImpl3 != null) {
                            surface = videoSurfaceHolderImpl3.getSurface();
                        } else {
                            surface = null;
                        }
                        player3.setSurface(surface);
                        InterfaceC1684230tow interfaceC1684230tow9 = this.a.LIZ;
                        if (interfaceC1684230tow9 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
                            interfaceC1684230tow9 = null;
                        }
                        interfaceC1684230tow9.getPlayer().LJJI();
                        InterfaceC1684230tow interfaceC1684230tow10 = this.a.LIZ;
                        if (interfaceC1684230tow10 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
                        } else {
                            interfaceC1684230tow = interfaceC1684230tow10;
                        }
                        interfaceC1684230tow.getPlayer().LJJZ(playRequestLJ);
                    }
                }
            }
        };
        this.LJIIJ = new InterfaceC20176913qO() { // from class: X.13hD
            @Override // X.InterfaceC20176913qO
            public final /* synthetic */ void onSurfaceAvailable(int i, int i2) {
            }

            @Override // X.InterfaceC20176913qO
            public final /* synthetic */ void onSurfaceDestroyed() {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
            }

            @Override // X.InterfaceC20176913qO
            public final /* synthetic */ void onSurfaceTextureSizeChanged(int i, int i2) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureUpdated(InterfaceC20093313cu interfaceC20093313cu, SurfaceTexture surfaceTexture) {
            }

            @Override // X.InterfaceC20176913qO
            public final /* synthetic */ void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
                InterfaceC20076613aD interfaceC20076613aD;
                View view;
                DHorizonPlayerImplV2 dHorizonPlayerImplV2 = this.a;
                Surface surface2 = null;
                if (dHorizonPlayerImplV2.LIZLLL) {
                    WeakHashMap<View, String> weakHashMap = dHorizonPlayerImplV2.LJFF;
                    VideoSurfaceHolderImpl videoSurfaceHolderImpl = dHorizonPlayerImplV2.LJII;
                    if (videoSurfaceHolderImpl != null) {
                        view = videoSurfaceHolderImpl.getView();
                    } else {
                        view = null;
                    }
                    weakHashMap.put(view, "");
                    VideoSurfaceHolderImpl videoSurfaceHolderImpl2 = this.a.LJII;
                    if (videoSurfaceHolderImpl2 != null) {
                        videoSurfaceHolderImpl2.LIZJ();
                    }
                }
                InterfaceC1684230tow interfaceC1684230tow = this.a.LIZ;
                if (interfaceC1684230tow == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
                    interfaceC1684230tow = null;
                }
                C09DR player = interfaceC1684230tow.getPlayer();
                VideoSurfaceHolderImpl videoSurfaceHolderImpl3 = this.a.LJII;
                if (videoSurfaceHolderImpl3 != null) {
                    surface2 = videoSurfaceHolderImpl3.getSurface();
                }
                player.setSurface(surface2);
                DHorizonPlayerImplV2 dHorizonPlayerImplV22 = this.a;
                if (dHorizonPlayerImplV22.LJIIIIZZ && (interfaceC20076613aD = dHorizonPlayerImplV22.LJI) != null) {
                    dHorizonPlayerImplV22.LJIIJJI(interfaceC20076613aD);
                }
                this.a.LJIIIIZZ = false;
            }
        };
        ISimPlayer iSimPlayerCreateSimPlayerFromBuilderV2 = ISimPlayerService.Companion.get().createSimPlayerFromBuilderV2(C20086313bm.LIZ(PlayerSettingCenter.INSTANCE.getSIM_PLAYER_BU_CONTAINER().getDefault()));
        iSimPlayerCreateSimPlayerFromBuilderV2.getConfigSetter().setSdkReporterInfoFetcher(new C13SG());
        DClientConfig.BuilderDSL builderDSL = new DClientConfig.BuilderDSL(DPlayerScene.HORIZON_PLAYER);
        builderDSL.LJFF(new ALambdaS917S0100000_33(iSimPlayerCreateSimPlayerFromBuilderV2, 317));
        builderDSL.LJI(AFLambdaS391S0000000_33.get$arr$(148));
        builderDSL.LJIIIIZZ(AFLambdaS391S0000000_33.get$arr$(149));
        builderDSL.LIZLLL(AFLambdaS398S0000000_40.get$arr$(71));
        if (z2) {
            builderDSL.LJII(AFLambdaS467S0000000_53.get$arr$(1));
        }
        this.LIZ = C1684210tou.LIZLLL(builderDSL.LIZJ());
    }

    @Override // X.InterfaceC1662220tFR
    public final void seek(float f) {
        InterfaceC1684230tow interfaceC1684230tow = this.LIZ;
        if (interfaceC1684230tow == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
            interfaceC1684230tow = null;
        }
        interfaceC1684230tow.getPlayer().seek(f);
    }

    @Override // X.InterfaceC1662220tFR
    public final void setSpeed(float f) {
        InterfaceC1684230tow interfaceC1684230tow = this.LIZ;
        if (interfaceC1684230tow == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
            interfaceC1684230tow = null;
        }
        interfaceC1684230tow.getPlayer().setSpeed(f);
    }

    @Override // X.InterfaceC1662220tFR
    public final void LIZ(InterfaceC20076613aD playRequest) {
        Intrinsics.checkNotNullParameter(playRequest, "playRequest");
        this.LJI = playRequest;
        if (!(playRequest instanceof C13TW)) {
            DPlayerLogger.LIZLLL("多段容器使用非ClipPlayRequestWrapper起播");
        }
        this.LJIIIIZZ = false;
        VideoSurfaceHolderImpl videoSurfaceHolderImpl = this.LJII;
        if (videoSurfaceHolderImpl != null && !videoSurfaceHolderImpl.isTextureAvailable()) {
            this.LJIIIIZZ = true;
        } else {
            LJIIJJI(playRequest);
        }
    }

    @Override // X.InterfaceC1662220tFR
    public final void LJIIIIZZ(C20180913r2 c20180913r2) {
        this.LJ.a = c20180913r2;
        InterfaceC1684230tow interfaceC1684230tow = this.LIZ;
        InterfaceC1684230tow interfaceC1684230tow2 = null;
        if (interfaceC1684230tow == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
            interfaceC1684230tow = null;
        }
        interfaceC1684230tow.getPlayer().LJLZ(this.LJ);
        InterfaceC1684230tow interfaceC1684230tow3 = this.LIZ;
        if (interfaceC1684230tow3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
        } else {
            interfaceC1684230tow2 = interfaceC1684230tow3;
        }
        interfaceC1684230tow2.getPlayer().LJLZ(this.LJIIIZ);
    }

    public final void LJIIJ(C13ZW c13zw) {
        boolean z = false;
        if (c13zw != null && c13zw.LJJIJL) {
            z = true;
        }
        InterfaceC1684230tow interfaceC1684230tow = null;
        if (z) {
            InterfaceC1684230tow interfaceC1684230tow2 = this.LIZ;
            if (interfaceC1684230tow2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
            } else {
                interfaceC1684230tow = interfaceC1684230tow2;
            }
            interfaceC1684230tow.getPlayer().mute();
            return;
        }
        InterfaceC1684230tow interfaceC1684230tow3 = this.LIZ;
        if (interfaceC1684230tow3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
        } else {
            interfaceC1684230tow = interfaceC1684230tow3;
        }
        interfaceC1684230tow.getPlayer().unMute();
    }

    public final boolean LJIIIZ(InterfaceC20076613aD interfaceC20076613aD) {
        InterfaceC1684230tow interfaceC1684230tow = this.LIZ;
        InterfaceC1684230tow interfaceC1684230tow2 = null;
        if (interfaceC1684230tow == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
            interfaceC1684230tow = null;
        }
        Object objExecCommand = interfaceC1684230tow.getPlayer().execCommand(new C20070313Yc(interfaceC20076613aD.getKey()));
        InterfaceC1684230tow interfaceC1684230tow3 = this.LIZ;
        if (interfaceC1684230tow3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
        } else {
            interfaceC1684230tow2 = interfaceC1684230tow3;
        }
        Object objExecCommand2 = interfaceC1684230tow2.getPlayer().execCommand(new C20072213Yv(interfaceC20076613aD.getKey()));
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(objExecCommand2, bool) && PlayerSettingCenter.isSamePlayRequestPrepareReturn().booleanValue()) {
            LJIIJ(interfaceC20076613aD.LJ());
            return true;
        }
        if (Intrinsics.areEqual(objExecCommand, bool) && PlayerSettingCenter.isSamePlayRequestPrepareResume().booleanValue()) {
            resume();
            LJIIJ(interfaceC20076613aD.LJ());
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1662220tFR
    public final void LIZIZ(InterfaceC20091213cZ host) {
        ViewParent parent;
        View view;
        Intrinsics.checkNotNullParameter(host, "host");
        if (host.getPlayViewContainer() != null && PlayerSettingCenter.getFixPlayHostBindMemLeak()) {
            VideoSurfaceHolderImpl videoSurfaceHolderImpl = this.LJII;
            InterfaceC1684230tow interfaceC1684230tow = null;
            if (videoSurfaceHolderImpl != null && (view = videoSurfaceHolderImpl.getView()) != null) {
                parent = view.getParent();
            } else {
                parent = null;
            }
            if (Intrinsics.areEqual(parent, host.getPlayViewContainer())) {
                this.LJII = null;
                this.LJI = null;
                if (DPlayerResumeCheckExp.LIZ()) {
                    InterfaceC1684230tow interfaceC1684230tow2 = this.LIZ;
                    if (interfaceC1684230tow2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
                    } else {
                        interfaceC1684230tow = interfaceC1684230tow2;
                    }
                    interfaceC1684230tow.getPlayer().releaseCurrentPlayerManually();
                }
                if (this.LIZLLL) {
                    Iterator<Map.Entry<View, String>> it = this.LJFF.entrySet().iterator();
                    while (it.hasNext()) {
                        View key = it.next().getKey();
                        if (key instanceof TextureView) {
                            Object tag = key.getTag();
                            if (tag instanceof VideoSurfaceHolderImpl) {
                                VideoSurfaceHolderImpl videoSurfaceHolderImpl2 = (VideoSurfaceHolderImpl) tag;
                                videoSurfaceHolderImpl2.release();
                                videoSurfaceHolderImpl2.LJII(this.LJIIJ);
                            }
                        } else if (key != null) {
                        }
                        ViewExtensionsKt.LJIIIZ(key);
                    }
                    this.LJFF.clear();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x009a  */
    @Override // X.InterfaceC1662220tFR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(X.InterfaceC20091213cZ r7) {
        /*
            r6 = this;
            java.lang.String r0 = "host"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            android.widget.FrameLayout r5 = r7.getPlayViewContainer()
            if (r5 == 0) goto L67
            com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl r1 = r6.LJII
            if (r1 == 0) goto L14
            X.13hD r0 = r6.LJIIJ
            r1.LJII(r0)
        L14:
            int r1 = r5.getChildCount()
            r4 = 520093697(0x1f000001, float:2.7105058E-20)
            r0 = 0
            r3 = 0
            if (r1 <= 0) goto L9a
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(r5, r0)
            java.lang.Object r1 = r2.getTag(r4)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L9a
            java.lang.Object r1 = r2.getTag()
            boolean r0 = r1 instanceof com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl
            if (r0 == 0) goto L9a
            com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl r1 = (com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl) r1
        L39:
            r6.LJII = r1
            if (r1 != 0) goto L68
            boolean r0 = com.ss.android.ugc.aweme.horizon.experiment.SlidesSurfaceViewExperiment.LIZ()
            com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl r2 = com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl.LJIIJ(r5, r0)
            android.view.View r1 = r2.getView()
            if (r1 == 0) goto L50
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.setTag(r4, r0)
        L50:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            r6.LJII = r2
        L55:
            com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl r1 = r6.LJII
            if (r1 == 0) goto L5e
            X.13hD r0 = r6.LJIIJ
            r1.LJII(r0)
        L5e:
            com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl r1 = r6.LJII
            if (r1 == 0) goto L67
            X.13hD r0 = r6.LJIIJ
            r1.LJ(r0)
        L67:
            return
        L68:
            android.view.Surface r0 = r1.getSurface()
            if (r0 == 0) goto L55
            boolean r1 = r0.isValid()
            r0 = 1
            if (r1 != r0) goto L55
            boolean r0 = r6.LIZLLL
            if (r0 == 0) goto L80
            com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl r0 = r6.LJII
            if (r0 == 0) goto L80
            r0.LIZJ()
        L80:
            X.0tow r0 = r6.LIZ
            if (r0 != 0) goto L8a
            java.lang.String r0 = "dPlayer"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = r3
        L8a:
            X.09DR r1 = r0.getPlayer()
            com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl r0 = r6.LJII
            if (r0 == 0) goto L96
            android.view.Surface r3 = r0.getSurface()
        L96:
            r1.setSurface(r3)
            goto L55
        L9a:
            r1 = r3
            goto L39
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.horizon.horizonplayer.DHorizonPlayerImplV2.LIZLLL(X.13cZ):void");
    }

    public final void LJIIJJI(InterfaceC20076613aD interfaceC20076613aD) {
        Surface surface;
        Surface surface2;
        InterfaceC1684230tow interfaceC1684230tow = null;
        if (this.LIZIZ && (interfaceC20076613aD instanceof C13TW)) {
            if (this.LIZJ && LJIIIZ(interfaceC20076613aD)) {
                return;
            }
            C13TW c13tw = (C13TW) interfaceC20076613aD;
            InterfaceC1685040tqF interfaceC1685040tqFLIZJ = InterfaceC1685040tqF.LIZIZ.LIZJ(c13tw.getKey(), c13tw.a, new ALambdaS924S0100000_40(interfaceC20076613aD, 152));
            if (this.LIZJ) {
                InterfaceC1684230tow interfaceC1684230tow2 = this.LIZ;
                if (interfaceC1684230tow2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
                    interfaceC1684230tow2 = null;
                }
                C09DR player = interfaceC1684230tow2.getPlayer();
                VideoSurfaceHolderImpl videoSurfaceHolderImpl = this.LJII;
                if (videoSurfaceHolderImpl != null) {
                    surface2 = videoSurfaceHolderImpl.getSurface();
                } else {
                    surface2 = null;
                }
                player.setSurface(surface2);
                InterfaceC1684230tow interfaceC1684230tow3 = this.LIZ;
                if (interfaceC1684230tow3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
                    interfaceC1684230tow3 = null;
                }
                interfaceC1684230tow3.getPlayer().LJJI();
            }
            InterfaceC1684230tow interfaceC1684230tow4 = this.LIZ;
            if (interfaceC1684230tow4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
            } else {
                interfaceC1684230tow = interfaceC1684230tow4;
            }
            interfaceC1684230tow.getPlayer().LJJLJ(interfaceC1685040tqFLIZJ);
        } else {
            if (LJIIIZ(interfaceC20076613aD)) {
                return;
            }
            InterfaceC1684230tow interfaceC1684230tow5 = this.LIZ;
            if (interfaceC1684230tow5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
                interfaceC1684230tow5 = null;
            }
            C09DR player2 = interfaceC1684230tow5.getPlayer();
            VideoSurfaceHolderImpl videoSurfaceHolderImpl2 = this.LJII;
            if (videoSurfaceHolderImpl2 != null) {
                surface = videoSurfaceHolderImpl2.getSurface();
            } else {
                surface = null;
            }
            player2.setSurface(surface);
            InterfaceC1684230tow interfaceC1684230tow6 = this.LIZ;
            if (interfaceC1684230tow6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
                interfaceC1684230tow6 = null;
            }
            interfaceC1684230tow6.getPlayer().LJJI();
            InterfaceC1684230tow interfaceC1684230tow7 = this.LIZ;
            if (interfaceC1684230tow7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
                interfaceC1684230tow7 = null;
            }
            C09DR player3 = interfaceC1684230tow7.getPlayer();
            PlayRequest playRequestLIZ = C13ZU.LIZ(interfaceC20076613aD, null);
            Intrinsics.checkNotNullExpressionValue(playRequestLIZ, "convertPlayRequest(...)");
            player3.LJJZ(playRequestLIZ);
        }
        LJIIJ(interfaceC20076613aD.LJ());
    }
}
