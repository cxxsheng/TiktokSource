package com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.preview.ui;

import X.AbstractC2232391CIw;
import X.C0XNL;
import X.C1FWH;
import X.C1FYB;
import X.C1FYD;
import X.InterfaceC2312111FVm;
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
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.animation.MatrixEvaluator;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.preview.ui.ScaleGestureLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes47.dex */
public final class ScaleGestureLayout extends AbstractC2232391CIw {
    public final MatrixEvaluator A;
    public float B;
    public float C;
    public float D;
    public final C1FYB E;
    public boolean F;
    public int G;
    public int H;

    /* renamed from: m, reason: collision with root package name */
    public Matrix f11210m;
    public RectF n;
    public Rect o;
    public boolean p;
    public final OverScroller q;
    public boolean r;
    public Animator s;

    /* renamed from: t, reason: collision with root package name */
    public Animator f11211t;
    public float u;
    public float v;
    public float w;
    public float x;
    public final FastOutSlowInInterpolator y;
    public InterfaceC2312111FVm z;

    public final float getDoubleClickScaleValue() {
        return this.D;
    }

    public final float getMaxScaleValue() {
        return this.C;
    }

    public final float getMinScaleValue() {
        return this.B;
    }

    private final RectF getCurrentDisPlayRectF() {
        RectF rectF = new RectF(this.n);
        this.f11210m.mapRect(rectF);
        return rectF;
    }

    public final void LJII() {
        this.v = 0.0f;
        this.u = 0.0f;
        this.x = 1.0f;
        this.w = 1.0f;
        this.r = false;
        this.F = false;
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
    }

    @Override // android.view.View
    public final void computeScroll() {
        if (this.q.computeScrollOffset()) {
            int i = this.G;
            int i2 = this.H;
            int currX = this.q.getCurrX();
            int currY = this.q.getCurrY();
            this.G = currX;
            this.H = currY;
            LJIIJ(currX - i, currY - i2);
        }
    }

