package com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2;

import X.C20231413zB;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.LinearLayout;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.MiniAppOrderInfo;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class c0 implements ViewPager.OnPageChangeListener {
    public final /* synthetic */ MiniAppLandingPageActivityV2 a;

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
    }

    public c0(MiniAppLandingPageActivityV2 miniAppLandingPageActivityV2) {
        this.a = miniAppLandingPageActivityV2;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
        if (i == 1) {
            this.a.U = true;
        }
        if (i == 0) {
            this.a.U = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPageScrollStateChanged ");
        sb.append(i);
        BdpLogger.d("MiniAppLandingPageActivityV2", StringBuilderCache.release(sb));
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        GradientDrawable gradientDrawable;
        LinearLayout linearLayout = this.a.y;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("updateIndicator");
            linearLayout = null;
        }
        int childCount = linearLayout.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            LinearLayout linearLayout2 = this.a.y;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("updateIndicator");
                linearLayout2 = null;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(linearLayout2, i2);
            MiniAppLandingPageActivityV2 miniAppLandingPageActivityV2 = this.a;
            if (i2 == i) {
                gradientDrawable = miniAppLandingPageActivityV2.D;
                if (gradientDrawable == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("selectedDotBackground");
                    gradientDrawable = null;
                }
            } else {
                gradientDrawable = miniAppLandingPageActivityV2.C;
                if (gradientDrawable == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dotBackground");
                    gradientDrawable = null;
                }
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setBackground(gradientDrawable);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.requestLayout();
        }
        MiniAppOrderInfo miniAppOrderInfo = (MiniAppOrderInfo) CollectionsKt___CollectionsKt.getOrNull(this.a.P0, i);
        if (miniAppOrderInfo != null) {
            MiniAppLandingPageActivityV2 miniAppLandingPageActivityV22 = this.a;
            if (miniAppLandingPageActivityV22.U) {
                miniAppOrderInfo.setAuto(false);
                if (miniAppLandingPageActivityV22.V) {
                    C20231413zB.LJIJJ(miniAppLandingPageActivityV22.L);
                    miniAppLandingPageActivityV22.V = false;
                }
            } else {
                miniAppOrderInfo.setAuto(true);
            }
            MiniAppLandingPageUtil.LJII(miniAppLandingPageActivityV22.getUserId(), miniAppLandingPageActivityV22.L, miniAppLandingPageActivityV22.f11252O, miniAppOrderInfo, miniAppLandingPageActivityV22.P);
        }
        MiniAppLandingPageActivityV2 miniAppLandingPageActivityV23 = this.a;
        miniAppLandingPageActivityV23.I = i;
        QmiHandler.removeCallbacksAndMessages2(miniAppLandingPageActivityV23.f11251J, null);
        MiniAppLandingPageActivityV2 miniAppLandingPageActivityV24 = this.a;
        miniAppLandingPageActivityV24.f11251J.postDelayed(miniAppLandingPageActivityV24.K, PageSessionHandleDelay.DEFAULT);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPageSelected ");
        sb.append(i);
        BdpLogger.d("MiniAppLandingPageActivityV2", StringBuilderCache.release(sb));
    }
}
