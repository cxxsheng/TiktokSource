package com.ss.ugc.android.editor.components.base.fullscreen.transition;

import X.C1206540hOT;
import X.C1898350zOI;
import X.InterfaceC1898360zOJ;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.ViewTreeObserver;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.ss.ugc.android.editor.components.base.fullscreen.transition.DavinciTransitionController;
import com.ss.ugc.android.editor.components.base.fullscreen.transition.DavinciViewPositionRect;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class DavinciTransitionController {
    public final View LIZ;
    public final long LIZIZ;
    public final View LIZJ;
    public final TimeInterpolator LIZLLL;
    public DavinciViewPositionRect LJ;
    public boolean LJFF;
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 547));

    public final ViewPropertyAnimator LIZ() {
        Object value = this.LJI.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ViewPropertyAnimator) value;
    }

    public final void LIZLLL() {
        LIZ().setListener(null);
        LIZ().cancel();
        this.LIZ.clearAnimation();
    }

    public final void LIZIZ(final InterfaceC1898360zOJ davinciTransitionCallback) {
        Intrinsics.checkNotNullParameter(davinciTransitionCallback, "davinciTransitionCallback");
        this.LJ = this.LJ;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(this.LIZJ.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0zOH
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.a.LIZJ.getViewTreeObserver(), this);
                DavinciViewPositionRect davinciViewPositionRect = this.a.LJ;
                if (davinciViewPositionRect != null) {
                    Intrinsics.checkNotNull(davinciViewPositionRect);
                    if (davinciViewPositionRect.b - davinciViewPositionRect.a != 0) {
                        DavinciViewPositionRect davinciViewPositionRect2 = this.a.LJ;
                        Intrinsics.checkNotNull(davinciViewPositionRect2);
                        if (davinciViewPositionRect2.d - davinciViewPositionRect2.c != 0 && this.a.LIZJ.getWidth() != 0 && this.a.LIZJ.getHeight() != 0) {
                            DavinciTransitionController davinciTransitionController = this.a;
                            DavinciViewPositionRect davinciViewPositionRect3 = davinciTransitionController.LJ;
                            Intrinsics.checkNotNull(davinciViewPositionRect3);
                            davinciTransitionController.LJ(davinciViewPositionRect3, true, new C1898350zOI(davinciTransitionCallback));
                            return;
                        }
                    }
                }
                davinciTransitionCallback.LIZ();
            }
        });
    }

    public final void LIZJ(InterfaceC1898360zOJ davinciTransitionCallback) {
        Intrinsics.checkNotNullParameter(davinciTransitionCallback, "davinciTransitionCallback");
        DavinciViewPositionRect davinciViewPositionRect = this.LJ;
        if (davinciViewPositionRect != null) {
            Intrinsics.checkNotNull(davinciViewPositionRect);
            if (davinciViewPositionRect.b - davinciViewPositionRect.a != 0) {
                DavinciViewPositionRect davinciViewPositionRect2 = this.LJ;
                Intrinsics.checkNotNull(davinciViewPositionRect2);
                if (davinciViewPositionRect2.d - davinciViewPositionRect2.c != 0) {
                    DavinciViewPositionRect davinciViewPositionRect3 = this.LJ;
                    Intrinsics.checkNotNull(davinciViewPositionRect3);
                    if (!Float.isNaN(davinciViewPositionRect3.e)) {
                        DavinciViewPositionRect davinciViewPositionRect4 = this.LJ;
                        Intrinsics.checkNotNull(davinciViewPositionRect4);
                        if (!Float.isInfinite(davinciViewPositionRect4.e)) {
                            DavinciViewPositionRect davinciViewPositionRect5 = this.LJ;
                            Intrinsics.checkNotNull(davinciViewPositionRect5);
                            LJ(davinciViewPositionRect5, false, new C1898350zOI(davinciTransitionCallback));
                            return;
                        }
                    }
                }
            }
        }
        davinciTransitionCallback.LIZJ();
        davinciTransitionCallback.LIZ();
    }

    public final void LJ(DavinciViewPositionRect davinciViewPositionRect, boolean z, C1898350zOI c1898350zOI) {
        int i;
        int i2;
        int i3;
        float f;
        float f2;
        long j;
        DavinciViewPositionRect davinciViewPositionRectLIZ = C1206540hOT.LIZ(davinciViewPositionRect.e, this.LIZJ);
        int i4 = 0;
        if (davinciViewPositionRectLIZ == null) {
            c1898350zOI.onAnimationEnd(ValueAnimator.ofInt(new int[0]));
            return;
        }
        if (z) {
            this.LIZ.setVisibility(4);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LIZ, new ConstraintLayout.LayoutParams(davinciViewPositionRect.b - davinciViewPositionRect.a, davinciViewPositionRect.d - davinciViewPositionRect.c));
        }
        int i5 = davinciViewPositionRectLIZ.b - davinciViewPositionRectLIZ.a;
        int i6 = davinciViewPositionRectLIZ.d - davinciViewPositionRectLIZ.c;
        Object parent = this.LIZ.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
        DavinciViewPositionRect davinciViewPositionRectLIZ2 = C1206540hOT.LIZ(-1.0f, (View) parent);
        this.LIZ.setPivotX(0.0f);
        this.LIZ.setPivotY(0.0f);
        int i7 = davinciViewPositionRect.a;
        if (davinciViewPositionRectLIZ2 != null) {
            i = davinciViewPositionRectLIZ2.a;
        } else {
            i = 0;
        }
        int i8 = i7 - i;
        Rect rect = new Rect();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(this.LIZ, rect);
        int i9 = davinciViewPositionRect.c;
        if (davinciViewPositionRectLIZ2 != null) {
            i2 = davinciViewPositionRectLIZ2.c;
        } else {
            i2 = 0;
        }
        int i10 = i9 - i2;
        if (this.LJFF) {
            i3 = rect.top;
        } else {
            i3 = 0;
        }
        int i11 = i10 - i3;
        float f3 = i5 / (davinciViewPositionRect.b - davinciViewPositionRect.a);
        float f4 = i6 / (davinciViewPositionRect.d - i9);
        if (z) {
            this.LIZ.setTranslationX(i8);
            this.LIZ.setTranslationY(i11);
            this.LIZ.setScaleX(1.0f);
            this.LIZ.setScaleY(1.0f);
        } else {
            this.LIZ.setScaleX(f3);
            this.LIZ.setScaleY(f4);
        }
        LIZ().setInterpolator(this.LIZLLL);
        this.LIZ.setVisibility(0);
        ViewPropertyAnimator viewPropertyAnimatorLIZ = LIZ();
        if (z) {
            f = davinciViewPositionRectLIZ.a;
            float f5 = davinciViewPositionRectLIZ.c;
            if (davinciViewPositionRectLIZ2 != null) {
                i4 = davinciViewPositionRectLIZ2.c;
            }
            f2 = f5 - i4;
        } else {
            f = i8;
            f2 = i11;
            f3 = 1.0f;
            f4 = 1.0f;
        }
        ViewPropertyAnimator viewPropertyAnimatorTranslationY = viewPropertyAnimatorLIZ.setDuration(this.LIZIZ).setListener(c1898350zOI).scaleX(f3).scaleY(f4).translationX(f).translationY(f2);
        if (z) {
            j = 0;
        } else {
            j = 50;
        }
        viewPropertyAnimatorTranslationY.setStartDelay(j).start();
    }

    public DavinciTransitionController(View view, long j, View view2, TimeInterpolator timeInterpolator) {
        this.LIZ = view;
        this.LIZIZ = j;
        this.LIZJ = view2;
        this.LIZLLL = timeInterpolator;
    }
}
