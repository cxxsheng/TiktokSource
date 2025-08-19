package com.ss.android.ugc.aweme.longervideo.landscape.entrance;

import X.AbstractC2385609Gh;
import X.C05H3;
import X.C098S;
import X.C09BI;
import X.C1025120cfr;
import X.C1670630tT0;
import X.C1670640tT1;
import X.C1670650tT2;
import X.C1690660tzJ;
import X.C2385409Gf;
import X.C2385509Gg;
import X.C818150VwQ;
import X.InterfaceC2385909Gk;
import Y.AObjectS170S0100000_33;
import android.R;
import android.app.Activity;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.c2feed.viewmodel.C2PreviewViewModel;
import com.ss.android.ugc.aweme.experiment.ViewLeakFixV3;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.longervideo.landscape.entrance.LandscapeAutoRotateEnterPresenter;
import com.ss.android.ugc.aweme.longervideo.service.LongerVideoProxyService;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.playerkit.session.SessionManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class LandscapeAutoRotateEnterPresenter extends C818150VwQ {
    public IPinchViewModel e;
    public boolean g;
    public boolean i;

    /* renamed from: m, reason: collision with root package name */
    public C05H3 f11094m;
    public float n;
    public boolean o;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(464));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 488));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS864S0100000_33(this, 489));
    public final C1670650tT2 d = new InterfaceC2385909Gk() { // from class: X.0tT2
        @Override // X.InterfaceC2385909Gk
        public final AbstractC2385609Gh LJIIJ() {
            return null;
        }

        @Override // X.InterfaceC2385909Gk
        public final String LJI() {
            return this.LIZ.videoItemParams.getEventType();
        }

        @Override // X.InterfaceC2385909Gk
        public final Aweme LJII() {
            return this.LIZ.videoItemParams.getAweme();
        }

        @Override // X.InterfaceC2385909Gk
        public final AbstractC2385609Gh LJIIIIZZ() {
            InterfaceC2238708j8<C21629419e5> interfaceC2238708j8;
            AbstractC2385609Gh abstractC2385609GhT = this.LIZ.T();
            if (abstractC2385609GhT instanceof C2385409Gf) {
                VideoItemParams videoItemParams = this.LIZ.videoItemParams;
                if (videoItemParams != null && (interfaceC2238708j8 = videoItemParams.mOnInternalEventListener) != null) {
                    C08MK c08mk = new C08MK();
                    c08mk.LJIIL = "rotate";
                    interfaceC2238708j8.onInternalEvent(c08mk);
                }
                this.LIZ.X(true);
            }
            return abstractC2385609GhT;
        }

        @Override // X.InterfaceC2385909Gk
        public final void LJIIIZ() {
            Integer num;
            FeedItemFragmentVM feedItemFragmentVMW;
            QLiveData<Pair<Float, String>> qLiveData;
            Aweme aweme = this.LIZ.videoItemParams.getAweme();
            if (aweme != null && (num = aweme.duration) != null && num.intValue() >= 60000 && (feedItemFragmentVMW = this.LIZ.W()) != null && (qLiveData = feedItemFragmentVMW.v2) != null) {
                C1025120cfr feedItemFragment = this.LIZ.videoItemParams.feedItemFragment;
                Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
                qLiveData.observe(feedItemFragment, this.LIZ.l);
            }
        }
    };
    public final C1670640tT1 f = new ByteXGenericLifecycleObserver() { // from class: X.0tT1
        @Override // androidx.lifecycle.LifecycleEventObserver
        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            if (event == Lifecycle.Event.ON_RESUME) {
                onResume();
            } else if (event == Lifecycle.Event.ON_PAUSE) {
                onPause();
            }
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
        public final void onPause() {
            QLiveData<Boolean> qLiveData;
            FeedItemFragmentVM feedItemFragmentVMW = this.a.W();
            if (feedItemFragmentVMW != null && (qLiveData = feedItemFragmentVMW.b) != null && Intrinsics.areEqual(qLiveData.getValue(), Boolean.TRUE)) {
                IPinchViewModel iPinchViewModel = this.a.e;
                if (iPinchViewModel != null && iPinchViewModel.Eg1()) {
                    return;
                }
                LandscapeAutoRotateEnterPresenter landscapeAutoRotateEnterPresenter = this.a;
                landscapeAutoRotateEnterPresenter.g = false;
                landscapeAutoRotateEnterPresenter.U();
            }
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
        public final void onResume() {
            FeedItemFragmentVM feedItemFragmentVMW;
            QLiveData<Boolean> qLiveData;
            LandscapeAutoRotateEnterPresenter landscapeAutoRotateEnterPresenter = this.a;
            if (landscapeAutoRotateEnterPresenter.i && (feedItemFragmentVMW = landscapeAutoRotateEnterPresenter.W()) != null && (qLiveData = feedItemFragmentVMW.b) != null && Intrinsics.areEqual(qLiveData.getValue(), Boolean.TRUE)) {
                IPinchViewModel iPinchViewModel = this.a.e;
                if (iPinchViewModel != null && iPinchViewModel.Eg1()) {
                    return;
                }
                LandscapeAutoRotateEnterPresenter landscapeAutoRotateEnterPresenter2 = this.a;
                landscapeAutoRotateEnterPresenter2.g = true;
                landscapeAutoRotateEnterPresenter2.V();
            }
        }
    };
    public final AObjectS170S0100000_33 h = new AObjectS170S0100000_33(this, 246);
    public final AObjectS170S0100000_33 j = new AObjectS170S0100000_33(this, 243);
    public final AObjectS170S0100000_33 k = new AObjectS170S0100000_33(this, 244);
    public final AObjectS170S0100000_33 l = new AObjectS170S0100000_33(this, 247);

    public final FeedItemFragmentVM W() {
        return (FeedItemFragmentVM) this.c.getValue();
    }

    public final void U() {
        if (this.o) {
            ((C09BI) this.a.getValue()).LJ(this.d);
            this.o = false;
        }
    }

    public final void V() {
        if (this.o) {
            return;
        }
        this.o = true;
        ((C09BI) this.a.getValue()).LIZLLL(this.d);
    }

    @Override // X.C818150VwQ
    public final void unBindSafe() {
        QLiveData<C1690660tzJ> qLiveData;
        QLiveData<C1690660tzJ> qLiveData2;
        C1025120cfr c1025120cfr;
        FragmentActivity activity;
        Lifecycle lifecycle;
        QLiveData<Boolean> qLiveData3;
        super.unBindSafe();
        FeedItemFragmentVM feedItemFragmentVMW = W();
        if (feedItemFragmentVMW != null && (qLiveData3 = feedItemFragmentVMW.b) != null) {
            qLiveData3.removeObserver(this.h);
        }
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null && (c1025120cfr = videoItemParams.feedItemFragment) != null && (activity = c1025120cfr.getActivity()) != null && (lifecycle = activity.getLifecycle()) != null) {
            lifecycle.removeObserver(this.f);
        }
        FeedItemFragmentVM feedItemFragmentVMW2 = W();
        if (feedItemFragmentVMW2 != null && (qLiveData2 = feedItemFragmentVMW2.L4) != null) {
            qLiveData2.removeObserver(this.j);
        }
        FeedItemFragmentVM feedItemFragmentVMW3 = W();
        if (feedItemFragmentVMW3 != null && (qLiveData = feedItemFragmentVMW3.K4) != null) {
            qLiveData.removeObserver(this.k);
        }
    }

    public final AbstractC2385609Gh T() {
        Boolean boolValueOf;
        QLiveData<Boolean> qLiveData;
        String sourceId;
        VideoUrlModel playAddr;
        if (DialogShowingManager.Companion.getInstance(getQContext().context()).isAnyDialogShowing(true)) {
            return new C2385509Gg(this.videoItemParams.getAweme(), this.videoItemParams.getEventType(), "pop_up");
        }
        C2PreviewViewModel c2PreviewViewModel = (C2PreviewViewModel) this.b.getValue();
        if (c2PreviewViewModel != null) {
            boolValueOf = Boolean.valueOf(c2PreviewViewModel.bl1());
        } else {
            boolValueOf = null;
        }
        if (C098S.LIZIZ(boolValueOf)) {
            return new C2385509Gg(this.videoItemParams.getAweme(), this.videoItemParams.getEventType(), "feed_preview");
        }
        if (!PopViewManager.LJII(true).isEmpty()) {
            return new C2385509Gg(this.videoItemParams.getAweme(), this.videoItemParams.getEventType(), "pop_up");
        }
        if (!Intrinsics.areEqual(this.videoItemParams.getEventType(), "chat")) {
            SessionManager sessionManager = SessionManager.LJJIIZ;
            if (!Intrinsics.areEqual(sessionManager.LJI().sourceId, this.videoItemParams.getAweme().getAid())) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("isNotSameVideo, sessionID = ");
                sb.append(sessionManager.LJI().sourceId);
                sb.append(", aid = ");
                Video video = this.videoItemParams.getAweme().getVideo();
                if (video != null && (playAddr = video.getPlayAddr()) != null) {
                    sourceId = playAddr.getSourceId();
                } else {
                    sourceId = null;
                }
                sb.append(sourceId);
                EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb));
                return null;
            }
        }
        Fragment fragmentP = this.videoItemParams.mFeedContext.getFragmentP();
        if (fragmentP != null && fragmentP.isVisible()) {
            FeedItemFragmentVM feedItemFragmentVMW = W();
            if (feedItemFragmentVMW != null && (qLiveData = feedItemFragmentVMW.r6) != null && Intrinsics.areEqual(qLiveData.getValue(), Boolean.TRUE)) {
                C1670630tT0 c1670630tT0 = C1670630tT0.LIZ;
                Aweme aweme = this.videoItemParams.getAweme();
                c1670630tT0.getClass();
                if (!C1670630tT0.LIZJ(aweme)) {
                    EnsureManager.ensureNotReachHere("landscape icon no show");
                    return null;
                }
                AppMonitor appMonitor = AppMonitor.INSTANCE;
                if (!Intrinsics.areEqual(appMonitor.getCurrentActivity(), getQContext().activityNullable())) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("current activity is not top = ");
                    sb2.append(appMonitor.getCurrentActivity());
                    EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb2));
                    return null;
                }
                return new C2385409Gf(this.videoItemParams.getAweme(), this.videoItemParams.getEventType());
            }
            EnsureManager.ensureNotReachHere("entrance is not visible");
            return null;
        }
        EnsureManager.ensureNotReachHere("fragment is not visible");
        return null;
    }

    public final void X(boolean z) {
        Activity activityActivityNullable;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        if (z) {
            Activity activityActivityNullable2 = getQContext().activityNullable();
            if (activityActivityNullable2 != null && (viewGroup2 = (ViewGroup) activityActivityNullable2.findViewById(R.id.content)) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, this.f11094m);
                return;
            }
            return;
        }
        C05H3 c05h3 = this.f11094m;
        if ((c05h3 != null && c05h3.getParent() != null) || (activityActivityNullable = getQContext().activityNullable()) == null || (viewGroup = (ViewGroup) activityActivityNullable.findViewById(R.id.content)) == null) {
            return;
        }
        viewGroup.addView(this.f11094m);
    }

    @Override // X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        LifecycleOwner fragment;
        QLiveData<C1690660tzJ> qLiveData;
        QLiveData<C1690660tzJ> qLiveData2;
        QLiveData<Boolean> qLiveData3;
        C1025120cfr c1025120cfr;
        FragmentActivity activity;
        Lifecycle lifecycle;
        super.onBindSafe(qModel);
        if (!LongerVideoProxyService.landscapeService().LIZIZ(this.videoItemParams.getAweme())) {
            return;
        }
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null && (c1025120cfr = videoItemParams.feedItemFragment) != null && (activity = c1025120cfr.getActivity()) != null && (lifecycle = activity.getLifecycle()) != null) {
            lifecycle.addObserver(this.f);
        }
        FeedItemFragmentVM feedItemFragmentVMW = W();
        if (feedItemFragmentVMW != null && (qLiveData3 = feedItemFragmentVMW.b) != null) {
            C1025120cfr feedItemFragment = this.videoItemParams.feedItemFragment;
            Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
            qLiveData3.observe(feedItemFragment, this.h);
        }
        FeedItemFragmentVM feedItemFragmentVMW2 = W();
        if (feedItemFragmentVMW2 != null && (qLiveData2 = feedItemFragmentVMW2.L4) != null) {
            C1025120cfr feedItemFragment2 = this.videoItemParams.feedItemFragment;
            Intrinsics.checkNotNullExpressionValue(feedItemFragment2, "feedItemFragment");
            qLiveData2.observe(feedItemFragment2, this.j);
        }
        FeedItemFragmentVM feedItemFragmentVMW3 = W();
        if (feedItemFragmentVMW3 != null && (qLiveData = feedItemFragmentVMW3.K4) != null) {
            C1025120cfr feedItemFragment3 = this.videoItemParams.feedItemFragment;
            Intrinsics.checkNotNullExpressionValue(feedItemFragment3, "feedItemFragment");
            qLiveData.observe(feedItemFragment3, this.k);
        }
        this.e = FeedPinchService.INSTANCE.getPinchViewModel(getQContext().activity(), this.videoItemParams.getEventType());
        if (ViewLeakFixV3.LIZ()) {
            fragment = this.videoItemParams.feedItemFragment;
        } else {
            fragment = QPresenterKt.getFragment(this);
        }
        IPinchViewModel iPinchViewModel = this.e;
        if (iPinchViewModel != null) {
            iPinchViewModel.V30(fragment, new AObjectS170S0100000_33(this, 245));
        }
    }
}
