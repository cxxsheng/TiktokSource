package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay;

import X.C0G0D;
import X.C1025120cfr;
import X.C1077180e1p;
import X.C1141020fgn;
import X.C1317300kH7;
import X.C1351450lAC;
import X.C1351460lAD;
import X.C1397800mMx;
import X.C1654020t2D;
import X.C1670130tSC;
import X.C1675600tb1;
import X.C1683230tnK;
import X.C1690660tzJ;
import X.C1979607iR;
import X.C19IA;
import X.C514070Jz8;
import X.InterfaceC1659530tB6;
import X.InterfaceC1659860tBd;
import X.InterfaceC21587719Ts;
import X.InterfaceC861103Hy;
import X.ViewOnClickListenerC1093190eRe;
import android.os.Bundle;
import android.view.View;
import android.view.ViewStub;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedComponent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.data.AutoPlayRepo;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.experiment.AutoPlayExperiment;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.experiment.AutoPlayOptExperiment;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.plato.core.FeedViewPagerContext;
import com.ss.android.ugc.aweme.feed.play.QPlayVM;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.util.CountDownTimer;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS558S0200000_33;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes28.dex */
public final class AutoPlayComponent extends IExtendBusinessFeedComponent<InterfaceC861103Hy, InterfaceC1659860tBd> {
    public static final int E;
    public static final int F;
    public static final int G;
    public static final int H;
    public final Lazy A;
    public final Lazy B;
    public final Lazy C;
    public ViewOnClickListenerC1093190eRe D;

    /* renamed from: m, reason: collision with root package name */
    public CountDownTimer f9927m;
    public int n;
    public String o;
    public boolean p;
    public boolean q;
    public boolean r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f9928t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;
    public final Lazy y;
    public final Lazy z;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "AutoPlayComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedComponent
    public final Class<InterfaceC861103Hy> LJL() {
        return InterfaceC861103Hy.class;
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedComponent
    public final Class<InterfaceC1659860tBd> LJLIL() {
        return InterfaceC1659860tBd.class;
    }

    public final AutoPlayViewModel LJLJL() {
        return (AutoPlayViewModel) this.f9928t.getValue();
    }

    public final VerticalViewPager LJLLI() {
        VerticalViewPager verticalViewPagerLJFF;
        FeedViewPagerContext feedViewPagerContext = this.a.feedViewPagerContext();
        if (feedViewPagerContext != null) {
            verticalViewPagerLJFF = feedViewPagerContext.LJFF();
        } else {
            verticalViewPagerLJFF = null;
        }
        if (!(verticalViewPagerLJFF instanceof VerticalViewPager)) {
            return null;
        }
        return verticalViewPagerLJFF;
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        QLiveData<Boolean> qLiveDataYk1;
        super.onDestroy();
        LJLJJLL();
        AutoPlayViewModel autoPlayViewModelLJLJL = LJLJL();
        if (autoPlayViewModelLJLJL != null && (qLiveDataYk1 = autoPlayViewModelLJLJL.Yk1()) != null) {
            qLiveDataYk1.removeObserver((Observer) this.u.getValue());
        }
    }

    static {
        AutoPlayExperiment.LIZ.getClass();
        E = AutoPlayExperiment.LIZIZ().LJFF();
        F = AutoPlayExperiment.LIZIZ().LIZ();
        G = AutoPlayExperiment.LIZIZ().LIZIZ();
        H = AutoPlayExperiment.LIZIZ().LJII();
    }

    public final void LLD() {
        QLiveData<String> qLiveData;
        AutoPlayViewModel autoPlayViewModelLJLJL = LJLJL();
        if (autoPlayViewModelLJLJL != null && (qLiveData = autoPlayViewModelLJLJL.b) != null) {
            qLiveData.observe(LJJLIIJ(), (Observer) this.y.getValue());
        }
        Fragment fragment = getFragment();
        Intrinsics.checkNotNull(fragment);
        ((QPlayVM) ViewModelProviders.of(fragment).get(QPlayVM.class)).f10002m.observeForever((Observer) this.v.getValue());
        LJZL();
    }

    public final ViewOnClickListenerC1093190eRe LJLL() {
        View view;
        ViewStub viewStub;
        View viewLIZJ;
        AutoPlayExperiment.LIZ.getClass();
        if (AutoPlayExperiment.LJ() && this.p) {
            ViewOnClickListenerC1093190eRe viewOnClickListenerC1093190eRe = this.D;
            if (viewOnClickListenerC1093190eRe != null) {
                return viewOnClickListenerC1093190eRe;
            }
            Fragment fragmentP = this.a.getFragmentP();
            if (fragmentP != null && (view = fragmentP.getView()) != null && (viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._45j_res_0x7f0ac9a2)) != null && (viewLIZJ = C1077180e1p.LIZJ(viewStub)) != null) {
                this.D = new ViewOnClickListenerC1093190eRe(viewLIZJ, getCurrentAweme());
            }
            return this.D;
        }
        return null;
    }

