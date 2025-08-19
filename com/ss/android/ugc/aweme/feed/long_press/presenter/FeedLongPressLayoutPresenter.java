package com.ss.android.ugc.aweme.feed.long_press.presenter;

import X.AbstractC1680200tiR;
import X.C0UMS;
import X.C1025120cfr;
import X.C1091270eOY;
import X.C1091340eOf;
import X.C1091390eOk;
import X.C1669570tRI;
import X.C1669580tRJ;
import X.C513960Jyx;
import X.C783410UhU;
import X.C794002wh;
import X.C816330VtU;
import X.InterfaceC1312030k8c;
import X.InterfaceC1401710mTG;
import X.InterfaceC1669560tRH;
import X.InterfaceC1669670tRS;
import X.InterfaceC1671370tUC;
import X.InterfaceC2195308c8;
import X.InterfaceC861103Hy;
import Y.AObjectS170S0100000_33;
import Y.AObjectS80S0200000_24;
import Y.AObserverS263S0100000_33;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.horizon.base.IHorizonContext;
import com.bytedance.android.horizon.view.HandyViewPager;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.feed.VideoViewHolderRootView;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletHolderManager;
import com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedSyncPresenter;
import com.ss.android.ugc.aweme.feed.listener.OnLongPressInterceptListener;
import com.ss.android.ugc.aweme.feed.long_press.presenter.FeedLongPressLayoutPresenter;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LPP2FastSpeedConfig;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.exp.LPPFunctionConfig;
import com.ss.android.ugc.aweme.feed.lpp2fastspeed.LPPToFastSpeedHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.VideoControl;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.quick.common.LegacyParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.ui.LongPressLayout;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.pad_api.experiment.PadLongPressSpeedExperiment;
import com.ss.android.ugc.aweme.playable.feed.service.PlayableServiceImpl;
import com.ss.android.ugc.aweme.playable.interactive.service.InteractivePlayableServiceImpl;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* loaded from: classes28.dex */
public final class FeedLongPressLayoutPresenter extends IExtendBusinessFeedSyncPresenter<InterfaceC1669560tRH, InterfaceC1401710mTG> {
    public final LegacyParams d;
    public LongPressLayout e;
    public Aweme f;
    public FeedItemFragmentVM g;
    public IFeedSlidesPhotosVM h;
    public boolean i;
    public String j;
    public AObjectS80S0200000_24 k;
    public AObjectS80S0200000_24 l;

