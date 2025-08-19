package com.ss.android.ugc.aweme.openplatform.cardmanagement;

import X.AbstractC2201941Azt;
import X.C0XNL;
import X.C1369990le6;
import X.C1428205bh;
import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tabs.DuxTabLayout;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.openplatform.cardmanagement.tab.CanNotSelectOpenVideoFragment;
import com.ss.android.ugc.aweme.openplatform.cardmanagement.tab.CanSelectOpenVideoFragment;
import com.ss.android.ugc.aweme.openplatform.cardmanagement.tab.OpenVideoTab;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class ProductionVideoScene extends AbstractC2201941Azt {
    public CanNotSelectOpenVideoFragment canNotSelectOpenVideoFragment;
    public CanSelectOpenVideoFragment canSelectOpenVideoFragment;
    public final Lazy viewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 597));
    public final Lazy tabNavigator$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 596));
    public final Lazy viewPager$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 598));

    @Override // com.bytedance.scene.Scene
    public void onResume() {
        super.onResume();
    }

    private final DuxTabLayout getTabNavigator() {
        return (DuxTabLayout) this.tabNavigator$delegate.getValue();
    }

    private final ViewPager getViewPager() {
        return (ViewPager) this.viewPager$delegate.getValue();
    }

    public final ProductionViewModel getViewModel() {
        return (ProductionViewModel) this.viewModel$delegate.getValue();
    }

    private final void initView() throws Resources.NotFoundException {
        View viewRequireViewById = requireViewById(R.id.uu__res_0x7f0a88d8);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewRequireViewById, R.id.back_btn), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.openplatform.cardmanagement.ProductionVideoScene.initView.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, AnonymousClass1.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(AnonymousClass1 anonymousClass1, View view) {
                String simpleName;
                ProductionVideoScene.this.getViewModel().cl1(20013, "Sharing canceled");
                ProductionVideoScene.this.getViewModel().bl1("dysdk_video_manage_click", AFLambdaS365S0000000_12.get$arr$(541));
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass1.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.car30.ProductionVideoScene$initView$1", "com_ss_android_ugc_aweme_openplatform_cardmanagement_ProductionVideoScene$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewRequireViewById, R.id.right_btn), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.openplatform.cardmanagement.ProductionVideoScene.initView.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, AnonymousClass2.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(AnonymousClass2 anonymousClass2, View view) {
                String simpleName;
                anonymousClass2.getClass();
                if (!C1428205bh.LIZ(ProductionVideoScene.this.getView(), 1200L)) {
                    ProductionViewModel viewModel = ProductionVideoScene.this.getViewModel();
                    Activity activityRequireActivity = ProductionVideoScene.this.requireActivity();
                    Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
                    Integer numValueOf = Integer.valueOf(R.style.__res_0x7f1209b2);
                    viewModel.getClass();
                    ProductionViewModel.el1(activityRequireActivity, numValueOf);
                    ProductionVideoScene.this.getViewModel().bl1("dysdk_video_manage_click", AFLambdaS387S0000000_29.get$arr$(156));
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass2.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.car30.ProductionVideoScene$initView$2", "com_ss_android_ugc_aweme_openplatform_cardmanagement_ProductionVideoScene$initView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewRequireViewById, R.id._0gx_res_0x7f0aac7d);
        RoundingParams roundingParams = new RoundingParams();
        roundingParams.setRoundAsCircle(true);
        roundingParams.setBorderColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#33FFFFFF"));
        roundingParams.setBorderWidth(UIUtils.dip2Px(getActivity(), 1.5f));
        simpleDraweeView.getHierarchy().setRoundingParams(roundingParams);
        simpleDraweeView.getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.FIT_CENTER);
        simpleDraweeView.setImageURI((String) getViewModel().e.getValue());
        initViewPager();
    }

    private final void initViewPager() throws Resources.NotFoundException {
        getViewPager().setOffscreenPageLimit(2);
        Activity activityRequireActivity = requireActivity();
        Intrinsics.checkNotNull(activityRequireActivity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        final FragmentManager supportFragmentManager = ((FragmentActivity) activityRequireActivity).getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        ViewPager viewPager = getViewPager();
        final C1369990le6 c1369990le6 = (C1369990le6) getViewModel().n.getValue();
        final ALambdaS913S0100000_29 aLambdaS913S0100000_29 = new ALambdaS913S0100000_29(this, 458);
        viewPager.setAdapter(new FragmentPagerAdapter(supportFragmentManager, c1369990le6, aLambdaS913S0100000_29) { // from class: X.0le5
            public final C1369990le6 a;
            public final Function1<OpenVideoTab, Fragment> b;

            @Override // androidx.viewpager.widget.PagerAdapter
            public final int getCount() {
                return ((ArrayList) this.a.LIZ).size();
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.fragment.app.FragmentPagerAdapter
            public final Fragment getItem(int i) {
                Object obj;
                Function1<OpenVideoTab, Fragment> function1 = this.b;
                C1369990le6 c1369990le62 = this.a;
                if (i < ((ArrayList) c1369990le62.LIZ).size()) {
                    obj = ((ArrayList) c1369990le62.LIZ).get(i);
                } else {
                    obj = null;
                }
                return (Fragment) function1.invoke(obj);
            }

            @Override // androidx.viewpager.widget.PagerAdapter
            public final CharSequence getPageTitle(int i) {
                OpenVideoTab openVideoTab;
                C1369990le6 c1369990le62 = this.a;
                if (i >= ((ArrayList) c1369990le62.LIZ).size() || (openVideoTab = (OpenVideoTab) ((ArrayList) c1369990le62.LIZ).get(i)) == null) {
                    return null;
                }
                return openVideoTab.getTitle();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(supportFragmentManager);
                Intrinsics.checkNotNullParameter(supportFragmentManager, "fm");
                Intrinsics.checkNotNullParameter(c1369990le6, "tabData");
                Intrinsics.checkNotNullParameter(aLambdaS913S0100000_29, "onGetFragment");
                this.a = c1369990le6;
                this.b = aLambdaS913S0100000_29;
            }
        });
        getViewPager().addOnPageChangeListener(new ViewPager.SimpleOnPageChangeListener() { // from class: X.0le3
            @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
            }
        });
        getTabNavigator().setupWithViewPager(getViewPager());
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public void onActivityCreated(Bundle bundle) throws Resources.NotFoundException {
        super.onActivityCreated(bundle);
        initView();
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public /* bridge */ /* synthetic */ View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d29ff, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
