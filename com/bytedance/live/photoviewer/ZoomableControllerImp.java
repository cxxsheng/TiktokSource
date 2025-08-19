package com.bytedance.live.photoviewer;

import X.AbstractC846710X3i;
import X.C846740X3l;
import X.C846750X3m;
import X.InterfaceC846860X3x;
import Y.ARunnableS356S0100000_20;
import Y.AUListenerS205S0100000_20;
import Y.AUListenerS218S0200000_20;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public class ZoomableControllerImp extends AbstractC846710X3i {
    public boolean A;
    public final float[] n;
    public final float[] o;
    public final float[] p;
    public final Matrix q;
    public final Matrix r;
    public final Matrix s;

    /* renamed from: t, reason: collision with root package name */
    public InterfaceC846860X3x f7893t;
    public boolean u;
    public final ValueAnimator v;
    public long w;
    public final ARunnableS356S0100000_20 x;
    public final Scroller y;
    public final RectF z;

    public void LJIIJJI() {
    }

    public final boolean LJI() {
        if (!this.v.isRunning() && !this.y.computeScrollOffset()) {
            return false;
        }
        return true;
    }

    public final void LJIILL() {
        if (this.v.isRunning()) {
            this.v.cancel();
            this.v.removeAllUpdateListeners();
            this.v.removeAllListeners();
        }
    }

    public final boolean LJII() {
        if (LJI()) {
            return false;
        }
        this.k.getValues(this.f2417m);
        float[] fArr = this.f2417m;
        fArr[0] = fArr[0] - 1.0f;
        fArr[4] = fArr[4] - 1.0f;
        fArr[8] = fArr[8] - 1.0f;
        int i = 0;
        while (Math.abs(this.f2417m[i]) <= 0.001f) {
            i++;
            if (i >= 9) {
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC846790X3q
    public /* bridge */ /* synthetic */ void onGestureEnd(C846740X3l c846740X3l) {
        LJIIJJI();
    }

    @Override // X.InterfaceC846790X3q
    /* renamed from: LJIIJ, reason: merged with bridge method [inline-methods] */
    public void onGestureBegin(C846740X3l c846740X3l) {
        if (this.A) {
            return;
        }
        LJIILL();
        if (this.y.computeScrollOffset()) {
            this.y.forceFinished(true);
        }
    }

    public final boolean LJIIIZ(Matrix matrix) {
        RectF rectF = this.z;
        RectF rectF2 = this.i;
        RectF rectF3 = this.h;
        rectF.set(rectF2);
        matrix.mapRect(rectF);
        float fLJFF = LJFF(rectF.left, rectF.right, rectF3.left, rectF3.right, rectF2.centerX());
        float fLJFF2 = LJFF(rectF.top, rectF.bottom, rectF3.top, rectF3.bottom, rectF2.centerY());
        if (fLJFF == 0.0f && fLJFF2 == 0.0f) {
            return false;
        }
        matrix.postTranslate(fLJFF, fLJFF2);
        return true;
    }

    @Override // X.InterfaceC846790X3q
    /* renamed from: LJIIL, reason: merged with bridge method [inline-methods] */
    public void onGestureUpdate(C846740X3l c846740X3l) {
        if (this.A || LJI()) {
            return;
        }
        C846750X3m c846750X3m = c846740X3l.b;
        int i = c846750X3m.LIZ;
        if (i != c846750X3m.LIZIZ && i == 1) {
            this.q.set(this.k);
            RectF rectF = this.h;
            if (LJIIIIZZ(this.q, rectF.centerX(), rectF.centerY()) | LJIIIZ(this.q)) {
                this.A = true;
                LJIILJJIL(this.q, this.w, this.x, null);
                return;
            }
            return;
        }
        Matrix matrix = this.k;
        C846740X3l c846740X3l2 = this.a;
        matrix.set(matrix);
        if (this.e) {
            matrix.postTranslate(c846740X3l2.i, c846740X3l2.j);
        }
        if (this.d && c846740X3l2.b.LIZ > 1) {
            float f = c846740X3l2.k;
            matrix.postScale(f, f, c846740X3l2.g, c846740X3l2.h);
        }
        if (c846740X3l2.b.LIZ == 1) {
            LJIIIZ(matrix);
        }
        LIZIZ();
    }

    public final boolean LJIILIIL(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 3) {
            if (this.c) {
                this.a.LIZIZ(motionEvent);
                return true;
            }
            return false;
        }
        if (this.u) {
            C846740X3l c846740X3l = this.a;
            if ((Math.abs(this.j.left - this.h.left) < 0.001f || LJII()) && c846740X3l.l == 3) {
                return false;
            }
            if ((Math.abs(this.j.right - this.h.right) < 0.001f || LJII()) && c846740X3l.l == 1) {
                return false;
            }
        }
        if (this.c) {
            this.a.LIZIZ(motionEvent);
            return true;
        }
        return false;
    }

    public ZoomableControllerImp(C846740X3l c846740X3l, Context context) {
        super(c846740X3l);
        this.n = new float[9];
        this.o = new float[9];
        this.p = new float[9];
        this.q = new Matrix();
        this.r = new Matrix();
        this.s = new Matrix();
        this.u = false;
        this.w = 400L;
        this.x = new ARunnableS356S0100000_20(this, 18);
        this.z = new RectF();
        this.A = false;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.v = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        this.y = new Scroller(context);
    }

    public final boolean LJIIIIZZ(Matrix matrix, float f, float f2) {
        matrix.getValues(this.f2417m);
        float f3 = this.f2417m[0];
        float fMax = Math.max(1.0f, f3);
        float f4 = this.f;
        if (f4 == 0.0f) {
            f4 = this.g;
        }
        float fMin = Math.min(fMax, f4);
        if (fMin == f3) {
            return false;
        }
        float f5 = fMin / f3;
        matrix.postScale(f5, f5, f, f2);
        return true;
    }

    public final void LJIILJJIL(Matrix matrix, long j, final Runnable runnable, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        if (this.v.isRunning()) {
            LJIILL();
        }
        this.v.setDuration(j);
        this.k.getValues(this.n);
        matrix.getValues(this.o);
        this.v.addUpdateListener(new AUListenerS218S0200000_20(this, (AUListenerS205S0100000_20) animatorUpdateListener, 18));
        TimonTransmit.android_animation_Animator_addListener(this.v, new AnimatorListenerAdapter() { // from class: X.0X3p
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                this.b.v.removeAllUpdateListeners();
                this.b.v.removeAllListeners();
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                this.b.v.removeAllUpdateListeners();
                this.b.v.removeAllListeners();
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                }
            }
        });
        this.v.start();
    }

    public final float LJFF(float f, float f2, float f3, float f4, float f5) {
        float f6 = f2 - f;
        float f7 = f4 - f3;
        if (f6 < Math.min(f5 - f3, f4 - f5) * 2.0f) {
            return f5 - ((f2 + f) / 2.0f);
        }
        if (f6 < f7) {
            if (f5 < (f3 + f4) / 2.0f) {
                return f3 - f;
            }
            return f4 - f2;
        }
        if (f > f3) {
            return f3 - f;
        }
        if (f2 < f4) {
            return f4 - f2;
        }
        return 0.0f;
    }
}
