package com.ss.android.ugc.aweme.feed.quick.presenter;

import X.AnonymousClass1454;
import X.AnonymousClass1457;
import X.C1025120cfr;
import X.C1282270jMc;
import X.C153900be;
import X.C1653670t1e;
import X.C1654030t2E;
import X.C1664490tJ6;
import X.C1665170tKC;
import X.C1665190tKE;
import X.C1665990tLW;
import X.C1670630tT0;
import X.C1685810trU;
import X.C1685820trV;
import X.C1690690tzM;
import X.C1994307ko;
import X.C20091913cg;
import X.C20122613hd;
import X.C20279914Gs;
import X.C21629519e6;
import X.C2299208st;
import X.C2387591IRu;
import X.C562730LvQ;
import X.InterfaceC1654050t2G;
import X.InterfaceC1659530tB6;
import X.InterfaceC1666610tMW;
import X.InterfaceC791210Uu4;
import X.InterfaceC861103Hy;
import X.RunnableC1354820lFd;
import X.RunnableC1664800tJb;
import Y.AObjectS144S0100000_4;
import Y.AObjectS166S0100000_29;
import Y.AObjectS4S3100000_33;
import Y.AObjectS512S0100000_33;
import Y.AObserverS263S0100000_33;
import android.content.Context;
import android.graphics.Outline;
import android.graphics.Rect;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.activity.result.ActivityResultCaller;
import androidx.arch.core.util.Function;
import androidx.core.util.Consumer;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.FeedAdaptationVnGaussianConfig;
import com.ss.android.ugc.aweme.adaptation.OcrPileAdaptationVnGaussianConfig;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.experiment.FirstVideoUseSurfaceViewExp;
import com.ss.android.ugc.aweme.experiment.NoDidFeedServerOptAB;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletHolderManager;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.experiment.AggregatedPlayerRefactorExperiment;
import com.ss.android.ugc.aweme.feed.experiment.FeedCoverReleaseCallbackLeakOpt;
import com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedSyncPresenter;
import com.ss.android.ugc.aweme.feed.helper.FeedScreenAdaptVn;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.experiment.LandscapeVideoCalcOptExp;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedCoverPresenter;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView;
import com.ss.android.ugc.aweme.feed.utils.DPlayerFeedUtilsKt;
import com.ss.android.ugc.aweme.feed.vm.DetailFeedFakeCoverShowOpt;
import com.ss.android.ugc.aweme.feed.vm.FeedLoadCoverInfo;
import com.ss.android.ugc.aweme.feed.widget.CoverImageView;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.o.common.logger.DPlayerLogger;
import com.ss.android.ugc.aweme.pad_api.experiment.PadFeedAllScreenExperiment;
import com.ss.android.ugc.aweme.player.PlayerHelper;
import com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesAweme;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.model.PrepareData;
import com.ss.android.ugc.playerkit.radar.SimRadar;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.CountDownLatch;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class FeedCoverPresenter extends IExtendBusinessFeedSyncPresenter<InterfaceC861103Hy, InterfaceC1654050t2G> {
    public static int B = -1;
    public static boolean C = true;
    public final C1665170tKC A;
    public final View d;
    public boolean e;
    public boolean f;
    public Aweme g;
    public FeedItemFragmentVM h;
    public CoverImageView i;
    public LottieAnimationView j;
    public final C20279914Gs k;
    public final C1665190tKE l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f10034m;
    public AObjectS166S0100000_29 n;
    public boolean o;
    public boolean p;
    public AnonymousClass1457 q;
    public final Lazy r;
    public final RunnableC1664800tJb s;

    /* renamed from: t, reason: collision with root package name */
    public final RunnableC1354820lFd f10035t;
    public ISimPlayer u;
    public final Function1<String, Boolean> v;
    public final Function1<String, Boolean> w;
    public boolean x;
    public boolean y;
    public boolean z;

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedSyncPresenter
    public final Class<InterfaceC861103Hy> U() {
        return InterfaceC861103Hy.class;
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedSyncPresenter
    public final Class<InterfaceC1654050t2G> W() {
        return InterfaceC1654050t2G.class;
    }

    public final void a0() {
        LottieAnimationView lottieAnimationView = this.j;
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(8);
            lottieAnimationView.cancelAnimation();
        }
    }

    public final boolean c0() {
        String aid;
        Aweme aweme = this.g;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return false;
        }
        C562730LvQ c562730LvQ = C1994307ko.b;
        Context context = QPresenterKt.getContext(this);
        c562730LvQ.getClass();
        String aid2 = C562730LvQ.LIZ(context).getAid();
        if (aid2 == null) {
            return false;
        }
        return TextUtils.equals(aid, aid2);
    }

    public final void i0() {
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedPlayerContext feedPlayerContext;
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (PlayerSettingCenter.isUseFieldContextReleaseCallback().booleanValue()) {
            ISimPlayer iSimPlayer = this.u;
            if (iSimPlayer != null) {
                iSimPlayer.execCommand(new C1685810trU(this.f10035t));
            }
            this.u = null;
            return;
        }
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams == null || (interfaceC1659530tB6 = videoItemParams.mFeedContext) == null || (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) == null) {
            return;
        }
        feedPlayerContext.LIZLLL(new C1685810trU(this.f10035t));
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedSyncPresenter, X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustUnbind() {
        String aid;
        super.mustUnbind();
        if (PlayerSettingCenter.isEnableSimPlayerReleaseCallback().booleanValue() && FeedCoverReleaseCallbackLeakOpt.LIZ()) {
            i0();
        }
        Aweme aweme = this.g;
        if (aweme != null && (aid = aweme.getAid()) != null) {
            C20091913cg.LJIJI.LJIILLIIL.LIZLLL(aid, this.A);
        }
    }

    public final void Z() {
        WeakHashMap<Aweme, C20122613hd> weakHashMap;
        C20122613hd c20122613hd;
        CoverImageView coverImageView;
        this.e = true;
        FeedScreenAdaptVn feedScreenAdaptVn = FeedScreenAdaptVn.LJII;
        VideoItemParams videoItemParams = this.videoItemParams;
        String eventType = null;
        if (videoItemParams != null) {
            eventType = videoItemParams.getEventType();
        }
        Aweme aweme = this.g;
        feedScreenAdaptVn.getClass();
        if (eventType != null && aweme != null && aweme.getVideo() != null && FeedAdaptationVnGaussianConfig.LIZ().LIZLLL() == 1 && OcrPileAdaptationVnGaussianConfig.LIZ().LIZLLL() == 1 && (weakHashMap = feedScreenAdaptVn.LIZIZ.get(eventType)) != null && (c20122613hd = weakHashMap.get(aweme)) != null) {
            if ((c20122613hd.LJII || c20122613hd.LIZLLL) && (coverImageView = this.i) != null) {
                coverImageView.setActualImageScaleType(ScaleType.FIT_CENTER);
            }
        }
    }

    public final boolean b0() {
        if (!AggregatedPlayerRefactorExperiment.LJ(this.videoItemParams)) {
            if (FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIIJJI() && C21629519e6.LJJLI(this.g) && !this.o) {
                return false;
            }
            return C1282270jMc.LIZ(this.g);
        }
        FeedPlayerContext feedPlayerContext = this.videoItemParams.mFeedContext.feedPlayerContext();
        Aweme aweme = this.g;
        if (aweme != null) {
            IFeedViewHolder viewHolderByAwemeId = feedPlayerContext.LIZIZ.getViewHolderByAwemeId(aweme.getAid());
            if (viewHolderByAwemeId == null || !(viewHolderByAwemeId instanceof BaseFeedVideoViewHolder)) {
                return false;
            }
            return ((BaseFeedVideoViewHolder) viewHolderByAwemeId).j.LJIILL(aweme);
        }
        feedPlayerContext.getClass();
        return false;
    }

    public final void e0() {
        FeedPlayerContext feedPlayerContext;
        ISimPlayer iSimPlayerLJIIJJI;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        VideoItemParams videoItemParams = this.videoItemParams;
        ISimPlayer iSimPlayerLJIIJJI2 = null;
        if (videoItemParams != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null) {
            feedPlayerContext = interfaceC1659530tB6.feedPlayerContext();
        } else {
            feedPlayerContext = null;
        }
        if (PlayerSettingCenter.isUseFieldContextReleaseCallback().booleanValue()) {
            if (feedPlayerContext != null) {
                iSimPlayerLJIIJJI = feedPlayerContext.LJIIJJI();
            } else {
                iSimPlayerLJIIJJI = null;
            }
            if (Intrinsics.areEqual(iSimPlayerLJIIJJI, this.u)) {
                return;
            }
            ISimPlayer iSimPlayer = this.u;
            if (iSimPlayer != null) {
                iSimPlayer.execCommand(new C1685810trU(this.f10035t));
            }
        }
        if (feedPlayerContext != null) {
            iSimPlayerLJIIJJI2 = feedPlayerContext.LJIIJJI();
        }
        this.u = iSimPlayerLJIIJJI2;
        if (iSimPlayerLJIIJJI2 != null) {
            iSimPlayerLJIIJJI2.execCommand(new C1685820trV(this.f10035t));
        }
    }

    public final void f0() {
        C20279914Gs c20279914Gs;
        InterfaceC1666610tMW interfaceC1666610tMW;
        QLiveData<Boolean> qLiveData;
        FeedItemFragmentVM feedItemFragmentVM = this.h;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.H5) != null && Intrinsics.areEqual(qLiveData.getValue(), Boolean.TRUE)) {
            CoverImageView coverImageView = this.i;
            if (coverImageView != null) {
                coverImageView.setVisibility(8);
                return;
            }
            return;
        }
        Aweme aweme = this.g;
        if (aweme != null && aweme.getAwemeType() == 112) {
            return;
        }
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null && videoItemParams.mFeedAllScreenHelper != null && (interfaceC1666610tMW = videoItemParams.feedShareComponent) != null && interfaceC1666610tMW.r3()) {
            c20279914Gs = this.videoItemParams.mFeedAllScreenHelper;
            Intrinsics.checkNotNull(c20279914Gs);
        } else {
            c20279914Gs = this.k;
        }
        c20279914Gs.LJIJJLI(getQContext().context(), this.g, this.i, VideoViewHolder.LJJJZ(this.videoItemParams), VideoViewHolder.LJJLIIIIJ(this.videoItemParams), this.videoItemParams.getEventType());
    }

    @Override // X.C818150VwQ
    public final void unBindSafe() {
        String eventType;
        Fragment fragment;
        super.unBindSafe();
        RunnableC1664800tJb runnableC1664800tJb = this.s;
        CoverImageView coverImageView = this.i;
        if (!runnableC1664800tJb.e.c0()) {
            runnableC1664800tJb.b = false;
            runnableC1664800tJb.c = false;
            runnableC1664800tJb.d = false;
            if (runnableC1664800tJb.a.longValue() > 0 && coverImageView != null) {
                TimonTransmit.android_view_View_removeCallbacks(coverImageView, runnableC1664800tJb);
            }
        }
        this.p = false;
        a0();
        if (C1653670t1e.LIZ(this.g) && (fragment = this.videoItemParams.fragment) != null && fragment.isAdded()) {
            C1654030t2E c1654030t2E = (C1654030t2E) ViewModelProviders.of(fragment).get(C1654030t2E.class);
            AObjectS166S0100000_29 aObjectS166S0100000_29 = this.n;
            if (aObjectS166S0100000_29 != null) {
                c1654030t2E.f.removeObserver(aObjectS166S0100000_29);
            }
        }
        if (PlayerSettingCenter.isEnableSimPlayerReleaseCallback().booleanValue() && !FeedCoverReleaseCallbackLeakOpt.LIZ()) {
            i0();
        }
        AnonymousClass1454 anonymousClass1454 = AnonymousClass1454.LIZIZ;
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null) {
            eventType = videoItemParams.getEventType();
        } else {
            eventType = null;
        }
        if (anonymousClass1454.LJIIJJI(this.g, eventType)) {
            this.q = null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0tKC] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0tKE] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0lFd] */
    public FeedCoverPresenter(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.d = rootView;
        this.k = new C20279914Gs();
        this.l = new Object() { // from class: X.0tKE
        };
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 331));
        this.s = new RunnableC1664800tJb(this);
        this.f10035t = new Runnable() { // from class: X.0lFd
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                QLiveData<String> qLiveData;
                FeedItemFragmentVM feedItemFragmentVM = this.a.h;
                if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.s5) != null) {
                    qLiveData.postValue("onPlayerRelease");
                }
            }
        };
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = null;
        }
        callScope.getCallResult();
        this.v = new ALambdaS917S0100000_33(this, 297);
        this.w = new ALambdaS913S0100000_29(this, 335);
        this.A = new InterfaceC791210Uu4() { // from class: X.0tKC
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                QLiveData<String> hideCover;
                FeedCoverPresenter feedCoverPresenter = this.a;
                Boolean boolIsEnableDismissCoverWhenSelectIfPreRender = PlayerSettingCenter.isEnableDismissCoverWhenSelectIfPreRender();
                Intrinsics.checkNotNullExpressionValue(boolIsEnableDismissCoverWhenSelectIfPreRender, "<get-isEnableDismissCove…enSelectIfPreRender>(...)");
                feedCoverPresenter.y = boolIsEnableDismissCoverWhenSelectIfPreRender.booleanValue();
                if (PlayerSettingCenter.isEnableDismissCoverWhenPreRender().booleanValue()) {
                    FeedItemFragmentVM feedItemFragmentVM = this.a.h;
                    if (feedItemFragmentVM != null && (hideCover = feedItemFragmentVM.getHideCover()) != null) {
                        hideCover.setValue("HideCover when PreRender");
                    }
                    this.a.z = true;
                }
            }
        };
    }

    public final boolean d0(Aweme aweme) {
        String aid;
        String str;
        PrepareData prepareDataLJJIJIIJI;
        if (C153900be.LIZ) {
            if ((aweme != null && aweme.getFromAweme() != null) || MemoriesAweme.Companion.isSubStory(aweme)) {
                return true;
            }
            if (this.videoItemParams.LJI() == 2 && aweme != null && aweme.getAid() != null) {
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                C1690690tzM.LIZJ().getClass();
                ISimPlayer.IVideoInfoProvider videoInfoProvider = DPlayerFeedUtilsKt.LJI().getVideoInfoProvider();
                if (videoInfoProvider != null && (prepareDataLJJIJIIJI = videoInfoProvider.LJJIJIIJI()) != null) {
                    str = prepareDataLJJIJIIJI.LJI;
                } else {
                    str = null;
                }
                if (StringsKt__StringsJVMKt.equals$default(aid, str, false, 2, null)) {
                    C1690690tzM.LIZJ().getClass();
                    if (DPlayerFeedUtilsKt.LJI().getPlayState().getState() == 3 && (!Intrinsics.areEqual(this.videoItemParams.getEventType(), "chat") || !C21629519e6.LJJLI(aweme))) {
                        return false;
                    }
                }
            }
            PlayerHelper.LIZ.getClass();
            return PlayerHelper.LIZIZ(aweme);
        }
        if ((aweme != null && aweme.getFromAweme() != null) || MemoriesAweme.Companion.isSubStory(aweme)) {
            return true;
        }
        if (this.videoItemParams.LJI() == 2) {
            C1690690tzM.LIZJ().getClass();
            if (DPlayerFeedUtilsKt.LJI().getPlayState().getState() == 3) {
                return false;
            }
        }
        PlayerHelper.LIZ.getClass();
        return PlayerHelper.LIZIZ(aweme);
    }

    @Override // X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        QLiveData<String> qLiveData;
        QLiveData<Boolean> qLiveData2;
        QLiveData<Boolean> qLiveData3;
        QLiveData<C2299208st> qLiveData4;
        FeedItemFragmentVM feedItemFragmentVM;
        QLiveData<Boolean> qLiveData5;
        QLiveData<String> qLiveData6;
        QLiveData<Boolean> qLiveData7;
        QLiveData<String> qLiveData8;
        QLiveData<Pair<Float, String>> qLiveData9;
        QLiveData<String> hideCover;
        MutableLiveData<Boolean> mutableLiveData;
        QLiveData<String> qLiveData10;
        FeedItemFragmentVM feedItemFragmentVM2;
        QLiveData<Rect> qLiveData11;
        QLiveData<Integer> doAdaptation;
        super.observeVM(fragment);
        if (fragment == null) {
            return;
        }
        this.h = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment);
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        FeedItemFragmentVM feedItemFragmentVM3 = this.h;
        if (feedItemFragmentVM3 != null && (doAdaptation = feedItemFragmentVM3.getDoAdaptation()) != null) {
            doAdaptation.observe(fragment, new Observer() { // from class: X.0lDL
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    this.a.f0();
                }
            });
        }
        if (PadFeedAllScreenExperiment.LIZ() && (feedItemFragmentVM2 = this.h) != null && (qLiveData11 = feedItemFragmentVM2.C6) != null) {
            qLiveData11.observe(fragment, new Observer() { // from class: X.0t8z
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    C2248551Css.LIZIZ.LJIIIZ(((Rect) obj).top);
                    this.a.f0();
                }
            }, true);
        }
        FeedItemFragmentVM feedItemFragmentVM4 = this.h;
        if (feedItemFragmentVM4 != null && (qLiveData10 = feedItemFragmentVM4.s5) != null) {
            qLiveData10.observe(fragment, new Observer() { // from class: X.0tJa
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    boolean zAreEqual;
                    String aid;
                    C2038007rr c2038007rrLIZ;
                    MutableLiveData<FeedLoadCoverInfo> mutableLiveData2;
                    MutableLiveData<Boolean> mutableLiveData3;
                    final String str = (String) obj;
                    AnonymousClass1457 anonymousClass1457 = this.a.q;
                    if (anonymousClass1457 != null && (mutableLiveData3 = anonymousClass1457.a) != null) {
                        zAreEqual = Intrinsics.areEqual(mutableLiveData3.getValue(), Boolean.TRUE);
                    } else {
                        zAreEqual = false;
                    }
                    String aid2 = null;
                    if (zAreEqual) {
                        StringBuilder sb = StringBuilderCache.get();
                        Aweme aweme = this.a.g;
                        if (aweme != null) {
                            aid2 = aweme.getAid();
                        }
                        sb.append(aid2);
                        sb.append(" try to showCover by ");
                        sb.append(str);
                        sb.append(", but insertion ad is playing, return");
                        SimRadar.keyScan("SimPlayer", StringBuilderCache.release(sb), new Object[0]);
                        return;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    Aweme aweme2 = this.a.g;
                    if (aweme2 != null) {
                        aid = aweme2.getAid();
                    } else {
                        aid = null;
                    }
                    sb2.append(aid);
                    sb2.append(" try to showCover by ");
                    sb2.append(str);
                    SimRadar.keyScan("SimPlayer", StringBuilderCache.release(sb2), new Object[0]);
                    FeedCoverPresenter feedCoverPresenter = this.a;
                    VideoItemParams videoItemParams = feedCoverPresenter.videoItemParams;
                    final CoverImageView coverImageView = feedCoverPresenter.i;
                    boolean z = videoItemParams.mIsCoverEnabled;
                    final C1664490tJ6 c1664490tJ6 = new C1664490tJ6(feedCoverPresenter.w);
                    if (coverImageView != null) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(str);
                        sb3.append("-0");
                        if (((Boolean) c1664490tJ6.apply(StringBuilderCache.release(sb3))).booleanValue() || !PlayerSettingCenter.isCoverFilterBeforePost().booleanValue()) {
                            final String desc = videoItemParams.getAweme().getDesc();
                            final String aid3 = videoItemParams.getAweme().getAid();
                            if (videoItemParams.forceDismissCover) {
                                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
                                    coverImageView.setVisibility(8);
                                    ((C13YI) C01VX.LIZ().getSimRadar()).LIZ(coverImageView, "VideoHolderHelper-SMain", desc, aid3, str);
                                } else {
                                    C978530bSi c978530bSi = C978530bSi.LIZ;
                                    AObjectS4S3100000_33 aObjectS4S3100000_33 = new AObjectS4S3100000_33(coverImageView, desc, aid3, str, 1);
                                    c978530bSi.getClass();
                                    C978530bSi.LIZJ(aObjectS4S3100000_33);
                                }
                            } else if (!C21621719cq.LJIL(videoItemParams.LJJJIL()) && z) {
                                DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("source: ");
                                sb4.append(str);
                                sb4.append(", pos: ");
                                sb4.append(videoItemParams.LJIJ());
                                DPlayerLogger.LJIIIZ("VideoHolderHelper", "showCover", StringBuilderCache.release(sb4), C21629519e6.LJFF(videoItemParams.getAweme()), videoItemParams.getEventType(), null);
                                C978530bSi c978530bSi2 = C978530bSi.LIZ;
                                Function0 function0 = new Function0() { // from class: X.0tLV
                                    public final /* synthetic */ BaseListFragmentPanel f = null;

                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        Function function = c1664490tJ6;
                                        String str2 = str;
                                        View view = coverImageView;
                                        String str3 = desc;
                                        String str4 = aid3;
                                        BaseListFragmentPanel baseListFragmentPanel = this.f;
                                        StringBuilder sb5 = StringBuilderCache.get();
                                        sb5.append(str2);
                                        sb5.append(GeckoXAdapter.INVALID_BUCKET_ID);
                                        if (((Boolean) function.apply(StringBuilderCache.release(sb5))).booleanValue()) {
                                            view.setVisibility(0);
                                            InterfaceC1664770tJY simRadar = C01VX.LIZ().getSimRadar();
                                            StringBuilder sb6 = StringBuilderCache.get();
                                            sb6.append("VideoHolderHelper-SBg(");
                                            C1690690tzM.LIZJ().getClass();
                                            sb6.append(DPlayerFeedUtilsKt.LJI().getPlayState().getState());
                                            sb6.append(")");
                                            ((C13YI) simRadar).LIZ(view, StringBuilderCache.release(sb6), str3, str4, str2);
                                            if (baseListFragmentPanel instanceof C1231970i3U) {
                                                C1231970i3U c1231970i3U = (C1231970i3U) baseListFragmentPanel;
                                                c1231970i3U.getClass();
                                                if (C1232370i48.LIZ && !NoDidFeedServerOptAB.LIZ() && ABManager.getInstance().getBooleanValue(true, "fix_feed_black_background_enable", 31744, true)) {
                                                    if (C1232370i48.LIZ) {
                                                        C1232370i48.LIZ = false;
                                                    }
                                                    QmiHandler.removeCallbacks2(c1231970i3U.f3106t, c1231970i3U.S);
                                                    c1231970i3U.S.run();
                                                }
                                                c1231970i3U.LLLLIL();
                                            }
                                            CountDownLatch countDownLatch = C1259400ilj.LIZ;
                                            if (!C1259400ilj.LIZLLL && C1269840j2Z.LIZJ) {
                                                Task.delay(2000L).continueWith((Continuation<Void, TContinuationResult>) new Continuation() { // from class: X.0ilk
                                                    @Override // bolts.Continuation
                                                    public final Object then(Task task) {
                                                        CountDownLatch countDownLatch2 = C1259400ilj.LIZ;
                                                        C1259400ilj.LIZLLL = true;
                                                        C1259400ilj.LIZIZ.countDown();
                                                        return Unit.INSTANCE;
                                                    }
                                                }, ThreadPoolHelper.getIOExecutor());
                                                return null;
                                            }
                                            return null;
                                        }
                                        return null;
                                    }
                                };
                                c978530bSi2.getClass();
                                C978530bSi.LIZJ(function0);
                            } else {
                                C978530bSi c978530bSi3 = C978530bSi.LIZ;
                                AObjectS4S3100000_33 aObjectS4S3100000_332 = new AObjectS4S3100000_33(coverImageView, desc, aid3, str, 2);
                                c978530bSi3.getClass();
                                C978530bSi.LIZJ(aObjectS4S3100000_332);
                            }
                        }
                    }
                    if (DetailFeedFakeCoverShowOpt.LIZ() && (c2038007rrLIZ = C2029707qW.LIZ(QPresenterKt.getActivity(this.a))) != null && (mutableLiveData2 = c2038007rrLIZ.b) != null) {
                        Aweme aweme3 = this.a.g;
                        if (aweme3 != null) {
                            aid2 = aweme3.getAid();
                        }
                        mutableLiveData2.setValue(new FeedLoadCoverInfo(aid2, FeedLoadCoverInfo.State.START_LOAD));
                    }
                    this.a.s.d = true;
                }
            });
        }
        FeedItemFragmentVM feedItemFragmentVM5 = this.h;
        if (feedItemFragmentVM5 != null && (mutableLiveData = feedItemFragmentVM5.e6) != null) {
            mutableLiveData.observe(fragment, new Observer() { // from class: X.0tJX
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    BaseFeedPlayerView baseFeedPlayerView;
                    FeedItemFragmentVM feedItemFragmentVM6;
                    QLiveData<String> hideCover2;
                    QLiveData<String> hideCover3;
                    FeedItemFragmentVM feedItemFragmentVM7;
                    QLiveData<String> hideCover4;
                    int iLJIJ;
                    String strLJFF;
                    String eventType;
                    String aid;
                    int iLJIJ2;
                    Boolean bool = (Boolean) obj;
                    if (!bool.booleanValue()) {
                        this.a.z = false;
                    }
                    VideoItemParams videoItemParams = this.a.videoItemParams;
                    if (videoItemParams != null && (baseFeedPlayerView = videoItemParams.mBaseFeedPlayerView) != null && baseFeedPlayerView.LJIIL()) {
                        FeedCoverPresenter feedCoverPresenter = this.a;
                        Intrinsics.checkNotNull(bool);
                        feedCoverPresenter.o = bool.booleanValue();
                        if (!bool.booleanValue()) {
                            int iLJIJ3 = -1;
                            if (AggregatedPlayerRefactorExperiment.LJ(this.a.videoItemParams)) {
                                List<InterfaceC1654050t2G> listX = this.a.X();
                                if ((listX instanceof Collection) && listX.isEmpty()) {
                                    iLJIJ2 = this.a.videoItemParams.LJIJ();
                                    FeedCoverPresenter.B = iLJIJ2;
                                } else {
                                    Iterator<T> it = listX.iterator();
                                    while (it.hasNext()) {
                                        if (((InterfaceC1654050t2G) it.next()).LJJIII()) {
                                            iLJIJ2 = -1;
                                            break;
                                        }
                                    }
                                    iLJIJ2 = this.a.videoItemParams.LJIJ();
                                    FeedCoverPresenter.B = iLJIJ2;
                                }
                            } else {
                                if (this.a.videoItemParams.LJJJLIIL()) {
                                    iLJIJ = -1;
                                } else {
                                    iLJIJ = this.a.videoItemParams.LJIJ();
                                }
                                FeedCoverPresenter.B = iLJIJ;
                            }
                            FirstVideoUseSurfaceViewExp.LIZ.getClass();
                            if (((Boolean) FirstVideoUseSurfaceViewExp.LIZIZ.getValue()).booleanValue()) {
                                VideoItemParams videoItemParams2 = this.a.videoItemParams;
                                if (!videoItemParams2.mIsCoverEnabled) {
                                    videoItemParams2.mIsCoverEnabled = true;
                                }
                                if (videoItemParams2.forceDismissCover) {
                                    videoItemParams2.forceDismissCover = false;
                                }
                            }
                            if (C171100eQ.LIZ && !PlayerSettingCenter.isSurfaceViewEnableNewScrolling()) {
                                FeedCoverPresenter feedCoverPresenter2 = this.a;
                                VideoItemParams videoItemParams3 = feedCoverPresenter2.videoItemParams;
                                CoverImageView coverImageView = feedCoverPresenter2.i;
                                C1664490tJ6 c1664490tJ6 = new C1664490tJ6(feedCoverPresenter2.w);
                                DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("source: ");
                                sb.append("surfaceViewUnSelect");
                                sb.append(", pos: ");
                                if (videoItemParams3 != null) {
                                    iLJIJ3 = videoItemParams3.LJIJ();
                                }
                                sb.append(iLJIJ3);
                                String strRelease = StringBuilderCache.release(sb);
                                String desc = "";
                                if (videoItemParams3 == null) {
                                    strLJFF = "";
                                    eventType = "";
                                } else {
                                    strLJFF = C21629519e6.LJFF(videoItemParams3.getAweme());
                                    eventType = videoItemParams3.getEventType();
                                }
                                DPlayerLogger.LJIIIZ("VideoHolderHelper", "showCoverSync", strRelease, strLJFF, eventType, null);
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("showCoverSync-");
                                sb2.append("surfaceViewUnSelect");
                                if (((Boolean) c1664490tJ6.apply(StringBuilderCache.release(sb2))).booleanValue()) {
                                    if (videoItemParams3 != null) {
                                        desc = videoItemParams3.getAweme().getDesc();
                                    }
                                    if (videoItemParams3 == null) {
                                        aid = null;
                                    } else {
                                        aid = videoItemParams3.getAweme().getAid();
                                    }
                                    coverImageView.setVisibility(0);
                                    ((C13YI) C01VX.LIZ().getSimRadar()).LIZ(coverImageView, "VideoHolderHelper-SS", desc, aid, "surfaceViewUnSelect");
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        if (AggregatedPlayerRefactorExperiment.LJ(this.a.videoItemParams)) {
                            List<InterfaceC1654050t2G> listX2 = this.a.X();
                            if ((listX2 instanceof Collection) && listX2.isEmpty()) {
                                if (FeedCoverPresenter.B == this.a.videoItemParams.LJIJ()) {
                                    hideCover4.setValue("surfaceViewSelect");
                                }
                            } else {
                                Iterator<T> it2 = listX2.iterator();
                                while (it2.hasNext()) {
                                    if (((InterfaceC1654050t2G) it2.next()).LJJIII()) {
                                        break;
                                    }
                                }
                                if (FeedCoverPresenter.B == this.a.videoItemParams.LJIJ() && (feedItemFragmentVM7 = this.a.h) != null && (hideCover4 = feedItemFragmentVM7.getHideCover()) != null) {
                                    hideCover4.setValue("surfaceViewSelect");
                                }
                            }
                        } else if (!this.a.videoItemParams.LJJJLIIL() && FeedCoverPresenter.B == this.a.videoItemParams.LJIJ() && (feedItemFragmentVM6 = this.a.h) != null && (hideCover2 = feedItemFragmentVM6.getHideCover()) != null) {
                            hideCover2.setValue("surfaceViewSelect");
                        }
                        FeedCoverPresenter feedCoverPresenter3 = this.a;
                        if (!feedCoverPresenter3.y) {
                            return;
                        }
                        VideoItemParams videoItemParams4 = feedCoverPresenter3.videoItemParams;
                        boolean z = videoItemParams4.forceDismissCover;
                        videoItemParams4.forceDismissCover = true;
                        FeedItemFragmentVM feedItemFragmentVM8 = feedCoverPresenter3.h;
                        if (feedItemFragmentVM8 != null && (hideCover3 = feedItemFragmentVM8.getHideCover()) != null) {
                            hideCover3.setValue("surfaceViewSelect");
                        }
                        this.a.videoItemParams.forceDismissCover = z;
                    }
                }
            });
        }
        FeedItemFragmentVM feedItemFragmentVM6 = this.h;
        if (feedItemFragmentVM6 != null && (hideCover = feedItemFragmentVM6.getHideCover()) != null) {
            hideCover.observe(fragment, new Observer() { // from class: X.0tJZ
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    IBaseListFragmentPanel iBaseListFragmentPanelR2;
                    IBulletHolderProviderFactory iBulletHolderProviderFactoryLJI;
                    String str = (String) obj;
                    CoverImageView coverImageView = this.a.i;
                    if (coverImageView != null) {
                        coverImageView.clearAnimation();
                    }
                    FeedCoverPresenter feedCoverPresenter = this.a;
                    VideoItemParams videoItemParams = feedCoverPresenter.videoItemParams;
                    CoverImageView coverImageView2 = feedCoverPresenter.i;
                    if (videoItemParams.LJJJIL() == 18 && (iBulletHolderProviderFactoryLJI = BulletHolderManager.LJI(videoItemParams.getAweme())) != null) {
                        iBulletHolderProviderFactoryLJI.LJIIJJI();
                    }
                    String desc = videoItemParams.getAweme().getDesc();
                    String aid = videoItemParams.getAweme().getAid();
                    if (videoItemParams.forceDismissCover && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
                        coverImageView2.setVisibility(8);
                        ((C13YI) C01VX.LIZ().getSimRadar()).LIZ(coverImageView2, "VideoHolderHelper-HMain", desc, aid, str);
                    } else {
                        C978530bSi c978530bSi = C978530bSi.LIZ;
                        AObjectS4S3100000_33 aObjectS4S3100000_33 = new AObjectS4S3100000_33(coverImageView2, desc, aid, str, 0);
                        c978530bSi.getClass();
                        C978530bSi.LIZJ(aObjectS4S3100000_33);
                    }
                    ActivityResultCaller activityResultCaller = videoItemParams.fragment;
                    if (activityResultCaller != null && (activityResultCaller instanceof InterfaceC1688750twE) && (iBaseListFragmentPanelR2 = ((InterfaceC1688750twE) activityResultCaller).r2()) != null) {
                        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
                            iBaseListFragmentPanelR2.hideInitBgImg();
                        } else {
                            C978530bSi c978530bSi2 = C978530bSi.LIZ;
                            AObjectS512S0100000_33 aObjectS512S0100000_33 = new AObjectS512S0100000_33(iBaseListFragmentPanelR2, 10);
                            c978530bSi2.getClass();
                            C978530bSi.LIZJ(aObjectS512S0100000_33);
                        }
                    }
                    DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("source: ");
                    sb.append(str);
                    sb.append(", pos: ");
                    sb.append(videoItemParams.LJIJ());
                    DPlayerLogger.LJIIIZ("VideoHolderHelper", "hideCover", StringBuilderCache.release(sb), C21629519e6.LJFF(videoItemParams.getAweme()), videoItemParams.getEventType(), null);
                    this.a.s.d = false;
                }
            });
        }
        FeedItemFragmentVM feedItemFragmentVM7 = this.h;
        if (feedItemFragmentVM7 != null && (qLiveData9 = feedItemFragmentVM7.v2) != null) {
            qLiveData9.observe(fragment, new androidx.lifecycle.Observer() { // from class: X.0lFc
                /* JADX WARN: Multi-variable type inference failed */
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    CoverImageView coverImageView;
                    int iIntValue;
                    CoverImageView coverImageView2;
                    FeedItemFragmentVM feedItemFragmentVM8;
                    QLiveData<String> hideCover2;
                    Integer num;
                    Pair it = (Pair) obj;
                    Intrinsics.checkNotNullParameter(it, "it");
                    if (it.getFirst() != null && it.getSecond() != null && (coverImageView = this.a.i) != null && coverImageView.getVisibility() == 0 && ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).isPlaying()) {
                        Aweme aweme = this.a.g;
                        if (aweme != null && (num = aweme.duration) != null) {
                            iIntValue = num.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        float fFloatValue = iIntValue * ((Number) it.getFirst()).floatValue();
                        if (fFloatValue > C173600ep.LIZ && (coverImageView2 = this.a.i) != null && coverImageView2.getVisibility() == 0 && (feedItemFragmentVM8 = this.a.h) != null && (hideCover2 = feedItemFragmentVM8.getHideCover()) != 0) {
                            hideCover2.setValue(it.getSecond());
                        }
                        if (fFloatValue > 1000.0f) {
                            C20058113Tk.LJFF = (String) it.getSecond();
                        }
                    }
                }
            });
        }
        FeedItemFragmentVM feedItemFragmentVM8 = this.h;
        if (feedItemFragmentVM8 != null && (qLiveData8 = feedItemFragmentVM8.u5) != null) {
            qLiveData8.observe(fragment, new Observer() { // from class: X.0t3G
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    C978530bSi c978530bSi = C978530bSi.LIZ;
                    ALambdaS864S0100000_33 aLambdaS864S0100000_33 = new ALambdaS864S0100000_33(this.a, 399);
                    c978530bSi.getClass();
                    C978530bSi.LIZJ(aLambdaS864S0100000_33);
                }
            });
        }
        FeedItemFragmentVM feedItemFragmentVM9 = this.h;
        if (feedItemFragmentVM9 != null && (qLiveData7 = feedItemFragmentVM9.v5) != null) {
            qLiveData7.observe(fragment, new Observer() { // from class: X.0lDJ
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    String aid;
                    Boolean bool = (Boolean) obj;
                    int iLJI = this.a.videoItemParams.LJI();
                    Intrinsics.checkNotNull(bool);
                    boolean zBooleanValue = bool.booleanValue();
                    FeedCoverPresenter feedCoverPresenter = this.a;
                    VideoItemParams videoItemParams = feedCoverPresenter.videoItemParams;
                    Aweme aweme = feedCoverPresenter.g;
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    final FeedCoverPresenter feedCoverPresenter2 = this.a;
                    Consumer consumer = new Consumer() { // from class: X.0lFS
                        @Override // androidx.core.util.Consumer
                        public final void accept(Object obj2) {
                            QLiveData<String> hideCover2;
                            FeedItemFragmentVM feedItemFragmentVM10 = feedCoverPresenter2.h;
                            if (feedItemFragmentVM10 != null && (hideCover2 = feedItemFragmentVM10.getHideCover()) != null) {
                                hideCover2.setValue(obj2);
                            }
                        }
                    };
                    if (iLJI == 2) {
                        C1690690tzM.LIZJ().getClass();
                        if (DPlayerFeedUtilsKt.LJI().getPlayState().getState() == 3) {
                            consumer.accept("onResumePlay");
                            return;
                        }
                    }
                    if (!zBooleanValue) {
                        C1690690tzM.LIZJ().getClass();
                        if (DPlayerFeedUtilsKt.LJI().getPlayState().getState() != 3) {
                            if (C701902hq.LIZ < 2) {
                                return;
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onResumePlay without calling hideCover in ");
                            sb.append(videoItemParams.getEventType());
                            sb.append(", sourceId is ");
                            sb.append(aid);
                            CrashlyticsWrapper.log(4, "VideoViewHolder", StringBuilderCache.release(sb));
                            return;
                        }
                    }
                    consumer.accept("onResumePlay");
                }
            });
        }
        FeedItemFragmentVM feedItemFragmentVM10 = this.h;
        if (feedItemFragmentVM10 != null && (qLiveData6 = feedItemFragmentVM10.k) != null) {
            qLiveData6.observe(fragment, new AObjectS144S0100000_4(this, 74));
        }
        if (((Number) FeedCoverAnimationOpt.LIZ.getValue()).intValue() == 1 && (feedItemFragmentVM = this.h) != null && (qLiveData5 = feedItemFragmentVM.b) != null) {
            qLiveData5.observe(fragment, new AObserverS263S0100000_33(this, 114));
        }
        FeedItemFragmentVM feedItemFragmentVM11 = this.h;
        if (feedItemFragmentVM11 != null && (qLiveData4 = feedItemFragmentVM11.w5) != null) {
            qLiveData4.observe(fragment, new AObjectS144S0100000_4(this, 73));
        }
        FeedItemFragmentVM feedItemFragmentVM12 = this.h;
        if (feedItemFragmentVM12 != null && (qLiveData3 = feedItemFragmentVM12.x5) != null) {
            qLiveData3.observe(fragment, new AObjectS166S0100000_29(this, 135));
        }
        FeedItemFragmentVM feedItemFragmentVM13 = this.h;
        if (feedItemFragmentVM13 != null && (qLiveData2 = feedItemFragmentVM13.z6) != null) {
            qLiveData2.observe(fragment, new AObserverS263S0100000_33(this, 115));
        }
        FeedItemFragmentVM feedItemFragmentVM14 = this.h;
        if (feedItemFragmentVM14 != null && (qLiveData = feedItemFragmentVM14.k) != null) {
            qLiveData.observe(fragment, new AObserverS263S0100000_33(this, 116));
        }
    }

    @Override // X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        Video video;
        String eventType;
        C1025120cfr c1025120cfr;
        FeedItemFragmentVM feedItemFragmentVM;
        QLiveData<String> hideCover;
        FeedItemFragmentVM feedItemFragmentVM2;
        QLiveData<String> hideCover2;
        String aid;
        super.onBindSafe(qModel);
        this.g = this.videoItemParams.getAweme();
        CoverImageView coverImageView = (CoverImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.cover);
        this.i = coverImageView;
        RunnableC1664800tJb runnableC1664800tJb = this.s;
        if (!runnableC1664800tJb.e.c0() && runnableC1664800tJb.a.longValue() > 0) {
            runnableC1664800tJb.b = true;
            if (coverImageView != null) {
                Long DELAY = runnableC1664800tJb.a;
                Intrinsics.checkNotNullExpressionValue(DELAY, "DELAY");
                TimonTransmit.android_view_View_postDelayed(coverImageView, runnableC1664800tJb, DELAY.longValue());
            }
        }
        QContext qContext = getQContext();
        C1025120cfr feedItemFragment = this.videoItemParams.feedItemFragment;
        Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
        this.h = (FeedItemFragmentVM) qContext.vmOfFragment(FeedItemFragmentVM.class, feedItemFragment);
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        this.e = false;
        this.f = C;
        if (PlayerSettingCenter.getSurfaceTextureReuseCoverVisible() && !C) {
            CoverImageView coverImageView2 = this.i;
            if (coverImageView2 != null) {
                coverImageView2.setBackgroundResource(R.drawable.__res_0x7f081464);
            }
            CoverImageView coverImageView3 = this.i;
            if (coverImageView3 != null) {
                coverImageView3.setVisibility(0);
            }
        } else {
            C = false;
            C1665990tLW.LIZ(this.i, R.drawable.__res_0x7f081464, new C1664490tJ6(this.v));
        }
        this.j = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.loading_view);
        if (C21629519e6.LJIJI(this.g) && !C21629519e6.LJIL(this.g)) {
            CoverImageView coverImageView4 = this.i;
            if (coverImageView4 != null) {
                coverImageView4.setOutlineProvider(new ViewOutlineProvider() { // from class: X.0LxD
                    @Override // android.view.ViewOutlineProvider
                    public final void getOutline(View view, Outline outline) {
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(outline, "outline");
                        Rect rect = new Rect();
                        view.getGlobalVisibleRect(rect);
                        outline.setRoundRect(new Rect(0, 0, rect.right - rect.left, rect.bottom - rect.top), MomentService.INSTANCE.LJJIJIIJIL());
                    }
                });
            }
            CoverImageView coverImageView5 = this.i;
            if (coverImageView5 != null) {
                coverImageView5.setClipToOutline(true);
            }
        } else {
            CoverImageView coverImageView6 = this.i;
            if (coverImageView6 != null) {
                coverImageView6.setClipToOutline(false);
            }
            CoverImageView coverImageView7 = this.i;
            if (coverImageView7 != null) {
                coverImageView7.setOutlineProvider(new ViewOutlineProvider() { // from class: X.08LA
                    @Override // android.view.ViewOutlineProvider
                    public final void getOutline(View view, Outline outline) {
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(outline, "outline");
                        outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), UIUtils.dip2Px(this.LIZ.getQContext().context(), 0.0f));
                    }
                });
            }
        }
        this.f10034m = false;
        this.x = false;
        Aweme aweme = this.g;
        if (aweme != null && (aid = aweme.getAid()) != null) {
            this.y = false;
            this.z = false;
            C20091913cg.LJIJI.LJIILLIIL.LIZJ(aid, this.A);
        }
        AnonymousClass1457 anonymousClass1457 = null;
        if (this.videoItemParams.LJJJJJL()) {
            this.videoItemParams.LJLIIL(false);
        } else if (!PlayerSettingCenter.isEnableFeedCoverBindOpt().booleanValue()) {
            Aweme aweme2 = this.g;
            if (aweme2 != null) {
                video = aweme2.getVideo();
            } else {
                video = null;
            }
            Y(video);
        }
        if (this.videoItemParams.forceDismissCover && (feedItemFragmentVM2 = this.h) != null && (hideCover2 = feedItemFragmentVM2.getHideCover()) != null) {
            hideCover2.setValue("forceDismissCover");
        }
        Iterator<T> it = X().iterator();
        while (it.hasNext()) {
            Pair<Boolean, String> pairLJJIJ = ((InterfaceC1654050t2G) it.next()).LJJIJ();
            if (pairLJJIJ.getFirst().booleanValue() && (feedItemFragmentVM = this.h) != null && (hideCover = feedItemFragmentVM.getHideCover()) != null) {
                hideCover.setValue(pairLJJIJ.getSecond());
            }
        }
        C1670630tT0 c1670630tT0 = C1670630tT0.LIZ;
        Aweme aweme3 = this.videoItemParams.getAweme();
        c1670630tT0.getClass();
        if (!C1670630tT0.LIZJ(aweme3) || !LandscapeVideoCalcOptExp.LIZ()) {
            C2387591IRu.LJ(17, this.i);
        }
        if (C1653670t1e.LIZ(this.g)) {
            if (this.n == null) {
                this.n = new AObjectS166S0100000_29(this, 136);
            }
            Fragment fragment = this.videoItemParams.fragment;
            if (fragment != null && fragment.isAdded()) {
                NextLiveData<Aweme> nextLiveData = ((C1654030t2E) ViewModelProviders.of(fragment).get(C1654030t2E.class)).f;
                AObjectS166S0100000_29 aObjectS166S0100000_29 = this.n;
                Intrinsics.checkNotNull(aObjectS166S0100000_29);
                nextLiveData.observe(fragment, aObjectS166S0100000_29);
            }
        }
        if (PlayerSettingCenter.isEnableSimPlayerReleaseCallback().booleanValue() && !FeedCoverReleaseCallbackLeakOpt.LIZ()) {
            e0();
        }
        AnonymousClass1454 anonymousClass1454 = AnonymousClass1454.LIZIZ;
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null) {
            eventType = videoItemParams.getEventType();
        } else {
            eventType = null;
        }
        if (anonymousClass1454.LJIIJJI(this.g, eventType)) {
            VideoItemParams videoItemParams2 = this.videoItemParams;
            if (videoItemParams2 != null && (c1025120cfr = videoItemParams2.feedItemFragment) != null) {
                anonymousClass1457 = (AnonymousClass1457) ViewModelProviders.of(c1025120cfr).get(AnonymousClass1457.class);
            }
            this.q = anonymousClass1457;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0276  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Y(com.ss.android.ugc.aweme.feed.model.Video r14) {
        /*
            Method dump skipped, instructions count: 1069
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.quick.presenter.FeedCoverPresenter.Y(com.ss.android.ugc.aweme.feed.model.Video):void");
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedSyncPresenter, X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustBind(QModel qModel, QUIManager qUIManager) {
        super.mustBind(qModel, qUIManager);
        if (PlayerSettingCenter.isEnableSimPlayerReleaseCallback().booleanValue() && FeedCoverReleaseCallbackLeakOpt.LIZ()) {
            e0();
        }
    }
}
