package com.ss.android.ugc.aweme.enterprise.downloadlist;

import X.C1261510ip8;
import X.C1261570ipE;
import X.InterfaceC817150Vuo;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.titlebar.TextTitleBar;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.google.android.material.tabs.TabLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.enterprise.downloadlist.DownloadListActivity;
import com.ss.android.ugc.aweme.enterprise.downloadlist.DownloadedFragment;
import com.ss.android.ugc.aweme.enterprise.downloadlist.DownloadingFragment;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class DownloadListActivity extends AmeSSActivity {
    public List<? extends Fragment> d;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 247));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 245));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 246));
    public int e = 1;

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

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        int i;
        StatusBarUtils.setTransparentSystemUI(this);
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow());
        if (TiktokSkinHelper.isNightMode()) {
            i = 1024;
        } else {
            i = 9216;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, i);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.en.dow6.DownloadListActivity", "com_ss_android_ugc_aweme_enterprise_downloadlist_DownloadListActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.en.dow6.DownloadListActivity", "com_ss_android_ugc_aweme_enterprise_downloadlist_DownloadListActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws Resources.NotFoundException {
        int i;
        TabLayout tabLayout;
        TabLayout.Tab tabAt;
        View customView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        TextView textView;
        String name = DownloadListActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0fa4);
        String stringExtra = getIntent().getStringExtra("sub_directory");
        if (stringExtra == null) {
            stringExtra = "download";
        }
        if (Intrinsics.areEqual(stringExtra, "TransactionHistory")) {
            i = 1;
        } else {
            i = 2;
        }
        this.e = i;
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((TextTitleBar) value).setOnTitleBarClickListener(new InterfaceC817150Vuo() { // from class: X.0i32
            @Override // X.InterfaceC817150Vuo
            public final void onEndBtnClick(View view) {
            }

            @Override // X.InterfaceC817150Vuo
            public final void onBackClick(View view) {
                this.a.finish();
            }
        });
        this.d = CollectionsKt__CollectionsKt.listOf((Object[]) new Fragment[]{new DownloadingFragment(), new DownloadedFragment()});
        Object value2 = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        final FragmentManager supportFragmentManager = getSupportFragmentManager();
        ((ViewPager) value2).setAdapter(new FragmentStatePagerAdapter(supportFragmentManager) { // from class: X.0i30
            @Override // androidx.viewpager.widget.PagerAdapter
            public final int getCount() {
                List<? extends Fragment> list = this.a.d;
                if (list == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("fragments");
                    list = null;
                }
                return list.size();
            }

            @Override // androidx.fragment.app.FragmentStatePagerAdapter
            public final Fragment getItem(int i2) {
                List<? extends Fragment> list = this.a.d;
                if (list == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("fragments");
                    list = null;
                }
                return list.get(i2);
            }

            @Override // androidx.fragment.app.FragmentStatePagerAdapter, androidx.viewpager.widget.PagerAdapter
            public final void destroyItem(ViewGroup container, int i2, Object object) {
                Intrinsics.checkNotNullParameter(container, "container");
                Intrinsics.checkNotNullParameter(object, "object");
                super.destroyItem(container, i2, object);
            }
        });
        Object value3 = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
        ((ViewPager) value3).addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.09Cg
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i2) {
                DownloadedFragment downloadedFragment;
                List<? extends Fragment> list = this.a.d;
                if (list == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("fragments");
                    list = null;
                }
                Fragment fragment = list.get(i2);
                if ((fragment instanceof DownloadedFragment) && (downloadedFragment = (DownloadedFragment) fragment) != null) {
                    downloadedFragment.refreshData();
                }
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i2, float f, int i3) {
                TabLayout.Tab tabAt2;
                View customView2;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                if (i2 == 1) {
                    List<? extends Fragment> list = this.a.d;
                    List<? extends Fragment> list2 = null;
                    if (list == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("fragments");
                        list = null;
                    }
                    Fragment fragment = list.get(i2);
                    Intrinsics.checkNotNull(fragment, "null cannot be cast to non-null type com.ss.android.ugc.aweme.enterprise.downloadlist.DownloadedFragment");
                    ((DownloadedFragment) fragment).refreshData();
                    List<? extends Fragment> list3 = this.a.d;
                    if (list3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("fragments");
                    } else {
                        list2 = list3;
                    }
                    Fragment fragment2 = list2.get(0);
                    Intrinsics.checkNotNull(fragment2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.enterprise.downloadlist.DownloadingFragment");
                    DownloadingFragment downloadingFragment = (DownloadingFragment) fragment2;
                    FrameLayout frameLayout = downloadingFragment.f;
                    if (frameLayout != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
                    }
                    FrameLayout frameLayout2 = downloadingFragment.f;
                    if (frameLayout2 != null) {
                        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(frameLayout2.getContext()), R.layout.__res_0x7f0d146a, frameLayout2, true), "inflate(...)");
                    }
                    TabLayout tabLayout2 = (TabLayout) this.a.findViewById(R.id.ge7);
                    if (tabLayout2 != null && (tabAt2 = tabLayout2.getTabAt(1)) != null && (customView2 = tabAt2.getCustomView()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView2, R.id.gfg)) != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(4);
                    }
                    User curUser = AccountProxyService.userService().getCurUser();
                    if (curUser != null) {
                        DownloadListActivity downloadListActivity = this.a;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("certificate_download");
                        sb.append(this.a.e);
                        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(downloadListActivity, StringBuilderCache.release(sb), 0).edit();
                        editorEdit.putBoolean(curUser.getUid(), false);
                        editorEdit.apply();
                    }
                }
            }
        });
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{getResources().getString(R.string.__res_0x7f112ba0), getResources().getString(R.string.__res_0x7f112ba1)});
        Object value4 = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
        Object value5 = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value5, "getValue(...)");
        ((TabLayout) value4).setupWithViewPager((ViewPager) value5);
        List<? extends Fragment> list = this.d;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragments");
            list = null;
        }
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object value6 = this.b.getValue();
            Intrinsics.checkNotNullExpressionValue(value6, "getValue(...)");
            TabLayout.Tab tabAt2 = ((TabLayout) value6).getTabAt(i2);
            if (tabAt2 != null) {
                tabAt2.setCustomView(R.layout.__res_0x7f0d0fb1);
                View customView2 = tabAt2.getCustomView();
                if (customView2 != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView2, R.id.vz6)) != null) {
                    textView.setText((CharSequence) listListOf.get(i2));
                    if (i2 == 0) {
                        textView.setAlpha(1.0f);
                    }
                }
            }
        }
        Object value7 = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value7, "getValue(...)");
        ((TabLayout) value7).addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() { // from class: X.0i31
            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public final void onTabReselected(TabLayout.Tab tab) {
            }

            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public final void onTabSelected(TabLayout.Tab tab) {
                View customView3;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                if (tab != null && (customView3 = tab.getCustomView()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView3, R.id.vz6)) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setAlpha(1.0f);
                }
            }

            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public final void onTabUnselected(TabLayout.Tab tab) {
                View customView3;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                if (tab != null && (customView3 = tab.getCustomView()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView3, R.id.vz6)) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setAlpha(0.75f);
                }
            }
        });
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("certificate_download");
            sb.append(this.e);
            if (KevaSpAopHook.getSharedPreferences(this, StringBuilderCache.release(sb), 0).getBoolean(curUser.getUid(), false) && (tabLayout = (TabLayout) findViewById(R.id.ge7)) != null && (tabAt = tabLayout.getTabAt(1)) != null && (customView = tabAt.getCustomView()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView, R.id.gfg)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), DownloadListActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
