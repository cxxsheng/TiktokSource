package com.bytedance.photodraweeview;

import X.C1HI3;
import Y.ARunnableS181S0200000_50;
import Y.ARunnableS386S0100000_50;
import Y.AUListenerS236S0200000_51;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import com.bytedance.photodraweeview.gestures.TransformGestureDetector;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import t.TimonTransmit;

/* loaded from: classes48.dex */
public class ZoomableControllerImp extends ABSZoomableController {

    /* renamed from: m, reason: collision with root package name */
    public final float[] f8098m;
    public final float[] n;
    public final float[] o;
    public final Matrix p;
    public final Matrix q;
    public final Matrix r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final ValueAnimator f8099t;
    public long u;
    public final ARunnableS386S0100000_50 v;
    public final Scroller w;
    public final RectF x;
    public boolean y;

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.photodraweeview.ABSZoomableController
    public void onGestureEnd(TransformGestureDetector transformGestureDetector) {
    }

    @Override // com.bytedance.photodraweeview.ABSZoomableController, com.bytedance.photodraweeview.ZoomableController
    public boolean isIdentity() {
        if (!LIZJ() && super.isIdentity()) {
            return true;
        }
        return false;
    }

    public final boolean LIZJ() {
        if (!this.f8099t.isRunning() && !this.w.computeScrollOffset()) {
            return false;
        }
        return true;
    }

    public final void LJII() {
        if (this.f8099t.isRunning()) {
            this.f8099t.cancel();
            this.f8099t.removeAllUpdateListeners();
            this.f8099t.removeAllListeners();
        }
    }

    @Override // com.bytedance.photodraweeview.ABSZoomableController
    public final void reset() {
        LJII();
        if (this.w.computeScrollOffset()) {
            this.w.forceFinished(true);
        }
        this.q.reset();
        this.p.reset();
        super.reset();
    }

