package com.ss.android.ugc.aweme.guide.edgeleftslideguide;

import X.C0LNW;
import X.C1025120cfr;
import X.C112J;
import X.C112K;
import X.C1232770i4m;
import X.C1377010lpQ;
import X.C1399870mQI;
import X.C1690660tzJ;
import X.C1BS2;
import X.C2243671Cl0;
import X.InterfaceC1659530tB6;
import X.InterfaceC1669460tR7;
import X.InterfaceC21632519ea;
import X.InterfaceC21635219f1;
import Y.AObjectS138S0300000_44;
import Y.AObjectS181S0100000_44;
import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.experiment.EdgeLeftSlideGuideInitExp;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.homepage.api.ui.HomePageUIFrameService;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.main.uiApiImpl.HomePageUIFrameServiceImpl;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes40.dex */
public class BaseEdgeLeftSlideGuideComponent extends AbsFeedComponent implements InterfaceC21635219f1 {
    public static final /* synthetic */ int p = 0;
    public final Lazy j;
    public boolean k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f10326m;
    public boolean n;
    public boolean o;

    public String LJLIL() {
        return getEventType();
    }

    public final C1377010lpQ LJLJI() {
        return (C1377010lpQ) this.j.getValue();
    }

    public static boolean LJLJL() {
        C1BS2 iMFViewPagerAbility = EzHomePage.INSTANCE.getIMFViewPagerAbility();
        if (iMFViewPagerAbility == null || iMFViewPagerAbility.U30() == iMFViewPagerAbility.getCount() - 1) {
            return true;
        }
        return false;
    }

    public final void LJLJJLL() {
        if (!this.f10326m) {
            return;
        }
        C1377010lpQ c1377010lpQLJLJI = LJLJI();
        if (c1377010lpQLJLJI != null && c1377010lpQLJLJI.LJIIJ) {
            C1377010lpQ c1377010lpQLJLJI2 = LJLJI();
            if (c1377010lpQLJLJI2 != null) {
                c1377010lpQLJLJI2.LJII.cancelAnimation();
            }
        } else {
            C1377010lpQ c1377010lpQLJLJI3 = LJLJI();
            if (c1377010lpQLJLJI3 != null) {
                c1377010lpQLJLJI3.LIZ(false);
            }
        }
        this.o = false;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        C1377010lpQ c1377010lpQLJLJI;
        super.onDestroyView();
        if (((Boolean) EdgeLeftSlideGuideInitExp.LIZ.getValue()).booleanValue()) {
            if (this.f10326m && (c1377010lpQLJLJI = LJLJI()) != null) {
                ((ArrayList) c1377010lpQLJLJI.LJIILIIL).clear();
                return;
            }
            return;
        }
        C1377010lpQ c1377010lpQLJLJI2 = LJLJI();
        if (c1377010lpQLJLJI2 == null) {
            return;
        }
        ((ArrayList) c1377010lpQLJLJI2.LJIILIIL).clear();
    }

    public boolean LJJZ() {
        if (!this.k) {
            if (!LJLJL()) {
                String str = C1399870mQI.LIZ;
                String eventType = LJLIL();
                Intrinsics.checkNotNullParameter(eventType, "eventType");
                if (C1399870mQI.LIZJ < 2 && !Intrinsics.areEqual(C1399870mQI.LIZIZ, C1399870mQI.LIZ)) {
                    LinkedHashMap linkedHashMap = (LinkedHashMap) C1399870mQI.LIZLLL;
                    Object objValueOf = linkedHashMap.get(eventType);
                    if (objValueOf == null) {
                        objValueOf = Boolean.valueOf(C1399870mQI.LJ.getBoolean(eventType, false));
                        linkedHashMap.put(eventType, objValueOf);
                    }
                    if (!((Boolean) objValueOf).booleanValue() && LJL()) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        if (!LJLJL() && LJL()) {
            return true;
        }
        return false;
    }

    public final boolean LJL() {
        InterfaceC21632519ea interfaceC21632519ea;
        ITopTabAbility topTabAbility;
        String strCurrentShowTab;
        int edgeLeftSlideWidth;
        int screenWidth;
        if (LJLJL()) {
            return false;
        }
        ActivityResultCaller fragment = getFragment();
        String strCurrentShowTab2 = null;
        if (!(fragment instanceof InterfaceC21632519ea) || (interfaceC21632519ea = (InterfaceC21632519ea) fragment) == null || !interfaceC21632519ea.Ts(false)) {
            return false;
        }
        HomePageUIFrameService homePageUIFrameServiceCreateHomePageUIFrameServicebyMonsterPlugin = HomePageUIFrameServiceImpl.createHomePageUIFrameServicebyMonsterPlugin(false);
        if (homePageUIFrameServiceCreateHomePageUIFrameServicebyMonsterPlugin.getEdgeLeftSlideGuideEnable()) {
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility != null) {
                strCurrentShowTab2 = bottomTabAbility.currentShowTab();
            }
            if (!Intrinsics.areEqual(strCurrentShowTab2, "homepage_home") || (topTabAbility = EzHomePage.getTopTabAbility()) == null || (strCurrentShowTab = topTabAbility.currentShowTab(true)) == null || (edgeLeftSlideWidth = homePageUIFrameServiceCreateHomePageUIFrameServicebyMonsterPlugin.getEdgeLeftSlideWidth(strCurrentShowTab)) <= 0 || (screenWidth = ScreenUtils.getScreenWidth(getContext())) <= 0 || MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, edgeLeftSlideWidth, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) >= screenWidth / 3) {
                return false;
            }
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handlePauseP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handlePauseP(params);
        LJLJJLL();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseEdgeLeftSlideGuideComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 368));
        this.l = 100;
    }

