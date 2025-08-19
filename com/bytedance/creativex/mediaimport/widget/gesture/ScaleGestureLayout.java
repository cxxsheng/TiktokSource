package com.bytedance.creativex.mediaimport.widget.gesture;

import X.AbstractC2232391CIw;
import X.C0QYP;
import X.C0QYW;
import X.C0XNL;
import X.C1FWH;
import X.C1FWL;
import X.C1FYB;
import X.C1FYD;
import X.C706770RhA;
import X.InterfaceC2312111FVm;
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
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creativex.mediaimport.widget.gesture.ScaleGestureLayout;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.animation.MatrixEvaluator;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes47.dex */
public final class ScaleGestureLayout extends AbstractC2232391CIw {
    public float A;
    public final FastOutSlowInInterpolator B;
    public InterfaceC2312111FVm C;
    public final MatrixEvaluator D;
    public boolean E;
    public float F;
    public float G;
    public float H;
    public final C1FYB I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f7478J;
    public int K;
    public int L;

    /* renamed from: m, reason: collision with root package name */
    public Matrix f7479m;
    public RectF n;
    public Rect o;
    public boolean p;
    public boolean q;
    public final OverScroller r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public Animator f7480t;
    public Animator u;
    public AnimatorSet v;
    public ScaleGestureLayout$animateAppear$1 w;
    public float x;
    public float y;
    public float z;

    public final float getDoubleClickScaleValue() {
        return this.H;
    }

    public final float getMaxScaleValue() {
        return this.G;
    }

    public final float getMinScaleValue() {
        return this.F;
    }

    private final RectF getCurrentDisPlayRectF() {
        RectF rectF = new RectF(this.n);
        this.f7479m.mapRect(rectF);
        return rectF;
    }

    public final void LJIIJ() {
        this.f7479m.reset();
        this.f7480t = null;
        this.v = null;
        this.u = null;
        LJIIJJI();
        invalidate();
    }

    public final void LJIIJJI() {
        this.y = 0.0f;
        this.x = 0.0f;
        this.A = 1.0f;
        this.z = 1.0f;
        this.s = false;
        this.f7478J = false;
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
    }

    @Override // android.view.View
    public final void computeScroll() {
        if (this.r.computeScrollOffset()) {
            int i = this.K;
            int i2 = this.L;
            int currX = this.r.getCurrX();
            int currY = this.r.getCurrY();
            this.K = currX;
            this.L = currY;
            LJIILJJIL(currX - i, currY - i2);
        }
    }

