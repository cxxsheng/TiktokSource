package com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.fragment;

import X.C03B7;
import X.C09DR;
import X.C09DT;
import X.C0HJW;
import X.C1671290tU4;
import X.C1683310tnS;
import X.C1683330tnU;
import X.C1683340tnV;
import X.C1695730u7U;
import X.C16EO;
import X.C1972707hK;
import X.C872460Y4j;
import X.InterfaceC1067450dm8;
import X.InterfaceC1671250tU0;
import X.InterfaceC1684230tow;
import X.InterfaceC1689750txq;
import Y.AConsumerS120S0100000_33;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ToolsExtKt;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compliance.api.experiments.PortraitSupportTimingCloseExp;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.fragment.LandscapeKeepBgPlayPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig;
import com.ss.android.ugc.aweme.player.VideoPlayManager;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.ALambdaS506S0200000_33;
import kotlin.jvm.internal.ALambdaS558S0200000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class LandscapeKeepBgPlayPresenter extends LandscapeFragmentBasePresenter implements InterfaceC1067450dm8 {
    public boolean A;
    public C0HJW B;
    public final Lazy C;
    public final C1683330tnU D;
    public final Lazy E;
    public final Lazy F;
    public final C1683340tnV G;
    public final C1683310tnS H;
    public final CompositeDisposable u;
    public InterfaceC1671250tU0 v;
    public C09DR w;
    public int x;
    public boolean y;
    public Boolean z;

    @Override // X.InterfaceC1067450dm8
    public final ITrackContext mh() {
        return null;
    }

    @Override // X.InterfaceC1067450dm8
    public final InterfaceC1067450dm8 parentTrackNode() {
        return null;
    }

    @Override // X.InterfaceC1067450dm8
    public final InterfaceC1067450dm8 referrerTrackNode() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLIIIIL() {
        this.j = true;
        this.x++;
    }

    public final Aweme getCurrentAweme() {
        LandscapeFeedItem landscapeFeedItem = this.l;
        if (landscapeFeedItem != null) {
            return landscapeFeedItem.getAweme();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLIIIL() {
        this.j = false;
        int i = this.x - 1;
        this.x = i;
        if (i == 0 && !this.y) {
            this.v = null;
        }
    }

    public final boolean isPlaying() {
        DPlayerState playerState;
        C09DR c09dr = this.w;
        if (c09dr != null) {
            playerState = c09dr.getPlayerState();
        } else {
            playerState = null;
        }
        if (playerState == DPlayerState.STATE_PLAYING) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter
    public final void LLJL() {
        super.LLJL();
        CrashlyticsWrapper.log(6, "LandscapeKeepBgPlayPresenter", "onPageUnSelected");
        this.u.clear();
        C0HJW c0hjw = this.B;
        if (c0hjw != null) {
            c0hjw.LIZ();
        }
        this.G.LIZJ();
        LLLIILIL(this.H);
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter
    public final void LLJJL() {
        C09DR player;
        C0HJW c0hjw;
        super.LLJJL();
        CrashlyticsWrapper.log(6, "LandscapeKeepBgPlayPresenter", "onPageSelected");
        Boolean boolValueOf = null;
        try {
            FragmentActivity activity = getFragment().getActivity();
            if (activity != null) {
                c0hjw = new C0HJW(activity, new ALambdaS917S0100000_33(this, 348));
            } else {
                c0hjw = null;
            }
            this.B = c0hjw;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon.lan.hom.pre.fra.lan35", "opagsel1", "java/lang/Exception", ProfileManager.VERSION);
        }
        InterfaceC1684230tow interfaceC1684230towLIZ = C872460Y4j.LIZ(getQContext());
        if (interfaceC1684230towLIZ != null) {
            player = interfaceC1684230towLIZ.getPlayer();
        } else {
            player = null;
        }
        this.w = player;
        if (player != null) {
            boolValueOf = Boolean.valueOf(player.LJJLL());
        }
        this.z = boolValueOf;
        C1683340tnV c1683340tnV = this.G;
        c1683340tnV.getClass();
        AppMonitor appMonitor = AppMonitor.INSTANCE;
        Disposable disposableSubscribe = appMonitor.getAppEnterBackgroundOb().subscribe(new AConsumerS120S0100000_33((Function1) new ALambdaS506S0200000_33(c1683340tnV.LIZ, c1683340tnV, 33), 50), new AConsumerS120S0100000_33((Function1) AFLambdaS356S0000000_4.get$arr$(419), 50));
        Disposable disposableSubscribe2 = appMonitor.getActivityStartedOb().subscribe(new AConsumerS120S0100000_33((Function1) new ALambdaS477S0200000_4(c1683340tnV.LIZ, c1683340tnV.LIZIZ, 78), 50), new AConsumerS120S0100000_33((Function1) AFLambdaS356S0000000_4.get$arr$(418), 50));
        c1683340tnV.LIZ.u.add(disposableSubscribe);
        c1683340tnV.LIZ.u.add(disposableSubscribe2);
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        Boolean value;
        MutableLiveData<Boolean> mutableLiveData;
        QArchLiveData<Boolean> qArchLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        super.onUnBind();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUnBind isBgPlaying = ");
        LandscapeActivityVM landscapeActivityVMLLJZ = LLJZ();
        if (landscapeActivityVMLLJZ != null && (mutableLiveData2 = landscapeActivityVMLLJZ.t4) != null) {
            value = mutableLiveData2.getValue();
        } else {
            value = null;
        }
        sb.append(value);
        CrashlyticsWrapper.log(6, "LandscapeKeepBgPlayPresenter", StringBuilderCache.release(sb));
        this.u.dispose();
        C0HJW c0hjw = this.B;
        if (c0hjw != null) {
            c0hjw.LIZ();
        }
        this.G.LIZJ();
        VideoPlayManager.LIZ.getClass();
        VideoPlayManager.LJFF = false;
        LLLIILIL(this.H);
        if (PortraitSupportTimingCloseExp.LIZ()) {
            VideoPlayManager.LIZ().removeObserver((Observer) this.E.getValue());
            VideoPlayManager.LIZIZ().removeObserver((Observer) this.F.getValue());
        }
        LandscapeActivityVM landscapeActivityVMLLJZ2 = LLJZ();
        if (landscapeActivityVMLLJZ2 != null && (mutableLiveData = landscapeActivityVMLLJZ2.t4) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
            C09DT c09dt = (C09DT) getQContext().vmOfManager(C09DT.class);
            if (c09dt != null && (qArchLiveData = c09dt.a) != null) {
                qArchLiveData.setValue(Boolean.FALSE);
            }
            C09DR c09dr = this.w;
            if (c09dr != null) {
                c09dr.pause();
            }
        }
    }

    public final void LLLIILIL(InterfaceC1689750txq interfaceC1689750txq) {
        if (Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
            C09DR c09dr = this.w;
            if (c09dr != null) {
                c09dr.LLJIJIL(interfaceC1689750txq);
                return;
            }
            return;
        }
        ToolsExtKt.runInUIThread(new ALambdaS558S0200000_33(this, interfaceC1689750txq, 54));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.0tnS] */
    public LandscapeKeepBgPlayPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.u = new CompositeDisposable();
        this.C = FeedDescExternalKt.LIZLLL(AFLambdaS331S0000000_33.get$arr$(471));
        this.D = new C1683330tnU(this);
        this.E = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 498));
        this.F = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 499));
        this.G = new C1683340tnV(this, fragment);
        this.H = new InterfaceC1689750txq() { // from class: X.0tnS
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
                this.a.G.LIZ();
            }

            @Override // X.InterfaceC1689750txq
            public final void onReplay() {
                QArchLiveData<Boolean> qArchLiveData;
                if (this.a.isPlaying()) {
                    C09DT c09dt = (C09DT) this.a.getQContext().vmOfManager(C09DT.class);
                    if (c09dt != null && (qArchLiveData = c09dt.a) != null) {
                        qArchLiveData.setValue(Boolean.FALSE);
                    }
                    C09DR c09dr = this.a.w;
                    if (c09dr != null) {
                        c09dr.pause();
                    }
                    this.a.G.LIZ();
                }
            }

            @Override // X.InterfaceC1689750txq
            public final void onPlayCompleted() {
                int i;
                QArchLiveData<Boolean> qArchLiveData;
                C09DR c09dr = this.a.w;
                if (c09dr != null) {
                    c09dr.seek(0.0f);
                }
                LandscapeKeepBgPlayPresenter landscapeKeepBgPlayPresenter = this.a;
                if (landscapeKeepBgPlayPresenter.isPlaying()) {
                    i = 3;
                } else {
                    i = 2;
                }
                InterfaceC1671250tU0 interfaceC1671250tU0 = landscapeKeepBgPlayPresenter.v;
                if (interfaceC1671250tU0 != null) {
                    interfaceC1671250tU0.LJIIIZ(i, 0L);
                }
                C09DT c09dt = (C09DT) this.a.getQContext().vmOfManager(C09DT.class);
                if (c09dt != null && (qArchLiveData = c09dt.a) != null) {
                    qArchLiveData.setValue(Boolean.FALSE);
                }
                C09DR c09dr2 = this.a.w;
                if (c09dr2 != null) {
                    c09dr2.pause();
                }
                this.a.G.LIZ();
            }

            @Override // X.InterfaceC1689750txq
            public final void Ya(DPlayerState newState) {
                Intrinsics.checkNotNullParameter(newState, "newState");
            }

            @Override // X.InterfaceC1689750txq
            public final void LLILZ(long j, long j2) {
                InterfaceC1684230tow interfaceC1684230tow;
                DClientConfig dClientConfigLJJIII;
                ISimPlayer iSimPlayerLIZ;
                ISimPlayer.IVideoInfoProvider videoInfoProvider;
                int duration;
                LandscapeKeepBgPlayPresenter landscapeKeepBgPlayPresenter = this.a;
                landscapeKeepBgPlayPresenter.getClass();
                if (AnonymousClass1454.LIZIZ.LJIIJJI(landscapeKeepBgPlayPresenter.getCurrentAweme(), landscapeKeepBgPlayPresenter.LLJZ().y1) && (interfaceC1684230tow = landscapeKeepBgPlayPresenter.h) != null && (dClientConfigLJJIII = interfaceC1684230tow.LJJIII()) != null && (iSimPlayerLIZ = dClientConfigLJJIII.LIZ()) != null && (videoInfoProvider = iSimPlayerLIZ.getVideoInfoProvider()) != null && (duration = (int) videoInfoProvider.getDuration()) > 0) {
                    CrashlyticsWrapper.log(6, "LandscapeKeepBgPlayPresenter", "updateDuration");
                    InterfaceC1671250tU0 interfaceC1671250tU0 = landscapeKeepBgPlayPresenter.v;
                    if (interfaceC1671250tU0 != null) {
                        interfaceC1671250tU0.LJ(duration);
                    }
                }
                this.a.G.LIZ();
            }
        };
    }

    @Override // X.InterfaceC1067450dm8, X.InterfaceC2205808dp
    public final void w9(C03B7 params) {
        String aid;
        String authorUid;
        String aid2;
        String str;
        Intrinsics.checkNotNullParameter(params, "params");
        Integer numValueOf = null;
        params.LIZJ(C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(getCurrentAweme())), "log_pb", false, "default");
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null) {
            aid = currentAweme.getAid();
        } else {
            aid = null;
        }
        params.LIZJ(aid, "aweme_id", false, "default");
        params.LIZJ(LLJZ().g1, "enter_from", false, "default");
        params.LIZJ(LLJZ().g1, "enter_source", false, "default");
        params.LIZJ(LLJZ().u1, "previous_page", false, "default");
        Aweme currentAweme2 = getCurrentAweme();
        if (currentAweme2 != null) {
            authorUid = currentAweme2.getAuthorUid();
        } else {
            authorUid = null;
        }
        params.LIZJ(authorUid, "author_id", false, "default");
        Aweme currentAweme3 = getCurrentAweme();
        if (currentAweme3 != null) {
            aid2 = currentAweme3.getAid();
        } else {
            aid2 = null;
        }
        params.LIZJ(aid2, "group_id", false, "default");
        Aweme currentAweme4 = getCurrentAweme();
        if (currentAweme4 != null) {
            numValueOf = Integer.valueOf(currentAweme4.getAwemeType());
        }
        params.LIZJ(numValueOf, "aweme_type", false, "default");
        params.LIZJ(C16EO.LJ(getCurrentAweme()), "g_duration", false, "default");
        Aweme currentAweme5 = getCurrentAweme();
        if (currentAweme5 != null && currentAweme5.isCopyRightLongVideo()) {
            params.LIZJ(Integer.valueOf(C1695730u7U.LJJIFFI(getCurrentAweme())), "group_source", false, "default");
            params.LIZJ(Long.valueOf(C1695730u7U.LJJ(getCurrentAweme())), "episode_type", false, "default");
            params.LIZJ(C1695730u7U.LJIIZILJ(getCurrentAweme()), "album_id", false, "default");
            params.LIZJ(C1695730u7U.LJIJJLI(getCurrentAweme()), "episode_id", false, "default");
        }
        if (C1671290tU4.LJIIJJI()) {
            str = "all_background_play_off";
        } else {
            str = "background_play";
        }
        params.LIZJ(str, "background_type", false, "default");
    }
}
