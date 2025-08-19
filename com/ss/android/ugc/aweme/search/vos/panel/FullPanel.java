package com.ss.android.ugc.aweme.search.vos.panel;

import X.C043H;
import X.C0Z8X;
import X.C1173530gXE;
import X.C1173580gXJ;
import X.C1173720gXX;
import X.C511150JuQ;
import X.InterfaceC1173700gXV;
import X.ViewOnClickListenerC1231504l4;
import Y.AObjectS164S0100000_26;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.vos.component.VosComponent;
import com.ss.android.ugc.aweme.search.vos.view.VosStateBgView;
import com.ss.android.ugc.aweme.search.vos.view.VosStateLottieView;
import com.ss.android.ugc.aweme.search.vos.view.VosTextView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class FullPanel {
    public final VosComponent LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public int LJ;
    public final Guideline LJFF;
    public final Guideline LJI;
    public final VosTextView LJII;
    public final VosStateLottieView LJIIIIZZ;
    public final VosStateBgView LJIIIZ;
    public final ConstraintLayout LJIIJ;
    public final LottieAnimationView LJIIJJI;
    public final FullPanel$interactionTouchListener$1 LJIIL;
    public final C1173720gXX LJIILIIL;

    public final View LIZIZ() {
        Object value = this.LIZLLL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    public final void LIZ(Guideline guideline) {
        int measuredHeight;
        int bottom;
        guideline.setGuidelinePercent(-1.0f);
        C043H c043hLJFF = this.LIZ.LJFF();
        if (c043hLJFF != null && c043hLJFF.getMeasuredHeight() > 0) {
            measuredHeight = this.LIZ.LJFF().getMeasuredHeight() / 2;
        } else {
            int i = C1173530gXE.l;
            measuredHeight = C1173530gXE.l / 2;
        }
        C043H c043hLJFF2 = this.LIZ.LJFF();
        if (c043hLJFF2 != null) {
            bottom = c043hLJFF2.getBottom();
        } else {
            bottom = measuredHeight;
        }
        guideline.setGuidelineBegin(bottom - measuredHeight);
    }

    public FullPanel(VosComponent component) {
        LottieAnimationView lottieAnimationView;
        Intrinsics.checkNotNullParameter(component, "component");
        this.LIZ = component;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1134));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1133));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1132));
        this.LJ = 17;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LIZIZ(), R.id.jp0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        Guideline guideline = (Guideline) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LIZIZ(), R.id.jpw);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LJFF = (Guideline) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LIZIZ(), R.id.jp1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.LJI = (Guideline) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LIZIZ(), R.id.xe8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.LJII = (VosTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LIZIZ(), R.id.iv_close);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LIZIZ(), R.id.p9m);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        VosStateLottieView vosStateLottieView = (VosStateLottieView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        this.LJIIIIZZ = vosStateLottieView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LIZIZ(), R.id.p9n);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.LJIIIZ = (VosStateBgView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LIZIZ(), R.id.l30);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.LJIIJ = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        if (!C0Z8X.LIZ(component.LIZ)) {
            lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LIZIZ(), R.id.n_o_res_0x7f0a5f3b);
            lottieAnimationView.setVisibility(0);
        } else {
            lottieAnimationView = null;
        }
        this.LJIIJJI = lottieAnimationView;
        this.LJIIL = new FullPanel$interactionTouchListener$1(this);
        this.LJIILIIL = new C1173720gXX(this);
        InterfaceC1173700gXV interfaceC1173700gXV = new InterfaceC1173700gXV() { // from class: X.0gXW
            @Override // X.InterfaceC1173700gXV
            public final void LIZ(String asset) {
                Intrinsics.checkNotNullParameter(asset, "asset");
                if (!Intrinsics.areEqual(asset, this.LIZ.LJIIIIZZ.getPauseLottie().getFirst()) && !Intrinsics.areEqual(asset, this.LIZ.LJIIIIZZ.getFailLottie().getFirst())) {
                    if (this.LIZ.LJIIIZ.getActionFadeInAnim().isStarted()) {
                        this.LIZ.LJIIIZ.getActionFadeInAnim().end();
                    }
                    this.LIZ.LJIIIZ.setVisibility(4);
                } else {
                    if (this.LIZ.LJIIIZ.getActionFadeOutUpAnim().isStarted()) {
                        this.LIZ.LJIIIZ.getActionFadeOutUpAnim().end();
                    }
                    this.LIZ.LJIIIZ.setVisibility(0);
                    this.LIZ.LJIIIZ.getActionFadeInAnim().start();
                }
            }
        };
        C1173580gXJ.LIZIZ(component.LJII.k, component.LIZIZ, new AObjectS164S0100000_26(this, 212));
        C1173580gXJ.LIZIZ(component.LJII.i, component.LIZIZ, new AObjectS164S0100000_26(this, 211));
        component.LJII.l.observe(component.LIZIZ, new C511150JuQ(new ALambdaS910S0100000_26(this, 675)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, new ViewOnClickListenerC1231504l4(500L, new ALambdaS857S0100000_26(this, 1131)));
        guideline.setGuidelineBegin(UIUtils.getStatusBarHeight(component.LIZ));
        vosStateLottieView.getClass();
        vosStateLottieView.e.add(interfaceC1173700gXV);
    }
}
