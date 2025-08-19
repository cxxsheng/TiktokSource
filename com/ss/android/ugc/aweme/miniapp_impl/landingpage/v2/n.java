package com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2;

import X.C20231413zB;
import android.net.Uri;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.ui.common.BulletCardView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.list.UIList;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.MiniAppLandingPageActivityV2;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes36.dex */
public final class n extends IBulletLifeCycle.Base {
    public final /* synthetic */ MiniAppLandingPageActivityV2 a;

    public n(MiniAppLandingPageActivityV2 miniAppLandingPageActivityV2) {
        this.a = miniAppLandingPageActivityV2;
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadFail(Uri uri, Throwable e) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
        MiniAppLandingPageActivityV2 miniAppLandingPageActivityV2 = this.a;
        C20231413zB.LJJI(miniAppLandingPageActivityV2.L, -1, miniAppLandingPageActivityV2.b1, e.getMessage());
        super.onLoadFail(uri, e);
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
        Object objCreateFailure;
        Object objCreateFailure2;
        boolean z;
        Intrinsics.checkNotNullParameter(uri, "uri");
        MiniAppLandingPageActivityV2 miniAppLandingPageActivityV2 = this.a;
        h0 h0Var = null;
        try {
            BulletCardView bulletCardView = miniAppLandingPageActivityV2.d;
            if (bulletCardView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lynxView");
                bulletCardView = null;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(bulletCardView, 0);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "null cannot be cast to non-null type android.widget.FrameLayout");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, 0);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2, "null cannot be cast to non-null type android.widget.FrameLayout");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2, 0);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3, "null cannot be cast to non-null type com.lynx.tasm.LynxView");
            View viewFindViewByIdSelector = ((LynxView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3).findViewByIdSelector("list-container");
            Intrinsics.checkNotNull(viewFindViewByIdSelector, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
            objCreateFailure = (RecyclerView) viewFindViewByIdSelector;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min.lan1.v2.MiniAppLandingPageActivityV2$initLynxView$3", "olourisu", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        miniAppLandingPageActivityV2.E = (RecyclerView) objCreateFailure;
        MiniAppLandingPageActivityV2 miniAppLandingPageActivityV22 = this.a;
        try {
            BulletCardView bulletCardView2 = miniAppLandingPageActivityV22.d;
            if (bulletCardView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lynxView");
                bulletCardView2 = null;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(bulletCardView2, 0);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt4, "null cannot be cast to non-null type android.widget.FrameLayout");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt4, 0);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt5, "null cannot be cast to non-null type android.widget.FrameLayout");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt5, 0);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt6, "null cannot be cast to non-null type com.lynx.tasm.LynxView");
            LynxBaseUI lynxBaseUIFindUIByIdSelector = ((LynxView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt6).findUIByIdSelector("list-container");
            Intrinsics.checkNotNull(lynxBaseUIFindUIByIdSelector, "null cannot be cast to non-null type com.lynx.tasm.behavior.ui.list.UIList");
            objCreateFailure2 = (UIList) lynxBaseUIFindUIByIdSelector;
            Result.m1866constructorimpl(objCreateFailure2);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.min.lan1.v2.MiniAppLandingPageActivityV2$initLynxView$3", "olourisu", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure2 = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure2);
        }
        if (Result.m1872isFailureimpl(objCreateFailure2)) {
            objCreateFailure2 = null;
        }
        miniAppLandingPageActivityV22.F = (UIList) objCreateFailure2;
        MiniAppLandingPageActivityV2 miniAppLandingPageActivityV23 = this.a;
        h0 h0Var2 = miniAppLandingPageActivityV23.a;
        if (h0Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            h0Var2 = null;
        }
        String value = h0Var2.g.getValue();
        if (value != null && !StringsKt__StringsKt.isBlank(value)) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            h0 h0Var3 = miniAppLandingPageActivityV23.a;
            if (h0Var3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                h0Var3 = null;
            }
            h0Var3.g.observe(miniAppLandingPageActivityV23, new MiniAppLandingPageActivityV2.d(new ALambdaS896S0100000_12(iKitViewService, 586)));
        } else if (iKitViewService != null) {
            Pair[] pairArr = new Pair[1];
            h0 h0Var4 = miniAppLandingPageActivityV23.a;
            if (h0Var4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                h0Var4 = null;
            }
            String value2 = h0Var4.g.getValue();
            if (value2 == null) {
                value2 = "";
            }
            pairArr[0] = TuplesKt.to("preload_banners", value2);
            iKitViewService.updateData(MapsKt__MapsKt.mutableMapOf(pairArr));
        }
        h0 h0Var5 = miniAppLandingPageActivityV23.a;
        if (h0Var5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            h0Var5 = null;
        }
        String value3 = h0Var5.h.getValue();
        if (value3 != null && !StringsKt__StringsKt.isBlank(value3)) {
            if (iKitViewService != null) {
                Pair[] pairArr2 = new Pair[1];
                h0 h0Var6 = miniAppLandingPageActivityV23.a;
                if (h0Var6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    h0Var = h0Var6;
                }
                String value4 = h0Var.h.getValue();
                if (value4 == null) {
                    value4 = "";
                }
                pairArr2[0] = TuplesKt.to("preload_rank", value4);
                iKitViewService.updateData(MapsKt__MapsKt.mutableMapOf(pairArr2));
            }
        } else {
            h0 h0Var7 = miniAppLandingPageActivityV23.a;
            if (h0Var7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                h0Var = h0Var7;
            }
            h0Var.h.observe(miniAppLandingPageActivityV23, new MiniAppLandingPageActivityV2.d(new ALambdaS896S0100000_12(iKitViewService, 587)));
        }
        MiniAppLandingPageActivityV2 miniAppLandingPageActivityV24 = this.a;
        C20231413zB.LJJI(miniAppLandingPageActivityV24.L, 0, miniAppLandingPageActivityV24.b1, "");
        super.onLoadUriSuccess(uri, iKitViewService);
    }
}
