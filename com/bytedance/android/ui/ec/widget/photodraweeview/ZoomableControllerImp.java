package com.bytedance.android.ui.ec.widget.photodraweeview;

import Y.ARunnableS182S0200000_51;
import Y.ARunnableS387S0100000_51;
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
import com.bytedance.android.ui.ec.widget.photodraweeview.gestures.TransformGestureDetector;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import t.TimonTransmit;

/* loaded from: classes48.dex */
public class ZoomableControllerImp extends ABSZoomableController {
    public long animationDuration;
    public Runnable enableGestureWhenCompleted;
    public final Matrix mAnimeWorkingTransform;
    public Context mContext;
    public final float[] mCurrentValues;
    public boolean mDisableGesture;
    public final Matrix mFlingStartTempTransform;
    public boolean mHorizontalNestedScrollEnabled;
    public final Matrix mNewTransform;
    public Scroller mScroller;
    public final float[] mStartValues;
    public final float[] mStopValues;
    public final RectF mTempRect;
    public final ValueAnimator mValueAnimator;

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.ABSZoomableController
    public void onGestureEnd(TransformGestureDetector transformGestureDetector) {
    }

    public long getAnimationDuration() {
        return this.animationDuration;
    }

    public Matrix getAnimeWorkingTransform() {
        return this.mAnimeWorkingTransform;
    }

    public boolean isDisableGesture() {
        return this.mDisableGesture;
    }

