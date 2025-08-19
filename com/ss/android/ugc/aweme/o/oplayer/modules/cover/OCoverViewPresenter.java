package com.ss.android.ugc.aweme.o.oplayer.modules.cover;

import X.C09B0;
import X.C09DR;
import X.C09DT;
import X.C0Y56;
import X.C1683940toT;
import X.C1684050toe;
import X.C2227308hI;
import X.C510430JtG;
import X.C943570aYK;
import X.InterfaceC1684010toa;
import X.InterfaceC1684020tob;
import X.InterfaceC1684060tof;
import X.InterfaceC1684120tol;
import X.InterfaceC1684230tow;
import X.InterfaceC1689750txq;
import X.InterfaceC20176913qO;
import X.RunnableC1684040tod;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.view.Surface;
import android.view.View;
import com.bytedance.lighten.core.BlurOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.view.DraweeView;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.o.common.logger.DPlayerLogger;
import com.ss.android.ugc.aweme.o.oplayer.DPlayerScene;
import com.ss.android.ugc.aweme.o.oplayer.client.cover.DCoverAbility;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig;
import com.ss.android.ugc.aweme.o.oplayer.internal.DBaseViewAbility;
import com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter;
import com.ss.android.ugc.aweme.o.oplayer.modules.cover.OCoverViewPresenter;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class OCoverViewPresenter extends OBasePlayerPresenter {
    public final DClientConfig b;
    public final DPlayerScene c;
    public final C1683940toT d;
    public final RunnableC1684040tod e;
    public final Lazy f;
    public final C943570aYK g;
    public final C1684050toe h;
    public InterfaceC1684060tof i;
    public boolean j;

    @Override // com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        this.a = null;
        this.j = false;
        View view = getView();
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.lighten.loader.SmartImageView");
        ((DraweeView) view).setImageDrawable(null);
        RunnableC1684040tod runnableC1684040tod = this.e;
        View view2 = getView();
        runnableC1684040tod.b = false;
        runnableC1684040tod.c = false;
        if (runnableC1684040tod.a > 0 && view2 != null) {
            TimonTransmit.android_view_View_removeCallbacks(view2, runnableC1684040tod);
        }
    }

    public final void T(String str) {
        String strId;
        InterfaceC1684010toa cover;
        this.e.c = false;
        InterfaceC1684230tow interfaceC1684230tow = this.a;
        if (interfaceC1684230tow != null && (cover = interfaceC1684230tow.getCover()) != null) {
            cover.hideCover();
        }
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        DClientConfig dClientConfig = this.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("source:");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        InterfaceC1684060tof interfaceC1684060tof = this.i;
        if (interfaceC1684060tof != null) {
            strId = interfaceC1684060tof.id();
        } else {
            strId = null;
        }
        DPlayerLogger.LJIIIIZZ(dClientConfig, "OCoverViewPresenter", "hideCoverImage", strRelease, strId, 32);
    }

    public final void U(String str) {
        InterfaceC1684010toa cover;
        RunnableC1684040tod runnableC1684040tod = this.e;
        String strId = null;
        if (runnableC1684040tod.b) {
            runnableC1684040tod.c = true;
            DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
            DClientConfig dClientConfig = this.b;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("inDelayShowTime,source:");
            sb.append(str);
            String strRelease = StringBuilderCache.release(sb);
            InterfaceC1684060tof interfaceC1684060tof = this.i;
            if (interfaceC1684060tof != null) {
                strId = interfaceC1684060tof.id();
            }
            DPlayerLogger.LJIIIIZZ(dClientConfig, "OCoverViewPresenter", "showCoverImage", strRelease, strId, 32);
            return;
        }
        if (this.d.LJIIIIZZ) {
            V(str);
        }
        InterfaceC1684230tow interfaceC1684230tow = this.a;
        if (interfaceC1684230tow != null && (cover = interfaceC1684230tow.getCover()) != null) {
            cover.showCover();
        }
        DPlayerLogger dPlayerLogger2 = DPlayerLogger.LIZ;
        DClientConfig dClientConfig2 = this.b;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("source:");
        sb2.append(str);
        String strRelease2 = StringBuilderCache.release(sb2);
        InterfaceC1684060tof interfaceC1684060tof2 = this.i;
        if (interfaceC1684060tof2 != null) {
            strId = interfaceC1684060tof2.id();
        }
        DPlayerLogger.LJIIIIZZ(dClientConfig2, "OCoverViewPresenter", "showCoverImage", strRelease2, strId, 32);
    }

    public final void V(String str) {
        SmartImageView smartImageView;
        InterfaceC1684060tof interfaceC1684060tof;
        UrlModel urlModelLJII;
        Drawable drawableLIZLLL;
        Drawable drawableLJ;
        BlurOptions blurOptionsLJI;
        if (this.j) {
            return;
        }
        this.j = true;
        View view = getView();
        String strId = null;
        if ((view instanceof SmartImageView) && (smartImageView = (SmartImageView) view) != null && (interfaceC1684060tof = this.i) != null && (urlModelLJII = interfaceC1684060tof.LJII()) != null) {
            InterfaceC1684060tof interfaceC1684060tof2 = this.i;
            if (interfaceC1684060tof2 != null) {
                drawableLIZLLL = interfaceC1684060tof2.LIZLLL();
            } else {
                drawableLIZLLL = null;
            }
            InterfaceC1684060tof interfaceC1684060tof3 = this.i;
            if (interfaceC1684060tof3 != null) {
                drawableLJ = interfaceC1684060tof3.LJ();
            } else {
                drawableLJ = null;
            }
            InterfaceC1684060tof interfaceC1684060tof4 = this.i;
            if (interfaceC1684060tof4 != null) {
                blurOptionsLJI = interfaceC1684060tof4.LJI();
            } else {
                blurOptionsLJI = null;
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModelLJII));
            lightenImageRequestBuilderLoad.into(smartImageView);
            lightenImageRequestBuilderLoad.with(getQContext().context());
            lightenImageRequestBuilderLoad.LJIIZILJ = drawableLIZLLL;
            lightenImageRequestBuilderLoad.LJIJJ = drawableLJ;
            lightenImageRequestBuilderLoad.blur(blurOptionsLJI);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("oplayer_");
            sb.append(this.c.getValue());
            lightenImageRequestBuilderLoad.callerId(StringBuilderCache.release(sb));
            lightenImageRequestBuilderLoad.display();
            DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
            DClientConfig dClientConfig = this.b;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("source:");
            sb2.append(str);
            String strRelease = StringBuilderCache.release(sb2);
            InterfaceC1684060tof interfaceC1684060tof5 = this.i;
            if (interfaceC1684060tof5 != null) {
                strId = interfaceC1684060tof5.id();
            }
            DPlayerLogger.LJIIIIZZ(dClientConfig, "OCoverViewPresenter", "loadCoverImage", strRelease, strId, 32);
        }
    }

    @Override // com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        C0Y56 c0y56;
        InterfaceC1684060tof playModel;
        InterfaceC1684120tol interfaceC1684120tolLIZJ;
        C09DR player;
        C09B0<Boolean> c09b0;
        DBaseViewAbility dBaseViewAbility;
        super.onBind(qModel);
        InterfaceC1684020tob cover = null;
        if ((qModel instanceof C0Y56) && (c0y56 = (C0Y56) qModel) != null && (playModel = c0y56.getPlayModel()) != null) {
            this.i = playModel;
            this.j = false;
            View view = getView();
            if ((view instanceof SmartImageView) && view != null) {
                InterfaceC1684230tow interfaceC1684230tow = this.a;
                if (interfaceC1684230tow != null) {
                    cover = interfaceC1684230tow.getCover();
                }
                if ((cover instanceof DCoverAbility) && (dBaseViewAbility = (DBaseViewAbility) cover) != null) {
                    dBaseViewAbility.LJLLJ(view);
                }
                InterfaceC1684060tof interfaceC1684060tof = this.i;
                if (interfaceC1684060tof != null && interfaceC1684060tof.LJII() != null) {
                    InterfaceC1684060tof interfaceC1684060tof2 = this.i;
                    if (interfaceC1684060tof2 != null) {
                        interfaceC1684060tof2.LIZLLL();
                    }
                    RunnableC1684040tod runnableC1684040tod = this.e;
                    if (runnableC1684040tod != null) {
                        long j = runnableC1684040tod.a;
                        if (j > 0) {
                            runnableC1684040tod.b = true;
                            TimonTransmit.android_view_View_postDelayed(view, runnableC1684040tod, j);
                        }
                    }
                    if (this.d.LJ) {
                        T("showWithSurface");
                        C09DT c09dt = (C09DT) this.f.getValue();
                        if (c09dt != null && (c09b0 = c09dt.e) != null) {
                            c09b0.observe(getQContext().lifecycleOwner(), new C510430JtG(new ALambdaS917S0100000_33(this, 491)), true);
                        }
                    } else {
                        U("onBind");
                    }
                    if (!this.d.LJIIIIZZ) {
                        V("bind");
                    }
                    InterfaceC1684230tow interfaceC1684230tow2 = this.a;
                    if (interfaceC1684230tow2 != null && (player = interfaceC1684230tow2.getPlayer()) != null) {
                        player.LJLZ(this.g);
                    }
                    InterfaceC1684230tow interfaceC1684230tow3 = this.a;
                    if (interfaceC1684230tow3 != null && (interfaceC1684120tolLIZJ = interfaceC1684230tow3.LIZJ()) != null) {
                        interfaceC1684120tolLIZJ.LLIIJI(this.h);
                    }
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0aYK] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0toe] */
    public OCoverViewPresenter(DClientConfig config, DPlayerScene scene, C1683940toT coverParam) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(coverParam, "coverParam");
        this.b = config;
        this.c = scene;
        this.d = coverParam;
        this.e = new RunnableC1684040tod(this);
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 715));
        this.g = new InterfaceC1689750txq() { // from class: X.0aYK
            @Override // X.InterfaceC1689750txq
            public final void LJIILL() {
            }

            @Override // X.InterfaceC1689750txq
            public final void LJIJ() {
            }

            @Override // X.InterfaceC1689750txq
            public final void LJJZZIII(boolean z) {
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

            @Override // X.InterfaceC1689750txq
            public final void onPrepared() {
            }

            @Override // X.InterfaceC1689750txq
            public final void onPreparing() {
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

            @Override // X.InterfaceC1689750txq
            public final void onResume() {
                this.a.T("onResume");
            }

            @Override // X.InterfaceC1689750txq
            public final void onPause() {
                this.a.d.getClass();
                this.a.T("onPause");
            }

            @Override // X.InterfaceC1689750txq
            public final void onRenderFirstFrame() {
                this.a.T("onRenderFirstFrame");
            }

            @Override // X.InterfaceC1689750txq
            public final void onPlayStop() {
                C09DT c09dt;
                OCoverViewPresenter oCoverViewPresenter = this.a;
                if (!oCoverViewPresenter.d.LIZLLL || ((c09dt = (C09DT) oCoverViewPresenter.f.getValue()) != null && c09dt.j)) {
                    this.a.T("onPlayStop");
                } else {
                    this.a.U("onPlayStop");
                }
            }

            @Override // X.InterfaceC1689750txq
            public final void Ya(DPlayerState newState) {
                Intrinsics.checkNotNullParameter(newState, "newState");
            }

            @Override // X.InterfaceC1689750txq
            public final void onPreRenderReady(String str) {
                OCoverViewPresenter oCoverViewPresenter = this.a;
                if (oCoverViewPresenter.d.LJI) {
                    oCoverViewPresenter.T("onPreRenderReady");
                }
            }
        };
        this.h = new InterfaceC20176913qO() { // from class: X.0toe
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
            public final void onSurfaceDestroyed() {
                this.a.U("onSurfaceDestroyed");
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
                onSurfaceDestroyed();
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceAvailable(int i, int i2) {
                DPlayerState playerState;
                C09DR player;
                OCoverViewPresenter oCoverViewPresenter = this.a;
                if (oCoverViewPresenter.d.LJFF) {
                    InterfaceC1684230tow interfaceC1684230tow = oCoverViewPresenter.a;
                    if (interfaceC1684230tow != null && (player = interfaceC1684230tow.getPlayer()) != null) {
                        playerState = player.getPlayerState();
                    } else {
                        playerState = null;
                    }
                    if (playerState == DPlayerState.STATE_PLAYING) {
                        this.a.T("onSurfaceAvailable");
                    }
                }
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
                onSurfaceAvailable(i, i2);
            }
        };
    }
}
