package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter;

import X.AnonymousClass1450;
import X.AnonymousClass1454;
import X.AnonymousClass1457;
import X.C09B0;
import X.C09DR;
import X.C09DT;
import X.C1682100tlV;
import X.C1684140ton;
import X.C2337208z1;
import X.C509900JsP;
import X.InterfaceC1684120tol;
import X.InterfaceC1684230tow;
import X.InterfaceC1684460tpJ;
import X.InterfaceC1689750txq;
import Y.AObserverS263S0100000_33;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.LandscapeMLVideoMidAdsPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS1018S0100000_33;
import kotlin.jvm.internal.ALambdaS256S0300000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.ALambdaS970S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class LandscapeMLVideoMidAdsPresenter extends LandscapeFragmentBasePresenter {
    public AObserverS263S0100000_33 A;
    public Aweme B;
    public C09DT C;
    public AObserverS263S0100000_33 D;
    public View E;
    public View F;
    public final C1682100tlV G;
    public LandscapeFeedItem u;
    public C2337208z1 v;
    public AObserverS263S0100000_33 w;
    public AnonymousClass1450 x;
    public InterfaceC1684460tpJ y;
    public AnonymousClass1457 z;

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLII() {
        C09DT c09dt;
        this.k = true;
        if (this.u != null && (c09dt = this.C) != null) {
            c09dt.i = true;
        }
    }

    public final void LLLIL() {
        InterfaceC1684230tow interfaceC1684230tow;
        InterfaceC1684120tol interfaceC1684120tolLIZJ;
        VideoSurfaceHolder surfaceHolder;
        AnonymousClass1450 anonymousClass1450;
        AnonymousClass1450 anonymousClass14502 = this.x;
        if (anonymousClass14502 != null && anonymousClass14502.LJIIIIZZ == null && (interfaceC1684230tow = this.h) != null && (interfaceC1684120tolLIZJ = interfaceC1684230tow.LIZJ()) != null && (surfaceHolder = interfaceC1684120tolLIZJ.getSurfaceHolder()) != null && (anonymousClass1450 = this.x) != null) {
            anonymousClass1450.LJIIIIZZ = surfaceHolder;
        }
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter
    public final void LLJJL() {
        C09DR player;
        super.LLJJL();
        if (this.u == null) {
            return;
        }
        ALog.i("LandscapeMLVideoMidAdsPresenter", "onPageSelected");
        LLLIL();
        InterfaceC1684460tpJ interfaceC1684460tpJ = this.y;
        if (interfaceC1684460tpJ != null) {
            interfaceC1684460tpJ.onPageSelected();
        }
        InterfaceC1684230tow interfaceC1684230tow = this.h;
        if (interfaceC1684230tow != null && (player = interfaceC1684230tow.getPlayer()) != null) {
            player.LJLZ(this.G);
        }
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter
    public final void LLJL() {
        C09DR player;
        super.LLJL();
        if (this.u == null) {
            return;
        }
        ALog.i("LandscapeMLVideoMidAdsPresenter", "onPageUnSelected");
        InterfaceC1684460tpJ interfaceC1684460tpJ = this.y;
        if (interfaceC1684460tpJ != null) {
            interfaceC1684460tpJ.LIZ();
        }
        InterfaceC1684230tow interfaceC1684230tow = this.h;
        if (interfaceC1684230tow != null && (player = interfaceC1684230tow.getPlayer()) != null) {
            player.LLJIJIL(this.G);
        }
    }

    public final void LLLIILIL() {
        Aweme aweme;
        Aweme aweme2;
        View view;
        Object parent;
        View view2;
        LandscapeFeedItem landscapeFeedItem = this.u;
        if (landscapeFeedItem == null || (aweme = landscapeFeedItem.getAweme()) == null || (aweme2 = this.B) == null || (view = this.E) == null) {
            return;
        }
        View view3 = this.F;
        Aweme aweme3 = null;
        if (view3 != null) {
            parent = view3.getParent();
        } else {
            parent = null;
        }
        if ((parent instanceof View) && (view2 = (View) parent) != null) {
            LandscapeFeedItem landscapeFeedItem2 = this.u;
            if (landscapeFeedItem2 != null) {
                aweme3 = landscapeFeedItem2.getAweme();
            }
            if (!C1684140ton.LIZ(aweme3)) {
                return;
            }
            ALog.i("LandscapeMLVideoMidAdsPresenter", "resizeVideo");
            AnonymousClass1454.LIZIZ.LJIIIZ(getQContext().context(), aweme, view2, aweme2, view, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getQContext().getUiManager().rootView(), R.id.p67), true, "LandscapeMLVideoMidAdsPresenter");
        }
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        C09DT c09dt;
        C09B0<Pair<Float, Float>> c09b0;
        AnonymousClass1457 anonymousClass1457;
        MutableLiveData<Boolean> mutableLiveData;
        super.onUnBind();
        if (this.u == null) {
            return;
        }
        ALog.i("LandscapeMLVideoMidAdsPresenter", "onUnBind");
        AObserverS263S0100000_33 aObserverS263S0100000_33 = this.w;
        if (aObserverS263S0100000_33 != null) {
            LLJLLL().i.removeObserver(aObserverS263S0100000_33);
        }
        this.w = null;
        AObserverS263S0100000_33 aObserverS263S0100000_332 = this.A;
        if (aObserverS263S0100000_332 != null && (anonymousClass1457 = this.z) != null && (mutableLiveData = anonymousClass1457.e) != null) {
            mutableLiveData.removeObserver(aObserverS263S0100000_332);
        }
        this.A = null;
        this.z = null;
        AObserverS263S0100000_33 aObserverS263S0100000_333 = this.D;
        if (aObserverS263S0100000_333 != null && (c09dt = this.C) != null && (c09b0 = c09dt.d) != null) {
            c09b0.removeObserver(aObserverS263S0100000_333);
        }
        this.D = null;
        this.C = null;
        this.v = null;
        InterfaceC1684460tpJ interfaceC1684460tpJ = this.y;
        if (interfaceC1684460tpJ != null) {
            interfaceC1684460tpJ.onUnbind();
        }
        this.y = null;
        this.u = null;
        this.x = null;
        this.B = null;
        this.E = null;
        this.F = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0tlV] */
    public LandscapeMLVideoMidAdsPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.G = new InterfaceC1689750txq() { // from class: X.0tlV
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
            public final void Ya(DPlayerState newState) {
                Intrinsics.checkNotNullParameter(newState, "newState");
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPreparePlay(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPreparePlay(this, str, playerEvent);
                InterfaceC1684460tpJ interfaceC1684460tpJ = this.a.y;
                if (interfaceC1684460tpJ != null) {
                    interfaceC1684460tpJ.LIZIZ();
                }
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayProgressChange(String str, long j, long j2) {
                MutableLiveData<Pair<String, Long>> mutableLiveData;
                String aid;
                Aweme aweme;
                NextLiveData<Long> nextLiveData;
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2);
                InterfaceC1684460tpJ interfaceC1684460tpJ = this.a.y;
                if (interfaceC1684460tpJ != null) {
                    interfaceC1684460tpJ.LJIIJ(j, j2, str);
                }
                if (j2 > 0) {
                    this.a.LLJZIJLIL().c.setValue(Integer.valueOf((int) j2));
                    C2337208z1 c2337208z1 = this.a.v;
                    if (c2337208z1 != null && (nextLiveData = c2337208z1.f1308m) != null) {
                        nextLiveData.setValue(Long.valueOf(j2));
                    }
                    LandscapeMLVideoMidAdsPresenter landscapeMLVideoMidAdsPresenter = this.a;
                    C2337208z1 c2337208z12 = landscapeMLVideoMidAdsPresenter.v;
                    if (c2337208z12 != null && (mutableLiveData = c2337208z12.n) != null) {
                        LandscapeFeedItem landscapeFeedItem = landscapeMLVideoMidAdsPresenter.u;
                        if (landscapeFeedItem == null || (aweme = landscapeFeedItem.getAweme()) == null || (aid = aweme.getAid()) == null) {
                            aid = "";
                        }
                        mutableLiveData.setValue(new Pair<>(aid, Long.valueOf(j2)));
                    }
                }
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayProgressChange(String str, long j, long j2, boolean z) {
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2, z);
                InterfaceC1684460tpJ interfaceC1684460tpJ = this.a.y;
                if (interfaceC1684460tpJ != null) {
                    interfaceC1684460tpJ.LJFF(j, j2, str);
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLIIL(LandscapeFeedItem model) {
        ISimPlayer iSimPlayerLIZ;
        InterfaceC1684230tow interfaceC1684230tow;
        InterfaceC1684120tol interfaceC1684120tolLIZJ;
        InterfaceC1684120tol interfaceC1684120tolLIZJ2;
        InterfaceC1684120tol interfaceC1684120tolLIZJ3;
        DClientConfig dClientConfigLJJIII;
        C09B0<Pair<Float, Float>> c09b0;
        MutableLiveData<Boolean> mutableLiveData;
        Intrinsics.checkNotNullParameter(model, "model");
        Aweme aweme = model.getAweme();
        if (aweme == null) {
            return;
        }
        AnonymousClass1454 anonymousClass1454 = AnonymousClass1454.LIZIZ;
        if (!anonymousClass1454.LJIIJJI(aweme, LLJZ().y1)) {
            return;
        }
        this.u = model;
        ALog.i("LandscapeMLVideoMidAdsPresenter", "preInit");
        LLJZ().B.observe(getQContext().lifecycleOwner(), new C509900JsP(new ALambdaS917S0100000_33(this, 332)));
        if (this.w == null) {
            this.w = new AObserverS263S0100000_33(this, 131);
        }
        AObserverS263S0100000_33 aObserverS263S0100000_33 = this.w;
        if (aObserverS263S0100000_33 != null) {
            LLJLLL().i.observe(getQContext().lifecycleOwner(), aObserverS263S0100000_33, false);
        }
        this.v = (C2337208z1) getQContext().vmOfManager(C2337208z1.class);
        AnonymousClass1457 anonymousClass1457 = (AnonymousClass1457) ViewModelProviders.of(getFragment()).get(AnonymousClass1457.class);
        this.z = anonymousClass1457;
        if (this.A == null) {
            this.A = new AObserverS263S0100000_33(this, 132);
        }
        AObserverS263S0100000_33 aObserverS263S0100000_332 = this.A;
        if (aObserverS263S0100000_332 != null && anonymousClass1457 != null && (mutableLiveData = anonymousClass1457.e) != null) {
            mutableLiveData.observe(getQContext().lifecycleOwner(), aObserverS263S0100000_332);
        }
        C09DT c09dt = (C09DT) getQContext().vmOfManager(C09DT.class);
        this.C = c09dt;
        if (this.D == null) {
            this.D = new AObserverS263S0100000_33(this, 133);
        }
        AObserverS263S0100000_33 aObserverS263S0100000_333 = this.D;
        if (aObserverS263S0100000_333 != null && c09dt != null && (c09b0 = c09dt.d) != null) {
            c09b0.observe(getQContext().lifecycleOwner(), aObserverS263S0100000_333, true);
        }
        Fragment fragment = getQContext().getFragment();
        FragmentActivity fragmentActivityActivity = getQContext().activity();
        String str = LLJZ().y1;
        if (str == null) {
            str = "";
        }
        InterfaceC1684230tow interfaceC1684230tow2 = this.h;
        VideoSurfaceHolder surfaceHolder = null;
        if (interfaceC1684230tow2 != null && (dClientConfigLJJIII = interfaceC1684230tow2.LJJIII()) != null) {
            iSimPlayerLIZ = dClientConfigLJJIII.LIZ();
        } else {
            iSimPlayerLIZ = null;
        }
        InterfaceC1684230tow interfaceC1684230tow3 = this.h;
        if (interfaceC1684230tow3 != null && (interfaceC1684120tolLIZJ3 = interfaceC1684230tow3.LIZJ()) != null) {
            surfaceHolder = interfaceC1684120tolLIZJ3.getSurfaceHolder();
        }
        AnonymousClass1450 anonymousClass1450 = new AnonymousClass1450(aweme, fragment, fragmentActivityActivity, str, "landscape_mode", true, R.id.p67, iSimPlayerLIZ, surfaceHolder, new ALambdaS1018S0100000_33(this, 3), new ALambdaS970S0100000_33(this, 41));
        this.x = anonymousClass1450;
        this.y = anonymousClass1454.LIZLLL(anonymousClass1450, true);
        InterfaceC1684230tow interfaceC1684230tow4 = this.h;
        if ((interfaceC1684230tow4 == null || (interfaceC1684120tolLIZJ2 = interfaceC1684230tow4.LIZJ()) == null || interfaceC1684120tolLIZJ2.getSurfaceHolder() == null) && (interfaceC1684230tow = this.h) != null && (interfaceC1684120tolLIZJ = interfaceC1684230tow.LIZJ()) != null) {
            interfaceC1684120tolLIZJ.LJLJJI(new ALambdaS256S0300000_33(this, anonymousClass1450, aweme, 11));
        }
    }
}