    @Override // X.InterfaceC21635219f1
    public final void LJJII(C2243671Cl0 listener) {
        if (LJJZ()) {
            this.o = true;
            C1377010lpQ c1377010lpQLJLJI = LJLJI();
            if (c1377010lpQLJLJI != null) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                ((ArrayList) c1377010lpQLJLJI.LJIILIIL).add(listener);
            }
            C1377010lpQ c1377010lpQLJLJI2 = LJLJI();
            if (c1377010lpQLJLJI2 != null) {
                c1377010lpQLJLJI2.LJ(true);
                return;
            }
            return;
        }
        listener.onDismiss();
        this.o = false;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageScrollStateChanged(int i) {
        Context context;
        Fragment fragment;
        if (i == 0) {
            if (LJJZ()) {
                if (!this.k && this.n && (context = getContext()) != null && (fragment = getFragment()) != null) {
                    EdgeLeftSlideTrigger edgeLeftSlideTrigger = EdgeLeftSlideTrigger.LIZ;
                    edgeLeftSlideTrigger.getClass();
                    PopViewManager.LJIIIIZZ(fragment, new String[]{C0LNW.LIZ(edgeLeftSlideTrigger)}, new ALambdaS875S0100000_44(this, 363));
                    this.o = true;
                    PopViewManager.LJIIJJI(C112K.LIZ(C112J.LIZJ, context, fragment), edgeLeftSlideTrigger);
                    return;
                }
                return;
            }
            if (!this.o) {
                return;
            }
            PopViewManager.LIZ(EdgeLeftSlideTrigger.LIZ);
            LJLJJLL();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        IFeedViewHolder currentViewHolder;
        VideoItemParams videoItemParams;
        C1025120cfr c1025120cfr;
        FeedItemFragmentVM feedVM;
        QLiveData<Float> qLiveData;
        super.onPageSelected(i);
        boolean z = true;
        if (i < 1) {
            z = false;
        }
        this.n = z;
        if (this.k && (currentViewHolder = getCurrentViewHolder()) != null && (videoItemParams = currentViewHolder.getVideoItemParams()) != null && (c1025120cfr = videoItemParams.feedItemFragment) != null) {
            FeedPinchService feedPinchService = FeedPinchService.INSTANCE;
            IPinchViewModel pinchViewModel = feedPinchService.getPinchViewModel(getNullableActivity(), getEventType());
            InterfaceC1669460tR7 speedService = feedPinchService.getSpeedService();
            IFeedViewHolder currentViewHolder2 = getCurrentViewHolder();
            if (currentViewHolder2 != null && (feedVM = currentViewHolder2.getFeedVM()) != null && (qLiveData = feedVM.u2) != null) {
                qLiveData.observe(c1025120cfr, new AObjectS138S0300000_44(this, pinchViewModel, speedService, 1));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        IPinchViewModel pinchViewModel;
        Fragment fragment = getFragment();
        if (fragment != null) {
            FragmentActivity activity = LJJLIIJ();
            Intrinsics.checkNotNullParameter(activity, "activity");
            C1232770i4m c1232770i4m = (C1232770i4m) ViewModelProviders.of(activity).get(C1232770i4m.class);
            AObjectS181S0100000_44 aObjectS181S0100000_44 = new AObjectS181S0100000_44(this, 201);
            c1232770i4m.getClass();
            c1232770i4m.a.observe(fragment, aObjectS181S0100000_44);
        }
        HomePageUIFrameService homePageUIFrameServiceCreateHomePageUIFrameServicebyMonsterPlugin = HomePageUIFrameServiceImpl.createHomePageUIFrameServicebyMonsterPlugin(false);
        if (homePageUIFrameServiceCreateHomePageUIFrameServicebyMonsterPlugin != null) {
            this.k = homePageUIFrameServiceCreateHomePageUIFrameServicebyMonsterPlugin.isFullGuideMigratePizza();
            this.l = homePageUIFrameServiceCreateHomePageUIFrameServicebyMonsterPlugin.getFullGuideTriggerPlayProgress();
            if (this.k) {
                PopViewManager.LJIILLIIL("EdgeLeftSlideRegistry");
            }
        }
        Fragment fragment2 = getFragment();
        if (fragment2 != null && (pinchViewModel = FeedPinchService.INSTANCE.getPinchViewModel(getNullableActivity(), getEventType())) != null) {
            pinchViewModel.TI0(fragment2, new AObjectS181S0100000_44(this, CameraPositionSearchWaitTime.DEFAULT));
        }
    }
}
