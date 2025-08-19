package com.ss.android.ugc.aweme.search.swipeback;

import X.AbstractActivityC336610D1k;
import X.C1178460gfB;
import X.InterfaceC1178560gfL;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.LocationStateOptAB;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.LocationStateHelper;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.utils.VideoBrightHelper;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;

/* loaded from: classes20.dex */
public abstract class SearchSwipeBaseActivity extends AbstractActivityC336610D1k implements InterfaceC1178560gfL {
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 953));

    public final SwipeBackLayout X3() {
        C1178460gfB c1178460gfB = (C1178460gfB) this.b.getValue();
        if (c1178460gfB != null) {
            return c1178460gfB.LIZJ;
        }
        return null;
    }

    @Override // X.AbstractActivityC336610D1k, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.swipeback.SearchSwipeBaseActivity", "com_ss_android_ugc_aweme_search_swipeback_SearchSwipeBaseActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public boolean swipeBackPriority() {
        FragmentManager supportFragmentManager;
        C1178460gfB c1178460gfB = (C1178460gfB) this.b.getValue();
        if (c1178460gfB == null) {
            return false;
        }
        FragmentActivity fragmentActivity = c1178460gfB.LIZ;
        if (fragmentActivity != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null && supportFragmentManager.getBackStackEntryCount() > 1) {
            return false;
        }
        return true;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity
    public final void onPostCreate(Bundle bundle) {
        SwipeBackLayout swipeBackLayout;
        super.onPostCreate(bundle);
        C1178460gfB c1178460gfB = (C1178460gfB) this.b.getValue();
        if (c1178460gfB != null && (swipeBackLayout = c1178460gfB.LIZJ) != null) {
            swipeBackLayout.LIZ(c1178460gfB.LIZ);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        FragmentActivity fragmentActivity;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        C1178460gfB c1178460gfB = (C1178460gfB) this.b.getValue();
        if (c1178460gfB != null && (fragmentActivity = c1178460gfB.LIZ) != null) {
            fragmentActivity.getWindow().setBackgroundDrawable(new ColorDrawable(0));
            Window window = fragmentActivity.getWindow();
            if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setBackgroundColor(0);
            }
            SwipeBackLayout swipeBackLayout = new SwipeBackLayout(fragmentActivity);
            c1178460gfB.LIZJ = swipeBackLayout;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(swipeBackLayout, new ViewGroup.LayoutParams(-1, -1));
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        if (LocationStateOptAB.isCacheEnable()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("window-focus: ");
            sb.append(z);
            LocationStateHelper.dispatchStateChanged(StringBuilderCache.release(sb));
        }
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            super.onWindowFocusChanged(z);
            C1178460gfB c1178460gfB = (C1178460gfB) this.b.getValue();
            if (c1178460gfB != null && !c1178460gfB.LIZIZ && z) {
                c1178460gfB.LIZIZ = true;
                C1178460gfB.LIZ(c1178460gfB.LIZ);
                return;
            }
            return;
        }
        if (PlayerSettingCenter.getHandleBrightOnWindowFocusChanged()) {
            VideoBrightHelper.getInstance().recoverSystemAdjust(this, z);
        }
        MLCommonService.instance().onWindowFocusChanged(this, z);
        SplashAdServices.getSplashServiceV2().onWindowFocusChanged(this, z);
        super.onWindowFocusChanged(z);
        C1178460gfB c1178460gfB2 = (C1178460gfB) this.b.getValue();
        if (c1178460gfB2 == null || c1178460gfB2.LIZIZ || !z) {
            return;
        }
        c1178460gfB2.LIZIZ = true;
        C1178460gfB.LIZ(c1178460gfB2.LIZ);
    }
}
