package com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity;

import X.C03B7;
import X.C09CE;
import X.C09DR;
import X.C09DT;
import X.C0HJW;
import X.C1671290tU4;
import X.C1671300tU5;
import X.C1683290tnQ;
import X.C1683300tnR;
import X.C1683320tnT;
import X.C1695730u7U;
import X.C16EO;
import X.C1972707hK;
import X.C20106213ez;
import X.C2062207vl;
import X.C2372909Bk;
import X.C882420Ycn;
import X.InterfaceC1067450dm8;
import X.InterfaceC1654450t2u;
import X.InterfaceC1671250tU0;
import X.InterfaceC1685040tqF;
import X.InterfaceC1689750txq;
import Y.AConsumerS120S0100000_33;
import Y.AObjectS170S0100000_33;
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
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.back_ground_play.helper.BgPlaybackModeHelper;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgAudioPlayAutoPlayConfig;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgAudioPlaybackModeConfig;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.experiments.PortraitSupportTimingCloseExp;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewpager.QViewPager2;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity.LandscapePiPBgPlayPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeActivityBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.o.pip.OIPiPService;
import com.ss.android.ugc.aweme.player.VideoPlayManager;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS256S0300000_33;
import kotlin.jvm.internal.ALambdaS506S0200000_33;
import kotlin.jvm.internal.ALambdaS558S0200000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class LandscapePiPBgPlayPresenter extends LandscapeActivityBasePresenter implements InterfaceC1067450dm8 {
    public InterfaceC1671250tU0 h;
    public C09DR i;
    public Boolean j;
    public boolean k;
    public C0HJW l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f11099m;
    public Integer n;
    public QViewPager2 o;
    public InterfaceC1685040tqF p;
    public final CompositeDisposable g = new CompositeDisposable();
    public final Lazy q = FeedDescExternalKt.LIZLLL(AFLambdaS331S0000000_33.get$arr$(469));
    public final AObjectS170S0100000_33 r = new AObjectS170S0100000_33(this, 250);
    public final Lazy s = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 494));

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f11100t = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 495));
    public final AObjectS170S0100000_33 u = new AObjectS170S0100000_33(this, 249);
    public final C1683320tnT v = new C1683320tnT(this);
    public final C1683300tnR w = new C1683300tnR(this);
    public final C1683290tnQ x = new InterfaceC1689750txq() { // from class: X.0tnQ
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
        public final void onPause() {
            this.a.w.LIZJ();
        }

        @Override // X.InterfaceC1689750txq
        public final void onResume() {
            InterfaceC1684010toa cover;
            InterfaceC1684230tow interfaceC1684230towGl1 = this.a.V().gl1();
            if (interfaceC1684230towGl1 != null && (cover = interfaceC1684230towGl1.getCover()) != null) {
                cover.hideCover();
            }
            this.a.w.LIZJ();
        }

        /* JADX WARN: Removed duplicated region for block: B:109:0x026b  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x00ac  */
        /* JADX WARN: Removed duplicated region for block: B:40:0x00f5  */
        /* JADX WARN: Removed duplicated region for block: B:74:0x01ac  */
        /* JADX WARN: Removed duplicated region for block: B:86:0x01f4  */
        @Override // X.InterfaceC1689750txq
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void onPlayCompleted() {
            /*
                Method dump skipped, instructions count: 651
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C1683290tnQ.onPlayCompleted():void");
        }

        @Override // X.InterfaceC1689750txq
        public final void Ya(DPlayerState newState) {
            Intrinsics.checkNotNullParameter(newState, "newState");
        }

        @Override // X.InterfaceC1689750txq
        public final void LLILZ(long j, long j2) {
            C09DR c09dr;
            C1689470txO videoInfo;
            int duration;
            LandscapePiPBgPlayPresenter landscapePiPBgPlayPresenter = this.a;
            landscapePiPBgPlayPresenter.getClass();
            if (AnonymousClass1454.LIZIZ.LJIIJJI(landscapePiPBgPlayPresenter.getCurrentAweme(), landscapePiPBgPlayPresenter.V().y1) && (c09dr = landscapePiPBgPlayPresenter.i) != null && (videoInfo = c09dr.getVideoInfo()) != null && (duration = (int) videoInfo.getDuration()) > 0) {
                CrashlyticsWrapper.log(6, "LandscapePiPBgPlayPresenter", "updateDuration");
                InterfaceC1671250tU0 interfaceC1671250tU0 = landscapePiPBgPlayPresenter.h;
                if (interfaceC1671250tU0 != null) {
                    interfaceC1671250tU0.LJ(duration);
                }
            }
            this.a.w.LIZJ();
        }
    };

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

    public final OIPiPService c0() {
        return (OIPiPService) this.q.getValue();
    }

    public final Aweme getCurrentAweme() {
        LandscapeFeedItem landscapeFeedItem = V().A;
        if (landscapeFeedItem != null) {
            return landscapeFeedItem.getAweme();
        }
        return null;
    }

    public final void i0() {
        QArchLiveData<Boolean> qArchLiveData;
        C09DT c09dt = (C09DT) getQContext().vmOfManager(C09DT.class);
        if (c09dt != null && (qArchLiveData = c09dt.a) != null) {
            qArchLiveData.setValue(Boolean.FALSE);
        }
        C09DR c09dr = this.i;
        if (c09dr != null) {
            c09dr.pause();
        }
    }

    public final boolean b0() {
        if (BgAudioPlaybackModeConfig.LIZLLL()) {
            if (C1671290tU4.LJFF() && BgPlaybackModeHelper.LIZ()) {
                return true;
            }
            return false;
        }
        if (BgAudioPlaybackModeConfig.LIZJ() && C1671290tU4.LJFF() && V().al1(V().A)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeActivityBasePresenter
    public final void Z() {
        C0HJW c0hjw;
        CrashlyticsWrapper.log(6, "LandscapePiPBgPlayPresenter", "onBind");
        this.o = (QViewPager2) getQuery().find(R.id.p7_).viewNullable();
        C1683300tnR c1683300tnR = this.w;
        c1683300tnR.getClass();
        AppMonitor appMonitor = AppMonitor.INSTANCE;
        Disposable disposableSubscribe = appMonitor.getAppEnterBackgroundOb().subscribe(new AConsumerS120S0100000_33((Function1) new ALambdaS506S0200000_33(c1683300tnR.LIZ, c1683300tnR, 31), 49), new AConsumerS120S0100000_33((Function1) AFLambdaS356S0000000_4.get$arr$(415), 49));
        Disposable disposableSubscribe2 = appMonitor.getActivityStartedOb().subscribe(new AConsumerS120S0100000_33((Function1) new ALambdaS888S0100000_4(c1683300tnR.LIZ, 474), 49), new AConsumerS120S0100000_33((Function1) AFLambdaS356S0000000_4.get$arr$(414), 49));
        c1683300tnR.LIZ.g.add(disposableSubscribe);
        c1683300tnR.LIZ.g.add(disposableSubscribe2);
        U().K.observeForever(this.r);
        V().B.observeForever(this.u);
        try {
            FragmentActivity activity = QPresenterKt.getActivity(this);
            if (activity != null) {
                c0hjw = new C0HJW(activity, new ALambdaS917S0100000_33(this, 346));
            } else {
                c0hjw = null;
            }
            this.l = c0hjw;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon.lan.hom.pre.act.LandscapePiPBgPlayPresenter", "obi", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final boolean k0() {
        boolean z;
        if (!Intrinsics.areEqual(ActivityStack.getValidTopActivity(), QPresenterKt.getActivity(this))) {
            return false;
        }
        if (!BgAudioPlaybackModeConfig.LIZIZ()) {
            LandscapeFeedItem landscapeFeedItem = V().A;
            if ((landscapeFeedItem != null && landscapeFeedItem.getPreRelatedItem() != null) || !V().C3) {
                return false;
            }
        } else if (C1671290tU4.LJIILJJIL()) {
            return false;
        }
        C2062207vl c2062207vl = BgAudioPlayAutoPlayConfig.LIZ;
        if ((BgAudioPlayAutoPlayConfig.LIZLLL(V().g1) || BgAudioPlaybackModeConfig.LIZIZ()) && C1671290tU4.LJI()) {
            z = true;
        } else {
            z = false;
        }
        boolean zLIZLLL = C1671300tU5.LIZIZ.LIZLLL(getCurrentAweme());
        if (BgAudioPlaybackModeConfig.LIZIZ()) {
            if (!z && !zLIZLLL) {
                return false;
            }
        } else if (!z) {
            return false;
        }
        if (!C1671290tU4.LJIIZILJ(getCurrentAweme()) || C1671290tU4.LJIIIZ(V().z)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeActivityBasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        MutableLiveData<Boolean> mutableLiveData;
        QArchLiveData<Boolean> qArchLiveData;
        super.onUnBind();
        CrashlyticsWrapper.log(6, "LandscapePiPBgPlayPresenter", "onUnBind");
        this.g.clear();
        C0HJW c0hjw = this.l;
        if (c0hjw != null) {
            c0hjw.LIZ();
        }
        C09DR c09dr = this.i;
        if (c09dr != null) {
            c09dr.setRadioModeEnable(false);
        }
        this.w.LJ();
        VideoPlayManager.LIZ.getClass();
        VideoPlayManager.LJFF = false;
        m0(this.x);
        U().K.removeObserver(this.r);
        V().B.removeObserver(this.u);
        if (BgAudioPlaybackModeConfig.LIZIZ() && PortraitSupportTimingCloseExp.LIZ()) {
            VideoPlayManager.LIZ().removeObserver((Observer) this.s.getValue());
            VideoPlayManager.LIZIZ().removeObserver((Observer) this.f11100t.getValue());
        }
        LandscapeActivityVM landscapeActivityVMV = V();
        if (landscapeActivityVMV != null && (mutableLiveData = landscapeActivityVMV.t4) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
            C09DT c09dt = (C09DT) getQContext().vmOfManager(C09DT.class);
            if (c09dt != null && (qArchLiveData = c09dt.a) != null) {
                qArchLiveData.setValue(Boolean.FALSE);
            }
            C09DR c09dr2 = this.i;
            if (c09dr2 != null) {
                c09dr2.pause();
            }
        }
    }

    public final void m0(InterfaceC1689750txq interfaceC1689750txq) {
        if (Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
            C09DR c09dr = this.i;
            if (c09dr != null) {
                c09dr.LLJIJIL(interfaceC1689750txq);
                return;
            }
            return;
        }
        ToolsExtKt.runInUIThread(new ALambdaS558S0200000_33(this, interfaceC1689750txq, 51));
    }

    public final void e0(int i) {
        List<T> list;
        C20106213ez c20106213ezLIZ;
        String id;
        QViewPager2 qViewPager2 = this.o;
        if (qViewPager2 == null) {
            return;
        }
        LandscapeFeedItem landscapeFeedItem = V().A;
        if (landscapeFeedItem != null && landscapeFeedItem.getNeedDelete()) {
            C2372909Bk c2372909BkJl1 = V().jl1();
            LandscapeFeedItem landscapeFeedItem2 = V().A;
            if (landscapeFeedItem2 == null || (id = landscapeFeedItem2.getId()) == null) {
                id = "";
            }
            c2372909BkJl1.LJJII(new Runnable() { // from class: X.0tnX
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.V().Il1();
                }
            }, id);
        }
        InterfaceC1654450t2u<?> dataCenter = qViewPager2.getDataCenter();
        if (dataCenter != null && (list = dataCenter.getList()) != 0) {
            if (i == 0) {
                this.f11099m = true;
            }
            Aweme currentAweme = getCurrentAweme();
            if (i >= 0 && i < list.size()) {
                Object obj = list.get(i);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem");
                LandscapeFeedItem landscapeFeedItem3 = (LandscapeFeedItem) obj;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("moveToPosition = ");
                sb.append(i);
                sb.append(", item = ");
                sb.append(landscapeFeedItem3);
                CrashlyticsWrapper.log(6, "LandscapePiPBgPlayPresenter", StringBuilderCache.release(sb));
                if (C1671290tU4.LJIIZILJ(landscapeFeedItem3.getAweme())) {
                    qViewPager2.LIZ(i);
                    if (!V().xl1()) {
                        U().Zk1();
                    }
                    Aweme aweme = landscapeFeedItem3.getAweme();
                    if (aweme != null) {
                        c20106213ezLIZ = InterfaceC1685040tqF.LIZIZ.LIZ(aweme, landscapeFeedItem3.getSourceId(), new ALambdaS256S0300000_33(this, landscapeFeedItem3, aweme, 13));
                    } else {
                        c20106213ezLIZ = null;
                    }
                    this.p = c20106213ezLIZ;
                    V().Jl1(landscapeFeedItem3);
                    V().Ll1(C09CE.LJII(V().E4));
                    d0(currentAweme, true);
                    return;
                }
                f0(i, true, false);
            }
        }
    }

    @Override // X.InterfaceC1067450dm8, X.InterfaceC2205808dp
    public final void w9(C03B7 params) {
        String aid;
        String authorUid;
        String aid2;
        String str;
        String mob;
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
        params.LIZJ(V().g1, "enter_from", false, "default");
        params.LIZJ(V().g1, "enter_source", false, "default");
        params.LIZJ(V().u1, "previous_page", false, "default");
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
        if (C1671290tU4.LJFF() && BgAudioPlaybackModeConfig.LIZLLL()) {
            mob = BgPlaybackModeHelper.LIZIZ().getMob();
        } else {
            mob = "";
        }
        params.LIZJ(mob, "play_mode", false, "default");
    }

    public final void d0(Aweme aweme, boolean z) {
        String str;
        String requestId;
        String aid;
        Object objValueOf;
        String aid2;
        String authorUid;
        String str2;
        if (z) {
            str = "background_play_click_right";
        } else {
            str = "background_play_click_left";
        }
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        Aweme currentAweme = getCurrentAweme();
        Object objValueOf2 = null;
        if (currentAweme != null) {
            requestId = currentAweme.getRequestId();
        } else {
            requestId = null;
        }
        eventMapBuilder.appendParam("log_pb", c882420Ycn.LIZIZ(requestId));
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilder.appendParam("aweme_id", aid);
        if (aweme != null) {
            objValueOf = Integer.valueOf(aweme.getAwemeType());
        } else {
            objValueOf = null;
        }
        eventMapBuilder.appendParam("aweme_type", objValueOf);
        eventMapBuilder.appendParam("enter_from", V().g1);
        eventMapBuilder.appendParam("enter_source", V().g1);
        eventMapBuilder.appendParam("g_duration", C16EO.LJ(aweme));
        if (aweme != null) {
            aid2 = aweme.getAid();
        } else {
            aid2 = null;
        }
        eventMapBuilder.appendParam("group_id", aid2);
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        eventMapBuilder.appendParam("author_id", authorUid);
        if (aweme != null) {
            objValueOf2 = Integer.valueOf(aweme.getAwemeType());
        }
        eventMapBuilder.appendParam("aweme_type", objValueOf2);
        eventMapBuilder.appendParam("previous_page", V().u1);
        if (C1671290tU4.LJIIJJI()) {
            str2 = "all_background_play_off";
        } else {
            str2 = "background_play";
        }
        eventMapBuilder.appendParam("background_type", str2);
        eventMapBuilder.appendParam("is_background_mode", AppMonitor.INSTANCE.isAppBackground() ? 1 : 0);
        if (aweme != null && aweme.isCopyRightLongVideo()) {
            eventMapBuilder.appendParam("group_source", C1695730u7U.LJJIFFI(aweme));
            eventMapBuilder.appendParam("episode_type", C1695730u7U.LJJ(aweme));
            eventMapBuilder.appendParam("album_id", C1695730u7U.LJIIZILJ(aweme));
            eventMapBuilder.appendParam("episode_id", C1695730u7U.LJIJJLI(aweme));
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilder.builder(), "com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity.LandscapePiPBgPlayPresenter", "com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity.LandscapePiPBgPlayPresenter", "mobBgPlayClickEvent", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Z)V", "0");
    }

    public final void f0(int i, boolean z, boolean z2) {
        List<T> list;
        int i2;
        int size;
        List<T> list2;
        C20106213ez c20106213ezLIZ;
        String id;
        QViewPager2 qViewPager2 = this.o;
        if (qViewPager2 == null) {
            return;
        }
        LandscapeFeedItem landscapeFeedItem = V().A;
        if (landscapeFeedItem != null && landscapeFeedItem.getNeedDelete()) {
            C2372909Bk c2372909BkJl1 = V().jl1();
            LandscapeFeedItem landscapeFeedItem2 = V().A;
            if (landscapeFeedItem2 == null || (id = landscapeFeedItem2.getId()) == null) {
                id = "";
            }
            c2372909BkJl1.LJJII(new Runnable() { // from class: X.0tnW
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.V().Il1();
                }
            }, id);
        }
        InterfaceC1654450t2u<?> dataCenter = qViewPager2.getDataCenter();
        if (dataCenter != null && (list = dataCenter.getList()) != 0) {
            Aweme currentAweme = getCurrentAweme();
            if (z) {
                i2 = i + 1;
            } else {
                i2 = i - 1;
            }
            if (i2 >= 0 && i2 < list.size()) {
                Object obj = list.get(i2);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem");
                LandscapeFeedItem landscapeFeedItem3 = (LandscapeFeedItem) obj;
                if (z) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("moveToNext = ");
                    sb.append(i);
                    sb.append(", item = ");
                    sb.append(landscapeFeedItem3);
                    CrashlyticsWrapper.log(6, "LandscapePiPBgPlayPresenter", StringBuilderCache.release(sb));
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("moveToPre = ");
                    sb2.append(i);
                    sb2.append(", item = ");
                    sb2.append(landscapeFeedItem3);
                    CrashlyticsWrapper.log(6, "LandscapePiPBgPlayPresenter", StringBuilderCache.release(sb2));
                }
                if (C1671290tU4.LJIIZILJ(landscapeFeedItem3.getAweme())) {
                    qViewPager2.LIZ(i2);
                    if (!V().xl1()) {
                        U().Zk1();
                    }
                    Aweme aweme = landscapeFeedItem3.getAweme();
                    if (aweme != null) {
                        c20106213ezLIZ = InterfaceC1685040tqF.LIZIZ.LIZ(aweme, landscapeFeedItem3.getSourceId(), new ALambdaS256S0300000_33(this, landscapeFeedItem3, aweme, 13));
                    } else {
                        c20106213ezLIZ = null;
                    }
                    this.p = c20106213ezLIZ;
                    V().Jl1(landscapeFeedItem3);
                    V().Ll1(C09CE.LJII(V().E4));
                    if (!z2) {
                        d0(currentAweme, z);
                        return;
                    }
                    return;
                }
                InterfaceC1654450t2u<?> dataCenter2 = qViewPager2.getDataCenter();
                if (dataCenter2 != null && (list2 = dataCenter2.getList()) != 0) {
                    size = list2.size();
                } else {
                    size = 0;
                }
                if (i2 == size - 1) {
                    if (z2) {
                        i0();
                        return;
                    } else {
                        e0(0);
                        return;
                    }
                }
                f0(i2, z, z2);
            }
        }
    }
}
