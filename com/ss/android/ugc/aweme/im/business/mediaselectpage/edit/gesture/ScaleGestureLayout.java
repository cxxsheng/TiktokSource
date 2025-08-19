package com.ss.android.ugc.aweme.im.business.mediaselectpage.edit.gesture;

import X.AbstractC2232381CIv;
import X.C0M21;
import X.C1FWM;
import X.C2312291FWe;
import X.C2312351FWk;
import X.C838640WoN;
import X.InterfaceC2312281FWd;
import X.InterfaceC2312371FWm;
import Y.AUListenerS192S0100000_4;
import Y.AUListenerS232S0100000_50;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.widget.OverScroller;
import androidx.core.view.ViewCompat;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import com.GlobalProxyLancet;
import com.google.android.material.animation.MatrixEvaluator;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.edit.gesture.ScaleGestureLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes47.dex */
public final class ScaleGestureLayout extends AbstractC2232381CIv {
    public final FastOutSlowInInterpolator A;
    public InterfaceC2312281FWd B;
    public final MatrixEvaluator C;
    public boolean D;
    public float E;
    public float F;
    public float G;
    public final C2312351FWk H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public int f10540J;
    public int K;

    /* renamed from: m, reason: collision with root package name */
    public Matrix f10541m;
    public RectF n;
    public Rect o;
    public boolean p;
    public final OverScroller q;
    public boolean r;
    public Animator s;

    /* renamed from: t, reason: collision with root package name */
    public Animator f10542t;
    public AnimatorSet u;
    public ScaleGestureLayout$animateAppear$1 v;
    public float w;
    public float x;
    public float y;
    public float z;

    public final float getDoubleClickScaleValue() {
        return this.G;
    }

    public final float getMaxScaleValue() {
        return this.F;
    }

    public final float getMinScaleValue() {
        return this.E;
    }

    private final RectF getCurrentDisPlayRectF() {
        RectF rectF = new RectF(this.n);
        this.f10541m.mapRect(rectF);
        return rectF;
    }

    public final void LJIIIZ() {
        this.x = 0.0f;
        this.w = 0.0f;
        this.z = 1.0f;
        this.y = 1.0f;
        this.r = false;
        this.I = false;
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
    }

    @Override // android.view.View
    public final void computeScroll() {
        if (this.q.computeScrollOffset()) {
            int i = this.f10540J;
            int i2 = this.K;
            int currX = this.q.getCurrX();
            int currY = this.q.getCurrY();
            this.f10540J = currX;
            this.K = currY;
            LJIIJJI(currX - i, currY - i2);
        }
    }

