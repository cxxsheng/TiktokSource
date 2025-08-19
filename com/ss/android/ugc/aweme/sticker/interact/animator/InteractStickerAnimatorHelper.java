package com.ss.android.ugc.aweme.sticker.interact.animator;

import X.C1G59;
import X.C418520GMl;
import X.C734710Sl8;
import X.C737430SpW;
import X.C739520Sst;
import X.C741730SwS;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.sticker.view.MeasureFrameLayout;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes10.dex */
public final class InteractStickerAnimatorHelper {
    public static final /* synthetic */ int LJFF = 0;
    public final C734710Sl8 LIZ;
    public C739520Sst LIZIZ;
    public C739520Sst LIZJ;
    public C739520Sst LIZLLL = new C739520Sst(0.0f, 0.0f, 0.0f, 0.0f, 31);
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 249));

    public InteractStickerAnimatorHelper(C734710Sl8 c734710Sl8) {
        this.LIZ = c734710Sl8;
    }

    public static float LJII(float f) {
        if (f >= 0.0f) {
            return ((f + 180.0f) % 360.0f) - 180.0f;
        }
        return LJII(360.0f - ((-f) % 360.0f));
    }

    public static void LIZ(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        ((FrameLayout.LayoutParams) layoutParams).bottomMargin = i;
        view.requestLayout();
    }

    public final PointF LJIIJ(float f, float f2) {
        InteractStickerEditCoordinateTransformer interactStickerEditCoordinateTransformer = (InteractStickerEditCoordinateTransformer) this.LJ.getValue();
        float fIntValue = ((Number) interactStickerEditCoordinateTransformer.LIZIZ.getValue()).intValue() * f;
        float fIntValue2 = ((Number) interactStickerEditCoordinateTransformer.LIZJ.getValue()).intValue() * f2;
        float fIntValue3 = ((Number) interactStickerEditCoordinateTransformer.LIZLLL.getValue()).intValue() + fIntValue;
        float fIntValue4 = ((Number) interactStickerEditCoordinateTransformer.LJ.getValue()).intValue() + fIntValue2;
        float f3 = fIntValue3 - interactStickerEditCoordinateTransformer.LJII;
        float f4 = fIntValue4 - interactStickerEditCoordinateTransformer.LJIIIIZZ;
        PointF pointF = new PointF(f3 / interactStickerEditCoordinateTransformer.LJFF, f4 / interactStickerEditCoordinateTransformer.LJI);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[InteractStickerEditCoordinateTransformer:toEditPosition] normalizedPosition: ");
        sb.append(f);
        sb.append(", ");
        sb.append(f2);
        sb.append(", stickerContainerCenterPosition: ");
        sb.append(fIntValue);
        sb.append(", ");
        sb.append(fIntValue2);
        sb.append(", screenCenterPosition: ");
        sb.append(fIntValue3);
        sb.append(", ");
        sb.append(fIntValue4);
        sb.append(", editContainerCenterPosition: ");
        sb.append(f3);
        sb.append(", ");
        sb.append(f4);
        sb.append(", editContainerNormalizedPosition: ");
        sb.append(pointF.x);
        sb.append(", ");
        sb.append(pointF.y);
        C737430SpW.LIZ(StringBuilderCache.release(sb));
        return pointF;
    }

    public static void LJIIIZ(int i, View targetView, MeasureFrameLayout container) {
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        Intrinsics.checkNotNullParameter(container, "container");
        int measuredHeight = ((container.getMeasuredHeight() - i) - targetView.getMeasuredHeight()) / 2;
        ViewGroup.LayoutParams layoutParams = targetView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        ((FrameLayout.LayoutParams) layoutParams).topMargin = measuredHeight;
        targetView.requestLayout();
    }

    public static Animator LIZIZ(View view, long j, float f, float f2) {
        Intrinsics.checkNotNullParameter(view, "view");
        ObjectAnimator duration = ObjectAnimator.ofFloat(view, "alpha", f, f2).setDuration(j);
        Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
        return duration;
    }

    public static C741730SwS LJ(ViewGroup viewGroup, View view, C739520Sst c739520Sst, int i) {
        int measuredWidth = view.getMeasuredWidth() / 2;
        int measuredHeight = view.getMeasuredHeight() / 2;
        int measuredWidth2 = viewGroup.getMeasuredWidth();
        int measuredHeight2 = viewGroup.getMeasuredHeight() - i;
        C418520GMl c418520GMl = C418520GMl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InteractStickerAnimatorHelper.kt, createAnimatorInfo, sticker position, 计算动画坐标, translationX=");
        float f = measuredWidth2;
        float f2 = measuredWidth;
        sb.append((c739520Sst.LIZ * f) - f2);
        sb.append(", containerWidth=");
        sb.append(measuredWidth2);
        sb.append(", normalizedCenterX=");
        sb.append(c739520Sst.LIZ);
        sb.append(", initCenterX=");
        sb.append(measuredWidth);
        sb.append(", scale=");
        sb.append(c739520Sst.LIZJ);
        C1G59.LIZJ(c418520GMl, StringBuilderCache.release(sb));
        float f3 = (f * c739520Sst.LIZ) - f2;
        float f4 = (measuredHeight2 * c739520Sst.LIZIZ) - measuredHeight;
        float f5 = c739520Sst.LIZJ;
        return new C741730SwS(f3, f4, f5, f5, c739520Sst.LIZLLL);
    }

    public final void LJIIIIZZ(int i, int i2, int i3, int i4) {
        InteractStickerEditCoordinateTransformer interactStickerEditCoordinateTransformer = (InteractStickerEditCoordinateTransformer) this.LJ.getValue();
        interactStickerEditCoordinateTransformer.LJFF = i;
        interactStickerEditCoordinateTransformer.LJI = i2;
        interactStickerEditCoordinateTransformer.LJII = i3;
        interactStickerEditCoordinateTransformer.LJIIIIZZ = i4;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[InteractStickerEditCoordinateTransformer:holdEditContainerSize] editContainerSize: ");
        sb.append(interactStickerEditCoordinateTransformer.LJFF);
        sb.append(", ");
        sb.append(interactStickerEditCoordinateTransformer.LJI);
        sb.append(", editContainerOffset: ");
        sb.append(interactStickerEditCoordinateTransformer.LJII);
        sb.append(", ");
        sb.append(interactStickerEditCoordinateTransformer.LJIIIIZZ);
        C737430SpW.LIZ(StringBuilderCache.release(sb));
    }

    public static void LJFF(InteractStickerAnimatorHelper interactStickerAnimatorHelper, ViewGroup container, View referenceView, View animatorView, boolean z, int i, Animator.AnimatorListener animatorListener, int i2) {
        long j;
        Animator.AnimatorListener animatorListener2 = animatorListener;
        int i3 = i;
        int i4 = 0;
        if ((i2 & 8) != 0) {
            z = false;
        }
        if ((i2 & 16) != 0) {
            i3 = 0;
        }
        if ((i2 & 32) != 0) {
            animatorListener2 = null;
        }
        if ((i2 & 64) != 0) {
            j = 200;
        } else {
            j = 0;
        }
        interactStickerAnimatorHelper.getClass();
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(referenceView, "referenceView");
        Intrinsics.checkNotNullParameter(animatorView, "animatorView");
        C739520Sst c739520Sst = interactStickerAnimatorHelper.LIZIZ;
        C739520Sst c739520Sst2 = interactStickerAnimatorHelper.LIZLLL;
        if (c739520Sst != null) {
            if (z) {
                i4 = i3;
            }
            C741730SwS c741730SwSLJ = LJ(container, referenceView, c739520Sst, i4);
            C741730SwS c741730SwSLJ2 = LJ(container, referenceView, c739520Sst2, i3);
            C418520GMl c418520GMl = C418520GMl.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("InteractStickerAnimatorHelper.kt, doEnterAnimator, sticker position, 重置位置, 重置前=");
            sb.append(animatorView.getTranslationX());
            sb.append(", 重置后=");
            sb.append(c741730SwSLJ.LIZ);
            C1G59.LIZJ(c418520GMl, StringBuilderCache.release(sb));
            animatorView.setTranslationX(c741730SwSLJ.LIZ);
            animatorView.setTranslationY(c741730SwSLJ.LIZIZ);
            LIZLLL(interactStickerAnimatorHelper, animatorView, c741730SwSLJ, c741730SwSLJ2, animatorListener2, false, null, j, 48).start();
        }
    }

    public static void LJI(InteractStickerAnimatorHelper interactStickerAnimatorHelper, ViewGroup container, View referenceView, View animatorView, int i, Animator animator, Animator.AnimatorListener animatorListener, int i2) {
        boolean z;
        Animator animator2 = animator;
        int i3 = i;
        if ((i2 & 8) != 0) {
            i3 = 0;
        }
        Animator.AnimatorListener animatorListener2 = null;
        if ((i2 & 16) != 0) {
            animator2 = null;
        }
        if ((i2 & 32) == 0) {
            animatorListener2 = animatorListener;
        }
        if ((i2 & 64) != 0) {
            z = true;
        } else {
            z = false;
        }
        interactStickerAnimatorHelper.getClass();
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(referenceView, "referenceView");
        Intrinsics.checkNotNullParameter(animatorView, "animatorView");
        C739520Sst c739520Sst = interactStickerAnimatorHelper.LIZLLL;
        C739520Sst c739520Sst2 = interactStickerAnimatorHelper.LIZJ;
        if (c739520Sst2 != null) {
            C741730SwS c741730SwSLJ = LJ(container, referenceView, c739520Sst, i3);
            C741730SwS c741730SwSLJ2 = LJ(container, referenceView, c739520Sst2, 0);
            C418520GMl c418520GMl = C418520GMl.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("needRestorePosition: ");
            sb.append(z);
            sb.append("  needAdjustDstPositionToSafeArea: ");
            sb.append(false);
            sb.append(" originalx: ");
            sb.append(c741730SwSLJ2.LIZ);
            C1G59.LIZJ(c418520GMl, StringBuilderCache.release(sb));
            if (z) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("InteractStickerAnimatorHelper.kt, doExitAnimator, sticker position, 重置位置, 重置前=");
                sb2.append(animatorView.getTranslationX());
                sb2.append(", 重置后=");
                sb2.append(c741730SwSLJ.LIZ);
                C1G59.LIZJ(c418520GMl, StringBuilderCache.release(sb2));
                animatorView.setTranslationX(c741730SwSLJ.LIZ);
                animatorView.setTranslationY(c741730SwSLJ.LIZIZ);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("sticker position, afterX: ");
            sb3.append(c741730SwSLJ2.LIZ);
            C1G59.LIZJ(c418520GMl, StringBuilderCache.release(sb3));
            LIZLLL(interactStickerAnimatorHelper, animatorView, c741730SwSLJ, c741730SwSLJ2, animatorListener2, true, animator2, 0L, 64).start();
        }
    }

    public static Animator LIZLLL(InteractStickerAnimatorHelper interactStickerAnimatorHelper, View view, C741730SwS c741730SwS, C741730SwS c741730SwS2, Animator.AnimatorListener animatorListener, boolean z, Animator animator, long j, int i) {
        ObjectAnimator objectAnimatorOfFloat;
        Animator.AnimatorListener animatorListener2 = animatorListener;
        long j2 = j;
        Animator animator2 = null;
        if ((i & 8) != 0) {
            animatorListener2 = null;
        }
        if ((i & 16) != 0) {
            z = false;
        }
        if ((i & 32) == 0) {
            animator2 = animator;
        }
        if ((i & 64) != 0) {
            j2 = 200;
        }
        interactStickerAnimatorHelper.getClass();
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "translationX", c741730SwS.LIZ, c741730SwS2.LIZ);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, "translationY", c741730SwS.LIZIZ, c741730SwS2.LIZIZ);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view, "scaleX", c741730SwS.LIZJ, c741730SwS2.LIZJ);
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(view, "scaleY", c741730SwS.LIZLLL, c741730SwS2.LIZLLL);
        if (z) {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "rotation", LJII(c741730SwS.LJ), LJII(c741730SwS2.LJ));
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "rotation", LJII(c741730SwS.LJ), LJII(c741730SwS2.LJ));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[InteractStickerAnimatorHelper:createAnimator] translationX: ");
        sb.append(c741730SwS.LIZ);
        sb.append(", ");
        sb.append(c741730SwS2.LIZ);
        sb.append(", translationY: ");
        sb.append(c741730SwS.LIZIZ);
        sb.append(", ");
        sb.append(c741730SwS2.LIZIZ);
        sb.append(", scaleX: ");
        sb.append(c741730SwS.LIZJ);
        sb.append(", ");
        sb.append(c741730SwS2.LIZJ);
        sb.append(", scaleY: ");
        sb.append(c741730SwS.LIZLLL);
        sb.append(", ");
        sb.append(c741730SwS2.LIZLLL);
        sb.append(", rotation: ");
        sb.append(c741730SwS.LJ);
        sb.append(", ");
        sb.append(c741730SwS2.LJ);
        C737430SpW.LIZ(StringBuilderCache.release(sb));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(j2);
        if (animator2 != null) {
            animator2.setDuration(50L);
            animatorSet.play(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3).with(objectAnimatorOfFloat4).with(objectAnimatorOfFloat5).with(objectAnimatorOfFloat).after(animator2);
        } else {
            animatorSet.playTogether(objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4, objectAnimatorOfFloat5, objectAnimatorOfFloat);
        }
        if (animatorListener2 != null) {
            TimonTransmit.android_animation_Animator_addListener(animatorSet, animatorListener2);
        }
        return animatorSet;
    }
}