    /* renamed from: m, reason: collision with root package name */
    public LPPToFastSpeedHelper f9885m;
    public final C816330VtU n;
    public final C1669580tRJ o;
    public final C1669570tRI p;

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedSyncPresenter
    public final Class<InterfaceC1669560tRH> U() {
        return InterfaceC1669560tRH.class;
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedSyncPresenter
    public final Class<InterfaceC1401710mTG> W() {
        return InterfaceC1401710mTG.class;
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedSyncPresenter
    public final InterfaceC861103Hy T() {
        return new InterfaceC1669560tRH() { // from class: X.0tRF
            @Override // X.InterfaceC1669560tRH
            public final C1669580tRJ h() {
                return this.a.o;
            }
        };
    }

    @Override // X.C818150VwQ
    public final void unBindSafe() {
        View rootView;
        VideoViewHolderRootView videoViewHolderRootView;
        InterfaceC2195308c8 interfaceC2195308c8;
        FeedItemFragmentVM feedItemFragmentVM;
        QLiveData<String> qLiveData;
        FeedItemFragmentVM feedItemFragmentVM2;
        QLiveData<String> qLiveData2;
        super.unBindSafe();
        AObjectS80S0200000_24 aObjectS80S0200000_24 = this.k;
        if (aObjectS80S0200000_24 != null && (feedItemFragmentVM2 = this.g) != null && (qLiveData2 = feedItemFragmentVM2.k) != null) {
            qLiveData2.removeObserver(aObjectS80S0200000_24);
        }
        AObjectS80S0200000_24 aObjectS80S0200000_242 = this.l;
        if (aObjectS80S0200000_242 != null && (feedItemFragmentVM = this.g) != null && (qLiveData = feedItemFragmentVM.l) != null) {
            qLiveData.removeObserver(aObjectS80S0200000_242);
        }
        this.l = null;
        if (this.f9885m != null) {
            VideoItemParams videoItemParams = this.videoItemParams;
            if (videoItemParams != null && (interfaceC2195308c8 = videoItemParams.mFeedUGView) != null) {
                rootView = interfaceC2195308c8.getRootView();
            } else {
                rootView = null;
            }
            if ((rootView instanceof VideoViewHolderRootView) && (videoViewHolderRootView = (VideoViewHolderRootView) rootView) != null) {
                videoViewHolderRootView.setLpp2FastSpeedListener(null);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0VtU] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0tRJ] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0tRI] */
    public FeedLongPressLayoutPresenter(LegacyParams legacyParams) {
        Intrinsics.checkNotNullParameter(legacyParams, "legacyParams");
        this.d = legacyParams;
        this.j = "Default";
        this.n = new OnLongPressInterceptListener() { // from class: X.0VtU
            @Override // com.ss.android.ugc.aweme.feed.listener.OnLongPressInterceptListener
            public final boolean onLongPressIntercept(float f, float f2) {
                VideoControl videoControl;
                FeedLongPressLayoutPresenter feedLongPressLayoutPresenter = this.LIZ;
                Aweme aweme = feedLongPressLayoutPresenter.f;
                if (aweme != null) {
                    if ((!C1697760uAl.LIZIZ.LJIILIIL(aweme) && C1692800u2l.LJ(feedLongPressLayoutPresenter.f)) || C1694520u5X.LIZIZ.LJ(feedLongPressLayoutPresenter.f) || C1691500u0f.LIZIZ.LJIIIIZZ(feedLongPressLayoutPresenter.f) || C1692490u2G.LIZIZ.LJII(feedLongPressLayoutPresenter.f)) {
                        return true;
                    }
                    if (aweme.getVideoControl() != null && (videoControl = aweme.getVideoControl()) != null && videoControl.timerStatus == 0) {
                        return true;
                    }
                    if (aweme.livePaidRoom != null && aweme.getAwemeType() == 59 && aweme.isPaidLiveVideo()) {
                        return true;
                    }
                }
                return false;
            }
        };
        this.o = new InterfaceC1671370tUC() { // from class: X.0tRJ
            @Override // X.InterfaceC1671370tUC
            public final void callback() {
                boolean z;
                C1657820t8L c1657820t8LBh0;
                IHorizonContext iHorizonContext;
                HandyViewPager handyViewPager;
                QLiveData<Aweme> qLiveData;
                AwemeRawAd awemeRawAdLIZIZ;
                AwemeRawAd awemeRawAdLIZIZ2;
                Aweme aweme = this.LIZ.f;
                if (aweme != null && C1ISK.LIZIZ.LJIILLIIL(aweme)) {
                    MomentService.INSTANCE.LJJJI().LIZLLL();
                }
                Aweme aweme2 = this.LIZ.f;
                if (aweme2 != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2)) != null && awemeRawAdLIZIZ2.isFeedPlayable()) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    PlayableServiceImpl.LJIIIIZZ().LIZIZ("long_press");
                }
                Aweme aweme3 = this.LIZ.f;
                if (aweme3 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme3)) != null && awemeRawAdLIZIZ.isInteractiveVideo()) {
                    InteractivePlayableServiceImpl.LJI().LIZJ(this.LIZ.f, "long_press");
                }
                FeedLongPressLayoutPresenter feedLongPressLayoutPresenter = this.LIZ;
                FeedItemFragmentVM feedItemFragmentVM = feedLongPressLayoutPresenter.g;
                if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.m5) != null) {
                    qLiveData.postValue(feedLongPressLayoutPresenter.f);
                }
                InterfaceC20666515nA shareService = C1027220cjF.LIZIZ().getShareService();
                FeedLongPressLayoutPresenter feedLongPressLayoutPresenter2 = this.LIZ;
                shareService.reportECShareClick(feedLongPressLayoutPresenter2.f, "press", feedLongPressLayoutPresenter2.videoItemParams.getEventType());
                IFeedSlidesPhotosVM iFeedSlidesPhotosVM = this.LIZ.h;
                if (iFeedSlidesPhotosVM != null && (c1657820t8LBh0 = iFeedSlidesPhotosVM.bh0()) != null && (iHorizonContext = (IHorizonContext) c1657820t8LBh0.getValue()) != null && (handyViewPager = iHorizonContext.getHandyViewPager()) != null) {
                    handyViewPager.requestDisallowInterceptTouchEvent(true);
                }
            }
        };
        this.p = new InterfaceC1312030k8c() { // from class: X.0tRI
            @Override // X.InterfaceC1312030k8c
            public final void LIZ(float f, float f2) {
                C1671330tU8 c1671330tU8 = C1671330tU8.LIZ;
                Context context = this.LIZ.getQContext().context();
                VideoItemParams videoItemParams = this.LIZ.videoItemParams;
                Fragment fragment = videoItemParams.fragment;
                C1025120cfr c1025120cfr = videoItemParams.feedItemFragment;
                String eventType = videoItemParams.getEventType();
                Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
                FeedParam feedParamLJJ = this.LIZ.videoItemParams.LJJ();
                FeedLongPressLayoutPresenter feedLongPressLayoutPresenter = this.LIZ;
                C1671340tU9 c1671340tU9 = new C1671340tU9(context, fragment, c1025120cfr, eventType, feedParamLJJ, feedLongPressLayoutPresenter.j, feedLongPressLayoutPresenter.videoItemParams.LJI(), this.LIZ.videoItemParams.LJJIIJ(), f, f2, this.LIZ.o, 1184);
                c1671330tU8.getClass();
                C1671330tU8.LIZ(c1671340tU9);
                this.LIZ.j = "Default";
            }
        };
    }

    @Override // X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        LongPressLayout longPressLayout;
        Aweme aweme;
        final MutableSharedFlow<AbstractC1680200tiR> mutableSharedFlow;
        VideoViewHolderRootView videoViewHolderRootView;
        InterfaceC2195308c8 interfaceC2195308c8;
        FeedItemFragmentVM feedItemFragmentVMLIZ;
        super.onBindSafe(qModel);
        this.f = this.videoItemParams.getAweme();
        this.e = (LongPressLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.p23);
        View rootView = null;
        if ((BulletHolderManager.LJIIIZ(this.f, null) || C794002wh.LIZ(this.f)) && (longPressLayout = this.e) != null) {
            longPressLayout.setEnabled(false);
        }
        LongPressLayout longPressLayout2 = this.e;
        if (longPressLayout2 != null) {
            longPressLayout2.setListener(this.p);
        }
        Aweme aweme2 = this.f;
        if ((aweme2 != null && aweme2.getAwemeType() == 112) || ((aweme = this.f) != null && aweme.isLifeSpuCard())) {
            LongPressLayout longPressLayout3 = this.e;
            if (longPressLayout3 != null) {
                longPressLayout3.setTapListener(null);
            }
        } else {
            LongPressLayout longPressLayout4 = this.e;
            if (longPressLayout4 != null) {
                longPressLayout4.setTapListener(this.d.LIZ);
            }
        }
        LongPressLayout longPressLayout5 = this.e;
        if (longPressLayout5 != null) {
            longPressLayout5.setHighPriorityLongPressIntercept(this.n);
        }
        LongPressLayout longPressLayout6 = this.e;
        if (longPressLayout6 != null) {
            longPressLayout6.setOnLongPressFastSpeedListener(new OnLongPressInterceptListener() { // from class: X.0tRC
                @Override // com.ss.android.ugc.aweme.feed.listener.OnLongPressInterceptListener
                public final boolean onLongPressIntercept(float f, float f2) {
                    boolean z;
                    FeedPinchService feedPinchService = FeedPinchService.INSTANCE;
                    if (feedPinchService.getSpeedService().LIZ()) {
                        return true;
                    }
                    if (this.LIZ.i && feedPinchService.getSpeedService().LJIIIIZZ(this.LIZ.getQContext().context(), this.LIZ.videoItemParams.getEventType())) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (C1669770tRc.LIZ(false) == null) {
                        FeedLongPressLayoutPresenter feedLongPressLayoutPresenter = this.LIZ;
                        if (C1669500tRB.LIZIZ(feedLongPressLayoutPresenter.f, feedLongPressLayoutPresenter.videoItemParams.getEventType()) && !C14BS.LIZIZ.LJII().LLLIIL(this.LIZ.videoItemParams.fragment) && (PadLongPressSpeedExperiment.LIZ().LIZLLL() || (feedPinchService.getSpeedService().LJIJJ(this.LIZ.videoItemParams.getAweme(), this.LIZ.getQContext().context(), f, f2, this.LIZ.videoItemParams.getEventType(), C1671410tUG.LIZIZ(this.LIZ.videoItemParams), false) && !z))) {
                            return true;
                        }
                    }
                    FeedLongPressLayoutPresenter feedLongPressLayoutPresenter2 = this.LIZ;
                    if (feedLongPressLayoutPresenter2.i) {
                        feedLongPressLayoutPresenter2.i = false;
                    }
                    List<InterfaceC1401710mTG> listX = feedLongPressLayoutPresenter2.X();
                    if (!(listX instanceof Collection) || !listX.isEmpty()) {
                        Iterator<T> it = listX.iterator();
                        while (it.hasNext()) {
                            if (((InterfaceC1401710mTG) it.next()).Ff()) {
                                return true;
                            }
                        }
                    }
                    return false;
                }
            });
        }
        LongPressLayout longPressLayout7 = this.e;
        if (longPressLayout7 != null) {
            longPressLayout7.setOnLongPressSeekBarListener(new OnLongPressInterceptListener() { // from class: X.0tRE
                @Override // com.ss.android.ugc.aweme.feed.listener.OnLongPressInterceptListener
                public final boolean onLongPressIntercept(float f, float f2) {
                    if (C1679760thj.LIZ(this.LIZ.getQContext().activity(), (int) f, (int) f2)) {
                        return true;
                    }
                    return false;
                }
            });
        }
        LongPressLayout longPressLayout8 = this.e;
        if (longPressLayout8 != null) {
            longPressLayout8.setInterceptListener(new OnLongPressInterceptListener() { // from class: X.0tRK
                /* JADX WARN: Removed duplicated region for block: B:61:0x00de  */
                @Override // com.ss.android.ugc.aweme.feed.listener.OnLongPressInterceptListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final boolean onLongPressIntercept(float r6, float r7) {
                    /*
                        Method dump skipped, instructions count: 312
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1669590tRK.onLongPressIntercept(float, float):boolean");
                }
            });
        }
        if (LPP2FastSpeedConfig.LIZ()) {
            C1025120cfr c1025120cfr = this.videoItemParams.feedItemFragment;
            if (c1025120cfr != null && (feedItemFragmentVMLIZ = C783410UhU.LIZ(c1025120cfr)) != null) {
                mutableSharedFlow = feedItemFragmentVMLIZ.o5;
            } else {
                mutableSharedFlow = null;
            }
            VideoItemParams videoItemParams = this.videoItemParams;
            Intrinsics.checkNotNullExpressionValue(videoItemParams, "videoItemParams");
            LPPToFastSpeedHelper lPPToFastSpeedHelper = new LPPToFastSpeedHelper(videoItemParams, LPPToFastSpeedHelper.Scene.FEED, new InterfaceC1669670tRS() { // from class: X.0tiM
                @Override // X.InterfaceC1669670tRS
                public final void LIZIZ() {
                    MutableSharedFlow<AbstractC1680200tiR> mutableSharedFlow2 = mutableSharedFlow;
                    if (mutableSharedFlow2 != null) {
                        mutableSharedFlow2.tryEmit(C1680220tiT.LIZ);
                    }
                }

                @Override // X.InterfaceC1669670tRS
                public final void LIZJ() {
                    MutableSharedFlow<AbstractC1680200tiR> mutableSharedFlow2 = mutableSharedFlow;
                    if (mutableSharedFlow2 != null) {
                        mutableSharedFlow2.tryEmit(C1680210tiS.LIZ);
                    }
                }

                @Override // X.InterfaceC1669670tRS
                public final void LIZ(String scene) {
                    Intrinsics.checkNotNullParameter(scene, "scene");
                    MutableSharedFlow<AbstractC1680200tiR> mutableSharedFlow2 = mutableSharedFlow;
                    if (mutableSharedFlow2 != null) {
                        mutableSharedFlow2.tryEmit(C1680230tiU.LIZ);
                    }
                }
            });
            VideoItemParams videoItemParams2 = this.videoItemParams;
            if (videoItemParams2 != null && (interfaceC2195308c8 = videoItemParams2.mFeedUGView) != null) {
                rootView = interfaceC2195308c8.getRootView();
            }
            if ((rootView instanceof VideoViewHolderRootView) && (videoViewHolderRootView = (VideoViewHolderRootView) rootView) != null) {
                videoViewHolderRootView.setLpp2FastSpeedListener(lPPToFastSpeedHelper);
            }
            this.f9885m = lPPToFastSpeedHelper;
        }
        LongPressLayout longPressLayout9 = this.e;
        final Context context = getQContext().context();
        if (longPressLayout9 != null) {
            longPressLayout9.setTimeInterval(C0UMS.LIZ());
            ViewCompat.setAccessibilityDelegate(longPressLayout9, new AccessibilityDelegateCompat() { // from class: X.0tRG
                /* JADX WARN: Removed duplicated region for block: B:15:0x006c  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZ(android.view.View r6) {
                    /*
                        r5 = this;
                        com.ss.android.ugc.aweme.feed.long_press.presenter.FeedLongPressLayoutPresenter r0 = r5.a
                        com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.f
                        boolean r0 = X.C21629519e6.LJJJIL(r0)
                        r3 = 2
                        if (r0 != 0) goto L70
                        com.ss.android.ugc.aweme.feed.long_press.presenter.FeedLongPressLayoutPresenter r0 = r5.a
                        com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.f
                        boolean r0 = X.C21629519e6.LJJIFFI(r0)
                        if (r0 != 0) goto L70
                        X.0u2J r4 = X.C1692520u2J.LIZIZ
                        com.ss.android.ugc.aweme.feed.long_press.presenter.FeedLongPressLayoutPresenter r0 = r5.a
                        com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.f
                        boolean r0 = r4.LJFF(r0)
                        if (r0 != 0) goto L6c
                        com.ss.android.ugc.aweme.feed.long_press.presenter.FeedLongPressLayoutPresenter r0 = r5.a
                        com.ss.android.ugc.aweme.feed.model.Aweme r2 = r0.f
                        com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r0.videoItemParams
                        X.0tB6 r0 = r0.mFeedContext
                        com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext r1 = r0.feedPlayerContext()
                        com.ss.android.ugc.aweme.feed.long_press.presenter.FeedLongPressLayoutPresenter r0 = r5.a
                        com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.f
                        int r0 = r1.currentPosition(r0)
                        java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                        boolean r0 = r4.LJI(r2, r0)
                        if (r0 != 0) goto L6c
                        r0 = 1
                        r6.setImportantForAccessibility(r0)
                    L43:
                        com.ss.android.ugc.aweme.feed.long_press.presenter.FeedLongPressLayoutPresenter r0 = r5.a
                        com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r0.videoItemParams
                        X.0tB6 r0 = r0.mFeedContext
                        com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext r1 = r0.feedPlayerContext()
                        com.ss.android.ugc.aweme.feed.long_press.presenter.FeedLongPressLayoutPresenter r0 = r5.a
                        com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r0.videoItemParams
                        com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
                        boolean r0 = r1.LJIJJLI(r0)
                        if (r0 == 0) goto L74
                        android.content.Context r0 = r2
                        android.content.res.Resources r1 = r0.getResources()
                        r0 = 2131827834(0x7f111c7a, float:1.9288592E38)
                        java.lang.String r0 = r1.getString(r0)
                        r6.setContentDescription(r0)
                        return
                    L6c:
                        r6.setImportantForAccessibility(r3)
                        goto L43
                    L70:
                        r6.setImportantForAccessibility(r3)
                        goto L43
                    L74:
                        android.content.Context r0 = r2
                        android.content.res.Resources r1 = r0.getResources()
                        r0 = 2131827841(0x7f111c81, float:1.9288606E38)
                        java.lang.String r0 = r1.getString(r0)
                        r6.setContentDescription(r0)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1669550tRG.LIZ(android.view.View):void");
                }

                @Override // androidx.core.view.AccessibilityDelegateCompat
                public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    LIZ(host);
                }

                @Override // androidx.core.view.AccessibilityDelegateCompat
                public void onPopulateAccessibilityEvent(View host, AccessibilityEvent event) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(event, "event");
                    super.onPopulateAccessibilityEvent(host, event);
                    LIZ(host);
                }

                @Override // androidx.core.view.AccessibilityDelegateCompat
                public final boolean performAccessibilityAction(View host, int i, Bundle bundle) {
                    QLiveData<Boolean> qLiveData;
                    Intrinsics.checkNotNullParameter(host, "host");
                    if (i != 16) {
                        if (i == 64) {
                            LIZ(host);
                        }
                        return super.performAccessibilityAction(host, i, bundle);
                    }
                    if (this.a.videoItemParams.mFeedContext.feedPlayerContext().LJIJJLI(this.a.videoItemParams.getAweme())) {
                        FeedItemFragmentVM feedItemFragmentVM = this.a.g;
                        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.g5) != null) {
                            qLiveData.setValue(Boolean.TRUE);
                            return true;
                        }
                        return true;
                    }
                    this.a.videoItemParams.mFeedContext.feedPlayerContext().LJJIL(this.a.videoItemParams.getAweme());
                    return true;
                }
            });
        }
    }

    @Override // X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        MutableLiveData<Boolean> mutableLiveData;
        QLiveData<Pair<Float, Float>> qLiveData;
        QLiveData<String> qLiveData2;
        QLiveData<Boolean> qLiveData3;
        QLiveData<String> qLiveData4;
        QLiveData<String> qLiveData5;
        QLiveData<Boolean> qLiveData6;
        super.observeVM(fragment);
        if (fragment == null) {
            return;
        }
        this.g = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment);
        this.h = PhotosService.LIZIZ.getFeedSlidesPhotosVM(fragment);
        FeedItemFragmentVM feedItemFragmentVM = this.g;
        if (feedItemFragmentVM != null && (qLiveData6 = feedItemFragmentVM.i5) != null) {
            qLiveData6.observe(fragment, new AObjectS170S0100000_33(this, 169));
        }
        String eventType = this.videoItemParams.getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
        LongPressPanelParams longPressPanelParamsLIZIZ = C1091270eOY.LIZIZ(eventType);
        String enterFrom = longPressPanelParamsLIZIZ.LIZIZ();
        Map<String, Boolean> preloadMap = C1091340eOf.LJI;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(preloadMap, "preloadMap");
        String strLIZ = C1091270eOY.LIZ(enterFrom);
        if (!Intrinsics.areEqual(((LinkedHashMap) preloadMap).get(strLIZ), Boolean.TRUE) && !C1091390eOk.LIZ.getBoolean(strLIZ, false) && LPPFunctionConfig.LIZ(enterFrom)) {
            AObjectS80S0200000_24 aObjectS80S0200000_24 = new AObjectS80S0200000_24(this, longPressPanelParamsLIZIZ, 9);
            this.k = aObjectS80S0200000_24;
            FeedItemFragmentVM feedItemFragmentVM2 = this.g;
            if (feedItemFragmentVM2 != null && (qLiveData5 = feedItemFragmentVM2.k) != null) {
                qLiveData5.observe(fragment, aObjectS80S0200000_24);
            }
            this.l = aObjectS80S0200000_24;
            FeedItemFragmentVM feedItemFragmentVM3 = this.g;
            if (feedItemFragmentVM3 != null && (qLiveData4 = feedItemFragmentVM3.l) != null) {
                qLiveData4.observe(fragment, aObjectS80S0200000_24);
            }
        }
        FeedItemFragmentVM feedItemFragmentVM4 = this.g;
        if (feedItemFragmentVM4 != null && (qLiveData3 = feedItemFragmentVM4.l5) != null) {
            qLiveData3.observe(fragment, new AObjectS170S0100000_33(this, 170));
        }
        FeedItemFragmentVM feedItemFragmentVM5 = this.g;
        if (feedItemFragmentVM5 != null && (qLiveData2 = feedItemFragmentVM5.j5) != null) {
            qLiveData2.observe(fragment, new AObserverS263S0100000_33(this, 104), false);
        }
        FeedItemFragmentVM feedItemFragmentVM6 = this.g;
        if (feedItemFragmentVM6 != null && (qLiveData = feedItemFragmentVM6.k5) != null) {
            qLiveData.observe(fragment, new AObserverS263S0100000_33(this, 105), false);
        }
        FeedPinchService feedPinchService = FeedPinchService.INSTANCE;
        IPinchViewModel pinchViewModel = feedPinchService.getPinchViewModel(getQContext().activity(), this.videoItemParams.getEventType());
        if (pinchViewModel != null) {
            pinchViewModel.xA0(fragment, new AObjectS170S0100000_33(this, 171));
        }
        IPinchViewModel pinchViewModel2 = feedPinchService.getPinchViewModel(getQContext().activity(), this.videoItemParams.getEventType());
        if (pinchViewModel2 != null) {
            pinchViewModel2.FC0(fragment, new AObjectS170S0100000_33(this, 172));
        }
        FeedItemFragmentVM feedItemFragmentVM7 = this.g;
        if (feedItemFragmentVM7 != null && (mutableLiveData = feedItemFragmentVM7.n5) != null) {
            mutableLiveData.observe(fragment, new C513960Jyx(new ALambdaS917S0100000_33(this, 270)));
        }
    }
}