    public final void LJIIIIZZ() {
        Pair<Float, Float> pairLIZJ;
        if (this.x >= 1.0f) {
            Animator animator = this.s;
            if (animator != null && animator.isRunning()) {
                return;
            }
            Animator animator2 = this.f11211t;
            if ((animator2 != null && animator2.isRunning()) || !this.q.isFinished() || (pairLIZJ = LIZJ(getCurrentDisPlayRectF())) == null) {
                return;
            }
            Matrix matrix = new Matrix(this.f11210m);
            matrix.postTranslate(pairLIZJ.getFirst().floatValue(), pairLIZJ.getSecond().floatValue());
            Animator animatorLJ = LJ(new Matrix(this.f11210m), matrix);
            animatorLJ.start();
            this.s = animatorLJ;
            return;
        }
        Animator animator3 = this.f11211t;
        if (animator3 != null && animator3.isRunning()) {
            return;
        }
        Animator animatorLJ2 = LJ(this.f11210m, new Matrix());
        TimonTransmit.android_animation_Animator_addListener(animatorLJ2, new AnimatorListenerAdapter() { // from class: X.0mJh
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                this.a.LJII();
            }
        });
        animatorLJ2.start();
        this.f11211t = animatorLJ2;
    }

    public final void setDoubleClickScaleValue(float f) {
        this.D = f;
    }

    public final void setMaxScaleValue(float f) {
        this.C = f;
    }

    public final void setMinScaleValue(float f) {
        this.B = f;
    }

    public final void setZoomListener(InterfaceC2312111FVm listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.z = listener;
    }

    @Override // X.AbstractC2232391CIw, android.view.View
    public final boolean onTouchEvent(MotionEvent event) {
        boolean z;
        Intrinsics.checkNotNullParameter(event, "event");
        if (getChildCount() == 0) {
            z = false;
        } else {
            this.E.LIZ(event, this);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mem1.clo2.alb.pre2.ui.ScaleGestureLayout", "com_ss_android_ugc_aweme_memories_cloudalbum_albumdetail_preview_ui_ScaleGestureLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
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
    public final kotlin.Pair<java.lang.Float, java.lang.Float> LIZJ(android.graphics.RectF r6) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.preview.ui.ScaleGestureLayout.LIZJ(android.graphics.RectF):kotlin.Pair");
    }

    public final Animator LJ(Matrix matrix, Matrix matrix2) {
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(this.A, matrix, matrix2);
        valueAnimatorOfObject.addUpdateListener(new AUListenerS232S0100000_50(this, 16));
        valueAnimatorOfObject.setInterpolator(this.y);
        return valueAnimatorOfObject;
    }

    public final void LJIIIZ(int i, int i2) {
        this.o = new Rect(0, 0, i, i2);
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.1FWJ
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

    public final void LJIIJ(float f, float f2) {
        if (C1FWH.LIZ(f, 0.0f) && C1FWH.LIZ(f2, 0.0f)) {
            return;
        }
        this.f11210m.postTranslate(f, f2);
        invalidate();
    }

    public final Pair<Float, Float> LIZLLL(float f, float f2) {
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
        this.f11210m = new Matrix();
        this.q = new OverScroller(context);
        this.w = 1.0f;
        this.x = 1.0f;
        this.y = new FastOutSlowInInterpolator();
        this.A = new MatrixEvaluator();
        this.B = 0.7f;
        this.C = 10.0f;
        this.D = 3.0f;
        this.E = new C1FYB(context, new C1FYD() { // from class: X.1FWI
            @Override // X.C1FYD
            public final void onLongPress(MotionEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
            }

            @Override // X.C1FYD
            public final void onSingleTapConfirmed(MotionEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                InterfaceC2312111FVm interfaceC2312111FVm = this.LIZ.z;
                if (interfaceC2312111FVm != null) {
                    interfaceC2312111FVm.onClick();
                }
            }

            @Override // X.C1FYD
            public final void LIZIZ(C1FYA detector) {
                Intrinsics.checkNotNullParameter(detector, "detector");
                ScaleGestureLayout scaleGestureLayout = this.LIZ;
                scaleGestureLayout.p = true;
                InterfaceC2312111FVm interfaceC2312111FVm = scaleGestureLayout.z;
                if (interfaceC2312111FVm != null) {
                    interfaceC2312111FVm.onScaleEnd(scaleGestureLayout.x);
                }
                this.LIZ.LJIIIIZZ();
            }

            @Override // X.C1FYD
            public final boolean LIZJ(C1FYA detector) {
                Intrinsics.checkNotNullParameter(detector, "detector");
                this.LIZ.getParent().requestDisallowInterceptTouchEvent(true);
                ScaleGestureLayout scaleGestureLayout = this.LIZ;
                if (scaleGestureLayout.x >= 1.0f && !scaleGestureLayout.F) {
                    InterfaceC2312111FVm interfaceC2312111FVm = scaleGestureLayout.z;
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
                this.LIZ.getClass();
                ScaleGestureLayout scaleGestureLayout = this.LIZ;
                if (scaleGestureLayout.x > 1.0f) {
                    scaleGestureLayout.getParent().requestDisallowInterceptTouchEvent(true);
                }
                this.LIZ.q.forceFinished(true);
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
                    float fLIZ = C2183241APv.LIZ(scaleGestureLayout.f11210m);
                    if (fLIZIZ < 1.0f) {
                        fLIZIZ = Math.max(scaleGestureLayout.B / fLIZ, fLIZIZ);
                    } else if (fLIZIZ > 1.0f) {
                        fLIZIZ = Math.min(scaleGestureLayout.C / fLIZ, fLIZIZ);
                    }
                    Pair<Float, Float> pairLIZLLL = scaleGestureLayout.LIZLLL(f, f2);
                    scaleGestureLayout.f11210m.postScale(fLIZIZ, fLIZIZ, pairLIZLLL.getFirst().floatValue(), pairLIZLLL.getSecond().floatValue());
                    scaleGestureLayout.x = C2183241APv.LIZ(scaleGestureLayout.f11210m);
                    scaleGestureLayout.invalidate();
                }
                return true;
            }

            @Override // X.C1FYD
            public final void onMoveEnd(C1FYK detector) {
                Intrinsics.checkNotNullParameter(detector, "detector");
                final ScaleGestureLayout scaleGestureLayout = this.LIZ;
                if (scaleGestureLayout.p) {
                    scaleGestureLayout.p = false;
                    return;
                }
                if (scaleGestureLayout.x <= 1.0f) {
                    Animator animator = scaleGestureLayout.f11211t;
                    if (animator != null && animator.isRunning()) {
                        return;
                    }
                    Animator animatorLJ = scaleGestureLayout.LJ(new Matrix(scaleGestureLayout.f11210m), new Matrix());
                    TimonTransmit.android_animation_Animator_addListener(animatorLJ, new AnimatorListenerAdapter() { // from class: X.0mJi
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            super.onAnimationEnd(animation);
                            scaleGestureLayout.LJII();
                        }
                    });
                    AnimatorSet animatorSet = new AnimatorSet();
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(scaleGestureLayout.w, 1.0f);
                    valueAnimatorOfFloat.addUpdateListener(new AUListenerS232S0100000_50(scaleGestureLayout, 17));
                    animatorSet.playTogether(animatorLJ, valueAnimatorOfFloat);
                    animatorSet.start();
                    scaleGestureLayout.f11211t = animatorSet;
                }
            }

            @Override // X.C1FYD
            public final void onDoubleTap(MotionEvent e) {
                Matrix matrix;
                Animator animator;
                Intrinsics.checkNotNullParameter(e, "e");
                ScaleGestureLayout scaleGestureLayout = this.LIZ;
                float x = e.getX();
                float y = e.getY();
                Animator animator2 = scaleGestureLayout.s;
                if (animator2 != null && animator2.isRunning()) {
                    return;
                }
                Animator animator3 = scaleGestureLayout.f11211t;
                if (animator3 != null && animator3.isRunning() && (animator = scaleGestureLayout.f11211t) != null) {
                    animator.cancel();
                }
                if (C1FWH.LIZJ(scaleGestureLayout.x, scaleGestureLayout.D)) {
                    matrix = new Matrix();
                } else {
                    float f = scaleGestureLayout.x;
                    float f2 = scaleGestureLayout.D;
                    if (f * f2 > f2) {
                        f2 /= f;
                    }
                    matrix = new Matrix(scaleGestureLayout.f11210m);
                    Pair<Float, Float> pairLIZLLL = scaleGestureLayout.LIZLLL(x, y);
                    matrix.postScale(f2, f2, pairLIZLLL.getFirst().floatValue(), pairLIZLLL.getSecond().floatValue());
                    RectF rectF = new RectF(scaleGestureLayout.n);
                    matrix.mapRect(rectF);
                    Pair<Float, Float> pairLIZJ = scaleGestureLayout.LIZJ(rectF);
                    if (pairLIZJ != null) {
                        matrix.postTranslate(pairLIZJ.getFirst().floatValue(), pairLIZJ.getSecond().floatValue());
                    }
                }
                Animator animatorLJ = scaleGestureLayout.LJ(new Matrix(scaleGestureLayout.f11210m), matrix);
                animatorLJ.start();
                scaleGestureLayout.f11211t = animatorLJ;
            }

            @Override // X.C1FYD
            public final void onFling(MotionEvent e1, MotionEvent e2, float f, float f2) {
                Intrinsics.checkNotNullParameter(e1, "e1");
                Intrinsics.checkNotNullParameter(e2, "e2");
                this.LIZ.LJFF(f, f2);
            }

            @Override // X.C1FYD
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
                    scaleGestureLayout2.LJIIJ(-f, -f2);
                } else {
                    float f3 = scaleGestureLayout2.x;
                    if (f3 > 1.0f) {
                        scaleGestureLayout2.LJI(-f, -f2);
                        return true;
                    }
                    if (f3 == 1.0f) {
                        float f4 = -f;
                        float f5 = -f2;
                        float f6 = scaleGestureLayout2.v + f4;
                        scaleGestureLayout2.v = f6;
                        float f7 = scaleGestureLayout2.u + f5;
                        scaleGestureLayout2.u = f7;
                        if (!scaleGestureLayout2.F && f6 > Math.abs(f7)) {
                            scaleGestureLayout2.F = true;
                            scaleGestureLayout2.getParent().requestDisallowInterceptTouchEvent(true);
                        }
                        if (scaleGestureLayout2.F) {
                            RectF rectF = new RectF(0.0f, 0.0f, scaleGestureLayout2.getWidth(), scaleGestureLayout2.getHeight());
                            float fMin = 1.0f - Math.min(1.0f, Math.abs(scaleGestureLayout2.v) / (rectF.height() * 1.0f));
                            scaleGestureLayout2.w = fMin;
                            InterfaceC2312111FVm interfaceC2312111FVm = scaleGestureLayout2.z;
                            if (interfaceC2312111FVm != null) {
                                interfaceC2312111FVm.LIZ(fMin);
                            }
                            RectF rectF2 = new RectF(0.0f, 0.0f, scaleGestureLayout2.getWidth(), scaleGestureLayout2.getHeight());
                            float fMin2 = ((Math.min(1.0f, Math.abs(scaleGestureLayout2.v) / (rectF2.height() * 1.0f)) * (-0.5f)) + 1.0f) / C2183241APv.LIZ(scaleGestureLayout2.f11210m);
                            Matrix matrix = scaleGestureLayout2.f11210m;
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

    public final void LJFF(float f, float f2) {
        boolean z;
        Animator animator = this.s;
        boolean z2 = true;
        if (animator != null && animator.isRunning()) {
            return;
        }
        Animator animator2 = this.f11211t;
        if (animator2 != null && animator2.isRunning()) {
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
        this.G = 0;
        this.H = 0;
        this.q.fling(0, 0, (int) f, (int) f2, (int) f3, (int) fMax, (int) f5, (int) fMax2);
        ViewCompat.postInvalidateOnAnimation(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(float r10, float r11) {
        /*
            Method dump skipped, instructions count: 426
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.preview.ui.ScaleGestureLayout.LJI(float, float):void");
    }

    @Override // X.AbstractC2232391CIw
    public final boolean LIZ(Canvas canvas, View child, long j) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(child, "child");
        canvas.save();
        canvas.concat(this.f11210m);
        boolean zLIZ = super.LIZ(canvas, child, j);
        canvas.restore();
        return zLIZ;
    }

    @Override // X.AbstractC2232391CIw, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        boolean z;
        super.onSizeChanged(i, i2, i3, i4);
        if (getWidth() > 0 && getHeight() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (this.o != null && z) {
            this.f11210m.isIdentity();
        }
    }
}
