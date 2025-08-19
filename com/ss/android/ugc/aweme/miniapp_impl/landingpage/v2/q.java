package com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2;

import X.C20231413zB;
import androidx.viewpager.widget.ViewPager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class q implements ViewPager.OnPageChangeListener {
    public final /* synthetic */ MiniAppLandingPageActivityV2 a;

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
    }

    public q(MiniAppLandingPageActivityV2 miniAppLandingPageActivityV2) {
        this.a = miniAppLandingPageActivityV2;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
        if (i == 1) {
            this.a.T = true;
        } else {
            if (i != 0) {
                return;
            }
            this.a.T = false;
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        String str;
        HeightWrapContentViewPager heightWrapContentViewPager = this.a.r;
        j1 j1Var = null;
        if (heightWrapContentViewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("revisitViewPager");
            heightWrapContentViewPager = null;
        }
        heightWrapContentViewPager.setCurrentIndex(i);
        HeightWrapContentViewPager heightWrapContentViewPager2 = this.a.r;
        if (heightWrapContentViewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("revisitViewPager");
            heightWrapContentViewPager2 = null;
        }
        heightWrapContentViewPager2.requestLayout();
        if (i == 1) {
            MiniAppLandingPageActivityV2 miniAppLandingPageActivityV2 = this.a;
            int i2 = miniAppLandingPageActivityV2.L;
            j1 j1Var2 = miniAppLandingPageActivityV2.c;
            if (j1Var2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("collectedMiniAppAdapter");
                j1Var2 = null;
            }
            int itemCount = j1Var2.getItemCount();
            if (this.a.T) {
                str = "draw";
            } else {
                str = "click";
            }
            C20231413zB.LJIJI(i2, itemCount, str, false);
            MiniAppLandingPageActivityV2 miniAppLandingPageActivityV22 = this.a;
            int i3 = miniAppLandingPageActivityV22.L;
            String str2 = miniAppLandingPageActivityV22.f11252O;
            j1 j1Var3 = miniAppLandingPageActivityV22.c;
            if (j1Var3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("collectedMiniAppAdapter");
                j1Var3 = null;
            }
            MiniAppLandingPageUtil.LIZ(i3, str2, j1Var3, this.a.P);
            return;
        }
        if (i != 0) {
            return;
        }
        MiniAppLandingPageActivityV2 miniAppLandingPageActivityV23 = this.a;
        int i4 = miniAppLandingPageActivityV23.L;
        String str3 = miniAppLandingPageActivityV23.f11252O;
        j1 j1Var4 = miniAppLandingPageActivityV23.b;
        if (j1Var4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recentUsedMiniAppAdapter");
        } else {
            j1Var = j1Var4;
        }
        MiniAppLandingPageUtil.LJFF(i4, str3, j1Var, this.a.P);
    }
}
