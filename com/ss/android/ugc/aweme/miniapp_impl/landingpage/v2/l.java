package com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2;

import Y.ATListenerS615S0100000_4;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class l implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ MiniAppLandingPageActivityV2 a;

    public l(MiniAppLandingPageActivityV2 miniAppLandingPageActivityV2) {
        this.a = miniAppLandingPageActivityV2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LandingPageNestedScrollView landingPageNestedScrollView = this.a.f;
        if (landingPageNestedScrollView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scrollView");
            landingPageNestedScrollView = null;
        }
        boolean z = true;
        if (!landingPageNestedScrollView.canScrollVertically(1)) {
            LandingPageNestedScrollView landingPageNestedScrollView2 = this.a.f;
            if (landingPageNestedScrollView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scrollView");
                landingPageNestedScrollView2 = null;
            }
            if (!landingPageNestedScrollView2.canScrollVertically(-1)) {
                z = false;
            }
        }
        MiniAppLandingPageActivityV2 miniAppLandingPageActivityV2 = this.a;
        if (!miniAppLandingPageActivityV2.S && z && !miniAppLandingPageActivityV2.W) {
            View viewInflate = LayoutInflater.from(miniAppLandingPageActivityV2).inflate(R.layout.__res_0x7f0d1e2e, (ViewGroup) null);
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(this.a.getWindow());
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
            viewGroup.addView(viewInflate);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.kct);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.a2g);
            if (UIUtils.isNavigationBarExist(this.a)) {
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
                layoutParams.height = UIUtils.getBottomNavBarHeight(this.a);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, layoutParams);
            }
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ATListenerS615S0100000_4(viewGroup, 10));
        }
    }
}