    public boolean LIZLLL() {
        if (this.s) {
            TransformGestureDetector detector = getDetector();
            if ((isImageInLeftEdge() || isIdentity()) && detector.getGestureIntent() == 3) {
                return true;
            }
            if ((isImageInRightEdge() || isIdentity()) && detector.getGestureIntent() == 1) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.bytedance.photodraweeview.ABSZoomableController, com.bytedance.photodraweeview.ZoomableController
    public final void computeScroll() {
        if (this.w.computeScrollOffset()) {
            int currX = this.w.getCurrX();
            int currY = this.w.getCurrY();
            this.p.set(this.r);
            Matrix matrix = this.p;
            matrix.postTranslate(currX, currY);
            LJFF(matrix);
            Matrix matrix2 = this.p;
            if (this.f8099t.isRunning()) {
                LJII();
            }
            this.q.set(matrix2);
            super.setTransform(matrix2);
        }
    }

    public void trySpringBack() {
        this.p.set(getActiveTransform());
        RectF viewBounds = getViewBounds();
        if (LJ(this.p, viewBounds.centerX(), viewBounds.centerY()) | LJFF(this.p)) {
            this.y = true;
            LJI(this.p, this.u, this.v, null);
        }
    }

    @Override // com.bytedance.photodraweeview.ABSZoomableController, com.bytedance.photodraweeview.gestures.GestureListener
    public /* bridge */ /* synthetic */ void onGestureBegin(TransformGestureDetector transformGestureDetector) {
        onGestureBegin(transformGestureDetector);
    }

    @Override // com.bytedance.photodraweeview.ABSZoomableController, com.bytedance.photodraweeview.gestures.GestureListener
    public /* bridge */ /* synthetic */ void onGestureEnd(TransformGestureDetector transformGestureDetector) {
        onGestureEnd(transformGestureDetector);
    }

    @Override // com.bytedance.photodraweeview.ABSZoomableController, com.bytedance.photodraweeview.gestures.GestureListener
    public /* bridge */ /* synthetic */ void onGestureUpdate(TransformGestureDetector transformGestureDetector) {
        onGestureUpdate(transformGestureDetector);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.photodraweeview.ABSZoomableController
    public void onGestureBegin(TransformGestureDetector transformGestureDetector) {
        if (this.y) {
            return;
        }
        LJII();
        if (this.w.computeScrollOffset()) {
            this.w.forceFinished(true);
        }
    }

    @Override // com.bytedance.photodraweeview.ABSZoomableController, com.bytedance.photodraweeview.ZoomableController
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 3) {
            return super.onTouchEvent(motionEvent);
        }
        if (LIZLLL()) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    public final boolean LJFF(Matrix matrix) {
        RectF rectF = this.x;
        RectF imageBounds = getImageBounds();
        RectF viewBounds = getViewBounds();
        rectF.set(imageBounds);
        matrix.mapRect(rectF);
        float fLIZIZ = LIZIZ(rectF.left, rectF.right, viewBounds.left, viewBounds.right, imageBounds.centerX());
        float fLIZIZ2 = LIZIZ(rectF.top, rectF.bottom, viewBounds.top, viewBounds.bottom, imageBounds.centerY());
        if (fLIZIZ == 0.0f && fLIZIZ2 == 0.0f) {
            return false;
        }
        matrix.postTranslate(fLIZIZ, fLIZIZ2);
        return true;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.photodraweeview.ABSZoomableController
    public void onGestureUpdate(TransformGestureDetector transformGestureDetector) {
        if (this.y || LIZJ()) {
            return;
        }
        C1HI3 c1hi3 = transformGestureDetector.b;
        int i = c1hi3.LIZ;
        if (i != c1hi3.LIZIZ && i == 1) {
            trySpringBack();
            return;
        }
        Matrix activeTransform = getActiveTransform();
        TransformGestureDetector detector = getDetector();
        activeTransform.set(getActiveTransform());
        if (isTranslationEnabled()) {
            activeTransform.postTranslate(detector.i, detector.j);
        }
        if (isScaleEnabled() && detector.isMultiPointer()) {
            float f = detector.k;
            activeTransform.postScale(f, f, detector.g, detector.h);
        }
        if (detector.b.LIZ == 1 || !isScaleEnabled()) {
            LJFF(activeTransform);
        }
        onTransformChanged();
    }

    public ZoomableControllerImp(TransformGestureDetector transformGestureDetector, Context context) {
        super(transformGestureDetector);
        this.f8098m = new float[9];
        this.n = new float[9];
        this.o = new float[9];
        this.p = new Matrix();
        this.q = new Matrix();
        this.r = new Matrix();
        this.s = false;
        this.u = 400L;
        this.v = new ARunnableS386S0100000_50(this, 22);
        this.x = new RectF();
        this.y = false;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f8099t = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator(1.2f));
        this.w = new Scroller(context);
    }

    public final boolean LJ(Matrix matrix, float f, float f2) {
        float matrixScaleFactor = getMatrixScaleFactor(matrix);
        float fMin = Math.min(Math.max(getMinScaleFactor(), matrixScaleFactor), getMaxScaleFactor());
        if (fMin != matrixScaleFactor) {
            float f3 = fMin / matrixScaleFactor;
            matrix.postScale(f3, f3, f, f2);
            return true;
        }
        return false;
    }

    public void calculateZoomToPointTransform(Matrix matrix, float f, PointF pointF) {
        PointF pointFMapViewToImage = mapViewToImage(pointF);
        matrix.setScale(f, f, pointFMapViewToImage.x, pointFMapViewToImage.y);
        LJ(matrix, pointFMapViewToImage.x, pointFMapViewToImage.y);
        LJFF(matrix);
    }

    public final void LJI(Matrix matrix, long j, final Runnable runnable, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        if (this.f8099t.isRunning()) {
            LJII();
        }
        this.f8099t.setDuration(j);
        getActiveTransform().getValues(this.f8098m);
        matrix.getValues(this.n);
        this.f8099t.addUpdateListener(new AUListenerS236S0200000_51(this, animatorUpdateListener, 0));
        TimonTransmit.android_animation_Animator_addListener(this.f8099t, new AnimatorListenerAdapter() { // from class: X.1FNZ
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                this.b.f8099t.removeAllUpdateListeners();
                this.b.f8099t.removeAllListeners();
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                this.b.f8099t.removeAllUpdateListeners();
                this.b.f8099t.removeAllListeners();
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                }
            }
        });
        this.f8099t.start();
    }

    public void zoomToPoint(float f, PointF pointF, Runnable runnable, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        if (!isScaleEnabled()) {
            return;
        }
        if (this.f8099t.isRunning()) {
            LJII();
        }
        this.y = true;
        ARunnableS181S0200000_50 aRunnableS181S0200000_50 = new ARunnableS181S0200000_50(this, runnable, 19);
        this.p.reset();
        calculateZoomToPointTransform(this.p, f, pointF);
        LJI(this.p, this.u, aRunnableS181S0200000_50, animatorUpdateListener);
    }

    public final float LIZIZ(float f, float f2, float f3, float f4, float f5) {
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
