package com.ss.android.ugc.aweme.pinch.component;

import X.AbstractC21647719h2;
import X.C1025120cfr;
import X.C1072620duT;
import X.C1240970iI0;
import X.C1328480kZ9;
import X.C1351460lAD;
import X.C1398370mNs;
import X.C1655760t51;
import X.C1655810t56;
import X.C1656940t6v;
import X.C1658690t9k;
import X.C1658720t9n;
import X.C1658730t9o;
import X.C1658740t9p;
import X.C1658820t9x;
import X.C1684400tpD;
import X.C1690660tzJ;
import X.C21629419e5;
import X.C21629519e6;
import X.C565630M0g;
import X.C787770UoW;
import X.C831880WdT;
import X.C854520XXj;
import X.C871930Y2i;
import X.InterfaceC1025030cfi;
import X.InterfaceC1339640kr9;
import X.InterfaceC1657860t8P;
import X.InterfaceC1658360t9D;
import X.InterfaceC1658440t9L;
import X.InterfaceC1658930tA8;
import X.InterfaceC1659530tB6;
import X.InterfaceC1671650tUe;
import X.InterfaceC1676930tdA;
import X.InterfaceC20106713f4;
import X.InterfaceC831900WdV;
import X.RunnableC831810WdM;
import Y.AConsumerS120S0100000_33;
import Y.AOSubscribeS774S0100000_29;
import Y.AObjectS141S0100000_1;
import Y.AObjectS158S0100000_20;
import Y.AObjectS162S0100000_24;
import Y.AObjectS166S0100000_29;
import Y.AObjectS170S0100000_33;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.base.MainThreadExecutor;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.experiment.HpC2FeedAnimationOpt;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.experiment.AggregatedPlayerRefactorExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameFromResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameParam;
import com.ss.android.ugc.aweme.feed.model.FeedPausePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBaseParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBufferingParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayCompletedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayFailedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayPrepareParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayReadyParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayStopParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayingParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekEndParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekStartParam;
import com.ss.android.ugc.aweme.feed.model.FeedSpeedChangedParam;
import com.ss.android.ugc.aweme.feed.model.FeedSubtitleInfoParam;
import com.ss.android.ugc.aweme.feed.model.FeedTryPreRenderParam;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.ContentConsumptionViewHolderDelegate;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.service.PadPIPServiceImpl;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.plato.core.FeedViewPagerContext;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView;
import com.ss.android.ugc.aweme.feed.widget.FeedSwipeRefreshLayout;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.pinch.component.PinchComponent;
import com.ss.android.ugc.aweme.pinch.experiment.PinchEnableSlideExp;
import com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FamiliarFeedCommonExtensionsKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes28.dex */
public final class PinchComponent extends AbsFeedComponent {
    public IPinchViewModel j;
    public String k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public int f11558m;
    public C1658690t9k n;
    public boolean o;
    public final Lazy p;
    public final Lazy q;
    public boolean r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final C1684400tpD f11559t;
    public final C1398370mNs u;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "PinchComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onStop() {
        this.r = true;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public final void VL() {
        C1025120cfr c1025120cfr;
        VideoItemParams videoItemParams;
        FeedPinchService feedPinchService = FeedPinchService.INSTANCE;
        IFeedViewHolder currentViewHolder = getCurrentViewHolder();
        if (currentViewHolder != null && (videoItemParams = currentViewHolder.getVideoItemParams()) != null) {
            c1025120cfr = videoItemParams.feedItemFragment;
        } else {
            c1025120cfr = null;
        }
        InterfaceC1658360t9D pinchItemViewModel = feedPinchService.getPinchItemViewModel(c1025120cfr);
        if (pinchItemViewModel != null) {
            pinchItemViewModel.uG0();
        }
    }

    public final Aweme LJJZ() {
        VideoItemParams videoItemParams;
        IFeedViewHolder currentViewHolder;
        if (!AggregatedPlayerRefactorExperiment.LIZJ(getCurrentViewHolder())) {
            IFeedViewHolder currentViewHolder2 = getCurrentViewHolder();
            if (currentViewHolder2 != null && (videoItemParams = currentViewHolder2.getVideoItemParams()) != null && videoItemParams.LJJJLL()) {
                IFeedViewHolder currentViewHolder3 = getCurrentViewHolder();
                if (currentViewHolder3 != null && (currentViewHolder = currentViewHolder3.getCurrentViewHolder()) != null) {
                    return currentViewHolder.getAweme();
                }
                return null;
            }
            return getCurrentAweme();
        }
        return getCurrentAweme();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        super.onDestroyView();
        Fragment fragment = getFragment();
        if (fragment != null) {
            C1328480kZ9.LIZ(fragment).LIZLLL(InterfaceC20106713f4.class, (C1656940t6v) this.s.getValue());
        }
        EventBusWrapper.unregister(this);
        this.a.feedPlayerContext().removeObserverForever(this.f11559t);
    }

