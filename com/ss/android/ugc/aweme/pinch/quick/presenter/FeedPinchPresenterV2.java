package com.ss.android.ugc.aweme.pinch.quick.presenter;

import X.AbstractC1655980t5N;
import X.AnonymousClass1454;
import X.AnonymousClass1457;
import X.C1025120cfr;
import X.C1353070lCo;
import X.C1655760t51;
import X.C1655810t56;
import X.C1656390t62;
import X.C1657820t8L;
import X.C1658270t94;
import X.C1658280t95;
import X.C1658430t9K;
import X.C1658830t9y;
import X.C1H12;
import X.C1ISK;
import X.C21629519e6;
import X.C781140Udp;
import X.C791502wI;
import X.C818380Vwn;
import X.InterfaceC1072160dtj;
import X.InterfaceC1657860t8P;
import X.InterfaceC1658320t99;
import X.InterfaceC1658360t9D;
import X.InterfaceC1658650t9g;
import X.InterfaceC1659530tB6;
import X.InterfaceC1665970tLU;
import X.InterfaceC2195308c8;
import X.RunnableC1656000t5P;
import Y.AObjectS134S0300000_33;
import Y.AObjectS166S0100000_29;
import Y.AObjectS170S0100000_33;
import Y.AObserverS259S0100000_29;
import Y.ATListenerS639S0100000_33;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.horizon.base.IHorizonContext;
import com.bytedance.android.horizon.view.HandyViewPager;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosScaleService;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.ies.ugc.aweme.photos.ui.scale.assemble.AssembleScaleView;
import com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.familiar.feed.api.pinch.context.IImageContext;
import com.ss.android.ugc.aweme.familiar.feed.api.pinch.model.PinchDetailFeedParam;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.experiment.AggregatedPlayerRefactorExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.interestselection.MonitorScrollFrameLayout;
import com.ss.android.ugc.aweme.feed.plato.core.FeedViewPagerContext;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.play.QPlayVM;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView;
import com.ss.android.ugc.aweme.feed.widget.VideoPinchViewContainer;
import com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JXPadCleanModeExp;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.mute.api.IMuteModeService;
import com.ss.android.ugc.aweme.mute.api.MuteModeService;
import com.ss.android.ugc.aweme.pinch.quick.presenter.FeedPinchPresenterV2;
import com.ss.android.ugc.aweme.pinch.util.VideoPinchUtil;
import com.ss.android.ugc.aweme.player.base.IFeedPlayerAbility;
import com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesContext;
import com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesPhotosView;
import com.ss.android.ugc.aweme.utils.FamiliarFeedCommonExtensionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS558S0200000_33;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class FeedPinchPresenterV2 extends C818380Vwn {
    public C1658270t94 B;

    /* renamed from: m, reason: collision with root package name */
    public final View f11576m;
    public InterfaceC1657860t8P n;
    public IPinchViewModel o;
    public InterfaceC1658360t9D p;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f11577t;
    public boolean u;
    public boolean v;
    public AnonymousClass1457 x;
    public AObjectS170S0100000_33 y;
    public Boolean z;
    public final VideoPinchUtil q = new VideoPinchUtil();
    public boolean r = true;
    public final FeedPinchPresenterV2$mSlidesPinchCallback$1 w = new InterfaceC1072160dtj() { // from class: com.ss.android.ugc.aweme.pinch.quick.presenter.FeedPinchPresenterV2$mSlidesPinchCallback$1
        @Override // X.InterfaceC1072160dtj
        public final int LIZJ() {
            VideoItemParams videoItemParams = this.LIZ.d;
            if (videoItemParams != null) {
                return videoItemParams.LJI();
            }
            return -1;
        }

        @Override // X.InterfaceC1072160dtj
        public final boolean LIZLLL() {
            VideoItemParams videoItemParams = this.LIZ.d;
            if (videoItemParams != null) {
                return videoItemParams.LJJJLL();
            }
            return false;
        }

        /* JADX WARN: Removed duplicated region for block: B:41:0x0099  */
        @Override // X.InterfaceC1072160dtj
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void LIZ() {
            /*
                r8 = this;
                com.ss.android.ugc.aweme.pinch.quick.presenter.FeedPinchPresenterV2 r0 = r8.LIZ
                androidx.fragment.app.Fragment r0 = r0.c
                if (r0 == 0) goto L53
                androidx.fragment.app.FragmentActivity r3 = r0.getActivity()
                if (r3 == 0) goto L53
                com.ss.android.ugc.aweme.pinch.quick.presenter.FeedPinchPresenterV2 r1 = r8.LIZ
                com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r1.d
                boolean r0 = com.ss.android.ugc.aweme.feed.experiment.AggregatedPlayerRefactorExperiment.LJ(r0)
                r4 = 0
                if (r0 == 0) goto L54
                X.0t56 r0 = r1.f
                if (r0 == 0) goto L99
                X.0t56 r0 = r0.Yk1()
                com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<java.lang.Integer> r0 = r0.z
                if (r0 == 0) goto L99
                java.lang.Object r0 = r0.getValue()
                java.lang.Integer r0 = (java.lang.Integer) r0
                if (r0 == 0) goto L99
                int r6 = r0.intValue()
            L2f:
                com.ss.android.ugc.aweme.feed.atlas.PhotoSaveBottomPanel r2 = new com.ss.android.ugc.aweme.feed.atlas.PhotoSaveBottomPanel
                com.ss.android.ugc.aweme.feed.model.Aweme r5 = r1.j
                java.lang.String r7 = "pinch_view"
                r2.<init>(r3, r4, r5, r6, r7)
                java.lang.String r0 = r1.h
                r2.setEnterFrom(r0)
                r0 = 696(0x2b8, float:9.75E-43)
                kotlin.jvm.internal.AFLambdaS331S0000000_33 r1 = kotlin.jvm.internal.AFLambdaS331S0000000_33.get$arr$(r0)
                kotlin.jvm.internal.AFLambdaS331S0000000_33 r1 = (kotlin.jvm.internal.AFLambdaS331S0000000_33) r1
                r0 = 697(0x2b9, float:9.77E-43)
                kotlin.jvm.internal.AFLambdaS331S0000000_33 r0 = kotlin.jvm.internal.AFLambdaS331S0000000_33.get$arr$(r0)
                kotlin.jvm.internal.AFLambdaS331S0000000_33 r0 = (kotlin.jvm.internal.AFLambdaS331S0000000_33) r0
                r2.setShowAndDismissCallBack(r1, r0)
                com.GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(r2)
            L53:
                return
            L54:
                com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r1.d
                if (r0 == 0) goto L84
                boolean r2 = r0.LJJJLL()
                r0 = 1
                if (r2 != r0) goto L84
                com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r1.d
                if (r0 == 0) goto L99
                com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView r0 = r0.mBaseFeedPlayerView
                if (r0 == 0) goto L99
                com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r0 = r0.LIZJ()
                if (r0 == 0) goto L99
                X.0t56 r0 = r0.getFeedFamiliarVM()
                if (r0 == 0) goto L99
                com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<java.lang.Integer> r0 = r0.z
                if (r0 == 0) goto L99
                java.lang.Object r0 = r0.getValue()
                java.lang.Integer r0 = (java.lang.Integer) r0
                if (r0 == 0) goto L99
                int r6 = r0.intValue()
                goto L2f
            L84:
                X.0t56 r0 = r1.f
                if (r0 == 0) goto L99
                com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<java.lang.Integer> r0 = r0.z
                if (r0 == 0) goto L99
                java.lang.Object r0 = r0.getValue()
                java.lang.Integer r0 = (java.lang.Integer) r0
                if (r0 == 0) goto L99
                int r6 = r0.intValue()
                goto L2f
            L99:
                r6 = 0
                goto L2f
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pinch.quick.presenter.FeedPinchPresenterV2$mSlidesPinchCallback$1.LIZ():void");
        }

        @Override // X.InterfaceC1072160dtj
        public final void LIZIZ(boolean z) {
            String aid;
            InterfaceC1659530tB6 interfaceC1659530tB6;
            FeedPlayerContext feedPlayerContext;
            VideoItemParams videoItemParams = this.LIZ.d;
            if (videoItemParams != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
                feedPlayerContext.LJIILLIIL(this.LIZ.j, false, true);
            }
            if (!z) {
                MuteModeService muteModeService = MuteModeService.LIZIZ;
                if (muteModeService.LIZIZ()) {
                    IMuteModeService.DefaultImpls.setGlobalMuteExternal$default(muteModeService, false, null, Boolean.TRUE, "click_pinch_button", 2, null);
                }
            }
            FeedPinchPresenterV2 feedPinchPresenterV2 = this.LIZ;
            InterfaceC1657860t8P interfaceC1657860t8P = feedPinchPresenterV2.n;
            if (interfaceC1657860t8P != null) {
                Aweme aweme = feedPinchPresenterV2.j;
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                interfaceC1657860t8P.rj(aid, z);
            }
        }
    };
    public boolean A = true;
    public final AObjectS170S0100000_33 C = new AObjectS170S0100000_33(this, 348);
    public final AObjectS170S0100000_33 D = new AObjectS170S0100000_33(this, 345);
    public final C1658830t9y E = new InterfaceC1665970tLU() { // from class: X.0t9y
        @Override // X.InterfaceC1665970tLU
        public final void LJIIJ() {
            this.a.q.LJIIJ();
        }

        @Override // X.InterfaceC1665970tLU
        public final void LJIILLIIL() {
            this.a.q.LJIILLIIL();
        }

        @Override // X.InterfaceC1665970tLU
        public final void onTap() {
            this.a.q.onTap();
        }

        @Override // X.InterfaceC1665970tLU
        public final void LJFF(C2355051H0q c2355051H0q) {
            this.a.q.LJFF(c2355051H0q);
        }

        @Override // X.InterfaceC1665970tLU
        public final void LJI(C2355051H0q c2355051H0q) {
            this.a.q.LJI(c2355051H0q);
        }

        @Override // X.InterfaceC1665970tLU
        public final void LJII(float f, MotionEvent motionEvent) {
            this.a.q.LJII(f, motionEvent);
        }

        @Override // X.InterfaceC1665970tLU
        public final void LIZLLL(float f, float f2, float f3) {
            this.a.q.LIZLLL(f, f2, f3);
        }

        @Override // X.InterfaceC1665970tLU
        public final void LJIILJJIL(MotionEvent motionEvent, float f, float f2) {
            this.a.q.getClass();
        }

        @Override // X.InterfaceC1665970tLU
        public final void LJIIL(float f, float f2, float f3, float f4) {
            this.a.q.getClass();
        }

        @Override // X.InterfaceC1665970tLU
        public final void LJIIIIZZ(float f, float f2, float f3, float f4, float f5) {
            this.a.q.LJIIIIZZ(f, f2, f3, f4, f5);
        }
    };
    public final C1658280t95 F = new InterfaceC1658320t99() { // from class: X.0t95
        @Override // X.InterfaceC1658320t99
        public final boolean intercept() {
            boolean z;
            Aweme aweme;
            boolean zIsAd;
            InterfaceC1659530tB6 interfaceC1659530tB6;
            FeedViewPagerContext feedViewPagerContext;
            VideoItemParams videoItemParams = this.LIZ.d;
            if (videoItemParams != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && (feedViewPagerContext = interfaceC1659530tB6.feedViewPagerContext()) != null && feedViewPagerContext.LJIIJ()) {
                z = true;
            } else {
                z = false;
            }
            VideoItemParams videoItemParams2 = this.LIZ.d;
            if (videoItemParams2 != null) {
                aweme = videoItemParams2.getAweme();
            } else {
                aweme = null;
            }
            boolean zIsFeedMixAggregatedEnabled = FamiliarFeedService.INSTANCE.isFeedMixAggregatedEnabled(this.LIZ.h, aweme);
            if (!C21629519e6.LJJJIL(aweme) && !C21629519e6.LJJIFFI(aweme)) {
                return true;
            }
            if (aweme != null) {
                zIsAd = aweme.isAd();
            } else {
                zIsAd = false;
            }
            boolean zLJJJJJ = C21629519e6.LJJJJJ(aweme);
            boolean zLJJIJIIJIL = C21629519e6.LJJIJIIJIL(aweme);
            if (!zIsAd && !zLJJJJJ && !zLJJIJIIJIL && !z && !zIsFeedMixAggregatedEnabled) {
                return false;
            }
            return true;
        }
    };

    public final VideoPinchViewContainer W() {
        ViewParent parent;
        View videoView = getVideoView();
        if (videoView != null) {
            parent = videoView.getParent();
        } else {
            parent = null;
        }
        if (!(parent instanceof VideoPinchViewContainer)) {
            return null;
        }
        return (VideoPinchViewContainer) parent;
    }

    public final View getVideoView() {
        BaseFeedPlayerView baseFeedPlayerView;
        IFeedPlayerAbility feedPlayerAbility;
        if (AggregatedPlayerRefactorExperiment.LJFF()) {
            VideoItemParams videoItemParams = this.videoItemParams;
            if (videoItemParams == null || (feedPlayerAbility = videoItemParams.getFeedPlayerAbility()) == null) {
                return null;
            }
            return feedPlayerAbility.getVideoView();
        }
        VideoItemParams videoItemParams2 = this.d;
        if (videoItemParams2 == null || (baseFeedPlayerView = videoItemParams2.mBaseFeedPlayerView) == null) {
            return null;
        }
        return baseFeedPlayerView.getVideoView();
    }

    @Override // X.C818380Vwn
    public final void unBind() {
        IPinchViewModel iPinchViewModel;
        AnonymousClass1457 anonymousClass1457;
        MutableLiveData<Boolean> mutableLiveData;
        if (AnonymousClass1454.LIZIZ.LJIIJJI(this.j, this.h)) {
            AObjectS170S0100000_33 aObjectS170S0100000_33 = this.y;
            if (aObjectS170S0100000_33 != null && (anonymousClass1457 = this.x) != null && (mutableLiveData = anonymousClass1457.a) != null) {
                mutableLiveData.removeObserver(aObjectS170S0100000_33);
            }
            this.y = null;
            this.z = null;
            this.x = null;
        }
        VideoPinchUtil videoPinchUtil = this.q;
        videoPinchUtil.getClass();
        if (C1655760t51.LIZIZ.LIZJ() && (iPinchViewModel = videoPinchUtil.f) != null) {
            iPinchViewModel.oN0(videoPinchUtil.u);
        }
    }

    public final View V() {
        IFeedPlayerAbility feedPlayerAbility;
        ViewParent parent;
        IFeedPlayerAbility feedPlayerAbility2;
        BaseFeedPlayerView feedPlayerView;
        VideoSurfaceHolder videoSurfaceHolderLJ;
        View viewLJIJJLI;
        IFeedPlayerAbility feedPlayerAbility3;
        BaseFeedPlayerView feedPlayerView2;
        VideoSurfaceHolder videoSurfaceHolderLJ2;
        VideoItemParams videoItemParams = this.d;
        boolean z = false;
        if (videoItemParams != null && (feedPlayerAbility3 = videoItemParams.getFeedPlayerAbility()) != null && (feedPlayerView2 = feedPlayerAbility3.getFeedPlayerView()) != null && (videoSurfaceHolderLJ2 = feedPlayerView2.LJ()) != null && videoSurfaceHolderLJ2.LJIJ()) {
            z = true;
        }
        if (z) {
            VideoItemParams videoItemParams2 = this.d;
            if (videoItemParams2 != null && (feedPlayerAbility2 = videoItemParams2.getFeedPlayerAbility()) != null && (feedPlayerView = feedPlayerAbility2.getFeedPlayerView()) != null && (videoSurfaceHolderLJ = feedPlayerView.LJ()) != null && (viewLJIJJLI = videoSurfaceHolderLJ.LJIJJLI()) != null) {
                parent = viewLJIJJLI.getParent();
            } else {
                parent = null;
            }
            if (!(parent instanceof View)) {
                return null;
            }
            return (View) parent;
        }
        VideoItemParams videoItemParams3 = this.d;
        if (videoItemParams3 == null || (feedPlayerAbility = videoItemParams3.getFeedPlayerAbility()) == null) {
            return null;
        }
        return feedPlayerAbility.getVideoView();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.ss.android.ugc.aweme.pinch.quick.presenter.FeedPinchPresenterV2$mSlidesPinchCallback$1] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0t9y] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0t95] */
    public FeedPinchPresenterV2(View view) {
        this.f11576m = view;
    }

    public final void X(String str) {
        Integer numValueOf;
        String aid;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Aweme aweme = this.j;
        Boolean boolValueOf = null;
        if (aweme != null) {
            numValueOf = Integer.valueOf(aweme.getAwemeType());
        } else {
            numValueOf = null;
        }
        linkedHashMap.put("aweme_type", numValueOf);
        Aweme aweme2 = this.j;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        linkedHashMap.put("aid", aid);
        linkedHashMap.put("message", str);
        IPinchViewModel iPinchViewModel = this.o;
        if (iPinchViewModel != null) {
            boolValueOf = Boolean.valueOf(iPinchViewModel.Eg1());
        }
        linkedHashMap.put("in_stable", boolValueOf);
        linkedHashMap.put("enter_from", this.h);
        PhotosScaleService.INSTANCE.LIZLLL(linkedHashMap);
    }

    public final void Z(AssembleScaleView assembleScaleView) {
        List<ImageUrlStruct> list;
        C1658270t94 c1658270t94 = this.B;
        if (c1658270t94 != null) {
            Object tag = assembleScaleView.getTag(R.id.a5f);
            Boolean bool = Boolean.TRUE;
            if (!Intrinsics.areEqual(tag, bool)) {
                PhotosScaleService photosScaleService = PhotosScaleService.INSTANCE;
                if ((!photosScaleService.LJIILIIL(0, this.h) && !C21629519e6.LJJIFFI(c1658270t94.LJII)) || !photosScaleService.LIZ(c1658270t94.LJII)) {
                    return;
                }
                assembleScaleView.setTag(R.id.a5f, bool);
                Aweme aweme = c1658270t94.LJII;
                if (aweme != null && aweme.getAwemeType() == 134 && (list = aweme.images) != null && list.size() == 1 && c1658270t94.LJJIJIL) {
                    assembleScaleView.setScrollStateChangeInterceptor(new C1H12() { // from class: X.0t97
                        @Override // X.C1H12
                        public final void intercept() {
                        }
                    });
                }
                assembleScaleView.setOnScaleChangeListener(this.E);
                assembleScaleView.setTouchEventInterceptor(this.F);
            }
        }
    }

    @Override // X.C818380Vwn, X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        final boolean z;
        QLiveData<Integer> qLiveData;
        QLiveData<Integer> qLiveData2;
        QLiveData<String> qLiveData3;
        QLiveData<String> qLiveData4;
        QLiveData<Integer> qLiveData5;
        QLiveData<Boolean> qLiveData6;
        QLiveData<String> qLiveData7;
        QLiveData<String> qLiveData8;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        InterfaceC1657860t8P interfaceC1657860t8P = this.n;
        if (interfaceC1657860t8P != null) {
            interfaceC1657860t8P.AD0(fragment, new AObjectS166S0100000_29(this, 185));
        }
        IPinchViewModel iPinchViewModel = this.o;
        if (iPinchViewModel != null) {
            iPinchViewModel.TI0(fragment, new AObjectS166S0100000_29(this, 186));
        }
        VideoItemParams videoItemParams = this.videoItemParams;
        boolean z2 = true;
        if (videoItemParams != null && videoItemParams.LLIIII()) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("observeVM, shouldBeSticky = ");
        sb.append(z);
        sb.append(", has notify = ");
        FeedItemFragmentVM feedItemFragmentVM = this.e;
        if (feedItemFragmentVM == null || (qLiveData8 = feedItemFragmentVM.k) == null || qLiveData8.getValue() == null) {
            z2 = false;
        }
        sb.append(z2);
        X(StringBuilderCache.release(sb));
        FeedItemFragmentVM feedItemFragmentVM2 = this.e;
        if (feedItemFragmentVM2 != null && (qLiveData7 = feedItemFragmentVM2.k) != null) {
            qLiveData7.observe(fragment, new Observer() { // from class: X.0lCi
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    String aid;
                    View videoView;
                    String it = (String) obj;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Aweme aweme = this.a.videoItemParams.forwardOriginAweme;
                    String aid2 = null;
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    if (TextUtils.equals(it, aid) && ((this.a.hasBind() || z) && (videoView = this.a.getVideoView()) != null)) {
                        final FeedPinchPresenterV2 feedPinchPresenterV2 = this.a;
                        TimonTransmit.android_view_View_postDelayed(videoView, new Runnable() { // from class: X.0lCh
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                feedPinchPresenterV2.s = true;
                            }
                        }, 500L);
                    }
                    FeedPinchPresenterV2 feedPinchPresenterV22 = this.a;
                    InterfaceC1658360t9D interfaceC1658360t9D = feedPinchPresenterV22.p;
                    if (interfaceC1658360t9D != null) {
                        Aweme aweme2 = feedPinchPresenterV22.j;
                        if (aweme2 != null) {
                            aid2 = aweme2.getAid();
                        }
                        interfaceC1658360t9D.bV0(TuplesKt.to(aid2, Boolean.FALSE));
                    }
                }
            }, z);
        }
        FeedItemFragmentVM feedItemFragmentVM3 = this.e;
        if (feedItemFragmentVM3 != null && (qLiveData6 = feedItemFragmentVM3.v5) != null) {
            qLiveData6.observe(fragment, new AObserverS259S0100000_29(this, 117));
        }
        FeedItemFragmentVM feedItemFragmentVM4 = this.e;
        if (feedItemFragmentVM4 != null && (qLiveData5 = feedItemFragmentVM4.Q) != null) {
            qLiveData5.observe(fragment, new AObserverS259S0100000_29(this, 118));
        }
        IPinchViewModel iPinchViewModel2 = this.o;
        if (iPinchViewModel2 != null) {
            iPinchViewModel2.V30(fragment, new AObjectS166S0100000_29(this, 187));
        }
        QContext qContext = getQContext();
        C1025120cfr feedItemFragment = this.videoItemParams.feedItemFragment;
        Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
        QLiveData<Boolean> qLiveData9 = ((FeedItemFragmentVM) qContext.vmOfFragment(FeedItemFragmentVM.class, feedItemFragment)).U;
        C1025120cfr feedItemFragment2 = this.videoItemParams.feedItemFragment;
        Intrinsics.checkNotNullExpressionValue(feedItemFragment2, "feedItemFragment");
        qLiveData9.observe(feedItemFragment2, new AObserverS259S0100000_29(this, 119));
        FeedItemFragmentVM feedItemFragmentVM5 = this.e;
        if (feedItemFragmentVM5 != null && (qLiveData4 = feedItemFragmentVM5.h) != null) {
            qLiveData4.observe(fragment, new AObjectS166S0100000_29(this, 188));
        }
        FeedItemFragmentVM feedItemFragmentVM6 = this.e;
        if (feedItemFragmentVM6 != null && (qLiveData3 = feedItemFragmentVM6.i) != null) {
            qLiveData3.observe(fragment, new AObjectS170S0100000_33(this, 347));
        }
        FeedItemFragmentVM feedItemFragmentVM7 = this.e;
        if (feedItemFragmentVM7 != null && (qLiveData2 = feedItemFragmentVM7.e) != null) {
            qLiveData2.observe(fragment, new AObserverS259S0100000_29(this, 116));
        }
        FeedItemFragmentVM feedItemFragmentVM8 = this.e;
        if (feedItemFragmentVM8 != null && (qLiveData = feedItemFragmentVM8.H3) != null) {
            qLiveData.observe(fragment, new AObjectS166S0100000_29(this, 184));
        }
        InterfaceC1658360t9D interfaceC1658360t9D = this.p;
        if (interfaceC1658360t9D != null) {
            interfaceC1658360t9D.Ki1(fragment, new AObjectS170S0100000_33(this, 346));
        }
    }

    @Override // X.C818380Vwn
    public final void bind(VideoItemParams videoItemParams) {
        MutableLiveData<Boolean> mutableLiveData;
        C1025120cfr c1025120cfr;
        View viewLJIIIIZZ;
        BaseFeedPlayerView baseFeedPlayerView;
        IFeedViewHolder iFeedViewHolderLIZJ;
        InterfaceC2195308c8 feedUGView;
        FragmentActivity fragmentActivity;
        IFeedPlayerAbility feedPlayerAbility;
        Integer numValueOf;
        String previousPage;
        FeedParam feedParamLJJ;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        VideoItemParams videoItemParams2;
        boolean z;
        String strLJIIJ;
        FeedPlayerContext feedPlayerContext;
        int iLJI;
        boolean zLJJJLL;
        View view;
        ViewGroup viewGroup;
        C1655810t56 c1655810t56;
        QLiveData<Object> qLiveData;
        IFeedSlidesPhotosVM iFeedSlidesPhotosVM;
        IFeedSlidesPhotosVM iFeedSlidesPhotosVMXC0;
        IFeedSlidesPhotosVM iFeedSlidesPhotosVMXC02;
        C1657820t8L c1657820t8LBh0;
        ICommonHorizonView iCommonHorizonView;
        IFeedSlidesPhotosVM feedSlidesPhotosVM;
        C1657820t8L c1657820t8LBh02;
        Object value;
        C1657820t8L c1657820t8LBh03;
        IHorizonContext iHorizonContext;
        HandyViewPager handyViewPager;
        ISlidesContext iSlidesContext;
        HandyViewPager slidesViewPager;
        QLiveData<Object> qLiveData2;
        C1025120cfr c1025120cfr2;
        BaseFeedPlayerView baseFeedPlayerView2;
        IFeedViewHolder iFeedViewHolderLIZJ2;
        VideoItemParams videoItemParams3;
        InterfaceC1659530tB6 interfaceC1659530tB62;
        FeedParam feedParamLJJ2;
        FeedParam feedParamLJJ3;
        String aid;
        IPinchViewModel iPinchViewModel;
        String aid2;
        IPinchViewModel iPinchViewModel2;
        String aid3;
        String aid4;
        Aweme awemeY91;
        InterfaceC1658650t9g interfaceC1658650t9gLJIILIIL;
        FragmentActivity fragmentActivity2;
        BaseFeedPlayerView baseFeedPlayerView3;
        IFeedPlayerAbility feedPlayerAbility2;
        FeedPlayerContext feedPlayerContext2;
        Integer numValueOf2;
        FeedParam feedParamLJJ4;
        InterfaceC1659530tB6 interfaceC1659530tB63;
        VideoItemParams videoItemParams4;
        boolean z2;
        View view2;
        ViewGroup viewGroup2;
        boolean zLJJJLL2;
        Object parent;
        ViewGroup viewGroup3;
        View view3;
        C1025120cfr c1025120cfr3;
        BaseFeedPlayerView baseFeedPlayerView4;
        IFeedViewHolder iFeedViewHolderLIZJ3;
        VideoItemParams videoItemParams5;
        InterfaceC1659530tB6 interfaceC1659530tB64;
        MonitorScrollFrameLayout monitorScrollFrameLayout;
        C1025120cfr c1025120cfr4;
        FragmentActivity activity;
        if (videoItemParams != null && !videoItemParams.LJJJLIIL()) {
            Fragment fragment = videoItemParams.fragment;
            if (fragment != null && (activity = fragment.getActivity()) != null) {
                this.n = FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIIL(fragment, fragment, this.h);
                FeedPinchService feedPinchService = FeedPinchService.INSTANCE;
                this.o = feedPinchService.getPinchViewModel(activity, this.h);
                this.p = feedPinchService.getPinchItemViewModel(videoItemParams.feedItemFragment);
            }
            C781140Udp c781140Udp = JXPadCleanModeExp.LIZ;
            this.v = JXPadCleanModeExp.LIZ(videoItemParams.getEventType());
            AnonymousClass1457 anonymousClass1457 = null;
            if (C1658430t9K.LIZ(this.a, this.j)) {
                VideoItemParams videoItemParams6 = this.d;
                if (videoItemParams6 != null && videoItemParams6.LJJJLL() && AggregatedPlayerRefactorExperiment.LJ(this.d)) {
                    IFamiliarStoryService familiarStoryService = FamiliarFeedService.INSTANCE.getFamiliarStoryService();
                    VideoItemParams videoItemParams7 = this.d;
                    if (videoItemParams7 != null) {
                        c1025120cfr4 = videoItemParams7.feedItemFragment;
                    } else {
                        c1025120cfr4 = null;
                    }
                    viewLJIIIIZZ = familiarStoryService.LJIILJJIL(c1025120cfr4);
                } else {
                    VideoItemParams videoItemParams8 = this.d;
                    if (videoItemParams8 != null && videoItemParams8.LJJJLL()) {
                        VideoItemParams videoItemParams9 = this.d;
                        if (videoItemParams9 != null && (baseFeedPlayerView = videoItemParams9.mBaseFeedPlayerView) != null && (iFeedViewHolderLIZJ = baseFeedPlayerView.LIZJ()) != null && (feedUGView = iFeedViewHolderLIZJ.getFeedUGView()) != null) {
                            viewLJIIIIZZ = feedUGView.LJIIIIZZ();
                        } else {
                            viewLJIIIIZZ = null;
                        }
                    } else {
                        viewLJIIIIZZ = this.f11576m;
                    }
                }
                if ((viewLJIIIIZZ instanceof MonitorScrollFrameLayout) && (monitorScrollFrameLayout = (MonitorScrollFrameLayout) viewLJIIIIZZ) != null) {
                    monitorScrollFrameLayout.setPinchListener(new ATListenerS639S0100000_33(this, 13));
                }
                if (C791502wI.LIZ()) {
                    if (C21629519e6.LJJJIL(this.j) || C21629519e6.LJJIFFI(this.j) || ((interfaceC1658650t9gLJIILIIL = C1ISK.LIZIZ.LJIILIIL()) != null && interfaceC1658650t9gLJIILIIL.LJ(this.j))) {
                        C1658270t94 c1658270t94 = new C1658270t94();
                        Context context = this.a;
                        if (context instanceof FragmentActivity) {
                            fragmentActivity = (FragmentActivity) context;
                        } else {
                            fragmentActivity = null;
                        }
                        c1658270t94.LIZ = fragmentActivity;
                        VideoItemParams videoItemParams10 = this.videoItemParams;
                        c1658270t94.LIZIZ = videoItemParams10.feedItemFragment;
                        c1658270t94.LJIILIIL = videoItemParams10.mBaseFeedPlayerView;
                        VideoItemParams videoItemParams11 = this.d;
                        if (videoItemParams11 != null) {
                            feedPlayerAbility = videoItemParams11.getFeedPlayerAbility();
                        } else {
                            feedPlayerAbility = null;
                        }
                        c1658270t94.LJIILJJIL = feedPlayerAbility;
                        c1658270t94.LJ = this.h;
                        VideoItemParams videoItemParams12 = this.videoItemParams;
                        if (videoItemParams12 != null && (feedParamLJJ3 = videoItemParams12.LJJ()) != null) {
                            numValueOf = Integer.valueOf(feedParamLJJ3.getPageType());
                        } else {
                            numValueOf = null;
                        }
                        c1658270t94.LJFF = numValueOf;
                        VideoItemParams videoItemParams13 = this.videoItemParams;
                        if (videoItemParams13 != null && (feedParamLJJ2 = videoItemParams13.LJJ()) != null) {
                            previousPage = feedParamLJJ2.getPreviousPage();
                        } else {
                            previousPage = null;
                        }
                        c1658270t94.LJI = previousPage;
                        VideoItemParams videoItemParams14 = this.videoItemParams;
                        if (videoItemParams14 != null) {
                            feedParamLJJ = videoItemParams14.LJJ();
                        } else {
                            feedParamLJJ = null;
                        }
                        c1658270t94.LJIJI = feedParamLJJ;
                        VideoItemParams videoItemParams15 = this.videoItemParams;
                        if (videoItemParams15 != null) {
                            interfaceC1659530tB6 = videoItemParams15.mFeedContext;
                        } else {
                            interfaceC1659530tB6 = null;
                        }
                        c1658270t94.LJIIZILJ = interfaceC1659530tB6;
                        c1658270t94.LJII = this.j;
                        videoItemParams15.LJJ();
                        VideoItemParams videoItemParams16 = this.d;
                        if ((videoItemParams16 != null && videoItemParams16.LJIIJJI()) || ((videoItemParams2 = this.d) != null && videoItemParams2.LJIIL())) {
                            z = true;
                        } else {
                            z = false;
                        }
                        c1658270t94.LJJIJIL = z;
                        VideoItemParams videoItemParams17 = this.d;
                        if (videoItemParams17 != null) {
                            strLJIIJ = videoItemParams17.LJIIJ();
                        } else {
                            strLJIIJ = null;
                        }
                        c1658270t94.LJJIJL = strLJIIJ;
                        c1658270t94.LJIIIIZZ = new ALambdaS860S0100000_29(this, 606);
                        c1658270t94.LJJIJIIJIL = new IImageContext() { // from class: X.0lXm
                            @Override // com.ss.android.ugc.aweme.familiar.feed.api.pinch.context.IImageContext
                            public final Bitmap getBitmap() {
                                Function0<Bitmap> function0;
                                BaseFeedPlayerView baseFeedPlayerView5;
                                IFeedViewHolder iFeedViewHolderLIZJ4;
                                C1655810t56 feedFamiliarVM;
                                Function0<Bitmap> function02;
                                Function0<Bitmap> function03;
                                if (AggregatedPlayerRefactorExperiment.LJ(this.LIZ.d)) {
                                    C1655810t56 c1655810t562 = this.LIZ.f;
                                    if (c1655810t562 == null || (function03 = c1655810t562.Yk1().D) == null) {
                                        return null;
                                    }
                                    return function03.invoke();
                                }
                                VideoItemParams videoItemParams18 = this.LIZ.d;
                                if (videoItemParams18 != null && videoItemParams18.LJJJLL()) {
                                    VideoItemParams videoItemParams19 = this.LIZ.d;
                                    if (videoItemParams19 == null || (baseFeedPlayerView5 = videoItemParams19.mBaseFeedPlayerView) == null || (iFeedViewHolderLIZJ4 = baseFeedPlayerView5.LIZJ()) == null || (feedFamiliarVM = iFeedViewHolderLIZJ4.getFeedFamiliarVM()) == null || (function02 = feedFamiliarVM.D) == null) {
                                        return null;
                                    }
                                    return function02.invoke();
                                }
                                C1655810t56 c1655810t563 = this.LIZ.f;
                                if (c1655810t563 == null || (function0 = c1655810t563.D) == null) {
                                    return null;
                                }
                                return function0.invoke();
                            }
                        };
                        VideoItemParams videoItemParams18 = this.d;
                        if (videoItemParams18 != null && (interfaceC1659530tB62 = videoItemParams18.mFeedContext) != null) {
                            feedPlayerContext = interfaceC1659530tB62.feedPlayerContext();
                        } else {
                            feedPlayerContext = null;
                        }
                        c1658270t94.LJIILLIIL = feedPlayerContext;
                        c1658270t94.LJJII = new ALambdaS860S0100000_29(this, 607);
                        c1658270t94.LJJIFFI = this.w;
                        c1658270t94.LJJIIJZLJL = new ALambdaS860S0100000_29(this, 608);
                        c1658270t94.LJJIJIIJI = AFLambdaS323S0000000_25.get$arr$(387);
                        VideoItemParams videoItemParams19 = this.d;
                        if (videoItemParams19 != null) {
                            iLJI = videoItemParams19.LJI();
                        } else {
                            iLJI = -1;
                        }
                        c1658270t94.LJIJ = Integer.valueOf(iLJI);
                        VideoItemParams videoItemParams20 = this.d;
                        if (videoItemParams20 != null) {
                            zLJJJLL = videoItemParams20.LJJJLL();
                        } else {
                            zLJJJLL = false;
                        }
                        c1658270t94.LJJIIJ = zLJJJLL;
                        if (zLJJJLL && !AggregatedPlayerRefactorExperiment.LJFF()) {
                            VideoItemParams videoItemParams21 = this.videoItemParams;
                            if (videoItemParams21 != null && (baseFeedPlayerView2 = videoItemParams21.mBaseFeedPlayerView) != null && (iFeedViewHolderLIZJ2 = baseFeedPlayerView2.LIZJ()) != null && (videoItemParams3 = iFeedViewHolderLIZJ2.getVideoItemParams()) != null) {
                                c1025120cfr2 = videoItemParams3.feedItemFragment;
                            } else {
                                c1025120cfr2 = null;
                            }
                            c1658270t94.LIZJ = c1025120cfr2;
                        }
                        if (AggregatedPlayerRefactorExperiment.LJ(this.d)) {
                            c1658270t94.LJJIII = new ALambdaS860S0100000_29(this, 609);
                        }
                        c1658270t94.LJIJJ = Boolean.valueOf(C1658430t9K.LIZJ(this.d, false));
                        Fragment fragment2 = this.c;
                        if (fragment2 != null) {
                            view = fragment2.getView();
                        } else {
                            view = null;
                        }
                        if (view instanceof ViewGroup) {
                            viewGroup = (ViewGroup) view;
                        } else {
                            viewGroup = null;
                        }
                        c1658270t94.LJIIIZ = viewGroup;
                        c1658270t94.LJIL = Boolean.valueOf(!CommonAdDataBaseUtils.LJL(c1658270t94.LJII));
                        if (this.B != null) {
                            this.B = c1658270t94;
                            C1655810t56 c1655810t562 = this.f;
                            if (c1655810t562 != null && (qLiveData2 = c1655810t562.f3554J) != null) {
                                value = qLiveData2.getValue();
                            } else {
                                value = null;
                            }
                            if ((value instanceof ISlidesPhotosView) && (iSlidesContext = (ISlidesContext) value) != null && (slidesViewPager = iSlidesContext.getSlidesViewPager()) != null) {
                                TimonTransmit.android_view_View_post(slidesViewPager, new RunnableC1656000t5P(slidesViewPager, this));
                            }
                            IFeedSlidesPhotosVM iFeedSlidesPhotosVM2 = this.g;
                            if (iFeedSlidesPhotosVM2 != null && (c1657820t8LBh03 = iFeedSlidesPhotosVM2.bh0()) != null && (iHorizonContext = (IHorizonContext) c1657820t8LBh03.getValue()) != null && (handyViewPager = iHorizonContext.getHandyViewPager()) != null) {
                                TimonTransmit.android_view_View_post(handyViewPager, new RunnableC1656000t5P(handyViewPager, this));
                            }
                        } else {
                            this.B = c1658270t94;
                        }
                        if (this.g == null) {
                            Fragment fragment3 = c1658270t94.LIZIZ;
                            if (fragment3 != null) {
                                feedSlidesPhotosVM = PhotosService.LIZIZ.getFeedSlidesPhotosVM(fragment3);
                            } else {
                                feedSlidesPhotosVM = null;
                            }
                            this.g = feedSlidesPhotosVM;
                            if (feedSlidesPhotosVM != null && (c1657820t8LBh02 = feedSlidesPhotosVM.bh0()) != null) {
                                C1025120cfr feedItemFragment = this.videoItemParams.feedItemFragment;
                                Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
                                c1657820t8LBh02.LIZ(feedItemFragment, this.D, true, AFLambdaS377S0000000_19.get$arr$(33));
                            }
                        }
                        c1658270t94.LJJIIZ = new ALambdaS864S0100000_33(this, 884);
                        this.q.LJIIZILJ(c1658270t94);
                        if (FamiliarFeedService.INSTANCE.isFeedMixAggregatedEnabled(this.h, this.j) && (iFeedSlidesPhotosVM = this.g) != null && (iFeedSlidesPhotosVMXC0 = iFeedSlidesPhotosVM.XC0()) != null && (iFeedSlidesPhotosVMXC02 = iFeedSlidesPhotosVMXC0.XC0()) != null && (c1657820t8LBh0 = iFeedSlidesPhotosVMXC02.bh0()) != null && (iCommonHorizonView = (ICommonHorizonView) c1657820t8LBh0.getValue()) != null) {
                            iCommonHorizonView.setPinchController(this.q);
                        }
                        if (this.f == null) {
                            Fragment fragment4 = c1658270t94.LIZIZ;
                            if (fragment4 != null) {
                                c1655810t56 = (C1655810t56) getQContext().vmOfFragment(C1655810t56.class, fragment4);
                            } else {
                                c1655810t56 = null;
                            }
                            this.f = c1655810t56;
                            if (c1655810t56 != null && (qLiveData = c1655810t56.f3554J) != null) {
                                C1025120cfr feedItemFragment2 = this.videoItemParams.feedItemFragment;
                                Intrinsics.checkNotNullExpressionValue(feedItemFragment2, "feedItemFragment");
                                qLiveData.observe(feedItemFragment2, this.C, true);
                            }
                        }
                    } else {
                        C1658270t94 c1658270t942 = new C1658270t94();
                        Context context2 = this.a;
                        if (context2 instanceof FragmentActivity) {
                            fragmentActivity2 = (FragmentActivity) context2;
                        } else {
                            fragmentActivity2 = null;
                        }
                        c1658270t942.LIZ = fragmentActivity2;
                        VideoItemParams videoItemParams22 = this.videoItemParams;
                        c1658270t942.LIZIZ = videoItemParams22.feedItemFragment;
                        c1658270t942.LJ = this.h;
                        c1658270t942.LJFF = Integer.valueOf(videoItemParams22.LJJ().getPageType());
                        c1658270t942.LJI = this.videoItemParams.LJJ().getPreviousPage();
                        c1658270t942.LJII = this.j;
                        this.videoItemParams.LJJ();
                        c1658270t942.LJIIIIZZ = new ALambdaS558S0200000_33(this, c1658270t942, 81);
                        VideoItemParams videoItemParams23 = this.d;
                        if (videoItemParams23 != null) {
                            baseFeedPlayerView3 = videoItemParams23.mBaseFeedPlayerView;
                        } else {
                            baseFeedPlayerView3 = null;
                        }
                        c1658270t942.LJIILIIL = baseFeedPlayerView3;
                        if (videoItemParams23 != null) {
                            feedPlayerAbility2 = videoItemParams23.getFeedPlayerAbility();
                        } else {
                            feedPlayerAbility2 = null;
                        }
                        c1658270t942.LJIILJJIL = feedPlayerAbility2;
                        VideoItemParams videoItemParams24 = this.d;
                        if (videoItemParams24 != null && (interfaceC1659530tB64 = videoItemParams24.mFeedContext) != null) {
                            feedPlayerContext2 = interfaceC1659530tB64.feedPlayerContext();
                        } else {
                            feedPlayerContext2 = null;
                        }
                        c1658270t942.LJIILLIIL = feedPlayerContext2;
                        c1658270t942.LJIILL = new AbstractC1655980t5N() { // from class: X.0t5M
                            @Override // X.InterfaceC1658330t9A
                            public final void LIZ(final Bitmap bitmap) {
                                int width;
                                int height;
                                float x;
                                VideoItemParams videoItemParams25;
                                Aweme aweme;
                                VideoItemParams videoItemParams26;
                                Aweme aweme2;
                                AwemeRawAd awemeRawAdLIZIZ;
                                Fragment fragment5;
                                BaseFeedPlayerView baseFeedPlayerView5;
                                BaseFeedPlayerView baseFeedPlayerView6;
                                final C1674120tYd c1674120tYd;
                                IFeedViewHolder iFeedViewHolderLIZJ4;
                                VideoItemParams videoItemParams27;
                                VideoItemParams videoItemParams28;
                                Aweme aweme3;
                                VideoItemParams videoItemParams29;
                                Aweme aweme4;
                                AwemeRawAd awemeRawAdLIZIZ2;
                                Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                                final FeedPinchPresenterV2 feedPinchPresenterV2 = this.LIZ;
                                if (feedPinchPresenterV2.a != null && feedPinchPresenterV2.getVideoView() != null && feedPinchPresenterV2.W() != null) {
                                    final ImageView imageView = new ImageView(feedPinchPresenterV2.a);
                                    VideoPinchViewContainer videoPinchViewContainerW = feedPinchPresenterV2.W();
                                    if (videoPinchViewContainerW != null) {
                                        videoPinchViewContainerW.addView(imageView);
                                    }
                                    ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                                    View videoView = feedPinchPresenterV2.getVideoView();
                                    if (videoView != null) {
                                        width = videoView.getWidth();
                                    } else {
                                        width = 0;
                                    }
                                    layoutParams.width = width;
                                    View videoView2 = feedPinchPresenterV2.getVideoView();
                                    if (videoView2 != null) {
                                        height = videoView2.getHeight();
                                    } else {
                                        height = 0;
                                    }
                                    layoutParams.height = height;
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
                                    View videoView3 = feedPinchPresenterV2.getVideoView();
                                    float y = 0.0f;
                                    if (videoView3 != null) {
                                        x = videoView3.getX();
                                    } else {
                                        x = 0.0f;
                                    }
                                    imageView.setX(x);
                                    View videoView4 = feedPinchPresenterV2.getVideoView();
                                    if (videoView4 != null) {
                                        y = videoView4.getY();
                                    }
                                    imageView.setY(y);
                                    imageView.setImageBitmap(bitmap);
                                    if (!AggregatedPlayerRefactorExperiment.LJ(feedPinchPresenterV2.d)) {
                                        VideoItemParams videoItemParams30 = feedPinchPresenterV2.videoItemParams;
                                        if (videoItemParams30 != null) {
                                            baseFeedPlayerView5 = videoItemParams30.mBaseFeedPlayerView;
                                        } else {
                                            baseFeedPlayerView5 = null;
                                        }
                                        if (baseFeedPlayerView5 instanceof C1674120tYd) {
                                            c1674120tYd = (C1674120tYd) baseFeedPlayerView5;
                                        } else {
                                            if (baseFeedPlayerView5 != null && (iFeedViewHolderLIZJ4 = baseFeedPlayerView5.LIZJ()) != null && (videoItemParams27 = iFeedViewHolderLIZJ4.getVideoItemParams()) != null) {
                                                baseFeedPlayerView6 = videoItemParams27.mBaseFeedPlayerView;
                                            } else {
                                                baseFeedPlayerView6 = null;
                                            }
                                            if (baseFeedPlayerView6 instanceof C1674120tYd) {
                                                c1674120tYd = (C1674120tYd) baseFeedPlayerView6;
                                            }
                                            feedPinchPresenterV2.Y(imageView, bitmap);
                                            return;
                                        }
                                        if (c1674120tYd != null && ((videoItemParams28 = feedPinchPresenterV2.d) == null || (aweme3 = videoItemParams28.getAweme()) == null || !aweme3.isAd() || (videoItemParams29 = feedPinchPresenterV2.d) == null || (aweme4 = videoItemParams29.getAweme()) == null || (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme4)) == null || !awemeRawAdLIZIZ2.isHardAd())) {
                                            c1674120tYd.LIZ(new InterfaceC20176913qO() { // from class: X.0t5K
                                                @Override // X.InterfaceC20176913qO
                                                public final void onSurfaceAvailable(int i, int i2) {
                                                }

                                                @Override // X.InterfaceC20176913qO
                                                public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
                                                }

                                                @Override // X.InterfaceC20176913qO
                                                public final void onSurfaceDestroyed() {
                                                }

                                                @Override // X.InterfaceC20176913qO
                                                public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
                                                }

                                                @Override // X.InterfaceC20176913qO
                                                public final /* synthetic */ void onSurfaceTextureSizeChanged(int i, int i2) {
                                                }

                                                @Override // X.InterfaceC20176913qO
                                                public final void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
                                                }

                                                @Override // X.InterfaceC20176913qO
                                                public final void onSurfaceTextureUpdated(SurfaceTexture surface) {
                                                    Intrinsics.checkNotNullParameter(surface, "surface");
                                                    feedPinchPresenterV2.Y(imageView, bitmap);
                                                    c1674120tYd.LJJIFFI(this);
                                                }

                                                @Override // X.InterfaceC20176913qO
                                                public final void onSurfaceTextureUpdated(InterfaceC20093313cu interfaceC20093313cu, SurfaceTexture surfaceTexture) {
                                                    onSurfaceTextureUpdated(surfaceTexture);
                                                }
                                            });
                                        }
                                        feedPinchPresenterV2.Y(imageView, bitmap);
                                        return;
                                    }
                                    final VideoItemParams videoItemParams31 = feedPinchPresenterV2.d;
                                    if (videoItemParams31 != null) {
                                        IFeedPlayerAbility feedPlayerAbility3 = videoItemParams31.getFeedPlayerAbility();
                                        if (feedPlayerAbility3 == null || feedPlayerAbility3.getSurface() == null || ((videoItemParams25 = feedPinchPresenterV2.d) != null && (aweme = videoItemParams25.getAweme()) != null && aweme.isAd() && (videoItemParams26 = feedPinchPresenterV2.d) != null && (aweme2 = videoItemParams26.getAweme()) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2)) != null && awemeRawAdLIZIZ.isHardAd())) {
                                            feedPinchPresenterV2.Y(imageView, bitmap);
                                            return;
                                        } else {
                                            IFeedPlayerAbility feedPlayerAbility4 = videoItemParams31.getFeedPlayerAbility();
                                            if (feedPlayerAbility4 != null) {
                                                feedPlayerAbility4.LJ(new InterfaceC20176913qO() { // from class: X.0t5L
                                                    @Override // X.InterfaceC20176913qO
                                                    public final void onSurfaceAvailable(int i, int i2) {
                                                    }

                                                    @Override // X.InterfaceC20176913qO
                                                    public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
                                                    }

                                                    @Override // X.InterfaceC20176913qO
                                                    public final void onSurfaceDestroyed() {
                                                    }

                                                    @Override // X.InterfaceC20176913qO
                                                    public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
                                                    }

                                                    @Override // X.InterfaceC20176913qO
                                                    public final /* synthetic */ void onSurfaceTextureSizeChanged(int i, int i2) {
                                                    }

                                                    @Override // X.InterfaceC20176913qO
                                                    public final void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
                                                    }

                                                    @Override // X.InterfaceC20176913qO
                                                    public final void onSurfaceTextureUpdated(SurfaceTexture surface) {
                                                        Intrinsics.checkNotNullParameter(surface, "surface");
                                                        feedPinchPresenterV2.Y(imageView, bitmap);
                                                        IFeedPlayerAbility feedPlayerAbility5 = videoItemParams31.getFeedPlayerAbility();
                                                        if (feedPlayerAbility5 != null) {
                                                            feedPlayerAbility5.LJII(this);
                                                        }
                                                    }

                                                    @Override // X.InterfaceC20176913qO
                                                    public final void onSurfaceTextureUpdated(InterfaceC20093313cu interfaceC20093313cu, SurfaceTexture surfaceTexture) {
                                                        onSurfaceTextureUpdated(surfaceTexture);
                                                    }
                                                });
                                            }
                                        }
                                    }
                                    if (!(feedPinchPresenterV2.getVideoView() instanceof SurfaceView) || (fragment5 = feedPinchPresenterV2.c) == null) {
                                        return;
                                    }
                                    C1680020ti9 mResumePlay = ((QPlayVM) ViewModelProviders.of(fragment5).get(QPlayVM.class)).e;
                                    Intrinsics.checkNotNullExpressionValue(mResumePlay, "mResumePlay");
                                    C979103lS.LIZ(mResumePlay, fragment5, new AObjectS134S0300000_33(feedPinchPresenterV2, imageView, bitmap, 2));
                                }
                            }
                        };
                        VideoItemParams videoItemParams25 = this.d;
                        if (videoItemParams25 != null) {
                            numValueOf2 = Integer.valueOf(videoItemParams25.LJI());
                        } else {
                            numValueOf2 = null;
                        }
                        c1658270t942.LJIJ = numValueOf2;
                        VideoItemParams videoItemParams26 = this.d;
                        if (videoItemParams26 != null) {
                            feedParamLJJ4 = videoItemParams26.LJJ();
                        } else {
                            feedParamLJJ4 = null;
                        }
                        c1658270t942.LJIJI = feedParamLJJ4;
                        VideoItemParams videoItemParams27 = this.d;
                        if (videoItemParams27 != null) {
                            interfaceC1659530tB63 = videoItemParams27.mFeedContext;
                        } else {
                            interfaceC1659530tB63 = null;
                        }
                        c1658270t942.LJIIZILJ = interfaceC1659530tB63;
                        c1658270t942.LJIJJ = Boolean.valueOf(C1658430t9K.LIZJ(videoItemParams27, false));
                        VideoItemParams videoItemParams28 = this.d;
                        if ((videoItemParams28 != null && videoItemParams28.LJIIJJI()) || ((videoItemParams4 = this.d) != null && videoItemParams4.LJIIL())) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        c1658270t942.LJJIJIL = z2;
                        Fragment fragment5 = this.c;
                        if (fragment5 != null) {
                            view2 = fragment5.getView();
                        } else {
                            view2 = null;
                        }
                        if (view2 instanceof ViewGroup) {
                            viewGroup2 = (ViewGroup) view2;
                        } else {
                            viewGroup2 = null;
                        }
                        c1658270t942.LJIIIZ = viewGroup2;
                        VideoItemParams videoItemParams29 = this.d;
                        if (videoItemParams29 != null) {
                            zLJJJLL2 = videoItemParams29.LJJJLL();
                        } else {
                            zLJJJLL2 = false;
                        }
                        c1658270t942.LJJIIJ = zLJJJLL2;
                        if (zLJJJLL2 && !AggregatedPlayerRefactorExperiment.LJFF()) {
                            VideoItemParams videoItemParams30 = this.videoItemParams;
                            if (videoItemParams30 != null && (baseFeedPlayerView4 = videoItemParams30.mBaseFeedPlayerView) != null && (iFeedViewHolderLIZJ3 = baseFeedPlayerView4.LIZJ()) != null && (videoItemParams5 = iFeedViewHolderLIZJ3.getVideoItemParams()) != null) {
                                c1025120cfr3 = videoItemParams5.feedItemFragment;
                            } else {
                                c1025120cfr3 = null;
                            }
                            c1658270t942.LIZJ = c1025120cfr3;
                        }
                        c1658270t942.LJJI = new ALambdaS558S0200000_33(this, c1658270t942, 82);
                        View view4 = this.f11576m;
                        if (view4 != null) {
                            parent = view4.getParent();
                        } else {
                            parent = null;
                        }
                        if ((parent instanceof ViewGroup) && (view3 = (View) parent) != null) {
                            viewGroup3 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.ifd);
                        } else {
                            viewGroup3 = null;
                        }
                        c1658270t942.LJIIJ = viewGroup3;
                        c1658270t942.LJIIJJI = new ALambdaS860S0100000_29(this, 610);
                        this.q.LJIIZILJ(c1658270t942);
                    }
                    IPinchViewModel iPinchViewModel3 = this.o;
                    if (iPinchViewModel3 != null && iPinchViewModel3.Zj() && ((iPinchViewModel2 = this.o) == null || !iPinchViewModel2.Eg1())) {
                        Aweme aweme = this.j;
                        if (aweme != null) {
                            aid3 = aweme.getAid();
                        } else {
                            aid3 = null;
                        }
                        IPinchViewModel iPinchViewModel4 = this.o;
                        if (iPinchViewModel4 != null && (awemeY91 = iPinchViewModel4.y91()) != null) {
                            aid4 = awemeY91.getAid();
                        } else {
                            aid4 = null;
                        }
                        if (Intrinsics.areEqual(aid3, aid4)) {
                            FamiliarFeedCommonExtensionsKt.LIZJ(new Runnable() { // from class: X.0t5Y
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    String str;
                                    Activity activity2;
                                    Intent intent;
                                    Bundle extras;
                                    PinchDetailFeedParam pinchDetailFeedParam;
                                    Context context3 = this.a.a;
                                    if (!(context3 instanceof FragmentActivity) || (activity2 = (Activity) context3) == null || (intent = activity2.getIntent()) == null || (extras = intent.getExtras()) == null || (pinchDetailFeedParam = (PinchDetailFeedParam) extras.getParcelable("pinch_detail_param")) == null || (str = pinchDetailFeedParam.e) == null) {
                                        str = "pinch";
                                    }
                                    InterfaceC1658360t9D interfaceC1658360t9D = this.a.p;
                                    if (interfaceC1658360t9D != null) {
                                        interfaceC1658360t9D.MP0(str);
                                    }
                                }
                            }, 100L);
                        }
                    }
                    IPinchViewModel iPinchViewModel5 = this.o;
                    if (iPinchViewModel5 != null) {
                        iPinchViewModel5.Qw();
                    }
                    String str = this.h;
                    Aweme aweme2 = this.j;
                    if (aweme2 != null) {
                        aid = aweme2.getAid();
                    } else {
                        aid = null;
                    }
                    if (C1353070lCo.LIZ(str, aid) && ((iPinchViewModel = this.o) == null || !iPinchViewModel.Zj())) {
                        NextLiveData<Triple<String, String, Float>> nextLiveData = ((C1656390t62) ViewModelProviders.of(getQContext().activity()).get(C1656390t62.class)).a;
                        Aweme aweme3 = this.j;
                        if (aweme3 != null) {
                            aid2 = aweme3.getAid();
                        } else {
                            aid2 = null;
                        }
                        nextLiveData.postValue(new Triple<>(aid2, this.h, Float.valueOf(1.0f)));
                    }
                    C1353070lCo.LIZ = false;
                }
            }
            if (AnonymousClass1454.LIZIZ.LJIIJJI(this.j, this.h)) {
                VideoItemParams videoItemParams31 = this.d;
                if (videoItemParams31 != null && (c1025120cfr = videoItemParams31.feedItemFragment) != null) {
                    anonymousClass1457 = (AnonymousClass1457) ViewModelProviders.of(c1025120cfr).get(AnonymousClass1457.class);
                }
                this.x = anonymousClass1457;
                if (this.y == null) {
                    this.y = new AObjectS170S0100000_33(this, 358);
                }
                AObjectS170S0100000_33 aObjectS170S0100000_33 = this.y;
                if (aObjectS170S0100000_33 != null && anonymousClass1457 != null && (mutableLiveData = anonymousClass1457.a) != null) {
                    mutableLiveData.observe(getQContext().lifecycleOwner(), aObjectS170S0100000_33);
                }
            }
        }
    }

    public final void Y(final ImageView imageView, final Bitmap bitmap) {
        VideoPinchViewContainer videoPinchViewContainerW = W();
        if (videoPinchViewContainerW != null) {
            TimonTransmit.android_view_View_post(videoPinchViewContainerW, new Runnable() { // from class: X.0t5Z
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    VideoPinchViewContainer videoPinchViewContainerW2 = this.a.W();
                    if (videoPinchViewContainerW2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(videoPinchViewContainerW2, imageView);
                    }
                    imageView.setImageBitmap(null);
                    if (!bitmap.isRecycled()) {
                        bitmap.recycle();
                    }
                }
            });
        }
    }
}
