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
import X.C20120313hG;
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
import android.widget.FrameLayout;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.horizon.ab.HorizonReleaseSurfaceOpt;
import com.ss.android.ugc.aweme.horizon.experiment.SlidesSurfaceViewExperiment;
import com.ss.android.ugc.aweme.horizon.horizonplayer.DHorizonPlayerImpl;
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
import com.ss.ttm.player.MediaPlayer;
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
public final class DHorizonPlayerImpl implements InterfaceC1662220tFR {
    public final InterfaceC1684230tow LIZ;
    public final boolean LIZIZ = C3112012l.LIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final C20112113fw LJ;
    public final WeakHashMap<View, String> LJFF;
    public InterfaceC20076613aD LJI;
    public final DHorizonPlayerImpl$retryPlayListener$1 LJII;
    public final C20120313hG LJIIIIZZ;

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
                        videoSurfaceHolderImpl.LJII(this.LJIIIIZZ);
                    }
                } else if (key != null) {
                }
                ViewExtensionsKt.LJIIIZ(key);
            }
            this.LJFF.clear();
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [com.ss.android.ugc.aweme.horizon.horizonplayer.DHorizonPlayerImpl$retryPlayListener$1] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.13hG] */
    public DHorizonPlayerImpl() {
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
        this.LJII = new InterfaceC1689750txq() { // from class: com.ss.android.ugc.aweme.horizon.horizonplayer.DHorizonPlayerImpl$retryPlayListener$1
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
                VideoUrlModel playAddrH264;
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
                        DHorizonPlayerImpl dHorizonPlayerImpl = this.a;
                        if (dHorizonPlayerImpl.LIZIZ) {
                            InterfaceC20076613aD interfaceC20076613aD2 = dHorizonPlayerImpl.LJI;
                            if (interfaceC20076613aD2 instanceof C13TW) {
                                C13TW c13tw = (C13TW) interfaceC20076613aD2;
                                if (c13tw != null) {
                                    if (error.isDash && c13tw.a.hasValidDash()) {
                                        InterfaceC1685040tqF interfaceC1685040tqFLIZJ = InterfaceC1685040tqF.LIZIZ.LIZJ(c13tw.getKey(), c13tw.a, new ALambdaS924S0100000_40(c13tw, 151));
                                        if (dHorizonPlayerImpl.LIZJ) {
                                            InterfaceC1684230tow interfaceC1684230tow2 = dHorizonPlayerImpl.LIZ;
                                            if (interfaceC1684230tow2 == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
                                                interfaceC1684230tow2 = null;
                                            }
                                            C09DR player = interfaceC1684230tow2.getPlayer();
                                            InterfaceC1684230tow interfaceC1684230tow3 = dHorizonPlayerImpl.LIZ;
                                            if (interfaceC1684230tow3 == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
                                                interfaceC1684230tow3 = null;
                                            }
                                            player.setSurface(interfaceC1684230tow3.LIZJ().getSurface());
                                            InterfaceC1684230tow interfaceC1684230tow4 = dHorizonPlayerImpl.LIZ;
                                            if (interfaceC1684230tow4 == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
                                                interfaceC1684230tow4 = null;
                                            }
                                            interfaceC1684230tow4.getPlayer().LJJI();
                                        }
                                        InterfaceC1684230tow interfaceC1684230tow5 = dHorizonPlayerImpl.LIZ;
                                        if (interfaceC1684230tow5 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
                                        } else {
                                            interfaceC1684230tow = interfaceC1684230tow5;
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
                                    if (dHorizonPlayerImpl.LIZJ) {
                                        InterfaceC1684230tow interfaceC1684230tow6 = dHorizonPlayerImpl.LIZ;
                                        if (interfaceC1684230tow6 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
                                            interfaceC1684230tow6 = null;
                                        }
                                        C09DR player2 = interfaceC1684230tow6.getPlayer();
                                        InterfaceC1684230tow interfaceC1684230tow7 = dHorizonPlayerImpl.LIZ;
                                        if (interfaceC1684230tow7 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
                                            interfaceC1684230tow7 = null;
                                        }
                                        player2.setSurface(interfaceC1684230tow7.LIZJ().getSurface());
                                        InterfaceC1684230tow interfaceC1684230tow8 = dHorizonPlayerImpl.LIZ;
                                        if (interfaceC1684230tow8 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
                                            interfaceC1684230tow8 = null;
                                        }
                                        interfaceC1684230tow8.getPlayer().LJJI();
                                    }
                                    InterfaceC1684230tow interfaceC1684230tow9 = dHorizonPlayerImpl.LIZ;
                                    if (interfaceC1684230tow9 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
                                    } else {
                                        interfaceC1684230tow = interfaceC1684230tow9;
                                    }
                                    interfaceC1684230tow.getPlayer().LJJLJ(c20106213ezLIZLLL);
                                    return;
                                }
                                return;
                            }
                        }
                        if (1 != error.codecType || (playRequestLJ = C13ZU.LJ(C13ZU.LIZ(dHorizonPlayerImpl.LJI, null))) == null) {
                            return;
                        }
                        InterfaceC1684230tow interfaceC1684230tow10 = this.a.LIZ;
                        if (interfaceC1684230tow10 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
                            interfaceC1684230tow10 = null;
                        }
                        C09DR player3 = interfaceC1684230tow10.getPlayer();
                        InterfaceC1684230tow interfaceC1684230tow11 = this.a.LIZ;
                        if (interfaceC1684230tow11 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
                            interfaceC1684230tow11 = null;
                        }
                        player3.setSurface(interfaceC1684230tow11.LIZJ().getSurface());
                        InterfaceC1684230tow interfaceC1684230tow12 = this.a.LIZ;
                        if (interfaceC1684230tow12 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
                            interfaceC1684230tow12 = null;
                        }
                        interfaceC1684230tow12.getPlayer().LJJI();
                        InterfaceC1684230tow interfaceC1684230tow13 = this.a.LIZ;
                        if (interfaceC1684230tow13 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
                        } else {
                            interfaceC1684230tow = interfaceC1684230tow13;
                        }
                        interfaceC1684230tow.getPlayer().LJJZ(playRequestLJ);
                    }
                }
            }
        };
        this.LJIIIIZZ = new InterfaceC20176913qO() { // from class: X.13hG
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
                DHorizonPlayerImpl dHorizonPlayerImpl = this.a;
                InterfaceC1684230tow interfaceC1684230tow = null;
                if (dHorizonPlayerImpl.LIZLLL) {
                    WeakHashMap<View, String> weakHashMap = dHorizonPlayerImpl.LJFF;
                    InterfaceC1684230tow interfaceC1684230tow2 = dHorizonPlayerImpl.LIZ;
                    if (interfaceC1684230tow2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
                        interfaceC1684230tow2 = null;
                    }
                    weakHashMap.put(interfaceC1684230tow2.LIZJ().getRenderView(), "");
                    InterfaceC1684230tow interfaceC1684230tow3 = this.a.LIZ;
                    if (interfaceC1684230tow3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
                        interfaceC1684230tow3 = null;
                    }
                    interfaceC1684230tow3.LIZJ().LIZJ();
                }
                InterfaceC1684230tow interfaceC1684230tow4 = this.a.LIZ;
                if (interfaceC1684230tow4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
                    interfaceC1684230tow4 = null;
                }
                C09DR player = interfaceC1684230tow4.getPlayer();
                InterfaceC1684230tow interfaceC1684230tow5 = this.a.LIZ;
                if (interfaceC1684230tow5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
                } else {
                    interfaceC1684230tow = interfaceC1684230tow5;
                }
                player.setSurface(interfaceC1684230tow.LIZJ().getSurface());
            }
        };
        ISimPlayer iSimPlayerCreateSimPlayerFromBuilderV2 = ISimPlayerService.Companion.get().createSimPlayerFromBuilderV2(C20086313bm.LIZ(PlayerSettingCenter.INSTANCE.getSIM_PLAYER_BU_CONTAINER().getDefault()));
        iSimPlayerCreateSimPlayerFromBuilderV2.getConfigSetter().setSdkReporterInfoFetcher(new C13SG());
        DClientConfig.BuilderDSL builderDSL = new DClientConfig.BuilderDSL(DPlayerScene.HORIZON_PLAYER);
        builderDSL.LJFF(new ALambdaS917S0100000_33(iSimPlayerCreateSimPlayerFromBuilderV2, 316));
        builderDSL.LJI(AFLambdaS391S0000000_33.get$arr$(146));
        builderDSL.LJIIIIZZ(AFLambdaS391S0000000_33.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
        builderDSL.LIZLLL(AFLambdaS398S0000000_40.get$arr$(70));
        if (z2) {
            builderDSL.LJII(AFLambdaS467S0000000_53.get$arr$(0));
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
        interfaceC1684230tow2.getPlayer().LJLZ(this.LJII);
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
    public final void LIZ(InterfaceC20076613aD playRequest) {
        Intrinsics.checkNotNullParameter(playRequest, "playRequest");
        this.LJI = playRequest;
        boolean z = playRequest instanceof C13TW;
        if (!z) {
            DPlayerLogger.LIZLLL("多段容器使用非ClipPlayRequestWrapper起播");
        }
        InterfaceC1684230tow interfaceC1684230tow = null;
        if (this.LIZIZ && z) {
            if (this.LIZJ && LJIIIZ(playRequest)) {
                return;
            }
            C13TW c13tw = (C13TW) playRequest;
            InterfaceC1685040tqF interfaceC1685040tqFLIZJ = InterfaceC1685040tqF.LIZIZ.LIZJ(c13tw.getKey(), c13tw.a, new ALambdaS924S0100000_40(playRequest, 150));
            if (this.LIZJ) {
                InterfaceC1684230tow interfaceC1684230tow2 = this.LIZ;
                if (interfaceC1684230tow2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
                    interfaceC1684230tow2 = null;
                }
                C09DR player = interfaceC1684230tow2.getPlayer();
                InterfaceC1684230tow interfaceC1684230tow3 = this.LIZ;
                if (interfaceC1684230tow3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
                    interfaceC1684230tow3 = null;
                }
                player.setSurface(interfaceC1684230tow3.LIZJ().getSurface());
                InterfaceC1684230tow interfaceC1684230tow4 = this.LIZ;
                if (interfaceC1684230tow4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
                    interfaceC1684230tow4 = null;
                }
                interfaceC1684230tow4.getPlayer().LJJI();
            }
            InterfaceC1684230tow interfaceC1684230tow5 = this.LIZ;
            if (interfaceC1684230tow5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
            } else {
                interfaceC1684230tow = interfaceC1684230tow5;
            }
            interfaceC1684230tow.getPlayer().LJJLJ(interfaceC1685040tqFLIZJ);
        } else {
            if (LJIIIZ(playRequest)) {
                return;
            }
            InterfaceC1684230tow interfaceC1684230tow6 = this.LIZ;
            if (interfaceC1684230tow6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
                interfaceC1684230tow6 = null;
            }
            C09DR player2 = interfaceC1684230tow6.getPlayer();
            InterfaceC1684230tow interfaceC1684230tow7 = this.LIZ;
            if (interfaceC1684230tow7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
                interfaceC1684230tow7 = null;
            }
            player2.setSurface(interfaceC1684230tow7.LIZJ().getSurface());
            InterfaceC1684230tow interfaceC1684230tow8 = this.LIZ;
            if (interfaceC1684230tow8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
                interfaceC1684230tow8 = null;
            }
            interfaceC1684230tow8.getPlayer().LJJI();
            InterfaceC1684230tow interfaceC1684230tow9 = this.LIZ;
            if (interfaceC1684230tow9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
                interfaceC1684230tow9 = null;
            }
            C09DR player3 = interfaceC1684230tow9.getPlayer();
            PlayRequest playRequestLIZ = C13ZU.LIZ(playRequest, null);
            Intrinsics.checkNotNullExpressionValue(playRequestLIZ, "convertPlayRequest(...)");
            player3.LJJZ(playRequestLIZ);
        }
        LJIIJ(playRequest.LJ());
    }

    @Override // X.InterfaceC1662220tFR
    public final void LIZIZ(InterfaceC20091213cZ host) {
        ViewParent parent;
        Intrinsics.checkNotNullParameter(host, "host");
        FrameLayout playViewContainer = host.getPlayViewContainer();
        if (playViewContainer != null && PlayerSettingCenter.getFixPlayHostBindMemLeak()) {
            InterfaceC1684230tow interfaceC1684230tow = this.LIZ;
            InterfaceC1684230tow interfaceC1684230tow2 = null;
            if (interfaceC1684230tow == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
                interfaceC1684230tow = null;
            }
            View renderView = interfaceC1684230tow.LIZJ().getRenderView();
            if (renderView != null) {
                parent = renderView.getParent();
            } else {
                parent = null;
            }
            if (Intrinsics.areEqual(parent, playViewContainer)) {
                InterfaceC1684230tow interfaceC1684230tow3 = this.LIZ;
                if (interfaceC1684230tow3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
                    interfaceC1684230tow3 = null;
                }
                interfaceC1684230tow3.LIZJ().LJJIJIIJI(this.LJIIIIZZ);
                this.LJI = null;
                if (DPlayerResumeCheckExp.LIZ()) {
                    InterfaceC1684230tow interfaceC1684230tow4 = this.LIZ;
                    if (interfaceC1684230tow4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
                    } else {
                        interfaceC1684230tow2 = interfaceC1684230tow4;
                    }
                    interfaceC1684230tow2.getPlayer().releaseCurrentPlayerManually();
                }
                if (this.LIZLLL) {
                    Iterator<Map.Entry<View, String>> it = this.LJFF.entrySet().iterator();
                    while (it.hasNext()) {
                        View key = it.next().getKey();
                        if (key instanceof TextureView) {
                            Object tag = key.getTag();
                            if (tag instanceof VideoSurfaceHolderImpl) {
                                VideoSurfaceHolderImpl videoSurfaceHolderImpl = (VideoSurfaceHolderImpl) tag;
                                videoSurfaceHolderImpl.release();
                                videoSurfaceHolderImpl.LJII(this.LJIIIIZZ);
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

    @Override // X.InterfaceC1662220tFR
    public final void LIZLLL(InterfaceC20091213cZ host) {
        Intrinsics.checkNotNullParameter(host, "host");
        FrameLayout playViewContainer = host.getPlayViewContainer();
        if (playViewContainer != null) {
            InterfaceC1684230tow interfaceC1684230tow = this.LIZ;
            InterfaceC1684230tow interfaceC1684230tow2 = null;
            if (interfaceC1684230tow == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
                interfaceC1684230tow = null;
            }
            interfaceC1684230tow.LIZJ().LJJIJIIJI(this.LJIIIIZZ);
            InterfaceC1684230tow interfaceC1684230tow3 = this.LIZ;
            if (interfaceC1684230tow3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
                interfaceC1684230tow3 = null;
            }
            interfaceC1684230tow3.LIZJ().LJLLJ(playViewContainer);
            InterfaceC1684230tow interfaceC1684230tow4 = this.LIZ;
            if (interfaceC1684230tow4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
                interfaceC1684230tow4 = null;
            }
            interfaceC1684230tow4.LIZJ().LJJJJIZL();
            InterfaceC1684230tow interfaceC1684230tow5 = this.LIZ;
            if (interfaceC1684230tow5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
                interfaceC1684230tow5 = null;
            }
            Surface surface = interfaceC1684230tow5.LIZJ().getSurface();
            if (surface != null && surface.isValid()) {
                if (this.LIZLLL) {
                    InterfaceC1684230tow interfaceC1684230tow6 = this.LIZ;
                    if (interfaceC1684230tow6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
                        interfaceC1684230tow6 = null;
                    }
                    interfaceC1684230tow6.LIZJ().LIZJ();
                }
                InterfaceC1684230tow interfaceC1684230tow7 = this.LIZ;
                if (interfaceC1684230tow7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
                    interfaceC1684230tow7 = null;
                }
                C09DR player = interfaceC1684230tow7.getPlayer();
                InterfaceC1684230tow interfaceC1684230tow8 = this.LIZ;
                if (interfaceC1684230tow8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
                    interfaceC1684230tow8 = null;
                }
                player.setSurface(interfaceC1684230tow8.LIZJ().getSurface());
            }
            InterfaceC1684230tow interfaceC1684230tow9 = this.LIZ;
            if (interfaceC1684230tow9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
                interfaceC1684230tow9 = null;
            }
            interfaceC1684230tow9.LIZJ().LJJIJIIJI(this.LJIIIIZZ);
            InterfaceC1684230tow interfaceC1684230tow10 = this.LIZ;
            if (interfaceC1684230tow10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
            } else {
                interfaceC1684230tow2 = interfaceC1684230tow10;
            }
            interfaceC1684230tow2.LIZJ().LLIIJI(this.LJIIIIZZ);
        }
    }
}