    public final void LJZL() {
        VideoItemParams videoItemParams;
        C1025120cfr c1025120cfr;
        FeedItemFragmentVM feedVM;
        QLiveData<String> qLiveData;
        IFeedViewHolder currentViewHolder = getCurrentViewHolder();
        if (currentViewHolder != null && (videoItemParams = currentViewHolder.getVideoItemParams()) != null && (c1025120cfr = videoItemParams.feedItemFragment) != null && c1025120cfr.getActivity() != null) {
            IFeedViewHolder currentViewHolder2 = getCurrentViewHolder();
            if (currentViewHolder2 != null && (feedVM = currentViewHolder2.getFeedVM()) != null && (qLiveData = feedVM.P3) != null) {
                qLiveData.observe(c1025120cfr, (Observer) this.x.getValue());
            }
            ((C1654020t2D) ViewModelProviders.of(c1025120cfr).get(C1654020t2D.class)).g.observe(c1025120cfr, (Observer) this.w.getValue());
        }
    }

    public final void LJLJJLL() {
        VideoItemParams videoItemParams;
        C1025120cfr c1025120cfr;
        FeedItemFragmentVM feedVM;
        QLiveData<String> qLiveData;
        QLiveData<String> qLiveData2;
        AutoPlayViewModel autoPlayViewModelLJLJL = LJLJL();
        if (autoPlayViewModelLJLJL != null && (qLiveData2 = autoPlayViewModelLJLJL.b) != null) {
            qLiveData2.removeObserver((Observer) this.y.getValue());
        }
        Fragment fragment = getFragment();
        Intrinsics.checkNotNull(fragment);
        ((QPlayVM) ViewModelProviders.of(fragment).get(QPlayVM.class)).f10002m.removeObserver((Observer) this.v.getValue());
        IFeedViewHolder currentViewHolder = getCurrentViewHolder();
        if (currentViewHolder != null && (feedVM = currentViewHolder.getFeedVM()) != null && (qLiveData = feedVM.P3) != null) {
            qLiveData.removeObserver((Observer) this.x.getValue());
        }
        IFeedViewHolder currentViewHolder2 = getCurrentViewHolder();
        if (currentViewHolder2 != null && (videoItemParams = currentViewHolder2.getVideoItemParams()) != null && (c1025120cfr = videoItemParams.feedItemFragment) != null && c1025120cfr.getActivity() != null) {
            ((C1654020t2D) ViewModelProviders.of(c1025120cfr).get(C1654020t2D.class)).g.removeObserver((Observer) this.w.getValue());
        }
    }

    public final void LJLLLL() {
        Fragment fragment;
        QLiveData<Boolean> qLiveDataYk1;
        if (this.p) {
            return;
        }
        this.p = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(this.a.getFeedParamP().getEventType());
        sb.append("]initialize");
        LJZ(StringBuilderCache.release(sb));
        if (AutoPlayOptExperiment.LIZ()) {
            this.a.feedPlayerContext().removeObserverForever((C1397800mMx) this.s.getValue());
        }
        AutoPlayViewModel autoPlayViewModelLJLJL = LJLJL();
        if (autoPlayViewModelLJLJL != null && (qLiveDataYk1 = autoPlayViewModelLJLJL.Yk1()) != null) {
            qLiveDataYk1.observe(LJJLIIJ(), (Observer) this.u.getValue(), true);
        }
        AutoPlayExperiment.LIZ.getClass();
        if (AutoPlayExperiment.LJ() && (fragment = getFragment()) != null) {
            C1317300kH7.LIZ.getClass();
            C1317300kH7.LIZIZ.observe(fragment, new C514070Jz8(new ALambdaS917S0100000_33(this, 275)));
        }
    }

