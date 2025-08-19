package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.videoscaling;

import X.AbstractC2396691IlE;
import X.AnonymousClass1454;
import X.AnonymousClass1457;
import X.C1025120cfr;
import X.C1075890dzk;
import X.C1655810t56;
import X.C1700300uEr;
import X.C1972207hF;
import X.C21629519e6;
import X.C2387591IRu;
import X.C2396761IlL;
import X.C2396821IlR;
import X.C514110JzC;
import X.InterfaceC2195308c8;
import X.InterfaceC2387601IRv;
import X.InterfaceC2396681IlD;
import X.InterfaceC861103Hy;
import X.RunnableC2395581IjR;
import Y.AObjectS100S0200000_53;
import Y.AObjectS188S0100000_53;
import Y.AObserverS258S0100000_28;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.photos.annotation.PhotoScaleScene;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosScaleService;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DetailPagePanelConfig;
import com.ss.android.ugc.aweme.feed.experiment.AggregatedPlayerRefactorExperiment;
import com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedSyncPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.videoscaling.VideoScalingParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.videoscaling.ViewScalingProxyPresenter;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes50.dex */
public final class ViewScalingProxyPresenter extends IExtendBusinessFeedSyncPresenter<InterfaceC861103Hy, InterfaceC2387601IRv> {
    public boolean A;
    public boolean B;
    public final RunnableC2395581IjR C;
    public View D;
    public AnonymousClass1457 E;
    public AObjectS188S0100000_53 F;
    public C1700300uEr G;
    public VideoScalingParams H;
    public AbstractC2396691IlE I;
    public final View d;
    public AbstractC2396691IlE e;
    public AbstractC2396691IlE f;
    public AbstractC2396691IlE g;
    public Aweme h;
    public int i;
    public int j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f9978m;
    public int n;
    public double o;
    public double p;
    public int q;
    public View r;
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public C1700300uEr f9979t;
    public VideoScalingParams u;
    public final C2396761IlL v;
    public View w;
    public C1655810t56 x;
    public IFeedSlidesPhotosVM y;
    public final Lazy z;

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedSyncPresenter
    public final Class<InterfaceC861103Hy> U() {
        return InterfaceC861103Hy.class;
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedSyncPresenter
    public final Class<InterfaceC2387601IRv> W() {
        return InterfaceC2387601IRv.class;
    }

    public final void a0() {
        C1700300uEr c1700300uEr;
        View viewTL;
        if (this.D == null) {
            this.D = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.d, R.id.p5a);
        }
        View view = this.D;
        if (view == null || (c1700300uEr = this.G) == null) {
            return;
        }
        ActivityResultCaller activityResultCaller = this.videoItemParams.fragment;
        if (activityResultCaller instanceof InterfaceC2396681IlD) {
            Intrinsics.checkNotNull(activityResultCaller, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.adapter.IGetPlayBtnListener");
            viewTL = ((InterfaceC2396681IlD) activityResultCaller).TL();
        } else {
            viewTL = null;
        }
        if (this.I == null) {
            AbstractC2396691IlE abstractC2396691IlELIZJ = C2387591IRu.LIZJ(this.d, view, viewTL, X());
            this.I = abstractC2396691IlELIZJ;
            abstractC2396691IlELIZJ.LJII(this.videoItemParams);
        }
        AbstractC2396691IlE abstractC2396691IlE = this.I;
        if (abstractC2396691IlE != null) {
            abstractC2396691IlE.LIZIZ(c1700300uEr.LIZ, c1700300uEr.LIZIZ, c1700300uEr.LIZJ);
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
        this.B = true;
        this.A = false;
        this.f9978m = 0;
        this.n = 0;
        this.o = 0.0d;
        this.p = 0.0d;
        this.q = 0;
        AbstractC2396691IlE abstractC2396691IlE = this.e;
        if (abstractC2396691IlE != null) {
            abstractC2396691IlE.LJIIIIZZ();
        }
        AbstractC2396691IlE abstractC2396691IlE2 = this.f;
        if (abstractC2396691IlE2 != null) {
            abstractC2396691IlE2.LJIIIIZZ();
        }
        AbstractC2396691IlE abstractC2396691IlE3 = this.g;
        if (abstractC2396691IlE3 != null) {
            abstractC2396691IlE3.LJIIIIZZ();
        }
        this.v.LJIIIIZZ();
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
            AObjectS188S0100000_53 aObjectS188S0100000_53 = this.F;
            if (aObjectS188S0100000_53 != null && (anonymousClass1457 = this.E) != null && (mutableLiveData = anonymousClass1457.f) != null) {
                mutableLiveData.removeObserver(aObjectS188S0100000_53);
            }
            this.F = null;
            this.E = null;
            AbstractC2396691IlE abstractC2396691IlE4 = this.I;
            if (abstractC2396691IlE4 != null) {
                abstractC2396691IlE4.LJIIIIZZ();
            }
            this.I = null;
            this.G = null;
            this.H = null;
        }
    }

    public final void Z() {
        VideoScalingParams videoScalingParams;
        View viewTL;
        if (this.D == null) {
            this.D = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.d, R.id.p5a);
        }
        View view = this.D;
        if (view == null || (videoScalingParams = this.H) == null) {
            return;
        }
        ActivityResultCaller activityResultCaller = this.videoItemParams.fragment;
        if (activityResultCaller instanceof InterfaceC2396681IlD) {
            Intrinsics.checkNotNull(activityResultCaller, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.adapter.IGetPlayBtnListener");
            viewTL = ((InterfaceC2396681IlD) activityResultCaller).TL();
        } else {
            viewTL = null;
        }
        if (this.I == null) {
            AbstractC2396691IlE abstractC2396691IlELIZJ = C2387591IRu.LIZJ(this.d, view, viewTL, X());
            this.I = abstractC2396691IlELIZJ;
            abstractC2396691IlELIZJ.LJII(this.videoItemParams);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.d, R.id.ifd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        AbstractC2396691IlE abstractC2396691IlE = this.I;
        if (abstractC2396691IlE != null) {
            abstractC2396691IlE.f5041t = videoScalingParams;
            abstractC2396691IlE.LIZJ(videoScalingParams.getShowHeight(), videoScalingParams.LIZIZ, this.i, this.j, this.f9978m, this.n, this.o, this.p, this.q, videoScalingParams.LIZJ, view, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this.h, videoScalingParams.LJFF, videoScalingParams.LJI, videoScalingParams.LJII, videoScalingParams.LJIJ);
        }
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.1IjR] */
    public ViewScalingProxyPresenter(View mRootView) {
        Intrinsics.checkNotNullParameter(mRootView, "mRootView");
        this.d = mRootView;
        this.v = new C2396761IlL(mRootView);
        this.z = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(414));
        this.B = true;
        this.C = new Runnable() { // from class: X.1IjR
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.getClass();
                PhotosScaleService.INSTANCE.LJFF(false);
            }
        };
    }

