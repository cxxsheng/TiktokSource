package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.generalvideoscaling;

import X.AbstractC2396701IlF;
import X.AnonymousClass1454;
import X.AnonymousClass1457;
import X.C1025120cfr;
import X.C1075890dzk;
import X.C1655810t56;
import X.C1972207hF;
import X.C19MZ;
import X.C21588719Uc;
import X.C21589719Um;
import X.C2387591IRu;
import X.C2396711IlG;
import X.C853903Fe;
import X.InterfaceC2195308c8;
import X.InterfaceC2387601IRv;
import X.InterfaceC2396681IlD;
import X.InterfaceC861103Hy;
import X.RunnableC2395591IjS;
import Y.AObjectS100S0200000_53;
import Y.AObjectS188S0100000_53;
import Y.AObserverS258S0100000_28;
import Y.AObserverS279S0100000_53;
import android.view.View;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosScaleService;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.experiment.AggregatedPlayerRefactorExperiment;
import com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedSyncPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes50.dex */
public final class ViewScalingProxyPresenter extends IExtendBusinessFeedSyncPresenter<InterfaceC861103Hy, InterfaceC2387601IRv> {
    public final Lazy A;
    public boolean B;
    public boolean C;
    public final RunnableC2395591IjS D;
    public View E;
    public AnonymousClass1457 F;
    public AObjectS188S0100000_53 G;
    public C21589719Um H;
    public C21588719Uc I;