    public final void LJZ(String str) {
        FeedCommonLogger.LIZ.LJIIIZ(4, "AutoPlayComponent", str);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handlePauseP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handlePauseP(params);
        VerticalViewPager verticalViewPagerLJLLI = LJLLI();
        if (verticalViewPagerLJLLI != null) {
            Object value = this.A.getValue();
            List<InterfaceC21587719Ts> list = verticalViewPagerLJLLI.V2;
            if (list != null) {
                ((ArrayList) list).remove(value);
            }
        }
        CountDownTimer countDownTimer = this.f9927m;
        if (countDownTimer != null && countDownTimer.isRunning()) {
            countDownTimer.pause();
        }
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handleResumeP(params);
        this.n = 0;
        VerticalViewPager verticalViewPagerLJLLI = LJLLI();
        if (verticalViewPagerLJLLI != null) {
            verticalViewPagerLJLLI.LJIIJJI((InterfaceC21587719Ts) this.A.getValue());
        }
        CountDownTimer countDownTimer = this.f9927m;
        if (countDownTimer != null && countDownTimer.isPaused()) {
            countDownTimer.cancel();
            countDownTimer.start();
        }
        EventBusWrapper.register(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onDislikeEvent(C1351460lAD event) {
        Intrinsics.checkNotNullParameter(event, "event");
        ViewOnClickListenerC1093190eRe viewOnClickListenerC1093190eReLJLL = LJLL();
        if (viewOnClickListenerC1093190eReLJLL != null) {
            boolean z = !event.LIZ;
            AutoPlayViewModel autoPlayViewModel = viewOnClickListenerC1093190eReLJLL.c;
            if (autoPlayViewModel != null && autoPlayViewModel.Zk1()) {
                if (z) {
                    viewOnClickListenerC1093190eReLJLL.b.setVisibility(0);
                } else {
                    viewOnClickListenerC1093190eReLJLL.b.setVisibility(8);
                }
            }
        }
    }

    public final void LJLLJ(Aweme aweme) {
        IFeedPlayerView feedPlayerView;
        if (aweme == null) {
            return;
        }
        IFeedViewHolder viewHolderByAwemeId = this.a.getViewHolderByAwemeId(aweme.getAid());
        if (viewHolderByAwemeId != null) {
            feedPlayerView = viewHolderByAwemeId.getFeedPlayerView();
        } else {
            feedPlayerView = null;
        }
        if ((feedPlayerView == null && !AwemeRawAdExtensions.LJIIIZ(aweme)) || (AwemeRawAdExtensions.LJIIIZ(aweme) && C19IA.LJIJ)) {
            LJZI(G, "ad feed playable");
            return;
        }
        Set<String> set = C1675600tb1.LIZ;
        if (C1675600tb1.LIZJ(aweme)) {
            LJZI(G, "new alien card");
        } else {
            if (!Intrinsics.areEqual(Boolean.valueOf(aweme.isLive()), Boolean.TRUE) || C1351450lAC.LIZ(this.a.getFeedParamP())) {
                return;
            }
            LJZI(E, "live preview");
        }
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public final void onAutoPlayEvent(C1670130tSC event) {
        boolean z;
        boolean zZk1;
        Intrinsics.checkNotNullParameter(event, "event");
        AutoPlayViewModel autoPlayViewModelLJLJL = LJLJL();
        if (autoPlayViewModelLJLJL != null && event.LIZ == autoPlayViewModelLJLJL.Zk1()) {
            return;
        }
        this.q = true;
        AutoPlayViewModel autoPlayViewModelLJLJL2 = LJLJL();
        if (autoPlayViewModelLJLJL2 == null || (z = event.LIZ) == (zZk1 = autoPlayViewModelLJLJL2.Zk1())) {
            return;
        }
        if (z) {
            autoPlayViewModelLJLJL2.Yk1().postValue(Boolean.TRUE);
        } else {
            autoPlayViewModelLJLJL2.Yk1().postValue(Boolean.FALSE);
        }
        if (!AutoPlayViewModel.bl1()) {
            return;
        }
        AutoPlayRepo.LIZJ("auto_play_key", !zZk1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoPlayComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 322));
        this.f9928t = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 339));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 338));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 340));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 343));
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 342));
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS558S0200000_33(this, feedContext, 29));
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 341));
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 348));
        this.B = FeedDescExternalKt.LIZLLL(new ALambdaS860S0100000_29(this, 320));
        this.C = FeedDescExternalKt.LIZLLL(AFLambdaS326S0000000_28.get$arr$(311));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        AutoPlayViewModel autoPlayViewModelLJLJL;
        final boolean zZk1;
        final Aweme currentItem;
        final String str;
        final boolean z;
        super.onPageSelected(i);
        CountDownTimer countDownTimer = this.f9927m;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.f9927m = null;
        AutoPlayViewModel autoPlayViewModelLJLJL2 = LJLJL();
        if (autoPlayViewModelLJLJL2 != null && (zZk1 = autoPlayViewModelLJLJL2.Zk1()) && !C1683230tnK.LIZIZ.LJIIL() && (currentItem = this.a.feedDataContext().getCurrentItem()) != null) {
            int currentPosition = this.a.feedDataContext().getCurrentPosition();
            int iLJI = C0G0D.LJI(autoPlayViewModelLJLJL2.f.getValue());
            int iLJI2 = C0G0D.LJI(autoPlayViewModelLJLJL2.g.getValue());
            String value = autoPlayViewModelLJLJL2.h.getValue();
            autoPlayViewModelLJLJL2.g.postValue(Integer.valueOf(currentPosition));
            autoPlayViewModelLJLJL2.f.postValue(0);
            autoPlayViewModelLJLJL2.h.postValue(currentItem.getAid());
            if (currentPosition < iLJI2) {
                str = "down";
            } else {
                str = "up";
            }
            if (iLJI > 0 && iLJI == currentPosition) {
                z = true;
                if (Intrinsics.areEqual(this.o, value)) {
                    this.n++;
                }
                this.o = currentItem.getAid();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("trackAutoSlideOnPageSelect: noActionCount: ");
                sb.append(this.n);
                LJZ(StringBuilderCache.release(sb));
                final int i2 = this.n;
                Task.callInBackground(new Callable() { // from class: X.0kBh
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        String aid;
                        String authorUid;
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        Aweme aweme = currentItem;
                        String str2 = null;
                        if (aweme == null || (aid = aweme.getAid()) == null) {
                            aid = null;
                        }
                        eventMapBuilderNewBuilder.appendParam("group_id", aid);
                        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_hot");
                        Aweme aweme2 = currentItem;
                        if (aweme2 != null && (authorUid = aweme2.getAuthorUid()) != null) {
                            str2 = authorUid;
                        }
                        eventMapBuilderNewBuilder.appendParam("author_id", str2);
                        eventMapBuilderNewBuilder.appendParam("is_auto_slide_on", zZk1 ? 1 : 0);
                        eventMapBuilderNewBuilder.appendParam("no_action_cnt", i2);
                        eventMapBuilderNewBuilder.appendParam("is_auto_slide", z ? 1 : 0);
                        eventMapBuilderNewBuilder.appendParam("slide_mode", str);
                        eventMapBuilderNewBuilder.appendParam("is_small_window", C1683230tnK.LIZIZ.LJIIL() ? 1 : 0);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("autoslide_status", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.utils.AutoPlayTracker", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.utils.AutoPlayTracker$reportAutoSlide$1", "call", "()V", "0");
                        return Unit.INSTANCE;
                    }
                });
            } else {
                z = false;
            }
            this.n = 0;
            this.o = currentItem.getAid();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("trackAutoSlideOnPageSelect: noActionCount: ");
            sb2.append(this.n);
            LJZ(StringBuilderCache.release(sb2));
            final int i22 = this.n;
            Task.callInBackground(new Callable() { // from class: X.0kBh
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    String aid;
                    String authorUid;
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    Aweme aweme = currentItem;
                    String str2 = null;
                    if (aweme == null || (aid = aweme.getAid()) == null) {
                        aid = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("group_id", aid);
                    eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_hot");
                    Aweme aweme2 = currentItem;
                    if (aweme2 != null && (authorUid = aweme2.getAuthorUid()) != null) {
                        str2 = authorUid;
                    }
                    eventMapBuilderNewBuilder.appendParam("author_id", str2);
                    eventMapBuilderNewBuilder.appendParam("is_auto_slide_on", zZk1 ? 1 : 0);
                    eventMapBuilderNewBuilder.appendParam("no_action_cnt", i22);
                    eventMapBuilderNewBuilder.appendParam("is_auto_slide", z ? 1 : 0);
                    eventMapBuilderNewBuilder.appendParam("slide_mode", str);
                    eventMapBuilderNewBuilder.appendParam("is_small_window", C1683230tnK.LIZIZ.LJIIL() ? 1 : 0);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("autoslide_status", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.utils.AutoPlayTracker", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.utils.AutoPlayTracker$reportAutoSlide$1", "call", "()V", "0");
                    return Unit.INSTANCE;
                }
            });
        }
        Aweme item = this.a.feedDataContext().getItem(i);
        ViewOnClickListenerC1093190eRe viewOnClickListenerC1093190eReLJLL = LJLL();
        if (viewOnClickListenerC1093190eReLJLL != null) {
            viewOnClickListenerC1093190eReLJLL.a = item;
        }
        if (this.p && (autoPlayViewModelLJLJL = LJLJL()) != null && autoPlayViewModelLJLJL.Zk1()) {
            if (AutoPlayOptExperiment.LIZ()) {
                LJZL();
            } else {
                LLD();
            }
            LJLLJ(item);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00f8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLFZ(java.lang.String r9) {
        /*
            Method dump skipped, instructions count: 710
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.AutoPlayComponent.LLFZ(java.lang.String):void");
    }

    public final void LJZI(int i, final String str) {
        CountDownTimer countDownTimer = this.f9927m;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.f9927m = null;
        CountDownTimer countDownTimer2 = new CountDownTimer(i * 1000, 1000L, new C1141020fgn() { // from class: X.0tTR
            @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
            public final void onFinish() {
                if (AwemeRawAdExtensions.LJIIIZ(this.a.getCurrentAweme())) {
                    boolean z = C19IA.LIZ;
                    if (!C19IA.LJIJ) {
                        return;
                    }
                }
                this.a.LLFZ(str);
                CountDownTimer countDownTimer3 = this.a.f9927m;
                if (countDownTimer3 != null) {
                    countDownTimer3.start();
                }
            }
        });
        this.f9927m = countDownTimer2;
        countDownTimer2.start();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        if (AutoPlayOptExperiment.LIZ() && getCreateType() != ComponentCreateType.BOOT_FINISH) {
            this.a.feedPlayerContext().observerForever((C1397800mMx) this.s.getValue());
        } else {
            LJLLLL();
        }
        VerticalViewPager verticalViewPagerLJLLI = LJLLI();
        if (verticalViewPagerLJLLI != null) {
            verticalViewPagerLJLLI.LJIIIZ(new C1979607iR() { // from class: X.0tSE
                @Override // X.C1979607iR, X.InterfaceC2287261EXx
                public final void onCurrentPageDataChanged() {
                    String str;
                    HashMap<String, String> logExtra = this.a.a.getFeedParamP().getLogExtra();
                    Intrinsics.checkNotNullExpressionValue(logExtra, "getLogExtra(...)");
                    if (this.a.r) {
                        str = "slide";
                    } else {
                        str = "auto";
                    }
                    logExtra.put("play_method", str);
                }

                @Override // X.C1979607iR, androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrollStateChanged(int i) {
                    if (i != 0) {
                        if (i == 1) {
                            this.a.r = true;
                            return;
                        }
                        return;
                    }
                    this.a.r = false;
                }
            });
        }
    }
}
