package com.bytedance.photodraweeview;

import X.C1HIC;
import X.InterfaceC2351651Gum;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.MotionEvent;
import com.bytedance.photodraweeview.gestures.GestureListener;
import com.bytedance.photodraweeview.gestures.TransformGestureDetector;

/* loaded from: classes48.dex */
public abstract class ABSZoomableController implements ZoomableController, GestureListener<TransformGestureDetector> {
    public C1HIC a;
    public InterfaceC2351651Gum b;
    public boolean c;
    public float g;
    public float h;
    public TransformGestureDetector mGestureDetector;
    public boolean d = true;
    public boolean e = true;
    public float f = 1.0f;
    public final RectF mViewBounds = new RectF();
    public final RectF i = new RectF();
    public final RectF mTransformedImageBounds = new RectF();
    public final Matrix j = new Matrix();
    public final Matrix k = new Matrix();
    public final float[] l = new float[9];

    @Override // com.bytedance.photodraweeview.ZoomableController
    public void computeScroll() {
    }

    @Override // com.bytedance.photodraweeview.gestures.GestureListener
    public void onGestureBegin(TransformGestureDetector transformGestureDetector) {
    }

    @Override // com.bytedance.photodraweeview.gestures.GestureListener
    public void onGestureEnd(TransformGestureDetector transformGestureDetector) {
    }

    @Override // com.bytedance.photodraweeview.ZoomableController
    public Matrix getActiveTransform() {
        return this.j;
    }

    public TransformGestureDetector getDetector() {
        return this.mGestureDetector;
    }

    public RectF getImageBounds() {
        return this.i;
    }

    public C1HIC getImageBoundsListener() {
        return this.a;
    }

    public float getMinScaleFactor() {
        return this.f;
    }

    public RectF getTransformedImageBounds() {
        return this.mTransformedImageBounds;
    }

    public RectF getViewBounds() {
        return this.mViewBounds;
    }

    @Override // com.bytedance.photodraweeview.ZoomableController
    public boolean isEnabled() {
        return this.c;
    }

    public boolean isScaleEnabled() {
        return this.d;
    }

    public boolean isTranslationEnabled() {
        return this.e;
    }

    @Override // com.bytedance.photodraweeview.ZoomableController
    public int computeHorizontalScrollExtent() {
        return (int) this.mViewBounds.width();
    }

    @Override // com.bytedance.photodraweeview.ZoomableController
    public int computeHorizontalScrollRange() {
        return (int) this.mTransformedImageBounds.width();
    }

    @Override // com.bytedance.photodraweeview.ZoomableController
    public int computeVerticalScrollExtent() {
        return (int) this.mViewBounds.height();
    }

    @Override // com.bytedance.photodraweeview.ZoomableController
    public int computeVerticalScrollRange() {
        return (int) this.mTransformedImageBounds.height();
    }

    @Override // com.bytedance.photodraweeview.ZoomableController
    public float getScaleFactor() {
        return getMatrixScaleFactor(this.j);
    }

    @Override // com.bytedance.photodraweeview.ZoomableController
    public int computeHorizontalScrollOffset() {
        return (int) (this.mViewBounds.left - this.mTransformedImageBounds.left);
    }

    @Override // com.bytedance.photodraweeview.ZoomableController
    public int computeVerticalScrollOffset() {
        return (int) (this.mViewBounds.top - this.mTransformedImageBounds.top);
    }

    public float getMaxScaleFactor() {
        float f = this.g;
        if (f == 0.0f) {
            return this.h;
        }
        return f;
    }

    public void reset() {
        this.j.reset();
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
        this.j.mapRect(this.mTransformedImageBounds, this.i);
        if (this.b != null && isEnabled()) {
            this.b.LIZ();
        }
    }

    @Override // com.bytedance.photodraweeview.ZoomableController
    public boolean isIdentity() {
        this.j.getValues(this.l);
        float[] fArr = this.l;
        fArr[0] = fArr[0] - 1.0f;
        fArr[4] = fArr[4] - 1.0f;
        fArr[8] = fArr[8] - 1.0f;
        int i = 0;
        while (Math.abs(this.l[i]) <= 0.001f) {
            i++;
            if (i >= 9) {
                return true;
            }
        }
        return false;
    }

    public final void LIZ() {
        RectF viewBounds = getViewBounds();
        RectF imageBounds = getImageBounds();
        if (imageBounds.width() <= viewBounds.width() && imageBounds.height() <= viewBounds.height()) {
            this.h = Math.max(viewBounds.width() / imageBounds.width(), viewBounds.height() / imageBounds.height());
        } else {
            this.h = Math.max(imageBounds.width() / viewBounds.width(), imageBounds.height() / viewBounds.height());
        }
    }

    @Override // com.bytedance.photodraweeview.gestures.GestureListener
    public void onGestureUpdate(TransformGestureDetector transformGestureDetector) {
        onTransformChanged();
    }

    public void setImageBoundsListener(C1HIC c1hic) {
        this.a = c1hic;
    }

    @Override // com.bytedance.photodraweeview.ZoomableController
    public void setListener(InterfaceC2351651Gum interfaceC2351651Gum) {
        this.b = interfaceC2351651Gum;
    }

    public void setScaleEnabled(boolean z) {
        this.d = z;
    }

    public void setTranslationEnabled(boolean z) {
        this.e = z;
    }

    @Override // com.bytedance.photodraweeview.ZoomableController
    public void setEnabled(boolean z) {
        this.c = z;
        if (!z) {
            reset();
        }
    }

    public float getMatrixScaleFactor(Matrix matrix) {
        matrix.getValues(this.l);
        return this.l[0];
    }

    @Override // com.bytedance.photodraweeview.ZoomableController
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.c) {
            this.mGestureDetector.LIZIZ(motionEvent);
            return true;
        }
        return false;
    }

    public void setMaxScaleFactor(float f) {
        if (f >= 1.0f && f >= this.f) {
            this.g = f;
        }
    }

    public void setMinScaleFactor(float f) {
        if (f >= 1.0f && f <= this.g) {
            this.f = f;
        }
    }

    public void setTransform(Matrix matrix) {
        this.j.set(matrix);
        onTransformChanged();
    }

    @Override // com.bytedance.photodraweeview.ZoomableController
    public void setViewBounds(RectF rectF) {
        this.mViewBounds.set(rectF);
        LIZ();
    }

    @Override // com.bytedance.photodraweeview.ZoomableController
    public void setImageBounds(RectF rectF) {
        if (!rectF.equals(this.i)) {
            this.j.reset();
            this.i.set(rectF);
            LIZ();
            onTransformChanged();
            C1HIC c1hic = this.a;
            if (c1hic != null) {
                c1hic.LIZ();
            }
        }
    }

    public ABSZoomableController(TransformGestureDetector transformGestureDetector) {
        this.mGestureDetector = transformGestureDetector;
        transformGestureDetector.getClass();
        transformGestureDetector.a.add(this);
    }

    public PointF mapViewToImage(PointF pointF) {
        float[] fArr = this.l;
        fArr[0] = pointF.x;
        fArr[1] = pointF.y;
        this.j.invert(this.k);
        this.k.mapPoints(fArr, 0, fArr, 0, 1);
        return new PointF(fArr[0], fArr[1]);
    }
}
