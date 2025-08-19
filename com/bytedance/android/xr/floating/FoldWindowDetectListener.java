package com.bytedance.android.xr.floating;

import X.AbstractC1822440xPr;
import X.C1328120kYZ;
import X.C1822370xPk;
import X.C1822380xPl;
import X.C1822560xQ3;
import X.C1822640xQB;
import X.InterfaceC1822520xPz;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.bytedance.android.xr.business.preview.VideoWindowPreviewConfig$GestureType;
import com.bytedance.android.xr.business.preview.VideoWindowPreviewConfig$VideoWindowPreviewRegion;
import com.bytedance.android.xr.floating.FoldWindowDetectListener;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public final class FoldWindowDetectListener extends AbstractC1822440xPr {
    public final C1328120kYZ LJIIL;
    public Integer LJIILIIL;
    public boolean LJIILJJIL;
    public WeakReference<Animator> LJIILL;

    @Override // X.AbstractC1821840xOt
    public final float LJIIJJI() {
        return 1.0f;
    }

    @Override // X.AbstractC1822440xPr
    public final void LJIILL() {
        Animator animator = this.LJIILL.get();
        if (animator != null) {
            animator.cancel();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x006c  */
    @Override // X.AbstractC1822440xPr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJI() {
        /*
            Method dump skipped, instructions count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.floating.FoldWindowDetectListener.LJIJI():void");
    }

    @Override // X.AbstractC1822440xPr
    public final void LJIJ() {
        boolean z;
        int iIntValue;
        int iIntValue2;
        Integer numValueOf;
        boolean z2;
        Integer numValueOf2;
        float rightMargin;
        ViewGroup.LayoutParams layoutParams;
        Integer numValueOf3 = Integer.valueOf(this.LIZ.getWidth());
        if (numValueOf3.intValue() != 0) {
            z = true;
        } else {
            z = false;
        }
        if (z || ((layoutParams = this.LIZ.getLayoutParams()) != null && (numValueOf3 = Integer.valueOf(layoutParams.width)) != null)) {
            iIntValue = numValueOf3.intValue();
        } else {
            iIntValue = 0;
        }
        Integer numValueOf4 = Integer.valueOf(this.LIZ.getHeight());
        if (numValueOf4.intValue() != 0) {
            iIntValue2 = numValueOf4.intValue();
        } else {
            ViewGroup.LayoutParams layoutParams2 = this.LIZ.getLayoutParams();
            if (layoutParams2 != null && (numValueOf = Integer.valueOf(layoutParams2.height)) != null) {
                iIntValue2 = numValueOf.intValue();
            } else {
                iIntValue2 = 0;
            }
        }
        float x = this.LIZ.getX();
        float f = iIntValue;
        float y = this.LIZ.getY();
        float f2 = 2;
        float f3 = (x + (x + f)) / f2;
        C1822380xPl c1822380xPl = C1822380xPl.LIZ;
        Context context = this.LIZ.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        c1822380xPl.getClass();
        float fLIZIZ = C1822380xPl.LIZIZ(context);
        Context context2 = this.LIZ.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        float fLIZ = C1822380xPl.LIZ(context2);
        if (f3 > fLIZIZ / 2.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.LJIILJJIL = z2;
        if (y < 0.0f) {
            numValueOf2 = Integer.valueOf(this.LJIIIZ.getTopMargin());
        } else if (y > fLIZ - this.LJIIIZ.getBottomMargin()) {
            numValueOf2 = Integer.valueOf((int) (fLIZ - this.LJIIIZ.getBottomMargin()));
        } else {
            numValueOf2 = Integer.valueOf((int) y);
        }
        this.LJIILIIL = numValueOf2;
        float f4 = 1;
        float scaleY = ((f4 - this.LIZ.getScaleY()) * iIntValue2) / f2;
        float scaleX = ((f4 - this.LIZ.getScaleX()) * f) / f2;
        if (Math.abs(this.LJIIL.getFoldPercent()) > 0.0f) {
            if (this.LJIILJJIL) {
                rightMargin = fLIZIZ - this.LJIIL.LJI(true);
            } else {
                rightMargin = this.LJIIL.LJI(false) - f;
            }
        } else {
            rightMargin = ((fLIZIZ - this.LJIIIZ.getRightMargin()) - f) + scaleX;
        }
        float topMargin = (this.LJIIIZ.getTopMargin() - scaleY) + C1822370xPk.LIZIZ();
        Animator animator = this.LJIILL.get();
        if (animator != null) {
            animator.cancel();
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(300L);
        animatorSet.setInterpolator(PathInterpolatorCompat.create(0.15f, 0.12f, 0.0f, 1.0f));
        View view = this.LIZ;
        float[] fArr = {view.getX(), rightMargin};
        View view2 = this.LIZ;
        animatorSet.playTogether(ObjectAnimator.ofFloat(view, "X", fArr), ObjectAnimator.ofFloat(view2, "Y", view2.getY(), topMargin));
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.0xPu
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator2) {
                Intrinsics.checkNotNullParameter(animator2, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator2) {
                Intrinsics.checkNotNullParameter(animator2, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator2) {
                Intrinsics.checkNotNullParameter(animator2, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator2) {
                Intrinsics.checkNotNullParameter(animator2, "animator");
                FoldWindowDetectListener foldWindowDetectListener = this.a;
                InterfaceC1822520xPz interfaceC1822520xPz = foldWindowDetectListener.LJIIJ;
                if (interfaceC1822520xPz != null) {
                    interfaceC1822520xPz.LJIILJJIL(foldWindowDetectListener.LIZ);
                }
            }
        });
        animatorSet.start();
        this.LJIILL = new WeakReference<>(animatorSet);
        InterfaceC1822520xPz interfaceC1822520xPz = this.LJIIJ;
        if (interfaceC1822520xPz != null) {
            interfaceC1822520xPz.LJIILJJIL(this.LIZ);
        }
    }

    @Override // X.AbstractC1821840xOt, X.InterfaceC1823720xRv
    public final void LJ(Float f) {
        if (!this.LIZJ) {
            return;
        }
        LJIJJ(false, true, f, true, false);
    }

    @Override // X.AbstractC1821840xOt
    public final void LJIIIZ(Float f) {
        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "FoldWindowDetectListener", "backToSide", 1);
        LJIJJ(false, true, f, false, false);
    }

    @Override // X.AbstractC1822440xPr
    public final void LJIILLIIL(Float f, boolean z) {
        LJIJJ(z, true, f, false, false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FoldWindowDetectListener(C1328120kYZ foldView, XrFloatingWindowParam params) {
        super(foldView, params);
        Intrinsics.checkNotNullParameter(foldView, "foldView");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LJIIL = foldView;
        this.LJIILJJIL = true;
        this.LJIILL = new WeakReference<>(null);
    }

    @Override // X.AbstractC1821840xOt, X.InterfaceC1823720xRv
    public final void LJI(int i, int i2) {
        if (!this.LIZJ) {
            return;
        }
        this.LJ = i;
        this.LJFF = i2;
        this.LJI = this.LIZ.getTranslationX();
        this.LJII = this.LIZ.getTranslationY();
        InterfaceC1822520xPz interfaceC1822520xPz = this.LJIIJ;
        if (interfaceC1822520xPz != null) {
            interfaceC1822520xPz.LJIILIIL(this.LIZ);
        }
    }

    @Override // X.AbstractC1821840xOt, X.InterfaceC1823720xRv
    public final void LIZIZ(int i, int i2) {
        VideoWindowPreviewConfig$VideoWindowPreviewRegion videoWindowPreviewConfig$VideoWindowPreviewRegion;
        VideoWindowPreviewConfig$VideoWindowPreviewRegion videoWindowPreviewConfig$VideoWindowPreviewRegion2;
        if (!this.LIZJ) {
            return;
        }
        Object parent = this.LIZ.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        int width = ((View) parent).getWidth();
        Object parent2 = this.LIZ.getParent();
        Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.view.ViewGroup");
        int height = ((View) parent2).getHeight();
        int width2 = (width - this.LIZ.getWidth()) / 2;
        float x = this.LIZ.getX();
        float y = this.LIZ.getY();
        if (x < width2) {
            videoWindowPreviewConfig$VideoWindowPreviewRegion = VideoWindowPreviewConfig$VideoWindowPreviewRegion.REGION_ONE;
        } else {
            videoWindowPreviewConfig$VideoWindowPreviewRegion = VideoWindowPreviewConfig$VideoWindowPreviewRegion.REGION_FOUR;
        }
        if (0.0f <= y && y <= height / 2.0f) {
            videoWindowPreviewConfig$VideoWindowPreviewRegion2 = VideoWindowPreviewConfig$VideoWindowPreviewRegion.REGION_TWO;
        } else {
            videoWindowPreviewConfig$VideoWindowPreviewRegion2 = VideoWindowPreviewConfig$VideoWindowPreviewRegion.REGION_THREE;
        }
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onMoveDoing, currentX = ");
        sb.append(x);
        sb.append(", currentY = ");
        sb.append(y);
        sb.append(", regionHorizontal = ");
        sb.append(videoWindowPreviewConfig$VideoWindowPreviewRegion);
        sb.append(", regionVertical = ");
        sb.append(videoWindowPreviewConfig$VideoWindowPreviewRegion2);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "FoldWindowDetectListener", StringBuilderCache.release(sb), 1);
        super.LIZIZ(i, i2);
        InterfaceC1822520xPz interfaceC1822520xPz = this.LJIIJ;
        if (interfaceC1822520xPz != null) {
            interfaceC1822520xPz.LJIILL(this.LIZ, videoWindowPreviewConfig$VideoWindowPreviewRegion, videoWindowPreviewConfig$VideoWindowPreviewRegion2, VideoWindowPreviewConfig$GestureType.MOVE);
        }
    }

    public final void LJIJJ(boolean z, final boolean z2, Float f, final boolean z3, final boolean z4) {
        boolean z5;
        int iIntValue;
        int iIntValue2;
        Integer numValueOf;
        boolean z6;
        final boolean z7;
        float scaleY;
        float scaleX;
        int bottomMargin;
        List<XrForbiddenRegion> arrayList;
        ViewGroup.LayoutParams layoutParams;
        Integer numValueOf2 = Integer.valueOf(this.LIZ.getWidth());
        if (numValueOf2.intValue() != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z5 || ((layoutParams = this.LIZ.getLayoutParams()) != null && (numValueOf2 = Integer.valueOf(layoutParams.width)) != null)) {
            iIntValue = numValueOf2.intValue();
        } else {
            iIntValue = 0;
        }
        Integer numValueOf3 = Integer.valueOf(this.LIZ.getHeight());
        if (numValueOf3.intValue() != 0) {
            iIntValue2 = numValueOf3.intValue();
        } else {
            ViewGroup.LayoutParams layoutParams2 = this.LIZ.getLayoutParams();
            if (layoutParams2 != null && (numValueOf = Integer.valueOf(layoutParams2.height)) != null) {
                iIntValue2 = numValueOf.intValue();
            } else {
                iIntValue2 = 0;
            }
        }
        float x = this.LIZ.getX();
        float f2 = iIntValue;
        float f3 = x + f2;
        float y = this.LIZ.getY();
        float f4 = iIntValue2;
        float f5 = y + f4;
        if (x == 0.0f && f3 == 0.0f && y == 0.0f && f5 == 0.0f) {
            return;
        }
        float f6 = x + f3;
        float f7 = 2;
        float f8 = f6 / f7;
        float f9 = (f5 + y) / f7;
        C1822380xPl c1822380xPl = C1822380xPl.LIZ;
        Context context = this.LIZ.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        c1822380xPl.getClass();
        final float fLIZIZ = C1822380xPl.LIZIZ(context);
        Context context2 = this.LIZ.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        final float fLIZ = C1822380xPl.LIZ(context2);
        if (z) {
            z6 = this.LJIIJJI;
        } else if (f8 >= fLIZIZ / 2.0f) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.LJIIJJI = z6;
        if (f9 <= fLIZ / 2.0f) {
            z7 = true;
        } else {
            z7 = false;
        }
        float f10 = 1;
        if (f != null) {
            scaleY = f.floatValue();
        } else {
            scaleY = this.LIZ.getScaleY();
        }
        final float f11 = ((f10 - scaleY) * f4) / f7;
        if (f != null) {
            scaleX = f.floatValue();
        } else {
            scaleX = this.LIZ.getScaleX();
        }
        final float f12 = ((f10 - scaleX) * f2) / f7;
        if (y < 0.0f) {
            bottomMargin = this.LJIIIZ.getTopMargin();
        } else if (y > fLIZ - this.LJIIIZ.getBottomMargin()) {
            bottomMargin = (int) (fLIZ - this.LJIIIZ.getBottomMargin());
        } else {
            bottomMargin = (int) y;
        }
        if (this.LJIIIZ.getNeedUpdateForbiddenRegion().invoke().booleanValue()) {
            arrayList = this.LJIIIZ.getForbiddenRegions();
        } else {
            arrayList = new ArrayList<>();
        }
        final int i = iIntValue;
        final int i2 = iIntValue2;
        C1822380xPl.LIZJ(bottomMargin, z6, false, iIntValue2, arrayList, new Function2<Integer, Boolean, Unit>() { // from class: com.bytedance.android.xr.floating.FoldWindowDetectListener$animateToSide$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, Boolean bool) {
                boolean z8;
                float leftMargin;
                float fLJI;
                boolean z9;
                float rightMargin;
                float fLJI2;
                boolean z10;
                float f13;
                float bottomMargin2;
                boolean z11;
                boolean z12;
                int iIntValue3 = num.intValue();
                boolean zBooleanValue = bool.booleanValue();
                float moveStartPercent = this.this$0.LJIIL.getMoveStartPercent();
                if (Math.abs(moveStartPercent) > 0.0f) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (zBooleanValue) {
                    if ((!z2 || !this.this$0.LJIIL.z) && !this.this$0.LJIIL.getFoldWhenFirstShow()) {
                        if (z8 && (z3 || z4)) {
                            C1822640xQB c1822640xQB = C1822640xQB.LIZ;
                            if (moveStartPercent > 0.0f) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            boolean z13 = z4;
                            c1822640xQB.getClass();
                            C1822640xQB.LIZ(false, true, z11, z13);
                        }
                        rightMargin = (fLIZIZ - this.this$0.LJIIIZ.getRightMargin()) - i;
                        fLJI2 = f12;
                        f13 = rightMargin + fLJI2;
                    } else {
                        if (!z8 && (z3 || z4)) {
                            C1822640xQB c1822640xQB2 = C1822640xQB.LIZ;
                            if (moveStartPercent > 0.0f) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            boolean z14 = z4;
                            c1822640xQB2.getClass();
                            C1822640xQB.LIZ(true, true, z12, z14);
                        }
                        leftMargin = fLIZIZ;
                        fLJI = this.this$0.LJIIL.LJI(true);
                        f13 = leftMargin - fLJI;
                    }
                } else if ((!z2 || !this.this$0.LJIIL.z) && !this.this$0.LJIIL.getFoldWhenFirstShow()) {
                    if (z8 && (z3 || z4)) {
                        C1822640xQB c1822640xQB3 = C1822640xQB.LIZ;
                        if (moveStartPercent > 0.0f) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        boolean z15 = z4;
                        c1822640xQB3.getClass();
                        C1822640xQB.LIZ(false, false, z9, z15);
                    }
                    leftMargin = this.this$0.LJIIIZ.getLeftMargin();
                    fLJI = f12;
                    f13 = leftMargin - fLJI;
                } else {
                    if (!z8 && (z3 || z4)) {
                        C1822640xQB c1822640xQB4 = C1822640xQB.LIZ;
                        if (moveStartPercent > 0.0f) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        boolean z16 = z4;
                        c1822640xQB4.getClass();
                        C1822640xQB.LIZ(true, false, z10, z16);
                    }
                    rightMargin = -this.this$0.LJIIL.getWidth();
                    fLJI2 = this.this$0.LJIIL.LJI(false);
                    f13 = rightMargin + fLJI2;
                }
                if (this.this$0.LJIIIZ.getAdsorptionMode() == AdsorptionMode.FOUR_CORNERS) {
                    if (z7) {
                        bottomMargin2 = (this.this$0.LJIIIZ.getTopMargin() - f11) + C1822370xPk.LIZIZ();
                    } else {
                        bottomMargin2 = (((fLIZ - this.this$0.LJIIIZ.getBottomMargin()) - i2) + f11) - C1822370xPk.LIZ();
                    }
                } else {
                    bottomMargin2 = iIntValue3;
                }
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("animateToSide, getTargetY callback isRight=");
                sb.append(zBooleanValue);
                sb.append(", screenWidth=");
                sb.append(fLIZIZ);
                sb.append(", screenHeight=");
                sb.append(fLIZ);
                sb.append(", host.x = ");
                sb.append(this.this$0.LIZ.getX());
                sb.append(", hostWidth=");
                sb.append(i);
                sb.append(",host.y = ");
                sb.append(this.this$0.LIZ.getY());
                sb.append(", hostHeight=");
                sb.append(i2);
                sb.append(",transX = ");
                sb.append(f13);
                sb.append(", transY = ");
                sb.append(bottomMargin2);
                xrRtcLogger.LJI("FoldWindowDetectListener", StringBuilderCache.release(sb));
                Animator animator = this.this$0.LJIILL.get();
                if (animator != null) {
                    animator.cancel();
                }
                AnimatorSet animatorSet = new AnimatorSet();
                final FoldWindowDetectListener foldWindowDetectListener = this.this$0;
                animatorSet.setDuration(300L);
                animatorSet.setInterpolator(PathInterpolatorCompat.create(0.15f, 0.12f, 0.0f, 1.0f));
                View view = foldWindowDetectListener.LIZ;
                float[] fArr = {view.getX(), f13};
                View view2 = foldWindowDetectListener.LIZ;
                animatorSet.playTogether(ObjectAnimator.ofFloat(view, "X", fArr), ObjectAnimator.ofFloat(view2, "Y", view2.getY(), bottomMargin2));
                TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.0xPt
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator2) {
                        Intrinsics.checkNotNullParameter(animator2, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animator2) {
                        Intrinsics.checkNotNullParameter(animator2, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator2) {
                        Intrinsics.checkNotNullParameter(animator2, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator2) {
                        Intrinsics.checkNotNullParameter(animator2, "animator");
                        FoldWindowDetectListener foldWindowDetectListener2 = foldWindowDetectListener;
                        InterfaceC1822520xPz interfaceC1822520xPz = foldWindowDetectListener2.LJIIJ;
                        if (interfaceC1822520xPz != null) {
                            interfaceC1822520xPz.LJIILJJIL(foldWindowDetectListener2.LIZ);
                        }
                    }
                });
                animatorSet.start();
                foldWindowDetectListener.LJIILL = new WeakReference<>(animatorSet);
                return Unit.INSTANCE;
            }
        });
    }
}
