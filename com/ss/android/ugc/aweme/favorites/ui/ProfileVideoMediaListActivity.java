package com.ss.android.ugc.aweme.favorites.ui;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C1308230k2U;
import X.C2186171AaS;
import X.C283470Ax4;
import Y.ACListenerS40S0100000_2;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.favorites.ui.MediaPlayletListFragment;
import com.ss.android.ugc.aweme.favorites.ui.ProfileVideoMediaListActivity;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.setting.param.ProfileMediaParam;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class ProfileVideoMediaListActivity extends AmeSSActivity {
    public static final /* synthetic */ int e = 0;
    public DmtTabLayout a;
    public ViewPager b;
    public C1308230k2U c;
    public ProfileMediaParam d;

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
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
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fav1.ui.ProfileVideoMediaListActivity", "com_ss_android_ugc_aweme_favorites_ui_ProfileVideoMediaListActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.fav1.ui.ProfileVideoMediaListActivity", "com_ss_android_ugc_aweme_favorites_ui_ProfileVideoMediaListActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Type inference failed for: r0v24, types: [X.0k2U] */
    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws Resources.NotFoundException {
        String name = ProfileVideoMediaListActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d3278);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.back_btn), new ACListenerS40S0100000_2(this, 2018));
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarColor(R.color.BGPrimary);
        immersionBarWith.autoStatusBarDarkModeEnable(true);
        immersionBarWith.init();
        ProfileMediaParam profileMediaParam = (ProfileMediaParam) getIntent().getSerializableExtra("param");
        if (profileMediaParam == null) {
            profileMediaParam = new ProfileMediaParam(null, null, null, true, false, false, null);
        }
        this.d = profileMediaParam;
        View viewFindViewById = findViewById(R.id.wn6);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        DmtTabLayout dmtTabLayout = (DmtTabLayout) viewFindViewById;
        this.a = dmtTabLayout;
        ViewPager viewPager = null;
        if (dmtTabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTabLayout");
            dmtTabLayout = null;
        }
        dmtTabLayout.setCustomTabViewResId(R.layout.__res_0x7f0d330a);
        DmtTabLayout dmtTabLayout2 = this.a;
        if (dmtTabLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTabLayout");
            dmtTabLayout2 = null;
        }
        dmtTabLayout2.setTabGravity(1);
        DmtTabLayout dmtTabLayout3 = this.a;
        if (dmtTabLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTabLayout");
            dmtTabLayout3 = null;
        }
        dmtTabLayout3.setTabMargin(16);
        DmtTabLayout dmtTabLayout4 = this.a;
        if (dmtTabLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTabLayout");
            dmtTabLayout4 = null;
        }
        dmtTabLayout4.setTabPaddingStart(0);
        DmtTabLayout dmtTabLayout5 = this.a;
        if (dmtTabLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTabLayout");
            dmtTabLayout5 = null;
        }
        dmtTabLayout5.setTabPaddingEnd(0);
        final ArrayList arrayList = new ArrayList();
        ProfileMediaParam profileMediaParam2 = this.d;
        if (profileMediaParam2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("param");
            profileMediaParam2 = null;
        }
        if (profileMediaParam2.getHasPlaylet()) {
            arrayList.add(new C283470Ax4("全部短剧", MediaPlayletListFragment.class));
        }
        ProfileMediaParam profileMediaParam3 = this.d;
        if (profileMediaParam3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("param");
            profileMediaParam3 = null;
        }
        if (profileMediaParam3.getHasMix()) {
            arrayList.add(new C283470Ax4("全部合集", C2186171AaS.class));
        }
        if (arrayList.size() <= 1) {
            DmtTabLayout dmtTabLayout6 = this.a;
            if (dmtTabLayout6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTabLayout");
                dmtTabLayout6 = null;
            }
            dmtTabLayout6.setSelectedTabIndicatorHeight(0);
        }
        final FragmentManager supportFragmentManager = getSupportFragmentManager();
        this.c = new FragmentPagerAdapter(supportFragmentManager) { // from class: X.0k2U
            @Override // androidx.viewpager.widget.PagerAdapter
            public final int getCount() {
                return arrayList.size();
            }

            @Override // androidx.viewpager.widget.PagerAdapter
            public final CharSequence getPageTitle(int i) {
                return arrayList.get(i).LIZ;
            }

            @Override // androidx.fragment.app.FragmentPagerAdapter
            public final Fragment getItem(int i) throws IllegalAccessException, InstantiationException {
                Fragment fragmentNewInstance = arrayList.get(i).LIZIZ.newInstance();
                if (fragmentNewInstance instanceof MediaPlayletListFragment) {
                    ((AbstractC19287710Rc) fragmentNewInstance).c = true;
                }
                if (fragmentNewInstance instanceof C2186171AaS) {
                    ((AbstractC19287710Rc) fragmentNewInstance).c = true;
                }
                ProfileVideoMediaListActivity profileVideoMediaListActivity = this;
                profileVideoMediaListActivity.getClass();
                C0VSS c0vss = new C0VSS();
                String stringExtra = profileVideoMediaListActivity.getIntent().getStringExtra("user_id");
                if (stringExtra != null) {
                    c0vss.LIZIZ("user_id", stringExtra);
                }
                String stringExtra2 = profileVideoMediaListActivity.getIntent().getStringExtra("sec_user_id");
                if (stringExtra2 != null) {
                    c0vss.LIZIZ("sec_user_id", stringExtra2);
                }
                c0vss.LIZ("is_verify_series_user", profileVideoMediaListActivity.getIntent().getBooleanExtra("is_verify_series_user", false));
                String stringExtra3 = profileVideoMediaListActivity.getIntent().getStringExtra("cur_mix_id");
                if (stringExtra3 != null) {
                    c0vss.LIZIZ("cur_mix_id", stringExtra3);
                }
                c0vss.LIZ("is_from_profile_video_mix_list", true);
                fragmentNewInstance.setArguments(c0vss.LIZ);
                Intrinsics.checkNotNull(fragmentNewInstance);
                return fragmentNewInstance;
            }
        };
        View viewFindViewById2 = findViewById(R.id.viewpager);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        ViewPager viewPager2 = (ViewPager) viewFindViewById2;
        this.b = viewPager2;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
            viewPager2 = null;
        }
        C1308230k2U c1308230k2U = this.c;
        if (c1308230k2U == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c1308230k2U = null;
        }
        viewPager2.setAdapter(c1308230k2U);
        DmtTabLayout dmtTabLayout7 = this.a;
        if (dmtTabLayout7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTabLayout");
            dmtTabLayout7 = null;
        }
        ViewPager viewPager3 = this.b;
        if (viewPager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
        } else {
            viewPager = viewPager3;
        }
        dmtTabLayout7.setupWithViewPager(viewPager);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ProfileVideoMediaListActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
