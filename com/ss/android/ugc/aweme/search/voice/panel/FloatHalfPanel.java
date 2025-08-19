package com.ss.android.ugc.aweme.search.voice.panel;

import X.AbstractC1172890gWC;
import X.C0Z8X;
import X.C10838045p;
import X.C1172920gWF;
import X.C1173320gWt;
import X.C1173350gWw;
import X.C1211300hW9;
import X.C511100JuL;
import X.InterfaceC1172940gWH;
import X.InterfaceC1173660gXR;
import X.ViewOnClickListenerC1231504l4;
import Y.AObjectS164S0100000_26;
import android.os.Build;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.voice.view.VosContainer;
import com.ss.android.ugc.aweme.search.voice.view.VosStateBgView;
import com.ss.android.ugc.aweme.search.voice.view.VosStateLottieView;
import com.ss.android.ugc.aweme.search.voice.view.VosTextView;
import com.ss.android.ugc.aweme.search.voice.viewmodel.VosViewModel;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes20.dex */
public final class FloatHalfPanel implements InterfaceC1172940gWH {
    public final AbstractC1172890gWC LIZ;
    public final Lazy LIZIZ;
    public int LIZJ;
    public final Lazy LIZLLL;
    public final View LJ;
    public final VosTextView LJFF;
    public final VosStateLottieView LJI;
    public final VosStateBgView LJII;
    public final ConstraintLayout LJIIIIZZ;
    public final FloatHalfPanel$interactionTouchListener$1 LJIIIZ;
    public final C1173320gWt LJIIJ;
    public final Lazy LJIIJJI;

    public final VosContainer LIZLLL() {
        return this.LIZ.LJIIIZ();
    }

    public final VosViewModel LJ() {
        return this.LIZ.LJIIJJI();
    }

    @Override // X.InterfaceC1172940gWH
    public final void LIZ() {
        this.LJII.getActionFadeOutUpAnim().start();
    }

