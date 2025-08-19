package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.player;

import X.AnonymousClass0189;
import X.C1653040t0d;
import X.C1654600t39;
import X.C1670630tT0;
import X.C1971407h7;
import X.C20279914Gs;
import X.C21629519e6;
import X.C514100JzB;
import X.C818150VwQ;
import X.C942800aX5;
import X.InterfaceC1652660t01;
import X.InterfaceC1659530tB6;
import X.InterfaceC20176913qO;
import X.InterfaceC685402fB;
import Y.AObjectS170S0100000_33;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.experiment.VideoSurfaceStackTraceExp;
import com.ss.android.ugc.aweme.experiment.ViewLeakFixV3;
import com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.experiment.AggregatedPlayerRefactorExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams;
import com.ss.android.ugc.aweme.feed.model.OcrLocation;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.player.FeedPlayerPresenter;
import com.ss.android.ugc.aweme.feed.plato.core.FeedViewPagerContext;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.pad_api.experiment.PadFeedAllScreenExperiment;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder;
import com.ss.android.ugc.aweme.player.base.SimplePlayerViewHolder;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedPlayerPresenter extends C818150VwQ {
    public FrameLayout a;
    public VideoViewHolderProducerParams b;
    public Aweme c;
    public IFeedViewHolder d;
    public BaseFeedPlayerView e;
    public boolean f;
    public BaseFeedPageParams g;
    public final TransmitHandler h;
    public final C942800aX5 i;
    public final C1653040t0d j;
    public FeedItemFragmentVM k;

    public final IFeedViewHolder V() {
        IFeedViewHolder iFeedViewHolder = this.d;
        if (iFeedViewHolder != null) {
            return iFeedViewHolder;
        }
        Intrinsics.throwUninitializedPropertyAccessException("iFeedViewHolder");
        return null;
    }

    public final VideoViewHolderProducerParams W() {
        VideoViewHolderProducerParams videoViewHolderProducerParams = this.b;
        if (videoViewHolderProducerParams != null) {
            return videoViewHolderProducerParams;
        }
        Intrinsics.throwUninitializedPropertyAccessException("params");
        return null;
    }

    public final Aweme getAweme() {
        Aweme aweme = this.c;
        if (aweme != null) {
            return aweme;
        }
        Intrinsics.throwUninitializedPropertyAccessException("aweme");
        return null;
    }

    @Override // X.C818150VwQ
    public final void unBindSafe() {
        super.unBindSafe();
        QmiHandler.removeCallbacksAndMessages2(this.h, null);
        X();
    }

    public final void T() {
        BaseFeedPlayerView baseFeedPlayerView = this.e;
        Intrinsics.checkNotNull(baseFeedPlayerView);
        baseFeedPlayerView.LIZ(this.i);
        if (InterfaceC685402fB.LIZ > 0 && AnonymousClass0189.LIZ) {
            BaseFeedPlayerView baseFeedPlayerView2 = this.e;
            Intrinsics.checkNotNull(baseFeedPlayerView2);
            baseFeedPlayerView2.LIZ(this.j);
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0aX5] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0t0d] */
    public FeedPlayerPresenter() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "FeedPlayerPresenter_<init>_mHandler");
        this.h = transmitHandler;
        this.i = new InterfaceC20176913qO() { // from class: X.0aX5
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
                FeedPlayerPresenter feedPlayerPresenter = this.a;
                if (!feedPlayerPresenter.f) {
                    return;
                }
                feedPlayerPresenter.f = false;
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
                onSurfaceDestroyed();
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceAvailable(int i, int i2) {
                FragmentActivity fragmentActivity;
                BaseFeedPlayerView baseFeedPlayerView;
                FeedItemFragmentVM feedVM;
                MutableLiveData<Boolean> mutableLiveData;
                FeedPlayerPresenter feedPlayerPresenter = this.a;
                feedPlayerPresenter.f = true;
                boolean zAreEqual = false;
                if (feedPlayerPresenter.W().LIZ.getContext() instanceof InterfaceC942810aX6) {
                    Object context = this.a.W().LIZ.getContext();
                    Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.bytedance.ies.ugc.aweme.commercialize.splash.view.ISplashContainer");
                    ((InterfaceC942810aX6) context).g1();
                } else {
                    IPadMultiScreenDelegate iPadMultiScreenDelegate = IPadMultiScreenDelegate.INSTANCE;
                    Context context2 = this.a.W().LIZ.getContext();
                    BaseFeedPageParams baseFeedPageParams = null;
                    if (context2 instanceof FragmentActivity) {
                        fragmentActivity = (FragmentActivity) context2;
                    } else {
                        fragmentActivity = null;
                    }
                    if (!iPadMultiScreenDelegate.LIZIZ(fragmentActivity)) {
                        BaseFeedPageParams baseFeedPageParams2 = this.a.g;
                        if (baseFeedPageParams2 != null) {
                            baseFeedPageParams = baseFeedPageParams2;
                        } else {
                            Intrinsics.throwUninitializedPropertyAccessException("mBaseFeedPageParams");
                        }
                        C20123413hl.LJII(baseFeedPageParams.LIZIZ());
                        this.a.V().postEvent(0);
                        if (this.a.V() instanceof BaseFeedVideoViewHolder) {
                            IFeedViewHolder iFeedViewHolderV = this.a.V();
                            Intrinsics.checkNotNull(iFeedViewHolderV, "null cannot be cast to non-null type com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder");
                            if (((BaseFeedViewHolder) iFeedViewHolderV).getFeedVM() != null) {
                                IFeedViewHolder iFeedViewHolderV2 = this.a.V();
                                Intrinsics.checkNotNull(iFeedViewHolderV2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder");
                                ((BaseFeedViewHolder) iFeedViewHolderV2).getFeedVM().y5.postValue(1);
                            }
                        }
                    }
                }
                if (((this.a.V() instanceof BaseFeedVideoViewHolder) || (this.a.V() instanceof SimplePlayerViewHolder)) && (baseFeedPlayerView = this.a.e) != null && baseFeedPlayerView.LJIIL()) {
                    IFeedViewHolder iFeedViewHolderV3 = this.a.V();
                    if (iFeedViewHolderV3 != null && (feedVM = iFeedViewHolderV3.getFeedVM()) != null && (mutableLiveData = feedVM.e6) != null) {
                        zAreEqual = Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE);
                    }
                    BaseFeedPlayerView baseFeedPlayerView2 = this.a.e;
                    if (baseFeedPlayerView2 != null) {
                        baseFeedPlayerView2.onSelected(zAreEqual);
                    }
                    if (C171300eS.LIZ && !zAreEqual && Build.VERSION.SDK_INT >= 33 && !PlayerSettingCenter.isSurfaceViewEnableNewScrolling()) {
                        CrashlyticsWrapper.log(3, "SurfaceView", "FeedPlayerPresenter.onSurfaceAvailable, check if unselected surface view is in screen in 50ms");
                        TransmitHandler transmitHandler2 = new TransmitHandler();
                        QmiHandler.setName2(transmitHandler2, "FeedPlayerPresenter$videoSurfaceLifecycleListener$1_onSurfaceAvailable");
                        final FeedPlayerPresenter feedPlayerPresenter2 = this.a;
                        transmitHandler2.postDelayed(new Runnable() { // from class: X.0aAV
                            public CallbackRunnable _d_p;

                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.lang.Runnable
                            public final void run() {
                                FeedPlayerPresenter feedPlayerPresenter3 = feedPlayerPresenter2;
                                BaseFeedPlayerView baseFeedPlayerView3 = feedPlayerPresenter3.e;
                                Context context3 = feedPlayerPresenter3.V().getContext();
                                FeedItemFragmentVM feedVM2 = feedPlayerPresenter2.V().getFeedVM();
                                View videoView = baseFeedPlayerView3.getVideoView();
                                if (videoView != 0 && feedVM2 != null) {
                                    Rect rectLIZIZ = C928780aAT.LIZIZ(videoView);
                                    if ((feedVM2.e6.getValue() == null || !feedVM2.e6.getValue().booleanValue()) && rectLIZIZ != null) {
                                        if (rectLIZIZ.isEmpty() || rectLIZIZ.centerX() < ScreenUtils.getScreenWidth(context3)) {
                                            if (((Boolean) VideoSurfaceStackTraceExp.LIZ.getValue()).booleanValue()) {
                                                if (videoView instanceof InterfaceC1670780tTF) {
                                                    ((InterfaceC1670780tTF) videoView).Nd(4, "IDyLogVideoView13");
                                                    return;
                                                } else {
                                                    videoView.setVisibility(4);
                                                    return;
                                                }
                                            }
                                            videoView.setVisibility(4);
                                        }
                                    }
                                }
                            }
                        }, C206000k3.LIZ);
                    }
                }
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
                onSurfaceAvailable(i, i2);
            }
        };
        this.j = new InterfaceC20176913qO() { // from class: X.0t0d
            @Override // X.InterfaceC20176913qO
            public final void onSurfaceAvailable(int i, int i2) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
            }

            @Override // X.InterfaceC20176913qO
            public final /* synthetic */ void onSurfaceTextureSizeChanged(int i, int i2) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceDestroyed() {
                C662302bS.LIZ();
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureUpdated(SurfaceTexture surface) {
                Intrinsics.checkNotNullParameter(surface, "surface");
                C662302bS.LIZIZ();
                C832690Wem c832690Wem = C832690Wem.LIZ;
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
                C662302bS.LIZ();
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureUpdated(InterfaceC20093313cu interfaceC20093313cu, SurfaceTexture surfaceTexture) {
                onSurfaceTextureUpdated(surfaceTexture);
            }
        };
    }

    public final void U() {
        BaseFeedPageParams baseFeedPageParams = W().LJI;
        Intrinsics.checkNotNullParameter(baseFeedPageParams, "<set-?>");
        this.g = baseFeedPageParams;
        FrameLayout frameLayout = null;
        if (V() instanceof VideoViewHolder) {
            C1654600t39 c1654600t39 = C1654600t39.LIZ;
            FrameLayout frameLayout2 = this.a;
            if (frameLayout2 != null) {
                frameLayout = frameLayout2;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("videoContainer");
            }
            VideoViewHolderProducerParams videoViewHolderProducerParamsW = W();
            C942800aX5 c942800aX5 = this.i;
            IFeedViewHolder iFeedViewHolderV = V();
            Intrinsics.checkNotNull(iFeedViewHolderV, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder");
            c1654600t39.getClass();
            this.e = C1654600t39.LIZ(frameLayout, (VideoViewHolder) iFeedViewHolderV, videoViewHolderProducerParamsW, c942800aX5);
            return;
        }
        C1654600t39 c1654600t392 = C1654600t39.LIZ;
        FrameLayout frameLayout3 = this.a;
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoContainer");
            frameLayout3 = null;
        }
        VideoViewHolderProducerParams videoViewHolderProducerParamsW2 = W();
        C942800aX5 c942800aX52 = this.i;
        c1654600t392.getClass();
        this.e = C1654600t39.LIZ(frameLayout3, null, videoViewHolderProducerParamsW2, c942800aX52);
    }

    public final void X() {
        ViewGroup.LayoutParams layoutParams;
        boolean z;
        View videoView;
        View videoView2;
        if (AggregatedPlayerRefactorExperiment.LJ(this.videoItemParams)) {
            return;
        }
        if ((this.videoItemParams.LJJJLIIL() || this.videoItemParams.LJJJLL()) && C21629519e6.LJJLIIIJLJLI(this.videoItemParams.LJJJJI())) {
            C1670630tT0 c1670630tT0 = C1670630tT0.LIZ;
            Aweme aweme = this.videoItemParams.getAweme();
            c1670630tT0.getClass();
            if (C1670630tT0.LIZJ(aweme)) {
                return;
            }
            BaseFeedPlayerView baseFeedPlayerView = this.e;
            if (baseFeedPlayerView != null && (videoView2 = baseFeedPlayerView.getVideoView()) != null) {
                layoutParams = videoView2.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if (layoutParams instanceof FrameLayout.LayoutParams) {
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                if (layoutParams2.gravity != 17) {
                    layoutParams2.gravity = 17;
                    z = true;
                } else {
                    z = false;
                }
                if (layoutParams2.topMargin != 0) {
                    layoutParams2.topMargin = 0;
                    z = true;
                }
                if (layoutParams2.bottomMargin != 0) {
                    layoutParams2.bottomMargin = 0;
                } else if (!z) {
                    return;
                }
                BaseFeedPlayerView baseFeedPlayerView2 = this.e;
                if (baseFeedPlayerView2 != null && (videoView = baseFeedPlayerView2.getVideoView()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(videoView, layoutParams);
                }
            }
        }
    }

    public final void Y() {
        int height;
        int width;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        C1971407h7 c1971407h7FeedPlayerViewProxy;
        View viewLIZ;
        QContext qContext;
        Context context;
        VideoItemParams videoItemParams;
        C20279914Gs c20279914Gs;
        String strLIZIZ;
        View videoView;
        IFeedViewHolder iFeedViewHolderLJIIJJI;
        IFeedPlayerView feedPlayerView;
        View videoView2;
        InterfaceC1659530tB6 interfaceC1659530tB62;
        FeedViewPagerContext feedViewPagerContext;
        BaseFeedVideoViewHolder baseFeedVideoViewHolder;
        List<InterfaceC1652660t01> listLJIJJLI;
        View videoView3;
        IFeedViewHolder currentViewHolderP = this.videoItemParams.mFeedContext.getCurrentViewHolderP();
        OcrLocation ocrLocation = null;
        BaseFeedPageParams baseFeedPageParams = null;
        BaseFeedPageParams baseFeedPageParams2 = null;
        if ((currentViewHolderP instanceof BaseFeedVideoViewHolder) && (baseFeedVideoViewHolder = (BaseFeedVideoViewHolder) currentViewHolderP) != null && (listLJIJJLI = baseFeedVideoViewHolder.LJIJJLI()) != null && (!(listLJIJJLI instanceof Collection) || !listLJIJJLI.isEmpty())) {
            for (InterfaceC1652660t01 interfaceC1652660t01 : listLJIJJLI) {
                BaseFeedPlayerView baseFeedPlayerView = this.e;
                if (baseFeedPlayerView != null) {
                    videoView3 = baseFeedPlayerView.getVideoView();
                } else {
                    videoView3 = null;
                }
                if (interfaceC1652660t01.LJIJJLI(videoView3)) {
                    return;
                }
            }
        }
        VideoViewHolderProducerParams videoViewHolderProducerParamsW = W();
        if (videoViewHolderProducerParamsW != null && (interfaceC1659530tB62 = videoViewHolderProducerParamsW.LIZLLL) != null && (feedViewPagerContext = interfaceC1659530tB62.feedViewPagerContext()) != null && feedViewPagerContext.LJFF() != null) {
            VerticalViewPager verticalViewPagerLJFF = W().LIZLLL.feedViewPagerContext().LJFF();
            Intrinsics.checkNotNull(verticalViewPagerLJFF);
            height = verticalViewPagerLJFF.getHeight();
            VerticalViewPager verticalViewPagerLJFF2 = W().LIZLLL.feedViewPagerContext().LJFF();
            Intrinsics.checkNotNull(verticalViewPagerLJFF2);
            width = verticalViewPagerLJFF2.getWidth();
        } else {
            height = -1;
            width = -1;
        }
        if (!AggregatedPlayerRefactorExperiment.LJ(this.videoItemParams)) {
            if (this.videoItemParams.LJJJLL()) {
                BaseFeedPlayerView baseFeedPlayerView2 = this.e;
                if (baseFeedPlayerView2 != null && (iFeedViewHolderLJIIJJI = baseFeedPlayerView2.LJIIJJI(getAweme().getAid())) != null && (feedPlayerView = iFeedViewHolderLJIIJJI.getFeedPlayerView()) != null && (videoView2 = feedPlayerView.getVideoView()) != null) {
                    C20279914Gs c20279914Gs2 = this.videoItemParams.mFeedAllScreenHelper;
                    Context context2 = getQContext().context();
                    Aweme aweme = getAweme();
                    OcrLocation ocrLocation2 = getAweme().getOcrLocation();
                    BaseFeedPageParams baseFeedPageParams3 = this.g;
                    if (baseFeedPageParams3 != null) {
                        baseFeedPageParams = baseFeedPageParams3;
                    } else {
                        Intrinsics.throwUninitializedPropertyAccessException("mBaseFeedPageParams");
                    }
                    c20279914Gs2.LJIILIIL(context2, aweme, videoView2, null, ocrLocation2, height, width, baseFeedPageParams.LIZIZ());
                    return;
                }
                return;
            }
            C20279914Gs c20279914Gs3 = this.videoItemParams.mFeedAllScreenHelper;
            Context context3 = getQContext().context();
            Aweme aweme2 = getAweme();
            BaseFeedPlayerView baseFeedPlayerView3 = this.e;
            if (baseFeedPlayerView3 != null) {
                videoView = baseFeedPlayerView3.getVideoView();
            } else {
                videoView = null;
            }
            OcrLocation ocrLocation3 = getAweme().getOcrLocation();
            BaseFeedPageParams baseFeedPageParams4 = this.g;
            if (baseFeedPageParams4 != null) {
                baseFeedPageParams2 = baseFeedPageParams4;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("mBaseFeedPageParams");
            }
            c20279914Gs3.LJIILIIL(context3, aweme2, videoView, null, ocrLocation3, height, width, baseFeedPageParams2.LIZIZ());
            return;
        }
        VideoItemParams videoItemParams2 = this.videoItemParams;
        if (videoItemParams2 == null || (interfaceC1659530tB6 = videoItemParams2.mFeedContext) == null || (c1971407h7FeedPlayerViewProxy = interfaceC1659530tB6.feedPlayerViewProxy()) == null || (viewLIZ = c1971407h7FeedPlayerViewProxy.LIZ(getAweme())) == null || (qContext = getQContext()) == null || (context = qContext.context()) == null || (videoItemParams = this.videoItemParams) == null || (c20279914Gs = videoItemParams.mFeedAllScreenHelper) == null) {
            return;
        }
        Aweme aweme3 = getAweme();
        Aweme aweme4 = getAweme();
        if (aweme4 != null) {
            ocrLocation = aweme4.getOcrLocation();
        }
        BaseFeedPageParams baseFeedPageParams5 = this.g;
        if (baseFeedPageParams5 != null) {
            strLIZIZ = baseFeedPageParams5.LIZIZ();
            if (strLIZIZ == null) {
            }
            c20279914Gs.LJIILIIL(context, aweme3, viewLIZ, null, ocrLocation, height, width, strLIZIZ);
        }
        Intrinsics.throwUninitializedPropertyAccessException("mBaseFeedPageParams");
        strLIZIZ = "";
        c20279914Gs.LJIILIIL(context, aweme3, viewLIZ, null, ocrLocation, height, width, strLIZIZ);
    }

    @Override // X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        super.onBindSafe(qModel);
        if (!(qModel instanceof VideoItemParams)) {
            return;
        }
        Aweme aweme = ((VideoItemParams) qModel).getAweme();
        Intrinsics.checkNotNullExpressionValue(aweme, "getAweme(...)");
        this.c = aweme;
        X();
    }

    @Override // X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        LifecycleOwner lifecycleOwner;
        MutableLiveData<Boolean> mutableLiveDataYk1;
        FeedItemFragmentVM feedItemFragmentVM;
        QLiveData<Rect> qLiveData;
        QLiveData<Integer> qLiveData2;
        super.observeVM(fragment);
        if (fragment == null) {
            return;
        }
        this.k = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment);
        if (ViewLeakFixV3.LIZ()) {
            lifecycleOwner = fragment;
        } else {
            lifecycleOwner = getQContext().lifecycleOwner();
        }
        FeedItemFragmentVM feedItemFragmentVM2 = this.k;
        if (feedItemFragmentVM2 != null && (qLiveData2 = feedItemFragmentVM2.q5) != null) {
            qLiveData2.observe(lifecycleOwner, new Observer() { // from class: X.0t14
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    QLiveData<Integer> doAdaptation;
                    this.a.Y();
                    FeedItemFragmentVM feedItemFragmentVM3 = this.a.k;
                    if (feedItemFragmentVM3 != null && (doAdaptation = feedItemFragmentVM3.getDoAdaptation()) != null) {
                        doAdaptation.postValue(1);
                    }
                }
            });
        }
        if (PadFeedAllScreenExperiment.LIZ() && (feedItemFragmentVM = this.k) != null && (qLiveData = feedItemFragmentVM.C6) != null) {
            qLiveData.observe(fragment, new AObjectS170S0100000_33(this, 201), true);
        }
        FeedItemFragmentVM feedItemFragmentVM3 = this.k;
        if (feedItemFragmentVM3 != null && (mutableLiveDataYk1 = feedItemFragmentVM3.Yk1()) != null) {
            mutableLiveDataYk1.observe(fragment, new C514100JzB(new ALambdaS917S0100000_33(this, 285)));
        }
    }
}