    public final void LJLIL() {
        IPinchViewModel iPinchViewModel;
        IPinchViewModel iPinchViewModel2 = this.j;
        if (iPinchViewModel2 != null) {
            iPinchViewModel2.c4(getFragment(), new AObjectS162S0100000_24(this, 89));
        }
        IPinchViewModel iPinchViewModel3 = this.j;
        if (iPinchViewModel3 != null) {
            iPinchViewModel3.TI0(getFragment(), new AObjectS166S0100000_29(this, 180));
        }
        IPinchViewModel iPinchViewModel4 = this.j;
        if (iPinchViewModel4 != null) {
            iPinchViewModel4.V30(getFragment(), new AObjectS170S0100000_33(this, 327));
        }
        if (PinchEnableSlideExp.LIZ()) {
            IPinchViewModel iPinchViewModel5 = this.j;
            if (iPinchViewModel5 != null) {
                iPinchViewModel5.sV(getFragment(), new AObjectS170S0100000_33(this, 328));
            }
            IPinchViewModel iPinchViewModel6 = this.j;
            if (iPinchViewModel6 != null) {
                iPinchViewModel6.kk1(getFragment(), new AObjectS141S0100000_1(this, 60));
            }
        }
        if (C1655760t51.LIZIZ.LIZJ() && (iPinchViewModel = this.j) != null) {
            iPinchViewModel.kk1(getFragment(), new AObjectS141S0100000_1(this, 61));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPause() {
        C1655810t56 feedFamiliarVM;
        Function0<Boolean> function0;
        super.onPause();
        IPinchViewModel iPinchViewModel = this.j;
        if (iPinchViewModel != null && iPinchViewModel.JK(LJJLIIJ(), getCurrentAweme(), getEventType(), null)) {
            IPinchViewModel iPinchViewModel2 = this.j;
            boolean z = true;
            if (iPinchViewModel2 != null && iPinchViewModel2.iL()) {
                IPinchViewModel iPinchViewModel3 = this.j;
                if (iPinchViewModel3 != null) {
                    iPinchViewModel3.hB(true);
                }
                if (C21629519e6.LJJJIL(getCurrentAweme())) {
                    IFeedViewHolder currentViewHolder = getCurrentViewHolder();
                    if (currentViewHolder == null || (feedFamiliarVM = currentViewHolder.getFeedFamiliarVM()) == null || (function0 = feedFamiliarVM.f3555O) == null || !function0.invoke().booleanValue()) {
                        z = false;
                    }
                    FeedPinchService.INSTANCE.setSlidesLoopingBeforePinchPage(z);
                }
                FamiliarFeedCommonExtensionsKt.LIZJ(new Runnable() { // from class: X.0t5r
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        IPinchViewModel iPinchViewModel4 = this.a.j;
                        if (iPinchViewModel4 != null) {
                            iPinchViewModel4.iH0(new C854520XXj(Boolean.FALSE, "enter_stable_page"));
                        }
                    }
                }, 600L);
                IPinchViewModel iPinchViewModel4 = this.j;
                if (iPinchViewModel4 != null) {
                    iPinchViewModel4.uh1(false);
                    return;
                }
                return;
            }
        }
        IPinchViewModel iPinchViewModel5 = this.j;
        if (iPinchViewModel5 == null) {
            return;
        }
        iPinchViewModel5.hB(false);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJIIIZ() {
        boolean z;
        IPinchViewModel iPinchViewModel;
        String str;
        IPinchViewModel iPinchViewModel2;
        IPinchViewModel iPinchViewModel3 = this.j;
        if (iPinchViewModel3 != null && iPinchViewModel3.Eg1()) {
            z = true;
        } else {
            z = false;
        }
        this.l = !z;
        IPinchViewModel iPinchViewModel4 = this.j;
        if (iPinchViewModel4 != null) {
            iPinchViewModel4.ft0();
        }
        IPinchViewModel iPinchViewModel5 = this.j;
        if (iPinchViewModel5 != null && iPinchViewModel5.XA0() && (iPinchViewModel2 = this.j) != null) {
            iPinchViewModel2.Vy(0.0f, null, false);
        }
        IPinchViewModel iPinchViewModel6 = this.j;
        if (iPinchViewModel6 != null && iPinchViewModel6.Eg1() && ((PinchEnableSlideExp.LIZ() || !CommonAdDataBaseUtils.LJJJ(getCurrentAweme())) && ((iPinchViewModel = this.j) == null || !iPinchViewModel.cB()))) {
            if (PinchEnableSlideExp.LIZ()) {
                if (LJJLIL() > this.f11558m) {
                    str = "slide_up";
                } else {
                    str = "slide_down";
                }
                IPinchViewModel iPinchViewModel7 = this.j;
                if (iPinchViewModel7 != null) {
                    iPinchViewModel7.iH0(new C854520XXj(Boolean.TRUE, str));
                }
            } else {
                IPinchViewModel iPinchViewModel8 = this.j;
                if (iPinchViewModel8 != null) {
                    iPinchViewModel8.nE(Boolean.FALSE);
                }
            }
        }
        this.f11558m = LJJLIL();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onResume() {
        IPinchViewModel iPinchViewModel;
        super.onResume();
        IPinchViewModel iPinchViewModel2 = this.j;
        if ((iPinchViewModel2 == null || !iPinchViewModel2.Zj()) && FeedPinchService.INSTANCE.isPinchDetailInterceptResumePlay()) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "PinchComponent_onResume_handler");
            transmitHandler.postDelayed(new Runnable() { // from class: X.0t9l
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    FeedPinchService.INSTANCE.setPinchInterceptResumePlay(false);
                }
            }, 500L);
        }
        IPinchViewModel iPinchViewModel3 = this.j;
        if ((iPinchViewModel3 != null && iPinchViewModel3.Zj()) || (iPinchViewModel = this.j) == null || !iPinchViewModel.OX()) {
            return;
        }
        C1240970iI0 c1240970iI0 = C1240970iI0.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("backFromStablePage, PinchViewModel: ");
        sb.append(this.j);
        sb.append(", ");
        sb.append(getEventType());
        c1240970iI0.i("PinchComponent.onResume", StringBuilderCache.release(sb));
        IPinchViewModel iPinchViewModel4 = this.j;
        if (iPinchViewModel4 != null) {
            iPinchViewModel4.MP(false);
        }
        TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler2, "PinchComponent_onResume");
        transmitHandler2.post(new Runnable() { // from class: X.0t5q
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Integer numValueOf;
                VideoItemParams videoItemParams;
                FragmentActivity fragmentActivityLJJLIIJ = this.a.LJJLIIJ();
                PinchComponent pinchComponent = this.a;
                String str = pinchComponent.k;
                Aweme currentAweme = pinchComponent.getCurrentAweme();
                IFeedViewHolder currentViewHolder = this.a.getCurrentViewHolder();
                if (currentViewHolder != null && (videoItemParams = currentViewHolder.getVideoItemParams()) != null) {
                    numValueOf = Integer.valueOf(videoItemParams.LJI());
                } else {
                    numValueOf = null;
                }
                C1659470tB0.LIZ(fragmentActivityLJJLIIJ, str, currentAweme, numValueOf, false, "familiar_pinch", null, this.a.a, null);
            }
        });
    }

    @Subscribe
    public final void onVideoPlayerEvent(C871930Y2i status) {
        IPinchViewModel iPinchViewModel;
        Intrinsics.checkNotNullParameter(status, "status");
        int i = status.LIZJ;
        if ((i == 5 || i == 3) && (iPinchViewModel = this.j) != null) {
            iPinchViewModel.OG(false);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onVideoPublishEvent(C21629419e5 event) {
        IPinchViewModel iPinchViewModel;
        IPinchViewModel iPinchViewModel2;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == 15 && (iPinchViewModel = this.j) != null && iPinchViewModel.Eg1() && (iPinchViewModel2 = this.j) != null) {
            iPinchViewModel2.nE(Boolean.TRUE);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handlePauseP(C1690660tzJ params) {
        C1025120cfr c1025120cfr;
        VideoItemParams videoItemParams;
        Intrinsics.checkNotNullParameter(params, "params");
        super.handlePauseP(params);
        FeedPinchService feedPinchService = FeedPinchService.INSTANCE;
        if (feedPinchService.isPinchStableView(LJJLIIJ(), this.k)) {
            IFeedViewHolder currentViewHolder = getCurrentViewHolder();
            if (currentViewHolder != null && (videoItemParams = currentViewHolder.getVideoItemParams()) != null) {
                c1025120cfr = videoItemParams.feedItemFragment;
            } else {
                c1025120cfr = null;
            }
            InterfaceC1658360t9D pinchItemViewModel = feedPinchService.getPinchItemViewModel(c1025120cfr);
            if (pinchItemViewModel != null) {
                pinchItemViewModel.va0();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onRefreshResult(List<? extends Aweme> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        IPinchViewModel iPinchViewModel = this.j;
        if (iPinchViewModel != null && iPinchViewModel.Eg1()) {
            C1240970iI0 c1240970iI0 = C1240970iI0.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PinchViewModel: ");
            sb.append(this.j);
            sb.append(", ");
            sb.append(getEventType());
            c1240970iI0.i("PinchComponent.onRefreshResult", StringBuilderCache.release(sb));
            IPinchViewModel iPinchViewModel2 = this.j;
            if (iPinchViewModel2 != null) {
                iPinchViewModel2.MP(false);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0tpD] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0mNs] */
    public PinchComponent(InterfaceC1659530tB6 context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.l = true;
        this.o = true;
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 864));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 862));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 863));
        this.f11559t = new FeedPlayContextObserver() { // from class: X.0tpD
            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
            public final long getFeedPlayerContextFlags() {
                return FeedPlayContextObserver.C0 | FeedPlayContextObserver.S0 | FeedPlayContextObserver.U0;
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Ao(FeedFirstFrameFromResumeParam feedFirstFrameFromResumeParam) {
                FeedPlayContextObserver.DefaultImpls.onRenderFirstFrameFromResume(this, feedFirstFrameFromResumeParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void LI(FeedPausePlayParam feedPausePlayParam) {
                FeedPlayContextObserver.DefaultImpls.onPausePlay(this, feedPausePlayParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void LLLJ(FeedPlayReadyParam feedPlayReadyParam) {
                FeedPlayContextObserver.DefaultImpls.onRenderReady(this, feedPlayReadyParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Na(FeedResumePlayParam feedResumePlayParam) {
                FeedPlayContextObserver.DefaultImpls.onResumePlay(this, feedResumePlayParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void cI(FeedPlayFailedParam feedPlayFailedParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayFailed(this, feedPlayFailedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void eN(FeedPlayingParam feedPlayingParam) {
                FeedPlayContextObserver.DefaultImpls.onPlaying(this, feedPlayingParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void ip(FeedPlayCompletedParam feedPlayCompletedParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayCompleted(this, feedPlayCompletedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void j9(FeedFirstFrameParam feedFirstFrameParam) {
                FeedPlayContextObserver.DefaultImpls.onRenderFirstFrame(this, feedFirstFrameParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void k4(FeedPlayBaseParam feedPlayBaseParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayRelease(this, feedPlayBaseParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void nj(FeedPlayBufferingParam feedPlayBufferingParam) {
                FeedPlayContextObserver.DefaultImpls.onBuffering(this, feedPlayBufferingParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onSpeedChanged(FeedSpeedChangedParam feedSpeedChangedParam) {
                FeedPlayContextObserver.DefaultImpls.onSpeedChanged(this, feedSpeedChangedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void pz(FeedPlayCompletedParam feedPlayCompletedParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayCompletedFirst(this, feedPlayCompletedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void qe(FeedPlayPrepareParam feedPlayPrepareParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayPrepare(this, feedPlayPrepareParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void wm(FeedResumeParam feedResumeParam) {
                FeedPlayContextObserver.DefaultImpls.onResumeByUser(this, feedResumeParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void I1(FeedTryPreRenderParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void In(FeedPlayReadyParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Ks(FeedSeekStartParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void OG(FeedPlayReadyParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void PJ(FeedSeekEndParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void SL(FeedSubtitleInfoParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void a4(FeedPlayStopParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void yD(FeedResumePlayParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Pz(FeedPlayProgressParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, param);
                IPinchViewModel iPinchViewModel = this.a.j;
                if (iPinchViewModel != null) {
                    iPinchViewModel.Is();
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void nm(FeedPlayCompletedParam param) {
                IPinchViewModel iPinchViewModel;
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.beforeNotifyCompletedPlay(this, param);
                List<Integer> list = C1659760tBT.g;
                boolean z = true;
                if (!C1072610duS.LIZIZ(this.a.LJJLIIJ()) && (((iPinchViewModel = this.a.j) == null || !iPinchViewModel.HU0()) && !PadPIPServiceImpl.LIZIZ().LJIIL())) {
                    z = false;
                }
                param.LJIIZILJ(z);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void yF(boolean z) {
                String strAl;
                FeedPlayContextObserver.DefaultImpls.onHandlePlay(this, z);
                if (z) {
                    IPinchViewModel iPinchViewModel = this.a.j;
                    if (iPinchViewModel != null) {
                        strAl = iPinchViewModel.Al();
                    } else {
                        strAl = null;
                    }
                    if (TextUtils.equals(strAl, "click_button")) {
                        IPinchViewModel iPinchViewModel2 = this.a.j;
                        if (iPinchViewModel2 != null) {
                            iPinchViewModel2.JT0("click_button");
                            return;
                        }
                        return;
                    }
                }
                IPinchViewModel iPinchViewModel3 = this.a.j;
                if (iPinchViewModel3 == null) {
                    return;
                }
                iPinchViewModel3.JT0("click");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void VC(FeedPlayProgressParam feedPlayProgressParam, String str) {
                FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam, str);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Xu(FeedPlayProgressParam param, String str, boolean z) {
                Intrinsics.checkNotNullParameter(param, "param");
            }
        };
        this.u = new FeedPlayContextObserver() { // from class: X.0mNs
            public int a;

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
            public final long getFeedPlayerContextFlags() {
                return FeedPlayContextObserver.FLAG_Playing | FeedPlayContextObserver.E0 | FeedPlayContextObserver.C0;
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Ao(FeedFirstFrameFromResumeParam feedFirstFrameFromResumeParam) {
                FeedPlayContextObserver.DefaultImpls.onRenderFirstFrameFromResume(this, feedFirstFrameFromResumeParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void LI(FeedPausePlayParam feedPausePlayParam) {
                FeedPlayContextObserver.DefaultImpls.onPausePlay(this, feedPausePlayParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void LLLJ(FeedPlayReadyParam feedPlayReadyParam) {
                FeedPlayContextObserver.DefaultImpls.onRenderReady(this, feedPlayReadyParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Na(FeedResumePlayParam feedResumePlayParam) {
                FeedPlayContextObserver.DefaultImpls.onResumePlay(this, feedResumePlayParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void cI(FeedPlayFailedParam feedPlayFailedParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayFailed(this, feedPlayFailedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void ip(FeedPlayCompletedParam feedPlayCompletedParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayCompleted(this, feedPlayCompletedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void j9(FeedFirstFrameParam feedFirstFrameParam) {
                FeedPlayContextObserver.DefaultImpls.onRenderFirstFrame(this, feedFirstFrameParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void k4(FeedPlayBaseParam feedPlayBaseParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayRelease(this, feedPlayBaseParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void nj(FeedPlayBufferingParam feedPlayBufferingParam) {
                FeedPlayContextObserver.DefaultImpls.onBuffering(this, feedPlayBufferingParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void nm(FeedPlayCompletedParam feedPlayCompletedParam) {
                FeedPlayContextObserver.DefaultImpls.beforeNotifyCompletedPlay(this, feedPlayCompletedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onSpeedChanged(FeedSpeedChangedParam feedSpeedChangedParam) {
                FeedPlayContextObserver.DefaultImpls.onSpeedChanged(this, feedSpeedChangedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void pz(FeedPlayCompletedParam feedPlayCompletedParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayCompletedFirst(this, feedPlayCompletedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void wm(FeedResumeParam feedResumeParam) {
                FeedPlayContextObserver.DefaultImpls.onResumeByUser(this, feedResumeParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void yF(boolean z) {
                FeedPlayContextObserver.DefaultImpls.onHandlePlay(this, z);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void I1(FeedTryPreRenderParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void In(FeedPlayReadyParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Ks(FeedSeekStartParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void OG(FeedPlayReadyParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void PJ(FeedSeekEndParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void SL(FeedSubtitleInfoParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void a4(FeedPlayStopParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void yD(FeedResumePlayParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void eN(FeedPlayingParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                this.a = 0;
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void qe(FeedPlayPrepareParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                this.a = 0;
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Pz(FeedPlayProgressParam param) {
                IFeedViewHolder currentViewHolderP;
                ContentConsumptionViewHolderDelegate contentConsumptionViewHolderDelegate;
                Intrinsics.checkNotNullParameter(param, "param");
                if (this.a == 1 && (currentViewHolderP = this.b.a.getCurrentViewHolderP()) != null && (contentConsumptionViewHolderDelegate = (ContentConsumptionViewHolderDelegate) currentViewHolderP.getDelegateP(ContentConsumptionViewHolderDelegate.class)) != null) {
                    contentConsumptionViewHolderDelegate.hideCover("pip_back");
                }
                if (this.a >= 1) {
                    this.b.a.feedPlayerContext().removeObserverForever(this);
                }
                this.a++;
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void VC(FeedPlayProgressParam feedPlayProgressParam, String str) {
                FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam, str);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Xu(FeedPlayProgressParam param, String str, boolean z) {
                Intrinsics.checkNotNullParameter(param, "param");
            }
        };
    }

    public final void LJLJI(int i) {
        FragmentActivity nullableActivity = getNullableActivity();
        if (nullableActivity == null || IPadMultiScreenDelegate.INSTANCE.LJJIJIIJI(getNullableActivity())) {
            return;
        }
        InterfaceC1671650tUe interfaceC1671650tUe = (InterfaceC1671650tUe) C787770UoW.LIZ(nullableActivity, InterfaceC1671650tUe.class);
        if (interfaceC1671650tUe != null) {
            interfaceC1671650tUe.wy(i, 2147483637, "PinchComponent_resetTabVisibility");
        }
        if (Intrinsics.areEqual("homepage_familiar", this.k) && FamiliarTabService.INSTANCE.baseService().LLILZIL()) {
            InterfaceC1658930tA8 interfaceC1658930tA8 = (InterfaceC1658930tA8) C787770UoW.LIZ(nullableActivity, InterfaceC1658930tA8.class);
            if (interfaceC1658930tA8 != null) {
                interfaceC1658930tA8.fu(i, 2147483637);
            }
            InterfaceC1025030cfi interfaceC1025030cfi = (InterfaceC1025030cfi) C787770UoW.LIZ(nullableActivity, InterfaceC1025030cfi.class);
            if (interfaceC1025030cfi != null) {
                interfaceC1025030cfi.uM0(i, 2147483637);
                return;
            }
            return;
        }
        InterfaceC1676930tdA interfaceC1676930tdA = (InterfaceC1676930tdA) C787770UoW.LIZ(nullableActivity, InterfaceC1676930tdA.class);
        if (interfaceC1676930tdA == null) {
            return;
        }
        interfaceC1676930tdA.wa0(i, 2147483637, "PinchComponent_setTabVisibility", false, HpC2FeedAnimationOpt.LIZ());
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x007a  */
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPageSelected(int r5) {
        /*
            r4 = this;
            super.onPageSelected(r5)
            com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel r0 = r4.j
            if (r0 == 0) goto La
            r0.ft0()
        La:
            com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel r0 = r4.j
            if (r0 == 0) goto L11
            r0.ft0()
        L11:
            boolean r0 = com.ss.android.ugc.aweme.pinch.experiment.PinchEnableSlideExp.LIZ()
            if (r0 != 0) goto L21
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.getCurrentAweme()
            boolean r0 = com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils.LJJJ(r0)
            if (r0 != 0) goto L2a
        L21:
            com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel r1 = r4.j
            if (r1 == 0) goto L2a
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.nE(r0)
        L2a:
            com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel r0 = r4.j
            r3 = 0
            if (r0 == 0) goto L7a
            boolean r1 = r0.cB()
            r0 = 1
            if (r1 != r0) goto L7a
        L36:
            r2 = 0
            if (r0 == 0) goto L4c
            com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel r1 = r4.j
            if (r1 == 0) goto L4c
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.getCurrentAweme()
            if (r0 == 0) goto L47
            java.lang.String r2 = r0.getAid()
        L47:
            java.lang.String r0 = "pinch"
            r1.bi0(r2, r0, r3)
        L4c:
            com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r0 = r4.getCurrentViewHolder()
            if (r0 == 0) goto L7c
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r0.getVideoItemParams()
            if (r0 == 0) goto L7c
            java.lang.String r1 = r0.getEventType()
            if (r1 == 0) goto L7c
            java.lang.String r0 = r4.k
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L79
            r4.k = r1
            com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService r2 = com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService.INSTANCE
            androidx.fragment.app.FragmentActivity r1 = r4.LJJLIIJ()
            java.lang.String r0 = r4.k
            com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel r0 = r2.getPinchViewModel(r1, r0)
            r4.j = r0
            r4.LJLIL()
        L79:
            return
        L7a:
            r0 = 0
            goto L36
        L7c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pinch.component.PinchComponent.onPageSelected(int):void");
    }

    @Subscribe
    public final void onPinchPageSlideSelected(C1658720t9n event) {
        IPinchViewModel iPinchViewModel;
        String aid;
        Intrinsics.checkNotNullParameter(event, "event");
        Fragment fragment = getFragment();
        if (fragment != null && (iPinchViewModel = this.j) != null && iPinchViewModel.OX() && C21629519e6.LJJJIL(LJJZ())) {
            event.getClass();
            Aweme awemeLJJZ = LJJZ();
            if (awemeLJJZ != null) {
                aid = awemeLJJZ.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual((Object) null, aid)) {
                InterfaceC1657860t8P interfaceC1657860t8PLJIIL = FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIIL(fragment, fragment, getEventType());
                event.getClass();
                event.getClass();
                interfaceC1657860t8PLJIIL.Rm0(0.0f, 0, null);
            }
        }
    }

    @Subscribe
    public final void onPinchPageStorySelected(C1658730t9o event) {
        Aweme currentAweme;
        String storyWrappedAwemeId;
        BaseFeedVideoViewHolder baseFeedVideoViewHolder;
        BaseFeedPlayerView baseFeedPlayerViewLJIILIIL;
        Intrinsics.checkNotNullParameter(event, "event");
        IPinchViewModel iPinchViewModel = this.j;
        if (iPinchViewModel != null && iPinchViewModel.OX() && (currentAweme = getCurrentAweme()) != null && currentAweme.isStory()) {
            event.getClass();
            Aweme currentAweme2 = getCurrentAweme();
            if (currentAweme2 != null) {
                storyWrappedAwemeId = currentAweme2.getStoryWrappedAwemeId();
            } else {
                storyWrappedAwemeId = null;
            }
            if (Intrinsics.areEqual((Object) null, storyWrappedAwemeId)) {
                IPinchViewModel iPinchViewModel2 = this.j;
                if (iPinchViewModel2 != null) {
                    iPinchViewModel2.OG(true);
                }
                if (AggregatedPlayerRefactorExperiment.LJFF()) {
                    InterfaceC1658440t9L interfaceC1658440t9LFeedStoryContext = this.a.feedStoryContext();
                    IFeedViewHolder currentViewHolderP = this.a.getCurrentViewHolderP();
                    event.getClass();
                    interfaceC1658440t9LFeedStoryContext.LJFF(currentViewHolderP, 0);
                } else {
                    IFeedViewHolder currentViewHolderP2 = this.a.getCurrentViewHolderP();
                    if ((currentViewHolderP2 instanceof VideoViewHolder) && (baseFeedVideoViewHolder = (BaseFeedVideoViewHolder) currentViewHolderP2) != null && (baseFeedPlayerViewLJIILIIL = baseFeedVideoViewHolder.LJIILIIL()) != null) {
                        event.getClass();
                        baseFeedPlayerViewLJIILIIL.LJJII(0, false, false);
                    }
                }
                FeedPlayerContext feedPlayerContext = this.a.feedPlayerContext();
                event.getClass();
                feedPlayerContext.LJJIIJZLJL(null);
            }
        }
    }

    @Subscribe
    public final void onReceiveDislikeAwemeEvent(C1351460lAD event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LJFF != 7 || event.LJ != LJJLIIJ().hashCode()) {
            return;
        }
        FeedViewPagerContext feedViewPagerContext = this.a.feedViewPagerContext();
        boolean z = !event.LIZ;
        FeedSwipeRefreshLayout refreshLayout = feedViewPagerContext.a.getRefreshLayout();
        if (refreshLayout != null) {
            refreshLayout.setCanTouch(z);
        }
        IPinchViewModel iPinchViewModel = this.j;
        if (iPinchViewModel != null) {
            iPinchViewModel.ft0();
        }
        this.a.feedViewPagerContext().LJIILLIIL(event.LIZ);
        C565630M0g c565630M0g = AbstractC21647719h2.w;
        FragmentActivity fragmentActivityLJJLIIJ = LJJLIIJ();
        c565630M0g.getClass();
        C565630M0g.LIZ(fragmentActivityLJJLIIJ).Ol1("PinchComponent#onReceiveDislikeAwemeEvent", !event.LIZ);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJL(boolean r9) {
        /*
            r8 = this;
            if (r9 == 0) goto L5d
            r5 = 4
        L3:
            com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r3 = r8.getCurrentViewHolder()
            X.0tB6 r0 = r8.a
            com.ss.android.ugc.aweme.feed.plato.core.FeedViewPagerContext r0 = r0.feedViewPagerContext()
            com.ss.android.ugc.aweme.common.widget.VerticalViewPager r4 = r0.LJFF()
            boolean r0 = r4 instanceof com.ss.android.ugc.aweme.common.widget.VerticalViewPager
            r7 = 0
            if (r0 != 0) goto L17
            r4 = r7
        L17:
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
            r2 = 1
            r1 = 2
            if (r0 != 0) goto L57
            if (r3 == 0) goto L95
            int r0 = r3.getViewHolderType()
            if (r0 != r1) goto L95
            r6 = r7
        L26:
            int r0 = r3.getViewHolderType()
            if (r0 != r1) goto L30
            android.view.View r6 = r3.getRecommendLiveRootView()
        L30:
            if (r6 == 0) goto L94
            if (r4 == 0) goto L94
            X.0t51 r1 = X.C1655760t51.LIZIZ
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r8.getCurrentAweme()
            boolean r0 = r1.LIZ(r0)
            if (r0 == 0) goto L5f
            com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel r0 = r8.j
            if (r0 == 0) goto L5f
            boolean r0 = r0.Sf0()
            if (r0 != r2) goto L5f
            com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel r0 = r8.j
            if (r0 == 0) goto L5f
            boolean r0 = r0.Eg1()
            if (r0 != r2) goto L5f
            if (r9 != 0) goto L5f
            return
        L57:
            r0 = r3
            com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder r0 = (com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder) r0
            android.widget.FrameLayout r6 = r0.C
            goto L26
        L5d:
            r5 = 0
            goto L3
        L5f:
            int r3 = r4.getChildCount()
            r2 = 0
        L64:
            if (r2 >= r3) goto L94
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(r4, r2)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r1)
            if (r0 != 0) goto L7f
            if (r1 == 0) goto L92
            r0 = 2131412805(0x7f0ac745, float:1.8446813E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
        L79:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 == 0) goto L81
        L7f:
            if (r9 != 0) goto L8c
        L81:
            if (r1 == 0) goto L8c
            r1.setVisibility(r5)
            if (r9 == 0) goto L8f
            r0 = 0
        L89:
            r1.setAlpha(r0)
        L8c:
            int r2 = r2 + 1
            goto L64
        L8f:
            r0 = 1065353216(0x3f800000, float:1.0)
            goto L89
        L92:
            r0 = r7
            goto L79
        L94:
            return
        L95:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pinch.component.PinchComponent.LJL(boolean):void");
    }

    @Subscribe
    public final void onPodcastBackFeed(C1658740t9p event) {
        String aid;
        FeedItemFragmentVM feedVM;
        QLiveData<String> hideCover;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!Intrinsics.areEqual(getEventType(), "homepage_hot")) {
            return;
        }
        event.getClass();
        if (!TextUtils.isEmpty(null)) {
            Aweme currentAweme = getCurrentAweme();
            String aid2 = null;
            if (currentAweme != null) {
                aid = currentAweme.getAid();
            } else {
                aid = null;
            }
            event.getClass();
            if (!Intrinsics.areEqual(aid, (Object) null)) {
                IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
                event.getClass();
                Aweme awemeById = iAwemeServiceLJIJI.getAwemeById(null);
                if (awemeById != null && !awemeById.isStory()) {
                    event.getClass();
                    Aweme item = this.a.feedDataContext().getItem(LJJLIL() + 1);
                    if (item != null) {
                        aid2 = item.getAid();
                    }
                    event.getClass();
                    if (Intrinsics.areEqual(aid2, (Object) null)) {
                        this.a.feedViewPagerContext().moveViewPagerToNext(false);
                    } else {
                        this.a.feedDataContext().LJIIJ(awemeById.getAid(), "none");
                        this.a.feedDataContext().LJIILL("pinch_component", awemeById, LJJLIL() + 1);
                        this.a.feedViewPagerContext().moveViewPagerToNext(false);
                    }
                    IFeedViewHolder currentViewHolderP = this.a.getCurrentViewHolderP();
                    if (currentViewHolderP != null && (feedVM = currentViewHolderP.getFeedVM()) != null && (hideCover = feedVM.getHideCover()) != null) {
                        hideCover.setValue(awemeById.getAid());
                    }
                    FeedPlayerContext feedPlayerContext = this.a.feedPlayerContext();
                    event.getClass();
                    feedPlayerContext.LJJIIJZLJL(null);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        boolean z;
        int i;
        IPinchViewModel iPinchViewModel;
        IPinchViewModel iPinchViewModelLIZ;
        String enterFrom;
        InterfaceC1339640kr9 interfaceC1339640kr9;
        Fragment fragmentP;
        Intrinsics.checkNotNullParameter(params, "params");
        super.handleResumeP(params);
        boolean z2 = false;
        if (FeedPinchService.INSTANCE.isPinchStableView(LJJLIIJ(), this.k)) {
            if (C1658820t9x.LJFF) {
                C1658820t9x.LJ = System.nanoTime();
            }
            C1658820t9x.LIZLLL(System.nanoTime());
            if (this.r) {
                if (Build.VERSION.SDK_INT < 26 && (fragmentP = this.a.getFragmentP()) != null && fragmentP.isAdded() && fragmentP.getView() != null) {
                    this.a.feedPlayerContext().observerForever(this.u);
                }
                this.r = false;
            }
        }
        String strQX = null;
        if (getContext() instanceof IMainActivity) {
            C565630M0g c565630M0g = AbstractC21647719h2.w;
            Context context = getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            c565630M0g.getClass();
            ActivityResultCaller activityResultCallerGl1 = C565630M0g.LIZ((FragmentActivity) context).gl1();
            if ((activityResultCallerGl1 instanceof InterfaceC1339640kr9) && (interfaceC1339640kr9 = (InterfaceC1339640kr9) activityResultCallerGl1) != null) {
                enterFrom = interfaceC1339640kr9.getEnterFrom();
            } else {
                enterFrom = null;
            }
            if (!Intrinsics.areEqual(enterFrom, this.k)) {
                IPinchViewModel iPinchViewModel2 = this.j;
                if (iPinchViewModel2 != null) {
                    iPinchViewModel2.nE(Boolean.FALSE);
                    return;
                }
                return;
            }
        }
        IPinchViewModel iPinchViewModel3 = this.j;
        if (iPinchViewModel3 != null && iPinchViewModel3.Eg1()) {
            z = true;
            i = 8;
        } else {
            z = false;
            i = -1;
        }
        C1240970iI0 c1240970iI0 = C1240970iI0.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PinchViewModel: ");
        sb.append(this.j);
        sb.append(", isStableView: ");
        sb.append(z);
        sb.append(", eventType: ");
        sb.append(getEventType());
        c1240970iI0.i("PinchComponent.handleResumeP", StringBuilderCache.release(sb));
        LJLJI(i);
        IPinchViewModel iPinchViewModelLIZ2 = C1072620duT.LIZ(LJJLIIJ(), null);
        if (iPinchViewModelLIZ2 != null) {
            strQX = iPinchViewModelLIZ2.qX();
        }
        IPinchViewModel iPinchViewModel4 = this.j;
        if ((iPinchViewModel4 != null && iPinchViewModel4.XA0()) || ((iPinchViewModel = this.j) != null && iPinchViewModel.Eg1())) {
            z2 = true;
        }
        if (strQX != null && !Intrinsics.areEqual(strQX, this.k) && !z2 && (iPinchViewModelLIZ = C1072620duT.LIZ(LJJLIIJ(), strQX)) != null) {
            iPinchViewModelLIZ.nE(Boolean.TRUE);
        }
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [X.0t9k] */
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        C1658690t9k c1658690t9k;
        this.k = getEventType();
        Observable.create(new AOSubscribeS774S0100000_29(this, 5)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS120S0100000_33((Function1) new ALambdaS917S0100000_33(this, 529), 68), new AConsumerS120S0100000_33((Function1) AFLambdaS383S0000000_25.get$arr$(464), 68));
        this.a.feedPlayerContext().observerForever(this.f11559t);
        if (PadCommonServiceImpl.LIZJ().isPad() && this.n == null) {
            this.n = new InterfaceC831900WdV() { // from class: X.0t9k
                @Override // X.InterfaceC831900WdV
                public final void LIZ(Configuration configuration) {
                    int i;
                    IPinchViewModel iPinchViewModel = this.LIZ.j;
                    if (iPinchViewModel != null && iPinchViewModel.Eg1()) {
                        i = 8;
                    } else {
                        i = -1;
                    }
                    this.LIZ.LJLJI(i);
                }
            };
            Object contextP = this.a.getContextP();
            if (contextP != null && (c1658690t9k = this.n) != null) {
                InterfaceC831900WdV interfaceC831900WdV = (InterfaceC831900WdV) new WeakReference(c1658690t9k).get();
                if ((contextP instanceof FragmentActivity) && (contextP instanceof LifecycleOwner) && interfaceC831900WdV != null) {
                    FragmentActivity fragmentActivity = (FragmentActivity) contextP;
                    LifecycleOwner lifecycleOwner = (LifecycleOwner) contextP;
                    AObjectS158S0100000_20 aObjectS158S0100000_20 = new AObjectS158S0100000_20(interfaceC831900WdV, 143);
                    if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
                        C831880WdT.LIZJ(fragmentActivity).observe(lifecycleOwner, aObjectS158S0100000_20);
                    } else {
                        MainThreadExecutor.INSTANCE.execute(new RunnableC831810WdM(fragmentActivity, lifecycleOwner, aObjectS158S0100000_20));
                    }
                }
            }
        }
    }
}
