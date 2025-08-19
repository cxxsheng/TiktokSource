package com.ss.android.ugc.aweme.search.voice.panel;

import X.AbstractC1172890gWC;
import X.C1172920gWF;
import X.C1173290gWq;
import X.C1173360gWx;
import X.C511110JuM;
import X.InterfaceC1172940gWH;
import X.InterfaceC1173660gXR;
import X.ViewOnClickListenerC1231504l4;
import Y.AObjectS164S0100000_26;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchInputBarAiConfig;
import com.ss.android.ugc.aweme.search.voice.view.VosStateBgView;
import com.ss.android.ugc.aweme.search.voice.view.VosStateLottieView;
import com.ss.android.ugc.aweme.search.voice.view.VosTextView;
import com.ss.android.ugc.aweme.search.voice.viewmodel.VosViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class FullPanel implements InterfaceC1172940gWH {
    public final AbstractC1172890gWC LIZ;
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
    public final Lazy LJIIJJI;
    public final FullPanel$interactionTouchListener$1 LJIIL;
    public final C1173290gWq LJIILIIL;

    public final VosViewModel LJ() {
        return this.LIZ.LJIIJJI();
    }

    @Override // X.InterfaceC1172940gWH
    public final void LIZ() {
        this.LJIIIZ.getActionFadeOutUpAnim().start();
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
        LottieAnimationView lottieAnimationView = (LottieAnimationView) this.LJIIJJI.getValue();
        if (lottieAnimationView != null) {
            lottieAnimationView.pauseAnimation();
        }
    }

    @Override // X.InterfaceC1172940gWH
    public final void LIZJ() {
        FullPanel$interactionTouchListener$1 fullPanel$interactionTouchListener$1 = this.LJIIL;
        boolean z = this.LIZ.LJIIJJI;
        fullPanel$interactionTouchListener$1.d = z;
        fullPanel$interactionTouchListener$1.e = z;
        int i = this.LJ;
        if (i != 17) {
            if (i == 80) {
                Guideline guideline = this.LJFF;
                guideline.setGuidelinePercent(-1.0f);
                guideline.setGuidelineEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 140, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                LIZLLL(this.LJI);
            }
        } else {
            LIZLLL(this.LJFF);
            LIZLLL(this.LJI);
        }
        LIZIZ().setVisibility(0);
        if (SearchInputBarAiConfig.LIZ().getVosBugLog()) {
            TimonTransmit.android_view_View_post(LIZIZ(), new Runnable() { // from class: X.0gWr
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String simpleName;
                    if (this.a.LIZIZ().getParent() == null || this.a.LIZ.LJIIIZ().getParent() == null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("panelView.parent");
                        ViewParent parent = this.a.LIZIZ().getParent();
                        String simpleName2 = null;
                        if (parent != null) {
                            simpleName = parent.getClass().getSimpleName();
                        } else {
                            simpleName = null;
                        }
                        sb.append(simpleName);
                        sb.append("parentView.parent");
                        ViewParent parent2 = this.a.LIZ.LJIIIZ().getParent();
                        if (parent2 != null) {
                            simpleName2 = parent2.getClass().getSimpleName();
                        }
                        sb.append(simpleName2);
                        EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb));
                    }
                }
            });
        }
        LottieAnimationView lottieAnimationView = (LottieAnimationView) this.LJIIJJI.getValue();
        if (lottieAnimationView != null) {
            lottieAnimationView.playAnimation();
        }
    }

    public final void LIZLLL(Guideline guideline) {
        int measuredHeight;
        guideline.setGuidelinePercent(-1.0f);
        if (this.LIZ.LJ().R().getMeasuredHeight() > 0) {
            measuredHeight = this.LIZ.LJ().R().getMeasuredHeight() / 2;
        } else {
            int i = C1173360gWx.j;
            measuredHeight = C1173360gWx.j / 2;
        }
        guideline.setGuidelineBegin(this.LIZ.LJIJ - measuredHeight);
    }

    public FullPanel(AbstractC1172890gWC uiModule) {
        Intrinsics.checkNotNullParameter(uiModule, "uiModule");
        this.LIZ = uiModule;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1103));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1102));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1101));
        this.LJ = 17;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LIZIZ(), R.id.jp0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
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
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1100));
        this.LJIIL = new FullPanel$interactionTouchListener$1(this);
        this.LJIILIIL = new C1173290gWq(this);
        InterfaceC1173660gXR interfaceC1173660gXR = new InterfaceC1173660gXR() { // from class: X.0gWz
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
        C1172920gWF.LIZIZ(LJ().v, uiModule.LIZ.a.LIZIZ, new AObjectS164S0100000_26(this, 207));
        C1172920gWF.LIZIZ(LJ().w, uiModule.LIZ.a.LIZIZ, new AObjectS164S0100000_26(this, 206));
        LJ().y.observe(uiModule.LIZ.a.LIZIZ, new C511110JuM(new ALambdaS910S0100000_26(this, 666)));
        uiModule.LJIIIZ().getViewTreeObserver().addOnWindowFocusChangeListener(uiModule.LJIILLIIL);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, new ViewOnClickListenerC1231504l4(500L, new ALambdaS857S0100000_26(this, 1098)));
        ((Guideline) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).setGuidelineBegin(UIUtils.getStatusBarHeight(uiModule.LIZLLL()));
        vosStateLottieView.getClass();
        vosStateLottieView.e.add(interfaceC1173660gXR);
    }

    @Override // X.InterfaceC1172940gWH
    public final boolean onTouch(View v, MotionEvent event) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getAction() == 0) {
            this.LJIILIIL.f = event.getX();
            this.LJIILIIL.g = event.getY();
        }
        if (this.LJIIL.onTouch(v, event) || this.LJIILIIL.onTouch(v, event)) {
            return true;
        }
        return false;
    }
}
