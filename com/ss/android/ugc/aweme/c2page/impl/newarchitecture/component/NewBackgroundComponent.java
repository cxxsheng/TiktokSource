package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component;

import X.C1B8J;
import X.C489701oi;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2feed.exp.C2TopHeaderRefactor;
import com.ss.android.ugc.aweme.c2page.common.C2Scene;
import com.ss.android.ugc.aweme.c2recommend.helper.C2ViewHelper;
import com.ss.android.ugc.aweme.views.CheckHiddenConstraintLayout;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes42.dex */
public final class NewBackgroundComponent extends C1B8J {
    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) throws Resources.NotFoundException {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Resources resources;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Intrinsics.checkNotNullParameter(view, "view");
        C2Scene scene = LJIILIIL().getScene();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
        if (((Number) C489701oi.LIZIZ(scene.getValue(), Integer.class, "c2_feed_ui_refine_light_background_color", 0)).intValue() == 1) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ifm);
            if (scene == C2Scene.HOMEPAGE_SQUARE) {
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, R.id.ifl)) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = (CheckHiddenConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, R.id.ifm);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = null;
                }
            }
            Context context = LJIILIIL().getContext();
            if (context != null && (resources = context.getResources()) != null) {
                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f060624);
                View view2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
                if (view2 != null) {
                    view2.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
                }
            }
        }
        if (((Number) C489701oi.LIZIZ(scene.getValue(), Integer.class, "c2_feed_ui_refine_adjustment_mask", 0)).intValue() == 1 && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cyb)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        if (((Number) C489701oi.LIZIZ(scene.getValue(), Integer.class, "c2_feed_ui_refine_adjustment_divider", 0)).intValue() == 1) {
            C2Scene scene2 = LJIILIIL().getScene();
            Intrinsics.checkNotNullParameter(scene2, "scene");
            if (StringsKt__StringsJVMKt.startsWith$default(scene2.getValue(), "homepage_", false, 2, null)) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cz0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.czz);
                if (scene == C2Scene.HOMEPAGE_SQUARE) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ifl);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, R.id.cz0);
                    } else {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = null;
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ifl);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, R.id.czz);
                    }
                    if (C2TopHeaderRefactor.LIZ()) {
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(8);
                        }
                    } else if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(0);
                    }
                }
                C2ViewHelper.LIZ.getClass();
                int iLJII = C2ViewHelper.LJII(null);
                int iLJFF = C2ViewHelper.LJFF();
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
                    ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    marginLayoutParams.topMargin = iLJII + iLJFF;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, marginLayoutParams);
                    if (C2TopHeaderRefactor.LIZ()) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.setVisibility(8);
                    } else {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.setVisibility(0);
                    }
                }
            }
        }
    }
}
