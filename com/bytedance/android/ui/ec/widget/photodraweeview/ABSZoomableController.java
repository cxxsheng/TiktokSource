package com.bytedance.android.ui.ec.widget.photodraweeview;

import X.InterfaceC20586415aF;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.MotionEvent;
import com.bytedance.android.ui.ec.widget.photodraweeview.ZoomableController;
import com.bytedance.android.ui.ec.widget.photodraweeview.gestures.GestureListener;
import com.bytedance.android.ui.ec.widget.photodraweeview.gestures.TransformGestureDetector;

/* loaded from: classes48.dex */
public abstract class ABSZoomableController implements ZoomableController, GestureListener<TransformGestureDetector> {
    public TransformGestureDetector mGestureDetector;
    public InterfaceC20586415aF mImageBoundsListener;
    public boolean mIsEnabled;
    public ZoomableController.Listener mListener;
    public float mMaxScaleFactor;
    public float mRecommendedMaxScaleFactor;
    public boolean mIsScaleEnabled = true;
    public boolean mIsTranslationEnabled = true;
    public float mMinScaleFactor = 1.0f;
    public final RectF mViewBounds = new RectF();
    public final RectF mImageBounds = new RectF();
    public final RectF mTransformedImageBounds = new RectF();
    public final Matrix mActiveTransform = new Matrix();
    public final Matrix mActiveTransformInverse = new Matrix();
    public final float[] mTempValues = new float[9];

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.ZoomableController
    public void computeScroll() {
    }