    /* renamed from: J, reason: collision with root package name */
    public AbstractC2396701IlF f9953J;
    public final View d;
    public AbstractC2396701IlF e;
    public AbstractC2396701IlF f;
    public AbstractC2396701IlF g;
    public Aweme h;
    public int i;
    public int j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f9954m;
    public int n;
    public int o;
    public double p;
    public double q;
    public int r;
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public View f9955t;
    public C21589719Um u;
    public C21588719Uc v;
    public final C2396711IlG w;
    public View x;
    public C1655810t56 y;
    public IFeedSlidesPhotosVM z;

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedSyncPresenter
    public final Class<InterfaceC861103Hy> U() {
        return InterfaceC861103Hy.class;
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedSyncPresenter
    public final Class<InterfaceC2387601IRv> W() {
        return InterfaceC2387601IRv.class;
    }

    public final void Y() {
        C21588719Uc c21588719Uc;
        View viewTL;
        if (this.E == null) {
            this.E = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.d, R.id.p5a);
        }
        View view = this.E;
        if (view == null || (c21588719Uc = this.I) == null) {
            return;
        }
        ActivityResultCaller activityResultCaller = this.videoItemParams.fragment;
        if (activityResultCaller instanceof InterfaceC2396681IlD) {
            Intrinsics.checkNotNull(activityResultCaller, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.adapter.IGetPlayBtnListener");
            viewTL = ((InterfaceC2396681IlD) activityResultCaller).TL();
        } else {
            viewTL = null;
        }
        if (this.f9953J == null) {
            AbstractC2396701IlF abstractC2396701IlFLIZIZ = C2387591IRu.LIZIZ(this.d, view, viewTL, X());
            this.f9953J = abstractC2396701IlFLIZIZ;
            abstractC2396701IlFLIZIZ.LJIIIIZZ(this.videoItemParams);
        }
        c21588719Uc.LJIJ.LIZ = view;
        AbstractC2396701IlF abstractC2396701IlF = this.f9953J;
        if (abstractC2396701IlF != null) {
            abstractC2396701IlF.LJIJJ = c21588719Uc;
            abstractC2396701IlF.LIZIZ(c21588719Uc);
        }
    }

    public final void Z() {
        C21589719Um c21589719Um;
        View viewTL;
        if (this.E == null) {
            this.E = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.d, R.id.p5a);
        }
        View view = this.E;
        if (view == null || (c21589719Um = this.H) == null) {
            return;
        }
        ActivityResultCaller activityResultCaller = this.videoItemParams.fragment;
        if (activityResultCaller instanceof InterfaceC2396681IlD) {
            Intrinsics.checkNotNull(activityResultCaller, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.adapter.IGetPlayBtnListener");
            viewTL = ((InterfaceC2396681IlD) activityResultCaller).TL();
        } else {
            viewTL = null;
        }
        if (this.f9953J == null) {
            AbstractC2396701IlF abstractC2396701IlFLIZIZ = C2387591IRu.LIZIZ(this.d, view, viewTL, X());
            this.f9953J = abstractC2396701IlFLIZIZ;
            abstractC2396701IlFLIZIZ.LJIIIIZZ(this.videoItemParams);
        }
        AbstractC2396701IlF abstractC2396701IlF = this.f9953J;
        if (abstractC2396701IlF != null) {
            abstractC2396701IlF.LIZJ(c21589719Um);
        }
    }

    @Override // X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        String eventType;
        AnonymousClass1457 anonymousClass1457;
        MutableLiveData<View> mutableLiveData;
        super.onUnBind();
        this.i = 0;
        this.j = 0;
        this.k = 0;
        this.l = 0;
        this.C = true;
        this.B = false;
        this.f9954m = 0;
        this.n = 0;
        this.o = 0;
        this.p = 0.0d;
        this.q = 0.0d;
        this.r = 0;
        AbstractC2396701IlF abstractC2396701IlF = this.e;
        if (abstractC2396701IlF != null) {
            abstractC2396701IlF.LJIIJ();
        }
        AbstractC2396701IlF abstractC2396701IlF2 = this.f;
        if (abstractC2396701IlF2 != null) {
            abstractC2396701IlF2.LJIIJ();
        }
        AbstractC2396701IlF abstractC2396701IlF3 = this.g;
        if (abstractC2396701IlF3 != null) {
            abstractC2396701IlF3.LJIIJ();
        }
        this.w.LJIIJ();
        this.e = null;
        this.f = null;
        this.g = null;
        PhotosScaleService.INSTANCE.LJFF(false);
        AnonymousClass1454 anonymousClass1454 = AnonymousClass1454.LIZIZ;
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null) {
            eventType = videoItemParams.getEventType();
        } else {
            eventType = null;
        }
        if (anonymousClass1454.LJIIJJI(this.h, eventType)) {
            AObjectS188S0100000_53 aObjectS188S0100000_53 = this.G;
            if (aObjectS188S0100000_53 != null && (anonymousClass1457 = this.F) != null && (mutableLiveData = anonymousClass1457.f) != null) {
                mutableLiveData.removeObserver(aObjectS188S0100000_53);
            }
            this.G = null;
            this.F = null;
            AbstractC2396701IlF abstractC2396701IlF4 = this.f9953J;
            if (abstractC2396701IlF4 != null) {
                abstractC2396701IlF4.LJIIJ();
            }
            this.f9953J = null;
            this.H = null;
            this.I = null;
            this.E = null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.1IjS] */
    public ViewScalingProxyPresenter(View mRootView) {
        Intrinsics.checkNotNullParameter(mRootView, "mRootView");
        this.d = mRootView;
        this.w = new C2396711IlG(mRootView);
        this.A = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(409));
        this.C = true;
        this.D = new Runnable() { // from class: X.1IjS
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.getClass();
                PhotosScaleService.INSTANCE.LJFF(false);
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v33, types: [T, android.view.View] */
    @Override // X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        C1655810t56 c1655810t56;
        QArchLiveData<C1075890dzk> qArchLiveData;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        QContext qContext = getQContext();
        C1025120cfr c1025120cfr = this.videoItemParams.feedItemFragment;
        Intrinsics.checkNotNull(c1025120cfr);
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) qContext.vmOfFragment(FeedItemFragmentVM.class, c1025120cfr);
        QContext qContext2 = getQContext();
        C1025120cfr feedItemFragment = this.videoItemParams.feedItemFragment;
        Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
        this.y = (C1655810t56) qContext2.vmOfFragment(C1655810t56.class, feedItemFragment);
        this.z = PhotosService.LIZIZ.getFeedSlidesPhotosVM(this.videoItemParams.feedItemFragment);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ActivityResultCaller activityResultCaller = this.videoItemParams.fragment;
        if (activityResultCaller instanceof InterfaceC2396681IlD) {
            Intrinsics.checkNotNull(activityResultCaller, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.adapter.IGetPlayBtnListener");
            objectRef.element = ((InterfaceC2396681IlD) activityResultCaller).TL();
        }
        String aid = this.videoItemParams.getAweme().getAid();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Log current configuration:");
        sb.append(QPresenterKt.getContext(this).getResources().getConfiguration());
        C19MZ.LIZ(aid, StringBuilderCache.release(sb));
        feedItemFragmentVM.S4.observe(fragment, new AObserverS279S0100000_53(this, 0));
        feedItemFragmentVM.getDoAdaptation().observe(fragment, new AObserverS258S0100000_28(this, 8));
        feedItemFragmentVM.e5.observe(fragment, new AObjectS100S0200000_53(this, objectRef, 0));
        feedItemFragmentVM.f5.observe(fragment, new AObjectS100S0200000_53(this, objectRef, 1));
        feedItemFragmentVM.e.observe(fragment, new AObjectS188S0100000_53(this, 0));
        feedItemFragmentVM.C3.observe(fragment, new C853903Fe(new ALambdaS912S0100000_28(this, 115)));
        feedItemFragmentVM.G5.observe(fragment, new AObserverS258S0100000_28(this, 9));
        C1025120cfr c1025120cfr2 = this.videoItemParams.feedItemFragment;
        if (c1025120cfr2 != null && c1025120cfr2.getActivity() != null && (c1655810t56 = this.y) != null && (qArchLiveData = c1655810t56.s) != null) {
            qArchLiveData.observe(fragment, new AObjectS188S0100000_53(this, 1));
        }
    }