    public final void LJIIL() {
        Pair<Float, Float> pairLJ;
        if (this.A >= 1.0f) {
            Animator animator = this.f7480t;
            if (animator != null && animator.isRunning()) {
                return;
            }
            Animator animator2 = this.u;
            if ((animator2 != null && animator2.isRunning()) || !this.r.isFinished() || (pairLJ = LJ(getCurrentDisPlayRectF())) == null) {
                return;
            }
            Matrix matrix = new Matrix(this.f7479m);
            matrix.postTranslate(pairLJ.getFirst().floatValue(), pairLJ.getSecond().floatValue());
            Animator animatorLJII = LJII(new Matrix(this.f7479m), matrix);
            animatorLJII.start();
            this.f7480t = animatorLJII;
            return;
        }
        Animator animator3 = this.u;
        if (animator3 != null && animator3.isRunning()) {
            return;
        }
        Animator animatorLJII2 = LJII(this.f7479m, new Matrix());
        TimonTransmit.android_animation_Animator_addListener(animatorLJII2, new AnimatorListenerAdapter() { // from class: X.1FWA
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                this.a.LJIIJJI();
            }
        });
        animatorLJII2.start();
        this.u = animatorLJII2;
    }

    public final void setDoubleClickScaleValue(float f) {
        this.H = f;
    }

    public final void setEnableFixAnimate(boolean z) {
        this.p = z;
    }

    public final void setMaxScaleValue(float f) {
        this.G = f;
    }

    public final void setMinScaleValue(float f) {
        this.F = f;
    }

    public final void setZoomListener(InterfaceC2312111FVm listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.C = listener;
    }

    public final Animator LJI(float f) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.z, f);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS232S0100000_50(this, 4));
        return valueAnimatorOfFloat;
    }

    @Override // X.AbstractC2232391CIw, android.view.View
    public final boolean onTouchEvent(MotionEvent event) {
        InterfaceC2312111FVm interfaceC2312111FVm;
        boolean z;
        Intrinsics.checkNotNullParameter(event, "event");
        if (getChildCount() == 0) {
            z = false;
        } else {
            this.I.LIZ(event, this);
            int action = event.getAction() & 255;
            if ((action == 1 || action == 6) && (interfaceC2312111FVm = this.C) != null) {
                interfaceC2312111FVm.LJJJLZIJ();
            }
            z = true;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, event, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.cre.med4.w.ges.ScaleGestureLayout", "com_bytedance_creativex_mediaimport_widget_gesture_ScaleGestureLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair<java.lang.Float, java.lang.Float> LJ(android.graphics.RectF r6) {
        /*
            r5 = this;
            float r0 = r6.left
            r2 = 0
            boolean r0 = X.C1FWH.LJ(r0, r2)
            if (r0 == 0) goto L2d
            float r0 = r6.top
            boolean r0 = X.C1FWH.LJ(r0, r2)
            if (r0 == 0) goto L2d
            float r1 = r6.right
            int r0 = r5.getWidth()
            float r0 = (float) r0
            boolean r0 = X.C1FWH.LIZJ(r1, r0)
            if (r0 == 0) goto L2d
            float r1 = r6.bottom
            int r0 = r5.getHeight()
            float r0 = (float) r0
            boolean r0 = X.C1FWH.LIZJ(r1, r0)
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
            boolean r0 = X.C1FWH.LIZIZ(r0, r2)
            if (r0 == 0) goto L86
            float r1 = r6.bottom
            int r0 = r5.getHeight()
            float r0 = (float) r0
            boolean r0 = X.C1FWH.LIZIZ(r1, r0)
            if (r0 == 0) goto L86
            float r0 = r6.top
            float r2 = -r0
            goto L5f
        L86:
            float r0 = r6.top
            boolean r0 = X.C1FWH.LIZLLL(r0, r2)
            if (r0 == 0) goto L5f
            float r1 = r6.bottom
            int r0 = r5.getHeight()
            float r0 = (float) r0
            boolean r0 = X.C1FWH.LIZLLL(r1, r0)
            if (r0 == 0) goto L5f
            int r0 = r5.getHeight()
            float r2 = (float) r0
            float r0 = r6.bottom
            goto L5e
        La3:
            float r0 = r6.left
            boolean r0 = X.C1FWH.LIZIZ(r0, r2)
            if (r0 == 0) goto Lbc
            float r1 = r6.right
            int r0 = r5.getWidth()
            float r0 = (float) r0
            boolean r0 = X.C1FWH.LIZIZ(r1, r0)
            if (r0 == 0) goto Lbc
            float r0 = r6.left
            float r3 = -r0
            goto L46
        Lbc:
            float r0 = r6.left
            boolean r0 = X.C1FWH.LIZLLL(r0, r2)
            if (r0 == 0) goto Lda
            float r1 = r6.right
            int r0 = r5.getWidth()
            float r0 = (float) r0
            boolean r0 = X.C1FWH.LJ(r1, r0)
            if (r0 == 0) goto Lda
            int r0 = r5.getWidth()
            float r3 = (float) r0
            float r0 = r6.right
            goto L45
        Lda:
            r3 = 0
            goto L46
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.creativex.mediaimport.widget.gesture.ScaleGestureLayout.LJ(android.graphics.RectF):kotlin.Pair");
    }

    public final Animator LJII(Matrix matrix, Matrix matrix2) {
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(this.D, matrix, matrix2);
        valueAnimatorOfObject.addUpdateListener(new AUListenerS232S0100000_50(this, 5));
        valueAnimatorOfObject.setInterpolator(this.B);
        return valueAnimatorOfObject;
    }

    public final void LJIILIIL(int i, int i2) {
        this.o = new Rect(0, 0, i, i2);
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.1FWG
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                float f;
                ScaleGestureLayout scaleGestureLayout = this.a;
                float width = scaleGestureLayout.getWidth();
                float height = this.a.getHeight();
                Rect rect = scaleGestureLayout.o;
                if (rect != null) {
                    float fWidth = rect.width();
                    Rect rect2 = scaleGestureLayout.o;
                    if (rect2 != null) {
                        float fHeight = rect2.height();
                        float f2 = fWidth / fHeight;
                        float f3 = width / height;
                        float f4 = 0.0f;
                        if (f2 > f3) {
                            float f5 = (fHeight * width) / fWidth;
                            float f6 = (height - f5) / 2;
                            f = f6;
                            height = f6 + f5;
                        } else if (f2 < f3) {
                            float f7 = (fWidth * height) / fHeight;
                            float f8 = (width - f7) / 2;
                            f = 0.0f;
                            f4 = f8;
                            width = f8 + f7;
                            height = scaleGestureLayout.getHeight();
                        } else {
                            f = 0.0f;
                        }
                        scaleGestureLayout.n = new RectF(f4, f, width, height);
                    }
                }
            }
        });
    }

    public final void LJIILJJIL(float f, float f2) {
        if (C1FWH.LIZ(f, 0.0f) && C1FWH.LIZ(f2, 0.0f)) {
            return;
        }
        this.f7479m.postTranslate(f, f2);
        invalidate();
    }

    public final Pair<Float, Float> LJFF(float f, float f2) {
        RectF currentDisPlayRectF = getCurrentDisPlayRectF();
        if (C1FWH.LIZLLL(f, currentDisPlayRectF.left)) {
            f = currentDisPlayRectF.left;
        } else if (C1FWH.LIZIZ(f, currentDisPlayRectF.right)) {
            f = currentDisPlayRectF.right;
        }
        if (C1FWH.LIZLLL(f2, currentDisPlayRectF.top)) {
            f2 = currentDisPlayRectF.top;
        } else if (C1FWH.LIZIZ(f2, currentDisPlayRectF.bottom)) {
            f2 = currentDisPlayRectF.bottom;
        }
        return new Pair<>(Float.valueOf(f), Float.valueOf(f2));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScaleGestureLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f7479m = new Matrix();
        this.r = new OverScroller(context);
        this.z = 1.0f;
        this.A = 1.0f;
        this.B = new FastOutSlowInInterpolator();
        this.D = new MatrixEvaluator();
        this.F = 0.7f;
        this.G = 10.0f;
        this.H = 3.0f;
        this.I = new C1FYB(context, new C1FYD() { // from class: X.1FWF
            @Override // X.C1FYD
            public final void onLongPress(MotionEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                InterfaceC2312111FVm interfaceC2312111FVm = this.LIZ.C;
                if (interfaceC2312111FVm != null) {
                    interfaceC2312111FVm.onLongPress();
                }
            }

            @Override // X.C1FYD
            public final void onSingleTapConfirmed(MotionEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                InterfaceC2312111FVm interfaceC2312111FVm = this.LIZ.C;
                if (interfaceC2312111FVm != null) {
                    interfaceC2312111FVm.onClick();
                }
            }

            @Override // X.C1FYD
            public final void LIZIZ(C1FYA detector) {
                Intrinsics.checkNotNullParameter(detector, "detector");
                ScaleGestureLayout scaleGestureLayout = this.LIZ;
                scaleGestureLayout.q = true;
                InterfaceC2312111FVm interfaceC2312111FVm = scaleGestureLayout.C;
                if (interfaceC2312111FVm != null) {
                    interfaceC2312111FVm.onScaleEnd(scaleGestureLayout.A);
                }
                this.LIZ.LJIIL();
            }

            @Override // X.C1FYD
            public final boolean LIZJ(C1FYA detector) {
                Intrinsics.checkNotNullParameter(detector, "detector");
                this.LIZ.getParent().requestDisallowInterceptTouchEvent(true);
                ScaleGestureLayout scaleGestureLayout = this.LIZ;
                if (scaleGestureLayout.A >= 1.0f && !scaleGestureLayout.f7478J) {
                    InterfaceC2312111FVm interfaceC2312111FVm = scaleGestureLayout.C;
                    if (interfaceC2312111FVm != null) {
                        interfaceC2312111FVm.LIZIZ();
                    }
                    return true;
                }
                return false;
            }

            @Override // X.C1FYD
            public final boolean onDown(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                if (e.getPointerCount() > 2) {
                    this.LIZ.getParent().requestDisallowInterceptTouchEvent(true);
                }
                AnimatorSet animatorSet = this.LIZ.v;
                if (animatorSet != null && animatorSet.isRunning()) {
                    return false;
                }
                ScaleGestureLayout scaleGestureLayout = this.LIZ;
                if (scaleGestureLayout.A > 1.0f) {
                    scaleGestureLayout.getParent().requestDisallowInterceptTouchEvent(true);
                }
                this.LIZ.r.forceFinished(true);
                return true;
            }

            @Override // X.C1FYD
            public final boolean LIZ(C1FYA detector) {
                Intrinsics.checkNotNullParameter(detector, "detector");
                float fLIZIZ = detector.LIZIZ();
                float f = detector.LJFF;
                float f2 = detector.LJI;
                if (Float.isNaN(fLIZIZ) || Float.isInfinite(fLIZIZ)) {
                    return false;
                }
                ScaleGestureLayout scaleGestureLayout = this.LIZ;
                scaleGestureLayout.getClass();
                if (fLIZIZ != 1.0f) {
                    float fLIZ = C2183241APv.LIZ(scaleGestureLayout.f7479m);
                    if (fLIZIZ < 1.0f) {
                        fLIZIZ = Math.max(scaleGestureLayout.F / fLIZ, fLIZIZ);
                    } else if (fLIZIZ > 1.0f) {
                        fLIZIZ = Math.min(scaleGestureLayout.G / fLIZ, fLIZIZ);
                    }
                    Pair<Float, Float> pairLJFF = scaleGestureLayout.LJFF(f, f2);
                    scaleGestureLayout.f7479m.postScale(fLIZIZ, fLIZIZ, pairLJFF.getFirst().floatValue(), pairLJFF.getSecond().floatValue());
                    scaleGestureLayout.A = C2183241APv.LIZ(scaleGestureLayout.f7479m);
                    scaleGestureLayout.invalidate();
                }
                return true;
            }

            @Override // X.C1FYD
            public final void onDoubleTap(MotionEvent e) {
                Matrix matrix;
                Animator animator;
                Intrinsics.checkNotNullParameter(e, "e");
                ScaleGestureLayout scaleGestureLayout = this.LIZ;
                float x = e.getX();
                float y = e.getY();
                AnimatorSet animatorSet = scaleGestureLayout.v;
                if (animatorSet != null && animatorSet.isRunning()) {
                    return;
                }
                Animator animator2 = scaleGestureLayout.f7480t;
                if (animator2 != null && animator2.isRunning()) {
                    return;
                }
                Animator animator3 = scaleGestureLayout.u;
                if (animator3 != null && animator3.isRunning() && (animator = scaleGestureLayout.u) != null) {
                    animator.cancel();
                }
                if (C1FWH.LIZJ(scaleGestureLayout.A, scaleGestureLayout.H)) {
                    matrix = new Matrix();
                } else {
                    float f = scaleGestureLayout.A;
                    float f2 = scaleGestureLayout.H;
                    if (f * f2 > f2) {
                        f2 /= f;
                    }
                    matrix = new Matrix(scaleGestureLayout.f7479m);
                    Pair<Float, Float> pairLJFF = scaleGestureLayout.LJFF(x, y);
                    matrix.postScale(f2, f2, pairLJFF.getFirst().floatValue(), pairLJFF.getSecond().floatValue());
                    RectF rectF = new RectF(scaleGestureLayout.n);
                    matrix.mapRect(rectF);
                    Pair<Float, Float> pairLJ = scaleGestureLayout.LJ(rectF);
                    if (pairLJ != null) {
                        matrix.postTranslate(pairLJ.getFirst().floatValue(), pairLJ.getSecond().floatValue());
                    }
                }
                Animator animatorLJII = scaleGestureLayout.LJII(new Matrix(scaleGestureLayout.f7479m), matrix);
                animatorLJII.start();
                scaleGestureLayout.u = animatorLJII;
            }

            @Override // X.C1FYD
            public final void onMoveEnd(C1FYK detector) {
                Intrinsics.checkNotNullParameter(detector, "detector");
                final ScaleGestureLayout scaleGestureLayout = this.LIZ;
                if (scaleGestureLayout.q) {
                    scaleGestureLayout.q = false;
                    return;
                }
                if (scaleGestureLayout.A <= 1.0f) {
                    float f = scaleGestureLayout.x;
                    if (f > 0.0f && Math.abs(f) > scaleGestureLayout.getHeight() * 0.2f) {
                        if (!scaleGestureLayout.E) {
                            scaleGestureLayout.E = true;
                            InterfaceC2312111FVm interfaceC2312111FVm = scaleGestureLayout.C;
                            if (interfaceC2312111FVm != null) {
                                interfaceC2312111FVm.onExit();
                            }
                        }
                        scaleGestureLayout.LJIIJJI();
                        return;
                    }
                    Animator animator = scaleGestureLayout.u;
                    if (animator != null && animator.isRunning()) {
                        return;
                    }
                    if (scaleGestureLayout.p && !scaleGestureLayout.f7478J) {
                        return;
                    }
                    Animator animatorLJII = scaleGestureLayout.LJII(new Matrix(scaleGestureLayout.f7479m), new Matrix());
                    TimonTransmit.android_animation_Animator_addListener(animatorLJII, new AnimatorListenerAdapter() { // from class: X.1FWB
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            super.onAnimationEnd(animation);
                            scaleGestureLayout.LJIIJJI();
                        }
                    });
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.playTogether(animatorLJII, scaleGestureLayout.LJI(1.0f));
                    animatorSet.start();
                    scaleGestureLayout.u = animatorSet;
                }
            }

            @Override // X.C1FYD
            public final void onFling(MotionEvent e1, MotionEvent e2, float f, float f2) {
                Intrinsics.checkNotNullParameter(e1, "e1");
                Intrinsics.checkNotNullParameter(e2, "e2");
                this.LIZ.LJIIIIZZ(f, f2);
            }

            @Override // X.C1FYD
            public final boolean onScroll(MotionEvent e1, MotionEvent e2, float f, float f2) {
                boolean z;
                Intrinsics.checkNotNullParameter(e1, "e1");
                Intrinsics.checkNotNullParameter(e2, "e2");
                if (this.LIZ.q || e2.getPointerCount() >= 3) {
                    return false;
                }
                ScaleGestureLayout scaleGestureLayout = this.LIZ;
                if (e2.getPointerCount() > 1) {
                    z = true;
                } else {
                    z = false;
                }
                scaleGestureLayout.s = z;
                ScaleGestureLayout scaleGestureLayout2 = this.LIZ;
                if (scaleGestureLayout2.s) {
                    scaleGestureLayout2.LJIILJJIL(-f, -f2);
                } else {
                    float f3 = scaleGestureLayout2.A;
                    if (f3 > 1.0f) {
                        scaleGestureLayout2.LJIIIZ(-f, -f2);
                        return true;
                    }
                    if (f3 == 1.0f) {
                        float f4 = -f;
                        float f5 = -f2;
                        float f6 = scaleGestureLayout2.y + f4;
                        scaleGestureLayout2.y = f6;
                        float f7 = scaleGestureLayout2.x + f5;
                        scaleGestureLayout2.x = f7;
                        if (!scaleGestureLayout2.f7478J && f7 > Math.abs(f6)) {
                            scaleGestureLayout2.f7478J = true;
                            scaleGestureLayout2.getParent().requestDisallowInterceptTouchEvent(true);
                        }
                        if (scaleGestureLayout2.f7478J) {
                            RectF rectF = new RectF(0.0f, 0.0f, scaleGestureLayout2.getWidth(), scaleGestureLayout2.getHeight());
                            float fMin = 1.0f - Math.min(1.0f, Math.abs(scaleGestureLayout2.x) / (rectF.height() * 1.0f));
                            scaleGestureLayout2.z = fMin;
                            InterfaceC2312111FVm interfaceC2312111FVm = scaleGestureLayout2.C;
                            if (interfaceC2312111FVm != null) {
                                interfaceC2312111FVm.LIZ(fMin);
                            }
                            RectF rectF2 = new RectF(0.0f, 0.0f, scaleGestureLayout2.getWidth(), scaleGestureLayout2.getHeight());
                            float fMin2 = ((Math.min(1.0f, Math.abs(scaleGestureLayout2.x) / (rectF2.height() * 1.0f)) * (-0.5f)) + 1.0f) / C2183241APv.LIZ(scaleGestureLayout2.f7479m);
                            Matrix matrix = scaleGestureLayout2.f7479m;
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

    public final void LJIIIIZZ(float f, float f2) {
        boolean z;
        Animator animator = this.f7480t;
        boolean z2 = true;
        if (animator != null && animator.isRunning()) {
            return;
        }
        Animator animator2 = this.u;
        if (animator2 != null && animator2.isRunning()) {
            return;
        }
        AnimatorSet animatorSet = this.v;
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
        if (C1FWH.LIZ(f3, 0.0f) && C1FWH.LIZ(fMax, 0.0f) && C1FWH.LIZ(f5, 0.0f) && C1FWH.LIZ(fMax2, 0.0f)) {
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
        this.K = 0;
        this.L = 0;
        this.r.fling(0, 0, (int) f, (int) f2, (int) f3, (int) fMax, (int) f5, (int) fMax2);
        ViewCompat.postInvalidateOnAnimation(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ(float r10, float r11) {
        /*
            Method dump skipped, instructions count: 426
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.creativex.mediaimport.widget.gesture.ScaleGestureLayout.LJIIIZ(float, float):void");
    }

    @Override // X.AbstractC2232391CIw
    public final boolean LIZ(Canvas canvas, View child, long j) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(child, "child");
        canvas.save();
        canvas.concat(this.f7479m);
        boolean zLIZ = super.LIZ(canvas, child, j);
        canvas.restore();
        return zLIZ;
    }

    public final void LIZJ(Rect rect, Rect rect2, C0QYW listItemScaleType, C0QYP animationConfiguration) {
        ScaleGestureLayout$animateAppear$1 scaleGestureLayout$animateAppear$1;
        Intrinsics.checkNotNullParameter(listItemScaleType, "listItemScaleType");
        Intrinsics.checkNotNullParameter(animationConfiguration, "animationConfiguration");
        this.w = new ScaleGestureLayout$animateAppear$1(this, rect, rect2, listItemScaleType, animationConfiguration);
        if (this.o != null && getWidth() > 0 && getHeight() > 0 && (scaleGestureLayout$animateAppear$1 = this.w) != null) {
            scaleGestureLayout$animateAppear$1.run();
        }
    }

    @Override // X.AbstractC2232391CIw, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        boolean z;
        ScaleGestureLayout$animateAppear$1 scaleGestureLayout$animateAppear$1;
        super.onSizeChanged(i, i2, i3, i4);
        boolean z2 = true;
        if (getWidth() > 0 && getHeight() > 0) {
            z = true;
        } else {
            z = false;
        }
        int iLJFF = C706770RhA.LJFF(getContext());
        if (i4 <= 0 || Math.abs(i2 - i4) != iLJFF) {
            z2 = false;
        }
        if (this.o != null && z && this.f7479m.isIdentity() && !z2 && (scaleGestureLayout$animateAppear$1 = this.w) != null) {
            scaleGestureLayout$animateAppear$1.run();
        }
    }

    public final void LIZLLL(Rect rect, Rect rect2, C0QYW listItemScaleType, C0QYP animationConfiguration, final Function0 endAction) {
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
            AnimatorSet animatorSetLIZIZ = C1FWL.LIZIZ(new Matrix(this.f7479m), new Matrix(C1FWL.LIZ(rect, getWidth(), getHeight(), this.o, listItemScaleType)), this.o, animationConfiguration, new ALambdaS934S0100000_50(this, 67));
            Animator animatorLIZIZ = LIZIZ(new Rect(rect), rect2, 0.0f, true);
            animatorLIZIZ.setDuration(animationConfiguration.LJI);
            animatorLIZIZ.setInterpolator(animationConfiguration.LIZJ);
            Animator animatorLJI = LJI(0.0f);
            animatorLJI.setDuration(animationConfiguration.LJI);
            animatorLJI.setInterpolator(animationConfiguration.LIZJ);
            AnimatorSet animatorSet = new AnimatorSet();
            this.v = animatorSet;
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.1FWD
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    this.a.v = null;
                    endAction.invoke();
                }
            });
            animatorSet.playTogether(animatorSetLIZIZ, animatorLIZIZ, animatorLJI);
            animatorSet.setInterpolator(this.B);
            animatorSet.setDuration(200L);
            animatorSet.start();
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS192S0100000_4(this, 17));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.v = animatorSet2;
        TimonTransmit.android_animation_Animator_addListener(animatorSet2, new AnimatorListenerAdapter() { // from class: X.1FWC
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                this.a.v = null;
                endAction.invoke();
            }
        });
        animatorSet2.playTogether(valueAnimatorOfFloat, LJI(0.0f));
        animatorSet2.setInterpolator(this.B);
        animatorSet2.setDuration(200L);
        animatorSet2.start();
    }
}