    public static boolean c0(boolean z) {
        if (z) {
            C2396821IlR c2396821IlR = C2396821IlR.LIZIZ;
            if (c2396821IlR.LJIJI() && c2396821IlR.LJIIIZ()) {
                if (c2396821IlR.LJIILJJIL() || IPadMultiScreenDelegate.INSTANCE.LJIIJ(null)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v26, types: [T, android.view.View] */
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
        this.x = (C1655810t56) qContext2.vmOfFragment(C1655810t56.class, feedItemFragment);
        this.y = PhotosService.LIZIZ.getFeedSlidesPhotosVM(this.videoItemParams.feedItemFragment);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ActivityResultCaller activityResultCaller = this.videoItemParams.fragment;
        if (activityResultCaller instanceof InterfaceC2396681IlD) {
            Intrinsics.checkNotNull(activityResultCaller, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.adapter.IGetPlayBtnListener");
            objectRef.element = ((InterfaceC2396681IlD) activityResultCaller).TL();
        }
        feedItemFragmentVM.S4.observe(fragment, new Observer() { // from class: X.1IXr
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object it) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (!IPadCommonServiceDelegate.INSTANCE.isPad()) {
                    ViewScalingProxyPresenter viewScalingProxyPresenter = this.a;
                    viewScalingProxyPresenter.j = 0;
                    viewScalingProxyPresenter.i = 0;
                }
                ViewScalingProxyPresenter viewScalingProxyPresenter2 = this.a;
                viewScalingProxyPresenter2.getClass();
                viewScalingProxyPresenter2.f9978m = 0;
                viewScalingProxyPresenter2.n = 0;
                viewScalingProxyPresenter2.o = 0.0d;
                viewScalingProxyPresenter2.p = 0.0d;
                viewScalingProxyPresenter2.q = 0;
            }
        });
        feedItemFragmentVM.getDoAdaptation().observe(fragment, new Observer() { // from class: X.0jr2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ((Number) obj).intValue();
                if (IPadCommonServiceDelegate.INSTANCE.LIZIZ()) {
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "ViewScalingProxyPresenter$observeVM$2_onChanged");
                    final ViewScalingProxyPresenter viewScalingProxyPresenter = this.a;
                    transmitHandler.post(new Runnable() { // from class: X.1IlB
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C1700300uEr c1700300uEr;
                            VideoScalingParams videoScalingParams;
                            VideoItemParams videoItemParams;
                            InterfaceC1659530tB6 interfaceC1659530tB6;
                            String eventType;
                            AbstractC2396691IlE abstractC2396691IlE;
                            ViewScalingProxyPresenter viewScalingProxyPresenter2 = viewScalingProxyPresenter;
                            if ((viewScalingProxyPresenter2.e instanceof C2396751IlK) && (c1700300uEr = viewScalingProxyPresenter2.f9979t) != null && (videoScalingParams = viewScalingProxyPresenter2.u) != null) {
                                float f = c1700300uEr.LIZ;
                                float f2 = c1700300uEr.LIZIZ;
                                float showHeight = videoScalingParams.getShowHeight();
                                if (showHeight != 0.0f && (videoItemParams = viewScalingProxyPresenter2.videoItemParams) != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && interfaceC1659530tB6.getContextP() != null) {
                                    QContext qContext3 = viewScalingProxyPresenter2.getQContext();
                                    C1025120cfr c1025120cfr2 = viewScalingProxyPresenter2.videoItemParams.feedItemFragment;
                                    Intrinsics.checkNotNull(c1025120cfr2);
                                    FeedItemFragmentVM feedItemFragmentVM2 = (FeedItemFragmentVM) qContext3.vmOfFragment(FeedItemFragmentVM.class, c1025120cfr2);
                                    AbstractC2396691IlE abstractC2396691IlE2 = viewScalingProxyPresenter2.e;
                                    if (abstractC2396691IlE2 != null) {
                                        abstractC2396691IlE2.LIZ();
                                    }
                                    AbstractC2396691IlE abstractC2396691IlE3 = viewScalingProxyPresenter2.f;
                                    if (abstractC2396691IlE3 != null) {
                                        abstractC2396691IlE3.LIZ();
                                    }
                                    AbstractC2396691IlE abstractC2396691IlE4 = viewScalingProxyPresenter2.g;
                                    if (abstractC2396691IlE4 != null) {
                                        abstractC2396691IlE4.LIZ();
                                    }
                                    viewScalingProxyPresenter2.v.LIZ();
                                    AnonymousClass1454 anonymousClass1454 = AnonymousClass1454.LIZIZ;
                                    VideoItemParams videoItemParams2 = viewScalingProxyPresenter2.videoItemParams;
                                    if (videoItemParams2 != null) {
                                        eventType = videoItemParams2.getEventType();
                                    } else {
                                        eventType = null;
                                    }
                                    if (anonymousClass1454.LJIIJJI(viewScalingProxyPresenter2.h, eventType) && (abstractC2396691IlE = viewScalingProxyPresenter2.I) != null) {
                                        abstractC2396691IlE.LIZ();
                                    }
                                    MutableLiveData<C1700300uEr> mutableLiveData = feedItemFragmentVM2.c5;
                                    c1700300uEr.LIZ = f;
                                    c1700300uEr.LIZIZ = f2;
                                    mutableLiveData.setValue(c1700300uEr);
                                    MutableLiveData<VideoScalingParams> mutableLiveData2 = feedItemFragmentVM2.d5;
                                    videoScalingParams.LIZ = showHeight;
                                    mutableLiveData2.setValue(videoScalingParams);
                                }
                            }
                        }
                    });
                }
            }
        });
        feedItemFragmentVM.c5.observe(fragment, new com.ss.android.ugc.aweme.compat.nullable.Observer() { // from class: X.1IlA
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FragmentActivity fragmentActivity;
                VideoItemParams videoItemParams;
                C1318760kJT c1318760kJT;
                C1700300uEr c1700300uEr = (C1700300uEr) obj;
                ViewScalingProxyPresenter viewScalingProxyPresenter = this.a;
                viewScalingProxyPresenter.f9979t = c1700300uEr;
                Intrinsics.checkNotNull(c1700300uEr);
                String eventType = null;
                if (DetailPagePanelConfig.LIZIZ() && !c1700300uEr.LJ && (videoItemParams = viewScalingProxyPresenter.videoItemParams) != null && (c1318760kJT = videoItemParams.mDataCenter) != null && Intrinsics.areEqual(c1318760kJT.get("dpp_show", Boolean.FALSE), Boolean.TRUE)) {
                    return;
                }
                if (IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
                    IPadMultiScreenDelegate iPadMultiScreenDelegate = IPadMultiScreenDelegate.INSTANCE;
                    Context context = QPresenterKt.getContext(viewScalingProxyPresenter);
                    if (context instanceof FragmentActivity) {
                        fragmentActivity = (FragmentActivity) context;
                    } else {
                        fragmentActivity = null;
                    }
                    if (iPadMultiScreenDelegate.isMultiSplitScreenOpen(fragmentActivity)) {
                        C2396821IlR c2396821IlR = C2396821IlR.LIZIZ;
                        if (!c2396821IlR.LJIJI() && c2396821IlR.LJIILJJIL()) {
                            return;
                        }
                    }
                }
                if (ViewScalingProxyPresenter.c0(c1700300uEr.LJFF) || ((c1700300uEr.LJFF && C2396821IlR.LIZIZ.LJJ()) || ((c1700300uEr.LJ && C2396821IlR.LIZIZ.LJIJI()) || !IPadCommonServiceDelegate.INSTANCE.isPad()))) {
                    View viewB0 = this.a.b0(PhotoScaleScene.COMMENT);
                    if (viewB0 != null) {
                        ViewScalingProxyPresenter viewScalingProxyPresenter2 = this.a;
                        Ref.ObjectRef<View> objectRef2 = objectRef;
                        if (viewScalingProxyPresenter2.e == null || viewScalingProxyPresenter2.f == null) {
                            viewScalingProxyPresenter2.e = C2387591IRu.LIZJ(viewScalingProxyPresenter2.d, viewB0, objectRef2.element, viewScalingProxyPresenter2.X());
                            viewScalingProxyPresenter2.f = C2387591IRu.LIZJ(viewScalingProxyPresenter2.d, viewB0, objectRef2.element, viewScalingProxyPresenter2.X());
                            AbstractC2396691IlE abstractC2396691IlE = viewScalingProxyPresenter2.e;
                            if (abstractC2396691IlE != null) {
                                abstractC2396691IlE.LJII(viewScalingProxyPresenter2.videoItemParams);
                            }
                            AbstractC2396691IlE abstractC2396691IlE2 = viewScalingProxyPresenter2.f;
                            if (abstractC2396691IlE2 != null) {
                                abstractC2396691IlE2.LJII(viewScalingProxyPresenter2.videoItemParams);
                            }
                        }
                        if (viewScalingProxyPresenter2.g == null) {
                            AbstractC2396691IlE abstractC2396691IlELIZJ = C2387591IRu.LIZJ(viewScalingProxyPresenter2.d, viewB0, objectRef2.element, viewScalingProxyPresenter2.X());
                            viewScalingProxyPresenter2.g = abstractC2396691IlELIZJ;
                            abstractC2396691IlELIZJ.LJII(viewScalingProxyPresenter2.videoItemParams);
                        }
                    }
                    AnonymousClass1454 anonymousClass1454 = AnonymousClass1454.LIZIZ;
                    VideoItemParams videoItemParams2 = this.a.videoItemParams;
                    if (videoItemParams2 != null) {
                        eventType = videoItemParams2.getEventType();
                    }
                    if (anonymousClass1454.LJIIJJI(this.a.h, eventType)) {
                        ViewScalingProxyPresenter viewScalingProxyPresenter3 = this.a;
                        if (viewScalingProxyPresenter3.e != null) {
                            viewScalingProxyPresenter3.G = c1700300uEr;
                            viewScalingProxyPresenter3.a0();
                        }
                    }
                    AbstractC2396691IlE abstractC2396691IlE3 = this.a.e;
                    if (abstractC2396691IlE3 != null) {
                        abstractC2396691IlE3.LIZIZ(c1700300uEr.LIZ, c1700300uEr.LIZIZ, c1700300uEr.LIZJ);
                    }
                    AbstractC2396691IlE abstractC2396691IlE4 = this.a.f;
                    if (abstractC2396691IlE4 != null) {
                        abstractC2396691IlE4.LIZIZ(c1700300uEr.LIZ, c1700300uEr.LIZIZ, c1700300uEr.LIZJ);
                    }
                    AbstractC2396691IlE abstractC2396691IlE5 = this.a.g;
                    if (abstractC2396691IlE5 != null) {
                        abstractC2396691IlE5.LIZIZ(c1700300uEr.LIZ, c1700300uEr.LIZIZ, c1700300uEr.LIZJ);
                    }
                    this.a.v.LIZIZ(c1700300uEr.LIZ, c1700300uEr.LIZIZ, c1700300uEr.LIZJ);
                }
            }
        });
        feedItemFragmentVM.d5.observe(fragment, new AObjectS100S0200000_53(this, objectRef, 2));
        feedItemFragmentVM.e.observe(fragment, new AObjectS188S0100000_53(this, 3));
        feedItemFragmentVM.C3.observe(fragment, new C514110JzC(new ALambdaS912S0100000_28(this, 118)));
        feedItemFragmentVM.G5.observe(fragment, new AObserverS258S0100000_28(this, 10));
        C1025120cfr c1025120cfr2 = this.videoItemParams.feedItemFragment;
        if (c1025120cfr2 != null && c1025120cfr2.getActivity() != null && (c1655810t56 = this.x) != null && (qArchLiveData = c1655810t56.s) != null) {
            qArchLiveData.observe(fragment, new AObjectS188S0100000_53(this, 4));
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
        this.f9978m = 0;
        this.n = 0;
        this.o = 0.0d;
        this.p = 0.0d;
        this.q = 0;
        this.h = videoItemParams.getAweme();
        if (!AggregatedPlayerRefactorExperiment.LJ(this.videoItemParams)) {
            if (!this.videoItemParams.LJJJLL() && !this.videoItemParams.LJJJLIIL()) {
                this.r = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.d, R.id.cover);
                this.s = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.d, R.id.ii5);
            } else {
                VideoItemParams videoItemParams2 = this.videoItemParams;
                if (videoItemParams2 == null || (baseFeedPlayerView = videoItemParams2.mBaseFeedPlayerView) == null || (iFeedViewHolderLIZJ = baseFeedPlayerView.LIZJ()) == null || (feedUGView = iFeedViewHolderLIZJ.getFeedUGView()) == null || (rootView = feedUGView.getRootView()) == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.cover)) == null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.d, R.id.cover);
                }
                this.r = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                AbstractC2396691IlE abstractC2396691IlE = this.e;
                if (abstractC2396691IlE != null) {
                    abstractC2396691IlE.LJII(this.videoItemParams);
                }
                AbstractC2396691IlE abstractC2396691IlE2 = this.f;
                if (abstractC2396691IlE2 != null) {
                    abstractC2396691IlE2.LJII(this.videoItemParams);
                }
                AbstractC2396691IlE abstractC2396691IlE3 = this.g;
                if (abstractC2396691IlE3 != null) {
                    abstractC2396691IlE3.LJII(this.videoItemParams);
                }
            }
        } else {
            C1972207hF c1972207hFFeedCoverViewProxy = this.videoItemParams.mFeedContext.feedCoverViewProxy();
            Aweme aweme = this.videoItemParams.getAweme();
            Intrinsics.checkNotNullExpressionValue(aweme, "getAweme(...)");
            this.r = c1972207hFFeedCoverViewProxy.LIZ(aweme);
        }
        this.v.LJII(this.videoItemParams);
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
            this.E = anonymousClass1457;
            if (this.F == null) {
                this.F = new AObjectS188S0100000_53(this, 5);
            }
            AObjectS188S0100000_53 aObjectS188S0100000_53 = this.F;
            if (aObjectS188S0100000_53 != null && anonymousClass1457 != null && (mutableLiveData = anonymousClass1457.f) != null) {
                mutableLiveData.observe(getQContext().lifecycleOwner(), aObjectS188S0100000_53);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View b0(com.bytedance.ies.ugc.aweme.photos.annotation.PhotoScaleScene r9) {
        /*
            Method dump skipped, instructions count: 301
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.videoscaling.ViewScalingProxyPresenter.b0(com.bytedance.ies.ugc.aweme.photos.annotation.PhotoScaleScene):android.view.View");
    }

    public final void Y(View view, PhotoScaleScene photoScaleScene) {
        Video video;
        int i;
        int i2;
        Aweme aweme = this.h;
        if (aweme != null && (video = aweme.getVideo()) != null) {
            boolean zLJJJIL = C21629519e6.LJJJIL(this.h);
            boolean zLJIIJ = PhotosScaleService.INSTANCE.LJIIJ(photoScaleScene);
            int width = view.getWidth();
            int height = view.getHeight();
            if (zLJJJIL && zLJIIJ && width > 0 && height > 0) {
                int i3 = this.k;
                if (i3 != 0) {
                    width = i3;
                } else {
                    this.k = width;
                }
                this.i = width;
                int i4 = this.l;
                if (i4 != 0) {
                    height = i4;
                } else {
                    this.l = height;
                }
                this.j = height;
                return;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null && (i = layoutParams.width) > 0 && (i2 = layoutParams.height) > 0) {
                this.i = i;
                this.j = i2;
            } else if (video.getWidth() > 0 && video.getHeight() > 0) {
                this.i = video.getWidth();
                this.j = video.getHeight();
            } else if (view.getMeasuredWidth() > 0 && view.getMeasuredHeight() > 0) {
                this.i = view.getMeasuredWidth();
                this.j = view.getMeasuredHeight();
            }
            this.q = view.getTop();
            if (!zLJJJIL) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("set photo scale error:mOriginVideoWidth");
            sb.append(this.i);
            sb.append(",mOriginVideoHeight:");
            sb.append(this.j);
            EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb));
        }
    }
}
