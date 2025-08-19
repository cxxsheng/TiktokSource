package com.ss.android.ugc.aweme.teen.homepage.services;

import X.C1300200jpX;
import X.C1303610jv2;
import android.app.Activity;
import android.content.res.Resources;
import android.os.SystemClock;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.ies.uikit.tabhost.FragmentTabHost;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.teen.api.IHomepageBackStrategy;
import com.ss.android.ugc.aweme.teen.homepage.abtest.TeenHomeBackToRecommendExp;
import com.ss.android.ugc.aweme.teen.homepage.abtest.TeenHomeEnterForegroundExp;
import com.ss.android.ugc.aweme.teen.homepage.abtest.TeenHomeEnterForegroundPreciseExp;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.ScrollSwitchViewModel;
import com.ss.android.ugc.aweme.teen.homepage.ui.fragment.TeenHomePageFragment;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenHomepageBackStrategyImpl implements IHomepageBackStrategy {
    public static volatile TeenHomepageBackStrategyImpl LIZLLL;
    public long LIZIZ;
    public Boolean LIZJ;

    public static TeenHomepageBackStrategyImpl LIZ() {
        if (LIZLLL == null) {
            synchronized (TeenHomepageBackStrategyImpl.class) {
                if (LIZLLL == null) {
                    LIZLLL = new TeenHomepageBackStrategyImpl();
                }
            }
        }
        return LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.teen.api.IHomepageBackStrategy
    public final boolean isEnableBackOptimize() {
        return ((Boolean) TeenHomeBackToRecommendExp.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.teen.api.IHomepageBackStrategy
    public final void handleAppEnterBackground(FragmentActivity mainActivity) {
        String str;
        Intrinsics.checkNotNullParameter(mainActivity, "mainActivity");
        TeenHomeEnterForegroundExp.LIZ.getClass();
        if (!TeenHomeEnterForegroundExp.LIZLLL) {
            TeenHomeEnterForegroundPreciseExp.LIZ.getClass();
            if (!TeenHomeEnterForegroundPreciseExp.LIZLLL) {
                return;
            }
        }
        Activity validTopActivity = ActivityStack.getValidTopActivity();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAppBackground > main=");
        sb.append(mainActivity);
        sb.append(" top=");
        sb.append(validTopActivity);
        CrashlyticsWrapper.log("TeenHomepageBackOpt", StringBuilderCache.release(sb));
        Boolean boolValueOf = Boolean.valueOf(Intrinsics.areEqual(mainActivity, validTopActivity));
        if (boolValueOf.booleanValue()) {
            str = "首页";
        } else {
            str = "非首页";
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onAppBackground > 应用在 ");
        sb2.append(str);
        sb2.append(" 进入后台");
        CrashlyticsWrapper.log("TeenHomepageBackOpt", StringBuilderCache.release(sb2));
        this.LIZJ = boolValueOf;
        this.LIZIZ = SystemClock.uptimeMillis();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006f  */
    @Override // com.ss.android.ugc.aweme.teen.api.IHomepageBackStrategy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleAppEnterForeground(androidx.fragment.app.FragmentActivity r15) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.homepage.services.TeenHomepageBackStrategyImpl.handleAppEnterForeground(androidx.fragment.app.FragmentActivity):void");
    }

    @Override // com.ss.android.ugc.aweme.teen.api.IHomepageBackStrategy
    public final void handleBackEvent(FragmentActivity mainActivity, boolean z) throws Resources.NotFoundException {
        boolean z2;
        Fragment fragmentFindFragmentByTag;
        TeenHomePageFragment teenHomePageFragment;
        FragmentManager fragmentManager;
        Intrinsics.checkNotNullParameter(mainActivity, "mainActivity");
        if (((Boolean) TeenHomeBackToRecommendExp.LIZ.getValue()).booleanValue() && z) {
            ScrollSwitchViewModel scrollSwitchViewModel = ScrollSwitchViewModel.Companion.get(mainActivity);
            C1303610jv2 c1303610jv2LIZ = C1300200jpX.LIZ(mainActivity);
            c1303610jv2LIZ.getClass();
            if (c1303610jv2LIZ.a != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            Fragment currentFragment = null;
            if (z2 && (fragmentManager = c1303610jv2LIZ.e) != null) {
                fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("TEEN_TAB_HOME");
            } else {
                fragmentFindFragmentByTag = null;
            }
            FragmentTabHost fragmentTabHost = c1303610jv2LIZ.a;
            if (fragmentTabHost != null) {
                currentFragment = fragmentTabHost.getCurrentFragment();
            }
            if (!Intrinsics.areEqual(currentFragment, fragmentFindFragmentByTag)) {
                c1303610jv2LIZ.Zk1("TEEN_TAB_HOME", false);
                scrollSwitchViewModel.setShowPage("teen_page_profile");
            }
            if ((fragmentFindFragmentByTag instanceof TeenHomePageFragment) && (teenHomePageFragment = (TeenHomePageFragment) fragmentFindFragmentByTag) != null) {
                ViewPager viewPager = (ViewPager) teenHomePageFragment._$_findCachedViewById(R.id.z3t);
                if (viewPager != null && viewPager.getCurrentItem() == 1) {
                    return;
                }
                teenHomePageFragment.goToRecommend(1);
            }
        }
    }
}
