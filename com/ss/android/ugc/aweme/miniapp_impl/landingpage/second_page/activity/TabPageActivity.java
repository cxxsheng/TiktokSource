package com.ss.android.ugc.aweme.miniapp_impl.landingpage.second_page.activity;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C20228113ye;
import X.InterfaceC817150Vuo;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.ec.common.api.xigua.AccessibilityUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.titlebar.NormalTitleBar;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.google.android.material.tabs.TabLayout;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.model.HomePageLandingParam;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.second_page.activity.SearchPageActivity;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.second_page.activity.TabPageActivity;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.second_page.adapter.g;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class TabPageActivity extends AmeSSActivity {
    public ViewPager a;
    public TabLayout b;
    public g c;
    public ImmersionBar d;
    public View e;
    public NormalTitleBar f;
    public int j;

    /* renamed from: m, reason: collision with root package name */
    public HomePageLandingParam f11250m;
    public ArrayList<Integer> g = new ArrayList<>();
    public ArrayList<String> h = new ArrayList<>();
    public ArrayList<String> i = new ArrayList<>();
    public int k = 1;
    public String l = "";

    public static final class a {
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        super.onBackPressed();
        overridePendingTransition(R.anim.__res_0x7f010015, R.anim.__res_0x7f010017);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar immersionBar = this.d;
        if (immersionBar != null) {
            immersionBar.destroy();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min.lan1.sec7.act.TabPageActivity", "com_ss_android_ugc_aweme_miniapp_impl_landingpage_second_page_activity_TabPageActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.min.lan1.sec7.act.TabPageActivity", "com_ss_android_ugc_aweme_miniapp_impl_landingpage_second_page_activity_TabPageActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        StatusBarUtil.setStatusBarColor(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.BGPrimary));
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarDarkFont(!TiktokSkinHelper.isNightMode());
        this.d = immersionBarWith;
        immersionBarWith.init();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws Resources.NotFoundException {
        HomePageLandingParam homePageLandingParam;
        TabLayout.TabView tabView;
        ViewGroup.LayoutParams layoutParams;
        ImageView endBtn;
        String name = TabPageActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0123);
        ArrayList<Integer> integerArrayListExtra = getIntent().getIntegerArrayListExtra("model_code_list");
        if (integerArrayListExtra == null) {
            integerArrayListExtra = new ArrayList<>();
        }
        this.g = integerArrayListExtra;
        ArrayList<String> stringArrayListExtra = getIntent().getStringArrayListExtra("tab_name_list");
        if (stringArrayListExtra == null) {
            stringArrayListExtra = new ArrayList<>();
        }
        this.h = stringArrayListExtra;
        ArrayList<String> stringArrayListExtra2 = getIntent().getStringArrayListExtra("tab_tag_list");
        if (stringArrayListExtra2 == null) {
            stringArrayListExtra2 = new ArrayList<>();
        }
        this.i = stringArrayListExtra2;
        this.j = getIntent().getIntExtra("current_tab_index", 0);
        this.k = getIntent().getIntExtra("from_source", 1);
        String stringExtra = getIntent().getStringExtra("log_extra");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.l = stringExtra;
        Serializable serializableExtra = getIntent().getSerializableExtra("homepage_param_dict");
        if (serializableExtra instanceof HomePageLandingParam) {
            homePageLandingParam = (HomePageLandingParam) serializableExtra;
        } else {
            homePageLandingParam = null;
        }
        this.f11250m = homePageLandingParam;
        View viewFindViewById = findViewById(R.id.znt);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.a = (ViewPager) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.zws);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.b = (TabLayout) viewFindViewById2;
        this.e = findViewById(R.id.q_1_res_0x7f0a7278);
        NormalTitleBar normalTitleBar = (NormalTitleBar) findViewById(R.id.q_2_res_0x7f0a7279);
        this.f = normalTitleBar;
        if (normalTitleBar != null && (endBtn = normalTitleBar.getEndBtn()) != null) {
            endBtn.setContentDescription(getString(R.string.__res_0x7f115bdb));
        }
        NormalTitleBar normalTitleBar2 = this.f;
        if (normalTitleBar2 != null) {
            TimonTransmit.android_view_View_post(normalTitleBar2, new Runnable() { // from class: X.0i3K
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Rect rect = new Rect();
                    NormalTitleBar normalTitleBar3 = this.a.f;
                    if (normalTitleBar3 != null) {
                        normalTitleBar3.getGlobalVisibleRect(rect);
                    }
                    this.a.getClass();
                }
            });
        }
        NormalTitleBar normalTitleBar3 = this.f;
        if (normalTitleBar3 != null) {
            normalTitleBar3.setOnTitleBarClickListener(new InterfaceC817150Vuo() { // from class: X.0i3J
                @Override // X.InterfaceC817150Vuo
                public final void onBackClick(View view) {
                    this.a.finish();
                    this.a.overridePendingTransition(R.anim.__res_0x7f010015, R.anim.__res_0x7f010017);
                }

                @Override // X.InterfaceC817150Vuo
                public final void onEndBtnClick(View view) {
                    TabPageActivity tabPageActivity = this.a;
                    tabPageActivity.getClass();
                    Intent intent = new Intent(tabPageActivity, (Class<?>) SearchPageActivity.class);
                    intent.putExtra("enter_from", tabPageActivity.k);
                    intent.putExtra("log_extra", tabPageActivity.l);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(tabPageActivity, intent);
                    tabPageActivity.overridePendingTransition(R.anim.__res_0x7f010016, R.anim.__res_0x7f010018);
                    C20231413zB.LJIIZILJ(this.a.k);
                }
            });
        }
        View view = this.e;
        if (view != null && (layoutParams = view.getLayoutParams()) != null) {
            layoutParams.height = StatusBarUtil.getStatusBarHeight();
        }
        this.c = new g(getSupportFragmentManager());
        if (this.g.size() != this.h.size() && this.g.size() != this.i.size()) {
            BdpLogger.e("TabPageActivity", "非法数据");
        } else {
            int size = this.g.size();
            for (int i = 0; i < size; i++) {
                g gVar = this.c;
                if (gVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    gVar = null;
                }
                Integer num = this.g.get(i);
                Intrinsics.checkNotNullExpressionValue(num, "get(...)");
                int iIntValue = num.intValue();
                String str = this.i.get(i);
                Intrinsics.checkNotNullExpressionValue(str, "get(...)");
                String tag = str;
                int i2 = this.k;
                String logExtra = this.l;
                HomePageLandingParam homePageLandingParam2 = this.f11250m;
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(logExtra, "logExtra");
                C20228113ye c20228113ye = new C20228113ye();
                Bundle bundle2 = new Bundle();
                bundle2.putInt("model_code", iIntValue);
                bundle2.putString("tab_tag", tag);
                bundle2.putInt("from_source", i2);
                bundle2.putString("log_extra", logExtra);
                bundle2.putSerializable("homepage_param_dict", homePageLandingParam2);
                c20228113ye.setArguments(bundle2);
                String str2 = this.h.get(i);
                ((ArrayList) gVar.a).add(c20228113ye);
                ((ArrayList) gVar.b).add(str2);
                TabLayout tabLayout = this.b;
                if (tabLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                    tabLayout = null;
                }
                TabLayout tabLayout2 = this.b;
                if (tabLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                    tabLayout2 = null;
                }
                TabLayout.Tab tabNewTab = tabLayout2.newTab();
                tabNewTab.setText(this.h.get(i));
                tabLayout.addTab(tabNewTab);
                TabLayout tabLayout3 = this.b;
                if (tabLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                    tabLayout3 = null;
                }
                TabLayout.Tab tabAt = tabLayout3.getTabAt(i);
                if (tabAt != null) {
                    tabView = tabAt.view;
                } else {
                    tabView = null;
                }
                AccessibilityUtils.setContentDescriptionWithButtonType(tabView, this.h.get(i));
            }
        }
        ViewPager viewPager = this.a;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager = null;
        }
        g gVar2 = this.c;
        if (gVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            gVar2 = null;
        }
        viewPager.setAdapter(gVar2);
        TabLayout tabLayout4 = this.b;
        if (tabLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            tabLayout4 = null;
        }
        ViewPager viewPager2 = this.a;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager2 = null;
        }
        tabLayout4.setupWithViewPager(viewPager2);
        ViewPager viewPager3 = this.a;
        if (viewPager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager3 = null;
        }
        viewPager3.setOffscreenPageLimit(this.h.size() - 1);
        ViewPager viewPager4 = this.a;
        if (viewPager4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager4 = null;
        }
        viewPager4.setCurrentItem(this.j);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), TabPageActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