    public boolean isHorizontalNestedScrollEnabled() {
        return this.mHorizontalNestedScrollEnabled;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0() {
        setDisableGesture(false);
    }

    public boolean isAnimating() {
        return this.mValueAnimator.isRunning();
    }

    public boolean isScrolling() {
        return this.mScroller.computeScrollOffset();
    }

    public void stopAnimatingAndScrolling() {
        stopAnimating();
        stopScrolling();
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.ABSZoomableController, com.bytedance.android.ui.ec.widget.photodraweeview.ZoomableController
    public boolean isIdentity() {
        if (!isAnimatingOrScrolling() && super.isIdentity()) {
            return true;
        }
        return false;
    }

    public void stopScrolling() {
        if (isScrolling()) {
            this.mScroller.forceFinished(true);
        }
    }

    public boolean isAnimatingOrScrolling() {
        if (!this.mValueAnimator.isRunning() && !this.mScroller.computeScrollOffset()) {
            return false;
        }
        return true;
    }

    public boolean isImageOutTopEdge() {
        if (getViewBounds().top - getTransformedImageBounds().top > 0.001f) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.ABSZoomableController
    public void reset() {
        stopAnimatingAndScrolling();
        this.mAnimeWorkingTransform.reset();
        this.mNewTransform.reset();
        super.reset();
    }

    public void stopAnimating() {
        if (isAnimating()) {
            this.mValueAnimator.cancel();
            this.mValueAnimator.removeAllUpdateListeners();
            this.mValueAnimator.removeAllListeners();
        }
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.ABSZoomableController, com.bytedance.android.ui.ec.widget.photodraweeview.ZoomableController
    public void computeScroll() {
        if (this.mScroller.computeScrollOffset()) {
            int currX = this.mScroller.getCurrX();
            int currY = this.mScroller.getCurrY();
            this.mNewTransform.set(this.mFlingStartTempTransform);
            calculateTranslateToPointTransform(this.mNewTransform, currX, currY);
            setTransformImmediate(this.mNewTransform);
        }
    }

    public boolean isParentScrollEnabled() {
        if (isHorizontalNestedScrollEnabled()) {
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

    public void trySpringBack() {
        this.mNewTransform.set(getActiveTransform());
        RectF viewBounds = getViewBounds();
        if (limitScale(this.mNewTransform, viewBounds.centerX(), viewBounds.centerY()) | limitTranslation(this.mNewTransform)) {
            setDisableGesture(true);
            setTransformAnimated(this.mNewTransform, this.animationDuration, this.enableGestureWhenCompleted, null);
        }
    }

    public void setAnimationDuration(long j) {
        this.animationDuration = j;
    }

    public void setDisableGesture(boolean z) {
        this.mDisableGesture = z;
    }

    public void setHorizontalNestedScrollEnabled(boolean z) {
        this.mHorizontalNestedScrollEnabled = z;
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.ABSZoomableController, com.bytedance.android.ui.ec.widget.photodraweeview.gestures.GestureListener
    public /* bridge */ /* synthetic */ void onGestureBegin(TransformGestureDetector transformGestureDetector) {
        onGestureBegin(transformGestureDetector);
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.ABSZoomableController, com.bytedance.android.ui.ec.widget.photodraweeview.gestures.GestureListener
    public /* bridge */ /* synthetic */ void onGestureEnd(TransformGestureDetector transformGestureDetector) {
        onGestureEnd(transformGestureDetector);
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.ABSZoomableController, com.bytedance.android.ui.ec.widget.photodraweeview.gestures.GestureListener
    public /* bridge */ /* synthetic */ void onGestureUpdate(TransformGestureDetector transformGestureDetector) {
        onGestureUpdate(transformGestureDetector);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$zoomToPoint$1(Runnable runnable) {
        setDisableGesture(false);
        if (runnable != null) {
            runnable.run();
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.ABSZoomableController
    public void onGestureBegin(TransformGestureDetector transformGestureDetector) {
        if (this.mDisableGesture) {
            return;
        }
        stopAnimatingAndScrolling();
    }

    private void setTransformImmediate(Matrix matrix) {
        if (isAnimating()) {
            stopAnimating();
        }
        this.mAnimeWorkingTransform.set(matrix);
        super.setTransform(matrix);
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.ABSZoomableController, com.bytedance.android.ui.ec.widget.photodraweeview.ZoomableController
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 3) {
            return super.onTouchEvent(motionEvent);
        }
        if (isParentScrollEnabled()) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.ABSZoomableController
    public void onGestureUpdate(TransformGestureDetector transformGestureDetector) {
        if (this.mDisableGesture || isAnimatingOrScrolling()) {
            return;
        }
        if (transformGestureDetector.isPointerCountChanged() && transformGestureDetector.isSinglePointer()) {
            trySpringBack();
        } else {
            calculateGestureTransform(getActiveTransform());
            onTransformChanged();
        }
    }

    public boolean calculateGestureTransform(Matrix matrix) {
        TransformGestureDetector detector = getDetector();
        matrix.set(getActiveTransform());
        if (isTranslationEnabled()) {
            matrix.postTranslate(detector.getDeltaTranslationX(), detector.getDeltaTranslationY());
        }
        if (isScaleEnabled() && detector.isMultiPointer()) {
            matrix.postScale(detector.getDeltaScale(), detector.getDeltaScale(), detector.getPivotX(), detector.getPivotY());
        }
        if (detector.isSinglePointer() || !isScaleEnabled()) {
            limitTranslation(matrix);
            return true;
        }
        return true;
    }

    public boolean limitTranslation(Matrix matrix) {
        RectF rectF = this.mTempRect;
        RectF imageBounds = getImageBounds();
        RectF viewBounds = getViewBounds();
        rectF.set(imageBounds);
        matrix.mapRect(rectF);
        float offset = getOffset(rectF.left, rectF.right, viewBounds.left, viewBounds.right, imageBounds.centerX());
        float offset2 = getOffset(rectF.top, rectF.bottom, viewBounds.top, viewBounds.bottom, imageBounds.centerY());
        if (offset == 0.0f && offset2 == 0.0f) {
            return false;
        }
        matrix.postTranslate(offset, offset2);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setTransformAnimated$2(ValueAnimator.AnimatorUpdateListener animatorUpdateListener, ValueAnimator valueAnimator) {
        calculateInterpolation(this.mAnimeWorkingTransform, ((Float) valueAnimator.getAnimatedValue()).floatValue());
        setTransform(this.mAnimeWorkingTransform);
        if (animatorUpdateListener != null) {
            animatorUpdateListener.onAnimationUpdate(valueAnimator);
        }
    }

    public void calculateInterpolation(Matrix matrix, float f) {
        int i = 0;
        do {
            this.mCurrentValues[i] = ((1.0f - f) * this.mStartValues[i]) + (this.mStopValues[i] * f);
            i++;
        } while (i < 9);
        matrix.setValues(this.mCurrentValues);
    }

    public void fling(int i, int i2) {
        if (!isAnimating() && isTranslationEnabled()) {
            if (isScrolling()) {
                stopScrolling();
            }
            this.mScroller.fling(0, 0, i, i2, Integer.MIN_VALUE, UserPublishActiveness.INVALID_VALUE, Integer.MIN_VALUE, UserPublishActiveness.INVALID_VALUE);
            this.mFlingStartTempTransform.set(getActiveTransform());
            setTransform(getActiveTransform());
        }
    }

    public ZoomableControllerImp(TransformGestureDetector transformGestureDetector, Context context) {
        super(transformGestureDetector);
        this.mStartValues = new float[9];
        this.mStopValues = new float[9];
        this.mCurrentValues = new float[9];
        this.mNewTransform = new Matrix();
        this.mAnimeWorkingTransform = new Matrix();
        this.mFlingStartTempTransform = new Matrix();
        this.mHorizontalNestedScrollEnabled = false;
        this.animationDuration = 400L;
        this.enableGestureWhenCompleted = new ARunnableS387S0100000_51(this, 17);
        this.mTempRect = new RectF();
        this.mDisableGesture = false;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.mValueAnimator = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator(1.2f));
        this.mContext = context;
        this.mScroller = new Scroller(this.mContext);
    }

    public void calculateTranslateToPointTransform(Matrix matrix, float f, float f2) {
        matrix.postTranslate(f, f2);
        limitTranslation(matrix);
    }

    public void calculateZoomToPointTransform(Matrix matrix, float f, PointF pointF) {
        PointF pointFMapViewToImage = mapViewToImage(pointF);
        matrix.setScale(f, f, pointFMapViewToImage.x, pointFMapViewToImage.y);
        limitScale(matrix, pointFMapViewToImage.x, pointFMapViewToImage.y);
        limitTranslation(matrix);
    }

    public boolean limitScale(Matrix matrix, float f, float f2) {
        float matrixScaleFactor = getMatrixScaleFactor(matrix);
        float fMin = Math.min(Math.max(getMinScaleFactor(), matrixScaleFactor), getMaxScaleFactor());
        if (fMin != matrixScaleFactor) {
            float f3 = fMin / matrixScaleFactor;
            matrix.postScale(f3, f3, f, f2);
            return true;
        }
        return false;
    }

    public void setTransformAnimated(Matrix matrix, long j, final Runnable runnable, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        if (isAnimating()) {
            stopAnimating();
        }
        this.mValueAnimator.setDuration(j);
        getActiveTransform().getValues(this.mStartValues);
        matrix.getValues(this.mStopValues);
        this.mValueAnimator.addUpdateListener(new AUListenerS236S0200000_51(this, animatorUpdateListener, 1));
        TimonTransmit.android_animation_Animator_addListener(this.mValueAnimator, new AnimatorListenerAdapter() { // from class: X.15gK
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                this.b.mValueAnimator.removeAllUpdateListeners();
                this.b.mValueAnimator.removeAllListeners();
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                this.b.mValueAnimator.removeAllUpdateListeners();
                this.b.mValueAnimator.removeAllListeners();
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                }
            }
        });
        this.mValueAnimator.start();
    }

    public void zoomToPoint(float f, PointF pointF, Runnable runnable, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        if (!isScaleEnabled()) {
            return;
        }
        if (isAnimating()) {
            stopAnimating();
        }
        setDisableGesture(true);
        ARunnableS182S0200000_51 aRunnableS182S0200000_51 = new ARunnableS182S0200000_51(this, runnable, 1);
        this.mNewTransform.reset();
        calculateZoomToPointTransform(this.mNewTransform, f, pointF);
        setTransformAnimated(this.mNewTransform, getAnimationDuration(), aRunnableS182S0200000_51, animatorUpdateListener);
    }

    public float getOffset(float f, float f2, float f3, float f4, float f5) {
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