    @Override // X.InterfaceC1172940gWH
    public final View LIZIZ() {
        Object value = this.LIZLLL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    @Override // X.InterfaceC1172940gWH
    public final void closePanel() {
        LIZIZ().setVisibility(4);
    }

    @Override // X.InterfaceC1172940gWH
    public final void LIZJ() {
        int i;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        FloatHalfPanel$interactionTouchListener$1 floatHalfPanel$interactionTouchListener$1 = this.LJIIIZ;
        boolean z = this.LIZ.LJIIJJI;
        floatHalfPanel$interactionTouchListener$1.d = z;
        floatHalfPanel$interactionTouchListener$1.e = z;
        int i2 = this.LIZJ;
        if (i2 != 17) {
            if (i2 == 80) {
                ViewGroup.LayoutParams layoutParams = LIZIZ().getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                layoutParams2.bottomToTop = -1;
                layoutParams2.bottomToBottom = 0;
                ViewGroup.LayoutParams layoutParams3 = this.LJ.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                ((ViewGroup.MarginLayoutParams) layoutParams3).bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 50, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
        } else {
            ViewGroup.LayoutParams layoutParams4 = LIZIZ().getLayoutParams();
            Intrinsics.checkNotNull(layoutParams4, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.LayoutParams layoutParams5 = (ConstraintLayout.LayoutParams) layoutParams4;
            layoutParams5.bottomToTop = R.id.jpz;
            layoutParams5.bottomToBottom = -1;
            ViewGroup.LayoutParams layoutParams6 = this.LJ.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams6, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams6;
            int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            ViewGroup.LayoutParams layoutParams7 = this.LIZ.LJ().R().getLayoutParams();
            if ((layoutParams7 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams7) != null) {
                i = marginLayoutParams.bottomMargin;
            } else {
                i = 0;
            }
            marginLayoutParams2.bottomMargin = iRoundToInt + i;
        }
        LIZIZ().setVisibility(0);
    }

    public FloatHalfPanel(AbstractC1172890gWC uiModule) {
        Intrinsics.checkNotNullParameter(uiModule, "uiModule");
        this.LIZ = uiModule;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1097));
        this.LIZJ = 17;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1095));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LIZIZ(), R.id.s2g);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LIZIZ(), R.id.l4x);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        VosTextView vosTextView = (VosTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LIZIZ(), R.id.xe8);
        this.LJFF = vosTextView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LIZIZ(), R.id.iv_close);
        VosStateLottieView vosStateLottieView = (VosStateLottieView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LIZIZ(), R.id.p9m);
        this.LJI = vosStateLottieView;
        this.LJII = (VosStateBgView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LIZIZ(), R.id.p9n);
        this.LJIIIIZZ = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LIZIZ(), R.id.l30);
        this.LJIIIZ = new FloatHalfPanel$interactionTouchListener$1(this);
        this.LJIIJ = new C1173320gWt(this);
        InterfaceC1173660gXR interfaceC1173660gXR = new InterfaceC1173660gXR() { // from class: X.0gWy
            @Override // X.InterfaceC1173660gXR
            public final void LIZIZ(String asset) {
                Intrinsics.checkNotNullParameter(asset, "asset");
            }

            @Override // X.InterfaceC1173660gXR
            public final void LIZJ(String asset) {
                Intrinsics.checkNotNullParameter(asset, "asset");
            }

            @Override // X.InterfaceC1173660gXR
            public final void LIZLLL(String asset) {
                Intrinsics.checkNotNullParameter(asset, "asset");
            }

            @Override // X.InterfaceC1173660gXR
            public final void LIZ(String asset) {
                Intrinsics.checkNotNullParameter(asset, "asset");
                if (!Intrinsics.areEqual(asset, this.LIZ.LJI.getPauseLottie().getFirst()) && !Intrinsics.areEqual(asset, this.LIZ.LJI.getFailLottie().getFirst())) {
                    if (this.LIZ.LJII.getActionFadeInAnim().isStarted()) {
                        this.LIZ.LJII.getActionFadeInAnim().end();
                    }
                    this.LIZ.LJII.setVisibility(4);
                } else {
                    if (this.LIZ.LJII.getActionFadeOutUpAnim().isStarted()) {
                        this.LIZ.LJII.getActionFadeOutUpAnim().end();
                    }
                    this.LIZ.LJII.setVisibility(0);
                    this.LIZ.LJII.getActionFadeInAnim().start();
                }
            }
        };
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1096));
        this.LJIIJJI = lazy;
        C1172920gWF.LIZIZ(LJ().v, uiModule.LIZ.a.LIZIZ, new AObjectS164S0100000_26(this, 205));
        C1172920gWF.LIZIZ(LJ().w, uiModule.LIZ.a.LIZIZ, new AObjectS164S0100000_26(this, 204));
        LJ().y.observe(uiModule.LIZ.a.LIZIZ, new C511100JuL(new ALambdaS910S0100000_26(this, 665)));
        if (C1211300hW9.LIZJ()) {
            VosContainer vosContainerLIZLLL = LIZLLL();
            Object listener = lazy.getValue();
            vosContainerLIZLLL.getClass();
            Intrinsics.checkNotNullParameter(listener, "listener");
            ((ArrayList) vosContainerLIZLLL.a).add(listener);
            C1173350gWw c1173350gWw = (C1173350gWw) lazy.getValue();
            int width = LIZLLL().getWidth();
            LIZLLL().getHeight();
            LIZLLL().getWidth();
            LIZLLL().getHeight();
            c1173350gWw.LIZ(width);
        }
        LIZLLL().getViewTreeObserver().addOnWindowFocusChangeListener(uiModule.LJIILLIIL);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setOutlineProvider(new C10838045p(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        if (Build.VERSION.SDK_INT >= 28) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setOutlineSpotShadowColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#33000000"));
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setClipToOutline(true);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setElevation(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        if (C0Z8X.LIZ(uiModule.LIZLLL())) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(uiModule.LIZLLL(), R.color.__res_0x7f060046));
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(uiModule.LIZLLL(), R.color.__res_0x7f060133));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ViewOnClickListenerC1231504l4(500L, new ALambdaS857S0100000_26(this, 1093)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ViewOnClickListenerC1231504l4(500L, new ALambdaS857S0100000_26(this, 1094)));
        ViewExtensionFunctionsKt.setMargin(vosTextView.b, 0, 0, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        ViewExtensionFunctionsKt.setMargin(vosTextView.d, 0, 0, 0, 0);
        vosTextView.setMaxResultLines(2);
        vosTextView.setResultVerticalGravity(48);
        vosTextView.setGravity(48);
        vosStateLottieView.getClass();
        vosStateLottieView.e.add(interfaceC1173660gXR);
    }

    @Override // X.InterfaceC1172940gWH
    public final boolean onTouch(View v, MotionEvent event) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getAction() == 0) {
            this.LJIIJ.f = event.getX();
            this.LJIIJ.g = event.getY();
        }
        if (this.LJIIIZ.onTouch(v, event) || this.LJIIJ.onTouch(v, event)) {
            return true;
        }
        return false;
    }
}