    public final void LJIIJ() {
        Pair<Float, Float> pairLIZLLL;
        if (this.z >= 1.0f) {
            Animator animator = this.s;
            if (animator != null && animator.isRunning()) {
                return;
            }
            Animator animator2 = this.f10542t;
            if ((animator2 != null && animator2.isRunning()) || !this.q.isFinished() || (pairLIZLLL = LIZLLL(getCurrentDisPlayRectF())) == null) {
                return;
            }
            Matrix matrix = new Matrix(this.f10541m);
            matrix.postTranslate(pairLIZLLL.getFirst().floatValue(), pairLIZLLL.getSecond().floatValue());
            Animator animatorLJI = LJI(new Matrix(this.f10541m), matrix);
            animatorLJI.start();
            this.s = animatorLJI;
            return;
        }
        Animator animator3 = this.f10542t;
        if (animator3 != null && animator3.isRunning()) {
            return;
        }
        Animator animatorLJI2 = LJI(this.f10541m, new Matrix());
        TimonTransmit.android_animation_Animator_addListener(animatorLJI2, new AnimatorListenerAdapter() { // from class: X.1FWb
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                this.a.LJIIIZ();
            }
        });
        animatorLJI2.start();
        this.f10542t = animatorLJI2;
    }

    public final void setDoubleClickScaleValue(float f) {
        this.G = f;
    }

    public final void setMaxScaleValue(float f) {
        this.F = f;
    }

    public final void setMinScaleValue(float f) {
        this.E = f;
    }

    public final void setZoomListener(InterfaceC2312281FWd listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.B = listener;
    }

    public final Animator LJFF(float f) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.y, f);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS232S0100000_50(this, 14));
        return valueAnimatorOfFloat;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair<java.lang.Float, java.lang.Float> LIZLLL(android.graphics.RectF r6) {
        /*
            r5 = this;
            float r0 = r6.left
            r2 = 0
            boolean r0 = X.C2312291FWe.LJ(r0, r2)
            if (r0 == 0) goto L2d
            float r0 = r6.top
            boolean r0 = X.C2312291FWe.LJ(r0, r2)
            if (r0 == 0) goto L2d
            float r1 = r6.right
            int r0 = r5.getWidth()
            float r0 = (float) r0
            boolean r0 = X.C2312291FWe.LIZJ(r1, r0)
            if (r0 == 0) goto L2d
            float r1 = r6.bottom
            int r0 = r5.getHeight()
            float r0 = (float) r0
            boolean r0 = X.C2312291FWe.LIZJ(r1, r0)
            if (r0 == 0) goto L2d
            r0 = 0
            return r0
        L2d:
            float r1 = r6.width()
            int r0 = r5.getWidth()
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 >= 0) goto La3
            int r0 = r5.getWidth()
            int r0 = r0 / 2
            float r3 = (float) r0
            float r0 = r6.centerX()
        L45:
            float r3 = r3 - r0
        L46:
            float r1 = r6.height()
            int r0 = r5.getHeight()
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 >= 0) goto L6d
            int r0 = r5.getHeight()
            int r0 = r0 / 2
            float r2 = (float) r0
            float r0 = r6.centerY()
        L5e:
            float r2 = r2 - r0
        L5f:
            kotlin.Pair r4 = new kotlin.Pair
            java.lang.Float r1 = java.lang.Float.valueOf(r3)
            java.lang.Float r0 = java.lang.Float.valueOf(r2)
            r4.<init>(r1, r0)
            return r4
        L6d:
            float r0 = r6.top
            boolean r0 = X.C2312291FWe.LIZIZ(r0, r2)
            if (r0 == 0) goto L86
            float r1 = r6.bottom
            int r0 = r5.getHeight()
            float r0 = (float) r0
            boolean r0 = X.C2312291FWe.LIZIZ(r1, r0)
            if (r0 == 0) goto L86
            float r0 = r6.top
            float r2 = -r0
            goto L5f
        L86:
            float r0 = r6.top
            boolean r0 = X.C2312291FWe.LIZLLL(r0, r2)
            if (r0 == 0) goto L5f
            float r1 = r6.bottom
            int r0 = r5.getHeight()
            float r0 = (float) r0
            boolean r0 = X.C2312291FWe.LIZLLL(r1, r0)
            if (r0 == 0) goto L5f
            int r0 = r5.getHeight()
            float r2 = (float) r0
            float r0 = r6.bottom
            goto L5e
        La3:
            float r0 = r6.left
            boolean r0 = X.C2312291FWe.LIZIZ(r0, r2)
            if (r0 == 0) goto Lbc
            float r1 = r6.right
            int r0 = r5.getWidth()
            float r0 = (float) r0
            boolean r0 = X.C2312291FWe.LIZIZ(r1, r0)
            if (r0 == 0) goto Lbc
            float r0 = r6.left
            float r3 = -r0
            goto L46
        Lbc:
            float r0 = r6.left
            boolean r0 = X.C2312291FWe.LIZLLL(r0, r2)
            if (r0 == 0) goto Lda
            float r1 = r6.right
            int r0 = r5.getWidth()
            float r0 = (float) r0
            boolean r0 = X.C2312291FWe.LJ(r1, r0)
            if (r0 == 0) goto Lda
            int r0 = r5.getWidth()
            float r3 = (float) r0
            float r0 = r6.right
            goto L45
        Lda:
            r3 = 0
            goto L46
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.mediaselectpage.edit.gesture.ScaleGestureLayout.LIZLLL(android.graphics.RectF):kotlin.Pair");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0102  */
    @Override // X.AbstractC2232381CIv, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r11) {
        /*
            Method dump skipped, instructions count: 534
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.mediaselectpage.edit.gesture.ScaleGestureLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final Animator LJI(Matrix matrix, Matrix matrix2) {
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(this.C, matrix, matrix2);
        valueAnimatorOfObject.addUpdateListener(new AUListenerS232S0100000_50(this, 15));
        valueAnimatorOfObject.setInterpolator(this.A);
        return valueAnimatorOfObject;
    }

    public final void LJIIJJI(float f, float f2) {
        if (C2312291FWe.LIZ(f, 0.0f) && C2312291FWe.LIZ(f2, 0.0f)) {
            return;
        }
        this.f10541m.postTranslate(f, f2);
        invalidate();
    }

    public final Pair<Float, Float> LJ(float f, float f2) {
        RectF currentDisPlayRectF = getCurrentDisPlayRectF();
        if (C2312291FWe.LIZLLL(f, currentDisPlayRectF.left)) {
            f = currentDisPlayRectF.left;
        } else if (C2312291FWe.LIZIZ(f, currentDisPlayRectF.right)) {
            f = currentDisPlayRectF.right;
        }
        if (C2312291FWe.LIZLLL(f2, currentDisPlayRectF.top)) {
            f2 = currentDisPlayRectF.top;
        } else if (C2312291FWe.LIZIZ(f2, currentDisPlayRectF.bottom)) {
            f2 = currentDisPlayRectF.bottom;
        }
        return new Pair<>(Float.valueOf(f), Float.valueOf(f2));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.1FWX] */
    public ScaleGestureLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f10541m = new Matrix();
        this.q = new OverScroller(context);
        this.y = 1.0f;
        this.z = 1.0f;
        this.A = new FastOutSlowInInterpolator();
        this.C = new MatrixEvaluator();
        this.E = 0.7f;
        this.F = 10.0f;
        this.G = 3.0f;
        this.H = new C2312351FWk(context, new InterfaceC2312371FWm() { // from class: X.1FWX
            @Override // X.InterfaceC2312371FWm
            public final void onLongPress(MotionEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                InterfaceC2312281FWd interfaceC2312281FWd = this.LIZ.B;
                if (interfaceC2312281FWd != null) {
                    interfaceC2312281FWd.onLongPress();
                }
            }

            @Override // X.InterfaceC2312371FWm
            public final void onSingleTapConfirmed(MotionEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                InterfaceC2312281FWd interfaceC2312281FWd = this.LIZ.B;
                if (interfaceC2312281FWd != null) {
                    interfaceC2312281FWd.onClick();
                }
            }

            @Override // X.InterfaceC2312371FWm
            public final void LIZJ(C1FWY detector) {
                Intrinsics.checkNotNullParameter(detector, "detector");
                ScaleGestureLayout scaleGestureLayout = this.LIZ;
                scaleGestureLayout.p = true;
                InterfaceC2312281FWd interfaceC2312281FWd = scaleGestureLayout.B;
                if (interfaceC2312281FWd != null) {
                    interfaceC2312281FWd.onScaleEnd(scaleGestureLayout.z);
                }
                this.LIZ.LJIIJ();
            }

            @Override // X.InterfaceC2312371FWm
            public final boolean LIZIZ(C1FWY detector) {
                Intrinsics.checkNotNullParameter(detector, "detector");
                this.LIZ.getParent().requestDisallowInterceptTouchEvent(true);
                ScaleGestureLayout scaleGestureLayout = this.LIZ;
                if (scaleGestureLayout.z >= 1.0f && !scaleGestureLayout.I) {
                    InterfaceC2312281FWd interfaceC2312281FWd = scaleGestureLayout.B;
                    if (interfaceC2312281FWd != null) {
                        interfaceC2312281FWd.LIZIZ();
                    }
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC2312371FWm
            public final boolean onDown(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                if (e.getPointerCount() > 2) {
                    this.LIZ.getParent().requestDisallowInterceptTouchEvent(true);
                }
                AnimatorSet animatorSet = this.LIZ.u;
                if (animatorSet != null && animatorSet.isRunning()) {
                    return false;
                }
                ScaleGestureLayout scaleGestureLayout = this.LIZ;
                if (scaleGestureLayout.z > 1.0f) {
                    scaleGestureLayout.getParent().requestDisallowInterceptTouchEvent(true);
                }
                this.LIZ.q.forceFinished(true);
                return true;
            }

            @Override // X.InterfaceC2312371FWm
            public final void LIZ(C2312411FWq detector) {
                Intrinsics.checkNotNullParameter(detector, "detector");
                final ScaleGestureLayout scaleGestureLayout = this.LIZ;
                if (scaleGestureLayout.p) {
                    scaleGestureLayout.p = false;
                    return;
                }
                if (scaleGestureLayout.z <= 1.0f) {
                    float f = scaleGestureLayout.w;
                    if (f > 0.0f && Math.abs(f) > scaleGestureLayout.getHeight() * 0.2f) {
                        if (!scaleGestureLayout.D) {
                            scaleGestureLayout.D = true;
                            InterfaceC2312281FWd interfaceC2312281FWd = scaleGestureLayout.B;
                            if (interfaceC2312281FWd != null) {
                                interfaceC2312281FWd.onExit();
                            }
                        }
                        scaleGestureLayout.LJIIIZ();
                        return;
                    }
                    Animator animator = scaleGestureLayout.f10542t;
                    if (animator != null && animator.isRunning()) {
                        return;
                    }
                    Animator animatorLJI = scaleGestureLayout.LJI(new Matrix(scaleGestureLayout.f10541m), new Matrix());
                    TimonTransmit.android_animation_Animator_addListener(animatorLJI, new AnimatorListenerAdapter() { // from class: X.1FWc
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            super.onAnimationEnd(animation);
                            scaleGestureLayout.LJIIIZ();
                        }
                    });
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.playTogether(animatorLJI, scaleGestureLayout.LJFF(1.0f));
                    animatorSet.start();
                    scaleGestureLayout.f10542t = animatorSet;
                }
            }

            @Override // X.InterfaceC2312371FWm
            public final boolean LIZLLL(C1FWY detector) {
                Intrinsics.checkNotNullParameter(detector, "detector");
                if (detector.LJIILIIL == -1.0f) {
                    if (detector.LJIIJJI == -1.0f) {
                        float f = detector.LJIIIZ;
                        float f2 = detector.LJIIJ;
                        detector.LJIIJJI = (float) Math.sqrt((f * f) + (f2 * f2));
                    }
                    float f3 = detector.LJIIJJI;
                    if (detector.LJIIL == -1.0f) {
                        float f4 = detector.LJII;
                        float f5 = detector.LJIIIIZZ;
                        detector.LJIIL = (float) Math.sqrt((f4 * f4) + (f5 * f5));
                    }
                    detector.LJIILIIL = f3 / detector.LJIIL;
                }
                float fMin = detector.LJIILIIL;
                float f6 = detector.LJFF;
                float f7 = detector.LJI;
                if (Float.isNaN(fMin) || Float.isInfinite(fMin)) {
                    return false;
                }
                ScaleGestureLayout scaleGestureLayout = this.LIZ;
                scaleGestureLayout.getClass();
                if (fMin != 1.0f) {
                    float fLIZ = C0PHZ.LIZ(scaleGestureLayout.f10541m);
                    if (fMin < 1.0f) {
                        fMin = Math.max(scaleGestureLayout.E / fLIZ, fMin);
                    } else if (fMin > 1.0f) {
                        fMin = Math.min(scaleGestureLayout.F / fLIZ, fMin);
                    }
                    Pair<Float, Float> pairLJ = scaleGestureLayout.LJ(f6, f7);
                    scaleGestureLayout.f10541m.postScale(fMin, fMin, pairLJ.getFirst().floatValue(), pairLJ.getSecond().floatValue());
                    scaleGestureLayout.z = C0PHZ.LIZ(scaleGestureLayout.f10541m);
                    scaleGestureLayout.invalidate();
                }
                return true;
            }

            @Override // X.InterfaceC2312371FWm
            public final void onDoubleTap(MotionEvent e) {
                Matrix matrix;
                Animator animator;
                Intrinsics.checkNotNullParameter(e, "e");
                ScaleGestureLayout scaleGestureLayout = this.LIZ;
                float x = e.getX();
                float y = e.getY();
                AnimatorSet animatorSet = scaleGestureLayout.u;
                if (animatorSet != null && animatorSet.isRunning()) {
                    return;
                }
                Animator animator2 = scaleGestureLayout.s;
                if (animator2 != null && animator2.isRunning()) {
                    return;
                }
                Animator animator3 = scaleGestureLayout.f10542t;
                if (animator3 != null && animator3.isRunning() && (animator = scaleGestureLayout.f10542t) != null) {
                    animator.cancel();
                }
                if (C2312291FWe.LIZJ(scaleGestureLayout.z, scaleGestureLayout.G)) {
                    matrix = new Matrix();
                } else {
                    float f = scaleGestureLayout.z;
                    float f2 = scaleGestureLayout.G;
                    if (f * f2 > f2) {
                        f2 /= f;
                    }
                    matrix = new Matrix(scaleGestureLayout.f10541m);
                    Pair<Float, Float> pairLJ = scaleGestureLayout.LJ(x, y);
                    matrix.postScale(f2, f2, pairLJ.getFirst().floatValue(), pairLJ.getSecond().floatValue());
                    RectF rectF = new RectF(scaleGestureLayout.n);
                    matrix.mapRect(rectF);
                    Pair<Float, Float> pairLIZLLL = scaleGestureLayout.LIZLLL(rectF);
                    if (pairLIZLLL != null) {
                        matrix.postTranslate(pairLIZLLL.getFirst().floatValue(), pairLIZLLL.getSecond().floatValue());
                    }
                }
                Animator animatorLJI = scaleGestureLayout.LJI(new Matrix(scaleGestureLayout.f10541m), matrix);
                animatorLJI.start();
                scaleGestureLayout.f10542t = animatorLJI;
            }

            @Override // X.InterfaceC2312371FWm
            public final void onFling(MotionEvent e1, MotionEvent e2, float f, float f2) {
                Intrinsics.checkNotNullParameter(e1, "e1");
                Intrinsics.checkNotNullParameter(e2, "e2");
                this.LIZ.LJII(f, f2);
            }

            @Override // X.InterfaceC2312371FWm
            public final boolean onScroll(MotionEvent e1, MotionEvent e2, float f, float f2) {
                boolean z;
                Intrinsics.checkNotNullParameter(e1, "e1");
                Intrinsics.checkNotNullParameter(e2, "e2");
                if (this.LIZ.p || e2.getPointerCount() >= 3) {
                    return false;
                }
                ScaleGestureLayout scaleGestureLayout = this.LIZ;
                if (e2.getPointerCount() > 1) {
                    z = true;
                } else {
                    z = false;
                }
                scaleGestureLayout.r = z;
                ScaleGestureLayout scaleGestureLayout2 = this.LIZ;
                if (scaleGestureLayout2.r) {
                    scaleGestureLayout2.LJIIJJI(-f, -f2);
                } else {
                    float f3 = scaleGestureLayout2.z;
                    if (f3 > 1.0f) {
                        scaleGestureLayout2.LJIIIIZZ(-f, -f2);
                        return true;
                    }
                    if (f3 == 1.0f) {
                        float f4 = -f;
                        float f5 = -f2;
                        float f6 = scaleGestureLayout2.x + f4;
                        scaleGestureLayout2.x = f6;
                        float f7 = scaleGestureLayout2.w + f5;
                        scaleGestureLayout2.w = f7;
                        if (!scaleGestureLayout2.I && f7 > Math.abs(f6)) {
                            scaleGestureLayout2.I = true;
                            scaleGestureLayout2.getParent().requestDisallowInterceptTouchEvent(true);
                        }
                        if (scaleGestureLayout2.I) {
                            RectF rectF = new RectF(0.0f, 0.0f, scaleGestureLayout2.getWidth(), scaleGestureLayout2.getHeight());
                            float fMin = 1.0f - Math.min(1.0f, Math.abs(scaleGestureLayout2.w) / (rectF.height() * 1.0f));
                            scaleGestureLayout2.y = fMin;
                            InterfaceC2312281FWd interfaceC2312281FWd = scaleGestureLayout2.B;
                            if (interfaceC2312281FWd != null) {
                                interfaceC2312281FWd.LIZ(fMin);
                            }
                            RectF rectF2 = new RectF(0.0f, 0.0f, scaleGestureLayout2.getWidth(), scaleGestureLayout2.getHeight());
                            float fMin2 = ((Math.min(1.0f, Math.abs(scaleGestureLayout2.w) / (rectF2.height() * 1.0f)) * (-0.5f)) + 1.0f) / C0PHZ.LIZ(scaleGestureLayout2.f10541m);
                            Matrix matrix = scaleGestureLayout2.f10541m;
                            matrix.postTranslate(f4, f5);
                            matrix.postScale(fMin2, fMin2, e2.getX(), e2.getY());
                            scaleGestureLayout2.invalidate();
                            return true;
                        }
                    }
                }
                return true;
            }
        });
    }

    public final void LJII(float f, float f2) {
        boolean z;
        Animator animator = this.s;
        boolean z2 = true;
        if (animator != null && animator.isRunning()) {
            return;
        }
        Animator animator2 = this.f10542t;
        if (animator2 != null && animator2.isRunning()) {
            return;
        }
        AnimatorSet animatorSet = this.u;
        if (animatorSet != null && animatorSet.isRunning()) {
            return;
        }
        RectF currentDisPlayRectF = getCurrentDisPlayRectF();
        if (currentDisPlayRectF.width() < getWidth() && currentDisPlayRectF.height() < getHeight()) {
            return;
        }
        float f3 = -Math.max(currentDisPlayRectF.right - getWidth(), 0.0f);
        float f4 = 0;
        float fMax = Math.max(f4 - currentDisPlayRectF.left, 0.0f);
        float f5 = -Math.max(currentDisPlayRectF.bottom - getHeight(), 0.0f);
        float fMax2 = Math.max(f4 - currentDisPlayRectF.top, 0.0f);
        if (C2312291FWe.LIZ(f3, 0.0f) && C2312291FWe.LIZ(fMax, 0.0f) && C2312291FWe.LIZ(f5, 0.0f) && C2312291FWe.LIZ(fMax2, 0.0f)) {
            return;
        }
        if ((f > 0.0f && fMax > 0.0f) || (f < 0.0f && f3 < 0.0f)) {
            z = true;
        } else {
            z = false;
        }
        if ((f2 <= 0.0f || fMax2 <= 0.0f) && (f2 >= 0.0f || f5 >= 0.0f)) {
            z2 = false;
        }
        if (!z && !z2) {
            return;
        }
        this.f10540J = 0;
        this.K = 0;
        this.q.fling(0, 0, (int) f, (int) f2, (int) f3, (int) fMax, (int) f5, (int) fMax2);
        ViewCompat.postInvalidateOnAnimation(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(float r10, float r11) {
        /*
            Method dump skipped, instructions count: 426
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.mediaselectpage.edit.gesture.ScaleGestureLayout.LJIIIIZZ(float, float):void");
    }

    @Override // X.AbstractC2232381CIv
    public final boolean LIZ(Canvas canvas, View child, long j) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(child, "child");
        canvas.save();
        canvas.concat(this.f10541m);
        boolean zLIZ = super.LIZ(canvas, child, j);
        canvas.restore();
        return zLIZ;
    }

    @Override // X.AbstractC2232381CIv, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        boolean z;
        ScaleGestureLayout$animateAppear$1 scaleGestureLayout$animateAppear$1;
        super.onSizeChanged(i, i2, i3, i4);
        if (getWidth() > 0 && getHeight() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (this.o != null && z && this.f10541m.isIdentity() && (scaleGestureLayout$animateAppear$1 = this.v) != null) {
            scaleGestureLayout$animateAppear$1.run();
        }
    }

    public final void LIZJ(Rect rect, Rect rect2, C838640WoN listItemScaleType, C0M21 animationConfiguration, final Function0 endAction) {
        boolean zIsEmpty;
        boolean zIsEmpty2;
        boolean zIsEmpty3;
        Intrinsics.checkNotNullParameter(listItemScaleType, "listItemScaleType");
        Intrinsics.checkNotNullParameter(animationConfiguration, "animationConfiguration");
        Intrinsics.checkNotNullParameter(endAction, "endAction");
        if (!ViewCompat.isAttachedToWindow(this)) {
            endAction.invoke();
            return;
        }
        Rect rect3 = this.o;
        if (rect3 != null) {
            zIsEmpty = rect3.isEmpty();
        } else {
            zIsEmpty = true;
        }
        if (rect != null) {
            zIsEmpty2 = rect.isEmpty();
        } else {
            zIsEmpty2 = true;
        }
        if (rect2 != null) {
            zIsEmpty3 = rect2.isEmpty();
        } else {
            zIsEmpty3 = true;
        }
        if (!zIsEmpty && !zIsEmpty2 && !zIsEmpty3) {
            if (rect == null || rect2 == null) {
                return;
            }
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this, iArr);
            rect.offset(-iArr[0], -iArr[1]);
            rect2.offset(-iArr[0], -iArr[1]);
            AnimatorSet animatorSetLIZIZ = C1FWM.LIZIZ(new Matrix(this.f10541m), new Matrix(C1FWM.LIZ(rect, getWidth(), getHeight(), this.o, listItemScaleType)), this.o, animationConfiguration, new ALambdaS934S0100000_50(this, 153));
            Animator animatorLIZIZ = LIZIZ(new Rect(rect), rect2, 0.0f, true);
            animatorLIZIZ.setDuration(animationConfiguration.LJI);
            animatorLIZIZ.setInterpolator(animationConfiguration.LIZJ);
            Animator animatorLJFF = LJFF(0.0f);
            animatorLJFF.setDuration(animationConfiguration.LJI);
            animatorLJFF.setInterpolator(animationConfiguration.LIZJ);
            AnimatorSet animatorSet = new AnimatorSet();
            this.u = animatorSet;
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.1FWa
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    this.a.u = null;
                    endAction.invoke();
                }
            });
            animatorSet.playTogether(animatorSetLIZIZ, animatorLIZIZ, animatorLJFF);
            animatorSet.setInterpolator(this.A);
            animatorSet.setDuration(200L);
            animatorSet.start();
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS192S0100000_4(this, 103));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.u = animatorSet2;
        TimonTransmit.android_animation_Animator_addListener(animatorSet2, new AnimatorListenerAdapter() { // from class: X.1FWZ
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                this.a.u = null;
                endAction.invoke();
            }
        });
        animatorSet2.playTogether(valueAnimatorOfFloat, LJFF(0.0f));
        animatorSet2.setInterpolator(this.A);
        animatorSet2.setDuration(200L);
        animatorSet2.start();
    }
}
