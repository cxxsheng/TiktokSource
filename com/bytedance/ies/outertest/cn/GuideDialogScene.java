package com.bytedance.ies.outertest.cn;

import X.AbstractC819690Vyu;
import X.C12HB;
import X.C12HN;
import X.C19769412Gj;
import X.C19770112Gq;
import X.C19770212Gr;
import X.InterfaceC1244704nC;
import android.app.Activity;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.GlobalProxyLancet;
import kotlin.TypeCastException;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class GuideDialogScene extends AbstractC819690Vyu {
    public final C12HB LIZJ;

    @Override // X.AbstractC819690Vyu
    public final void LIZIZ() {
        C12HN c12hn = this.LIZ;
        if (c12hn != null) {
            c12hn.getClass();
        }
    }

    @Override // X.AbstractC819690Vyu
    public final void LIZJ() {
        this.LIZJ.onCancelClick();
    }

    @Override // X.AbstractC819690Vyu
    public final void LIZ() {
        int i;
        Activity activity = this.LIZIZ;
        C12HN c12hn = this.LIZ;
        if (c12hn != null && (i = c12hn.LJIIJ) != -1 && c12hn.LJIIJJI != null) {
            activity.setContentView(i);
            this.LIZ.getClass();
            activity.setFinishOnTouchOutside(true);
            InterfaceC1244704nC interfaceC1244704nC = this.LIZ.LJIIJJI;
            if (interfaceC1244704nC != null) {
                Window window = activity.getWindow();
                Intrinsics.checkExpressionValueIsNotNull(window, "window");
                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
                Intrinsics.checkExpressionValueIsNotNull(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "window.decorView");
                View rootView = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getRootView();
                if (rootView != null) {
                    View childAt = ((ViewGroup) rootView).getChildAt(0);
                    Intrinsics.checkExpressionValueIsNotNull(childAt, "(window.decorView.rootVi… ViewGroup).getChildAt(0)");
                    interfaceC1244704nC.LIZ(childAt, null, this.LIZJ);
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type android.view.ViewGroup");
                }
            }
            C19770112Gq.LIZIZ();
            C19769412Gj.LIZIZ("sdk_v3_guide_popup", "show", null, null, null, 28);
        } else {
            C19769412Gj.LIZJ("open guide dialog fail , you need call UIConfig.setGuideDialogLayout first", null);
            this.LIZIZ.finish();
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        C19770212Gr.LIZ(gradientDrawable, new ALambdaS923S0100000_39(this, 432));
        activity.getWindow().setBackgroundDrawable(gradientDrawable);
    }

    public GuideDialogScene(Activity activity) {
        super(activity);
        this.LIZJ = new C12HB(activity);
    }
}