    @Override // X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        String eventType;
        MutableLiveData<View> mutableLiveData;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        BaseFeedPlayerView baseFeedPlayerView;
        IFeedViewHolder iFeedViewHolderLIZJ;
        InterfaceC2195308c8 feedUGView;
        View rootView;
        super.onBindSafe(qModel);
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams == null) {
            return;
        }
        this.i = 0;
        this.j = 0;
        this.f9954m = 0;
        this.n = 0;
        this.o = 0;
        this.p = 0.0d;
        this.q = 0.0d;
        this.r = 0;
        this.h = videoItemParams.getAweme();
        if (!AggregatedPlayerRefactorExperiment.LJ(this.videoItemParams)) {
            if (!this.videoItemParams.LJJJLL() && !this.videoItemParams.LJJJLIIL()) {
                this.s = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.d, R.id.cover);
                this.f9955t = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.d, R.id.ii5);
            } else {
                VideoItemParams videoItemParams2 = this.videoItemParams;
                if (videoItemParams2 == null || (baseFeedPlayerView = videoItemParams2.mBaseFeedPlayerView) == null || (iFeedViewHolderLIZJ = baseFeedPlayerView.LIZJ()) == null || (feedUGView = iFeedViewHolderLIZJ.getFeedUGView()) == null || (rootView = feedUGView.getRootView()) == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.cover)) == null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.d, R.id.cover);
                }
                this.s = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                AbstractC2396701IlF abstractC2396701IlF = this.e;
                if (abstractC2396701IlF != null) {
                    abstractC2396701IlF.LJIIIIZZ(this.videoItemParams);
                }
                AbstractC2396701IlF abstractC2396701IlF2 = this.f;
                if (abstractC2396701IlF2 != null) {
                    abstractC2396701IlF2.LJIIIIZZ(this.videoItemParams);
                }
                AbstractC2396701IlF abstractC2396701IlF3 = this.g;
                if (abstractC2396701IlF3 != null) {
                    abstractC2396701IlF3.LJIIIIZZ(this.videoItemParams);
                }
            }
        } else {
            C1972207hF c1972207hFFeedCoverViewProxy = this.videoItemParams.mFeedContext.feedCoverViewProxy();
            Aweme aweme = this.videoItemParams.getAweme();
            Intrinsics.checkNotNullExpressionValue(aweme, "getAweme(...)");
            this.s = c1972207hFFeedCoverViewProxy.LIZ(aweme);
        }
        this.w.LJIIIIZZ(this.videoItemParams);
        AnonymousClass1454 anonymousClass1454 = AnonymousClass1454.LIZIZ;
        VideoItemParams videoItemParams3 = this.videoItemParams;
        AnonymousClass1457 anonymousClass1457 = null;
        if (videoItemParams3 != null) {
            eventType = videoItemParams3.getEventType();
        } else {
            eventType = null;
        }
        if (anonymousClass1454.LJIIJJI(this.h, eventType)) {
            C1025120cfr c1025120cfr = this.videoItemParams.feedItemFragment;
            if (c1025120cfr != null) {
                anonymousClass1457 = (AnonymousClass1457) ViewModelProviders.of(c1025120cfr).get(AnonymousClass1457.class);
            }
            this.F = anonymousClass1457;
            if (this.G == null) {
                this.G = new AObjectS188S0100000_53(this, 2);
            }
            AObjectS188S0100000_53 aObjectS188S0100000_53 = this.G;
            if (aObjectS188S0100000_53 != null && anonymousClass1457 != null && (mutableLiveData = anonymousClass1457.f) != null) {
                mutableLiveData.observe(getQContext().lifecycleOwner(), aObjectS188S0100000_53);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View a0(boolean r10, com.ss.android.ugc.aweme.feed.generalvideoscaling.PanelType r11) {
        /*
            Method dump skipped, instructions count: 457
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.generalvideoscaling.ViewScalingProxyPresenter.a0(boolean, com.ss.android.ugc.aweme.feed.generalvideoscaling.PanelType):android.view.View");
    }
}