    public InterfaceC20586415aF getImageBoundsListener() {
        return null;
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.gestures.GestureListener
    public void onGestureBegin(TransformGestureDetector transformGestureDetector) {
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.gestures.GestureListener
    public void onGestureEnd(TransformGestureDetector transformGestureDetector) {
    }

    public void setImageBoundsListener(InterfaceC20586415aF interfaceC20586415aF) {
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.ZoomableController
    public Matrix getActiveTransform() {
        return this.mActiveTransform;
    }

    public TransformGestureDetector getDetector() {
        return this.mGestureDetector;
    }

    public RectF getImageBounds() {
        return this.mImageBounds;
    }

    public ZoomableController.Listener getListener() {
        return this.mListener;
    }

    public float getMinScaleFactor() {
        return this.mMinScaleFactor;
    }

    public RectF getTransformedImageBounds() {
        return this.mTransformedImageBounds;
    }

    public RectF getViewBounds() {
        return this.mViewBounds;
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.ZoomableController
    public boolean isEnabled() {
        return this.mIsEnabled;
    }

    public boolean isScaleEnabled() {
        return this.mIsScaleEnabled;
    }

    public boolean isTranslationEnabled() {
        return this.mIsTranslationEnabled;
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.ZoomableController
    public int computeHorizontalScrollExtent() {
        return (int) this.mViewBounds.width();
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.ZoomableController
    public int computeHorizontalScrollRange() {
        return (int) this.mTransformedImageBounds.width();
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.ZoomableController
    public int computeVerticalScrollExtent() {
        return (int) this.mViewBounds.height();
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.ZoomableController
    public int computeVerticalScrollRange() {
        return (int) this.mTransformedImageBounds.height();
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.ZoomableController
    public float getScaleFactor() {
        return getMatrixScaleFactor(this.mActiveTransform);
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.ZoomableController
    public int computeHorizontalScrollOffset() {
        return (int) (this.mViewBounds.left - this.mTransformedImageBounds.left);
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.ZoomableController
    public int computeVerticalScrollOffset() {
        return (int) (this.mViewBounds.top - this.mTransformedImageBounds.top);
    }

    public float getMaxScaleFactor() {
        float f = this.mMaxScaleFactor;
        if (f == 0.0f) {
            return this.mRecommendedMaxScaleFactor;
        }
        return f;
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.ZoomableController
    public boolean isIdentity() {
        return isMatrixIdentity(this.mActiveTransform, 0.001f);
    }

    public void reset() {
        this.mActiveTransform.reset();
        onTransformChanged();
    }

    public boolean isImageInBottomEdge() {
        if (Math.abs(this.mTransformedImageBounds.bottom - this.mViewBounds.bottom) < 0.001f) {
            return true;
        }
        return false;
    }

    public boolean isImageInLeftEdge() {
        if (Math.abs(this.mTransformedImageBounds.left - this.mViewBounds.left) < 0.001f) {
            return true;
        }
        return false;
    }

    public boolean isImageInRightEdge() {
        if (Math.abs(this.mTransformedImageBounds.right - this.mViewBounds.right) < 0.001f) {
            return true;
        }
        return false;
    }

    public boolean isImageInTopEdge() {
        if (Math.abs(this.mTransformedImageBounds.top - this.mViewBounds.top) < 0.001f) {
            return true;
        }
        return false;
    }

    public void onTransformChanged() {
        this.mActiveTransform.mapRect(this.mTransformedImageBounds, this.mImageBounds);
        if (this.mListener != null && isEnabled()) {
            this.mListener.onTransformChanged(this.mActiveTransform);
        }
    }

    private void updateRecommendedMaxScale() {
        RectF viewBounds = getViewBounds();
        RectF imageBounds = getImageBounds();
        if (imageBounds.width() <= viewBounds.width() && imageBounds.height() <= viewBounds.height()) {
            this.mRecommendedMaxScaleFactor = Math.max(viewBounds.width() / imageBounds.width(), viewBounds.height() / imageBounds.height());
        } else {
            this.mRecommendedMaxScaleFactor = Math.max(imageBounds.width() / viewBounds.width(), imageBounds.height() / viewBounds.height());
        }
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.gestures.GestureListener
    public void onGestureUpdate(TransformGestureDetector transformGestureDetector) {
        onTransformChanged();
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.ZoomableController
    public void setListener(ZoomableController.Listener listener) {
        this.mListener = listener;
    }

    public void setScaleEnabled(boolean z) {
        this.mIsScaleEnabled = z;
    }

    public void setTranslationEnabled(boolean z) {
        this.mIsTranslationEnabled = z;
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.ZoomableController
    public void setEnabled(boolean z) {
        this.mIsEnabled = z;
        if (!z) {
            reset();
        }
    }

    public float getMatrixScaleFactor(Matrix matrix) {
        matrix.getValues(this.mTempValues);
        return this.mTempValues[0];
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.ZoomableController
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.mIsEnabled) {
            return this.mGestureDetector.onTouchEvent(motionEvent);
        }
        return false;
    }

    public void setMaxScaleFactor(float f) {
        if (f >= 1.0f && f >= this.mMinScaleFactor) {
            this.mMaxScaleFactor = f;
        }
    }

    public void setMinScaleFactor(float f) {
        if (f >= 1.0f && f <= this.mMaxScaleFactor) {
            this.mMinScaleFactor = f;
        }
    }

    public void setTransform(Matrix matrix) {
        this.mActiveTransform.set(matrix);
        onTransformChanged();
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.ZoomableController
    public void setViewBounds(RectF rectF) {
        this.mViewBounds.set(rectF);
        updateRecommendedMaxScale();
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.ZoomableController
    public void setImageBounds(RectF rectF) {
        if (!rectF.equals(this.mImageBounds)) {
            this.mImageBounds.set(rectF);
            updateRecommendedMaxScale();
            onTransformChanged();
        }
    }

    public ABSZoomableController(TransformGestureDetector transformGestureDetector) {
        this.mGestureDetector = transformGestureDetector;
        transformGestureDetector.addListener(this);
    }

    public PointF mapViewToImage(PointF pointF) {
        float[] fArr = this.mTempValues;
        fArr[0] = pointF.x;
        fArr[1] = pointF.y;
        this.mActiveTransform.invert(this.mActiveTransformInverse);
        this.mActiveTransformInverse.mapPoints(fArr, 0, fArr, 0, 1);
        return new PointF(fArr[0], fArr[1]);
    }

    private boolean isMatrixIdentity(Matrix matrix, float f) {
        matrix.getValues(this.mTempValues);
        float[] fArr = this.mTempValues;
        fArr[0] = fArr[0] - 1.0f;
        fArr[4] = fArr[4] - 1.0f;
        fArr[8] = fArr[8] - 1.0f;
        int i = 0;
        while (Math.abs(this.mTempValues[i]) <= f) {
            i++;
            if (i >= 9) {
                return true;
            }
        }
        return false;
    }
}
