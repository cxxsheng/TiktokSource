package com.bytedance.ies.uikit.imageview.imagezoom;

import X.C0XNL;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ImageView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.imageview.imagezoom.easing.Cubic;
import com.bytedance.ies.uikit.imageview.imagezoom.easing.Easing;
import com.bytedance.ies.uikit.imageview.imagezoom.graphics.FastBitmapDrawable;
import com.bytedance.ies.uikit.imageview.imagezoom.utils.IDisposable;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;

/* loaded from: classes48.dex */
public class ImageViewTouchBase extends ImageView implements IDisposable {
    public final int DEFAULT_ANIMATION_DURATION;
    public final float MAX_ZOOM;
    public Matrix mBaseMatrix;
    public RectF mBitmapRect;
    public RectF mCenterRect;
    public final Matrix mDisplayMatrix;
    public Easing mEasing;
    public boolean mFitToScreen;
    public boolean mFitToWidth;
    public Handler mHandler;
    public boolean mIsAnimationFinished;
    public OnBitmapChangedListener mListener;
    public final float[] mMatrixValues;
    public float mMaxZoom;
    public float mMinZoom;
    public Runnable mOnLayoutRunnable;
    public RectF mScrollRect;
    public Matrix mSuppMatrix;
    public int mThisHeight;
    public int mThisWidth;

    public interface OnBitmapChangedListener {
        void onBitmapChanged(Drawable drawable);
    }

    public boolean com_bytedance_ies_uikit_imageview_imagezoom_ImageViewTouchBase__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public float getRotation() {
        return 0.0f;
    }

    public float minZoom() {
        return 1.0f;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_ies_uikit_imageview_imagezoom_ImageViewTouchBase_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public void onZoom(float f) {
    }

    public void onZoomAnimationCompleted(float f) {
    }

    @Override // com.bytedance.ies.uikit.imageview.imagezoom.utils.IDisposable
    public void dispose() {
        clear();
    }

    public void clear() {
        setImageBitmap(null, true);
    }

    public RectF getBitmapRect() {
        return getBitmapRect(this.mSuppMatrix);
    }

    public Matrix getDisplayMatrix() {
        return new Matrix(this.mSuppMatrix);
    }

    public Matrix getImageViewMatrix() {
        return getImageViewMatrix(this.mSuppMatrix);
    }

    public void init() {
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    public float getMinZoom() {
        if (this.mMinZoom < 0.0f) {
            this.mMinZoom = minZoom();
        }
        return this.mMinZoom;
    }

    public float getScale() {
        return getScale(this.mSuppMatrix);
    }

    public float getMaxZoom() {
        if (this.mMaxZoom < 1.0f) {
            this.mMaxZoom = maxZoom();
        }
        return this.mMaxZoom;
    }

    public float maxZoom() {
        if (getDrawable() == null) {
            return 1.0f;
        }
        return Math.max(r1.getIntrinsicWidth() / this.mThisWidth, r1.getIntrinsicHeight() / this.mThisHeight) * 4.0f;
    }

    public void setMinZoom(float f) {
        this.mMinZoom = f;
    }

    public void setOnBitmapChangedListener(OnBitmapChangedListener onBitmapChangedListener) {
        this.mListener = onBitmapChangedListener;
    }

    public float getScale(Matrix matrix) {
        return getValue(matrix, 0);
    }

    public void onBitmapChanged(Drawable drawable) {
        OnBitmapChangedListener onBitmapChangedListener = this.mListener;
        if (onBitmapChangedListener != null) {
            onBitmapChangedListener.onBitmapChanged(drawable);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        setImageBitmap(bitmap, true);
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        setImageDrawable(drawable, true, null, -1.0f);
    }

    public Matrix getImageViewMatrix(Matrix matrix) {
        this.mDisplayMatrix.set(this.mBaseMatrix);
        this.mDisplayMatrix.postConcat(matrix);
        return this.mDisplayMatrix;
    }

    public void setFitToScreen(boolean z) {
        if (z != this.mFitToScreen) {
            this.mFitToScreen = z;
            requestLayout();
        }
    }

    public void setFitToWidth(boolean z) {
        if (z != this.mFitToWidth) {
            this.mFitToWidth = z;
            requestLayout();
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        setImageDrawable(getContext().getResources().getDrawable(i));
    }

    public RectF getBitmapRect(Matrix matrix) {
        Drawable drawable = getDrawable();
        Matrix imageViewMatrix = getImageViewMatrix(matrix);
        if (drawable != null) {
            this.mBitmapRect.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        } else {
            this.mBitmapRect.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
        imageViewMatrix.mapRect(this.mBitmapRect);
        return this.mBitmapRect;
    }

    public ImageViewTouchBase(Context context) {
        super(context);
        this.mEasing = new Cubic();
        this.mBaseMatrix = new Matrix();
        this.mSuppMatrix = new Matrix();
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "ImageViewTouchBase_<init>_mHandler");
        this.mHandler = transmitHandler;
        this.mOnLayoutRunnable = null;
        this.mMinZoom = -1.0f;
        this.mDisplayMatrix = new Matrix();
        this.mMatrixValues = new float[9];
        this.mThisWidth = -1;
        this.mThisHeight = -1;
        this.mFitToWidth = false;
        this.mFitToScreen = false;
        this.MAX_ZOOM = 2.5f;
        this.DEFAULT_ANIMATION_DURATION = CameraPositionSearchWaitTime.DEFAULT;
        this.mBitmapRect = new RectF();
        this.mCenterRect = new RectF();
        this.mScrollRect = new RectF();
        init();
    }

    public void zoomTo(float f) {
        zoomTo(f, getWidth() / 2.0f, getHeight() / 2.0f);
    }

    public void scrollBy(float f, float f2) {
        panBy(f, f2);
    }

    public float getValue(Matrix matrix, int i) {
        matrix.getValues(this.mMatrixValues);
        return this.mMatrixValues[i];
    }

    public void postTranslate(float f, float f2) {
        this.mSuppMatrix.postTranslate(f, f2);
        setImageMatrix(getImageViewMatrix());
    }

    public void setImageBitmap(Bitmap bitmap, boolean z) {
        setImageBitmap(bitmap, z, null);
    }

    public void center(boolean z, boolean z2) {
        if (getDrawable() == null) {
            return;
        }
        RectF center = getCenter(this.mSuppMatrix, z, z2);
        float f = center.left;
        if (f != 0.0f || center.top != 0.0f) {
            postTranslate(f, center.top);
        }
    }

    public void panBy(double d, double d2) {
        RectF bitmapRect = getBitmapRect();
        this.mScrollRect.set((float) d, (float) d2, 0.0f, 0.0f);
        updateRect(bitmapRect, this.mScrollRect);
        RectF rectF = this.mScrollRect;
        postTranslate(rectF.left, rectF.top);
        center(true, true);
    }

    public static boolean com_bytedance_ies_uikit_imageview_imagezoom_ImageViewTouchBase_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(ImageViewTouchBase imageViewTouchBase, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(imageViewTouchBase.com_bytedance_ies_uikit_imageview_imagezoom_ImageViewTouchBase__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, imageViewTouchBase);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.uik.imageview.imagezoom.ImageViewTouchBase", "com_bytedance_ies_uikit_imageview_imagezoom_ImageViewTouchBase_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void getProperBaseMatrix2(Drawable drawable, Matrix matrix) {
        float width = getWidth();
        float height = getHeight();
        float intrinsicWidth = drawable.getIntrinsicWidth();
        float intrinsicHeight = drawable.getIntrinsicHeight();
        matrix.reset();
        float fMin = Math.min(Math.min(width / intrinsicWidth, 2.5f), Math.min(height / intrinsicHeight, 2.5f));
        matrix.postScale(fMin, fMin);
        matrix.postTranslate((width - (intrinsicWidth * fMin)) / 2.0f, (height - (intrinsicHeight * fMin)) / 2.0f);
    }

    public void getProperBaseMatrix(Drawable drawable, Matrix matrix) {
        float width = getWidth();
        float height = getHeight();
        float intrinsicWidth = drawable.getIntrinsicWidth();
        float intrinsicHeight = drawable.getIntrinsicHeight();
        matrix.reset();
        if (intrinsicWidth <= width && intrinsicHeight <= height) {
            matrix.postTranslate((width - intrinsicWidth) / 2.0f, (height - intrinsicHeight) / 2.0f);
            return;
        }
        float fMin = Math.min(Math.min(width / intrinsicWidth, 2.0f), Math.min(height / intrinsicHeight, 2.0f));
        matrix.postScale(fMin, fMin);
        matrix.postTranslate((width - (intrinsicWidth * fMin)) / 2.0f, (height - (intrinsicHeight * fMin)) / 2.0f);
    }

    public void updateRect(RectF rectF, RectF rectF2) {
        float width = getWidth();
        float height = getHeight();
        if (rectF.top >= 0.0f && rectF.bottom <= height) {
            rectF2.top = 0.0f;
        }
        if (rectF.left >= 0.0f && rectF.right <= width) {
            rectF2.left = 0.0f;
        }
        if (rectF2.top + rectF.top >= 0.0f && rectF.bottom > height) {
            rectF2.top = (int) (0.0f - r1);
        }
        if (rectF2.top + rectF.bottom <= height - 0.0f && rectF.top < 0.0f) {
            rectF2.top = (int) (r4 - r1);
        }
        if (rectF2.left + rectF.left >= 0.0f) {
            rectF2.left = (int) (0.0f - r1);
        }
        if (rectF2.left + rectF.right <= width - 0.0f) {
            rectF2.left = (int) (r2 - r1);
        }
    }

    public ImageViewTouchBase(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mEasing = new Cubic();
        this.mBaseMatrix = new Matrix();
        this.mSuppMatrix = new Matrix();
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "ImageViewTouchBase_<init>_mHandler");
        this.mHandler = transmitHandler;
        this.mOnLayoutRunnable = null;
        this.mMinZoom = -1.0f;
        this.mDisplayMatrix = new Matrix();
        this.mMatrixValues = new float[9];
        this.mThisWidth = -1;
        this.mThisHeight = -1;
        this.mFitToWidth = false;
        this.mFitToScreen = false;
        this.MAX_ZOOM = 2.5f;
        this.DEFAULT_ANIMATION_DURATION = CameraPositionSearchWaitTime.DEFAULT;
        this.mBitmapRect = new RectF();
        this.mCenterRect = new RectF();
        this.mScrollRect = new RectF();
        init();
    }

    public void zoomTo(float f, float f2) {
        zoomTo(f, getWidth() / 2.0f, getHeight() / 2.0f, f2);
    }

    public void postScale(float f, float f2, float f3) {
        this.mSuppMatrix.postScale(f, f, f2, f3);
        setImageMatrix(getImageViewMatrix());
    }

    public void scrollBy(float f, float f2, final double d) {
        final double d2 = f;
        final double d3 = f2;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        this.mHandler.post(new Runnable() { // from class: com.bytedance.ies.uikit.imageview.imagezoom.ImageViewTouchBase.2
            public CallbackRunnable _d_p;
            public double old_x;
            public double old_y;

            @Override // java.lang.Runnable
            public void run() {
                double dMin = Math.min(d, System.currentTimeMillis() - jCurrentTimeMillis);
                double dEaseOut = ImageViewTouchBase.this.mEasing.easeOut(dMin, 0.0d, d2, d);
                double dEaseOut2 = ImageViewTouchBase.this.mEasing.easeOut(dMin, 0.0d, d3, d);
                ImageViewTouchBase.this.panBy(dEaseOut - this.old_x, dEaseOut2 - this.old_y);
                this.old_x = dEaseOut;
                this.old_y = dEaseOut2;
                if (dMin < d) {
                    ImageViewTouchBase.this.mHandler.post(this);
                    return;
                }
                ImageViewTouchBase imageViewTouchBase = ImageViewTouchBase.this;
                RectF center = imageViewTouchBase.getCenter(imageViewTouchBase.mSuppMatrix, true, true);
                float f3 = center.left;
                if (f3 == 0.0f && center.top == 0.0f) {
                    return;
                }
                ImageViewTouchBase.this.scrollBy(f3, center.top);
            }
        });
    }

    public void setImageBitmap(Bitmap bitmap, boolean z, Matrix matrix) {
        setImageBitmap(bitmap, z, matrix, -1.0f);
    }

    public void zoomTo(float f, float f2, float f3) {
        float f4 = this.mMaxZoom;
        if (f > f4) {
            f = f4;
        }
        postScale(f / getScale(), f2, f3);
        onZoom(getScale());
        center(true, true);
    }

    public void getProperBaseMatrix3(Drawable drawable, Matrix matrix, float[] fArr) {
        float width = getWidth();
        float intrinsicWidth = drawable.getIntrinsicWidth();
        matrix.reset();
        float fMin = Math.min(width / intrinsicWidth, 2.5f);
        matrix.postScale(fMin, fMin);
        matrix.postTranslate((width - (intrinsicWidth * fMin)) / 2.0f, 0.0f);
        if (fMin > 1.0f) {
            fArr[0] = 1.0f / fMin;
        } else {
            fArr[0] = 1.0f;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.graphics.RectF getCenter(android.graphics.Matrix r9, boolean r10, boolean r11) {
        /*
            r8 = this;
            android.graphics.drawable.Drawable r0 = r8.getDrawable()
            r2 = 0
            if (r0 != 0) goto Ld
            android.graphics.RectF r0 = new android.graphics.RectF
            r0.<init>(r2, r2, r2, r2)
            return r0
        Ld:
            android.graphics.RectF r0 = r8.mCenterRect
            r0.set(r2, r2, r2, r2)
            android.graphics.RectF r5 = r8.getBitmapRect(r9)
            float r1 = r5.height()
            float r7 = r5.width()
            r6 = 1073741824(0x40000000, float:2.0)
            if (r11 == 0) goto L6f
            int r0 = r8.getHeight()
            float r4 = (float) r0
            int r0 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r0 >= 0) goto L59
            float r4 = r4 - r1
            float r4 = r4 / r6
            float r0 = r5.top
        L2f:
            float r4 = r4 - r0
        L30:
            if (r10 == 0) goto L57
            int r0 = r8.getWidth()
            float r3 = (float) r0
            int r0 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r0 >= 0) goto L48
            float r3 = r3 - r7
            float r3 = r3 / r6
            float r1 = r5.left
        L3f:
            float r3 = r3 - r1
        L40:
            android.graphics.RectF r0 = r8.mCenterRect
            r0.set(r3, r4, r2, r2)
            android.graphics.RectF r0 = r8.mCenterRect
            return r0
        L48:
            float r1 = r5.left
            int r0 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r0 <= 0) goto L50
            float r3 = -r1
            goto L40
        L50:
            float r1 = r5.right
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 >= 0) goto L57
            goto L3f
        L57:
            r3 = 0
            goto L40
        L59:
            float r1 = r5.top
            int r0 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r0 <= 0) goto L61
            float r4 = -r1
            goto L30
        L61:
            float r0 = r5.bottom
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 >= 0) goto L6f
            int r0 = r8.getHeight()
            float r4 = (float) r0
            float r0 = r5.bottom
            goto L2f
        L6f:
            r4 = 0
            goto L30
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.uikit.imageview.imagezoom.ImageViewTouchBase.getCenter(android.graphics.Matrix, boolean, boolean):android.graphics.RectF");
    }

    public void setImageDrawable(final Drawable drawable, final boolean z, final Matrix matrix, final float f) {
        if (getWidth() <= 0) {
            this.mOnLayoutRunnable = new Runnable() { // from class: com.bytedance.ies.uikit.imageview.imagezoom.ImageViewTouchBase.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    ImageViewTouchBase.this.setImageDrawable(drawable, z, matrix, f);
                }
            };
        } else {
            _setImageDrawable(drawable, z, matrix, f);
        }
    }

    public void setImageBitmap(Bitmap bitmap, boolean z, Matrix matrix, float f) {
        if (bitmap != null) {
            setImageDrawable(new FastBitmapDrawable(bitmap), z, matrix, f);
        } else {
            setImageDrawable(null, z, matrix, f);
        }
    }

    public void zoomTo(float f, float f2, float f3, final float f4) {
        if (f > getMaxZoom()) {
            f = getMaxZoom();
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final float scale = getScale();
        final float f5 = f - scale;
        Matrix matrix = new Matrix(this.mSuppMatrix);
        matrix.postScale(f, f, f2, f3);
        RectF center = getCenter(matrix, true, true);
        final float f6 = f2 + (center.left * f);
        final float f7 = f3 + (center.top * f);
        this.mHandler.post(new Runnable() { // from class: com.bytedance.ies.uikit.imageview.imagezoom.ImageViewTouchBase.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                float fMin = Math.min(f4, System.currentTimeMillis() - jCurrentTimeMillis);
                ImageViewTouchBase.this.zoomTo(scale + ((float) ImageViewTouchBase.this.mEasing.easeInOut(fMin, 0.0d, f5, f4)), f6, f7);
                if (fMin < f4) {
                    ImageViewTouchBase.this.mHandler.post(this);
                    return;
                }
                ImageViewTouchBase imageViewTouchBase = ImageViewTouchBase.this;
                if (imageViewTouchBase.mIsAnimationFinished) {
                    imageViewTouchBase.mIsAnimationFinished = false;
                    return;
                }
                imageViewTouchBase.mIsAnimationFinished = true;
                imageViewTouchBase.onZoomAnimationCompleted(imageViewTouchBase.getScale());
                ImageViewTouchBase.this.center(true, true);
            }
        });
    }

    public void _setImageDrawable(Drawable drawable, boolean z, Matrix matrix, float f) {
        if (drawable != null) {
            if (this.mFitToWidth) {
                float[] fArr = new float[1];
                getProperBaseMatrix3(drawable, this.mBaseMatrix, fArr);
                setMinZoom(fArr[0]);
            } else if (this.mFitToScreen) {
                getProperBaseMatrix2(drawable, this.mBaseMatrix);
                setMinZoom(getScale(this.mBaseMatrix));
            } else {
                getProperBaseMatrix(drawable, this.mBaseMatrix);
                setMinZoom(getMinZoom());
            }
            super.setImageDrawable(drawable);
        } else {
            this.mBaseMatrix.reset();
            super.setImageDrawable(null);
        }
        if (z) {
            this.mSuppMatrix.reset();
            if (matrix != null) {
                this.mSuppMatrix = new Matrix(matrix);
            }
        }
        setImageMatrix(getImageViewMatrix());
        if (f < 1.0f) {
            this.mMaxZoom = maxZoom();
        } else {
            this.mMaxZoom = f;
        }
        onBitmapChanged(drawable);
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.mThisWidth = i3 - i;
        this.mThisHeight = i4 - i2;
        Runnable runnable = this.mOnLayoutRunnable;
        if (runnable != null) {
            this.mOnLayoutRunnable = null;
            runnable.run();
        }
        if (getDrawable() != null) {
            float minZoom = 1.0f;
            if (this.mFitToWidth) {
                float[] fArr = new float[1];
                getProperBaseMatrix3(getDrawable(), this.mBaseMatrix, fArr);
                setMinZoom(fArr[0]);
            } else if (this.mFitToScreen) {
                getProperBaseMatrix2(getDrawable(), this.mBaseMatrix);
                setMinZoom(1.0f);
                minZoom = getMinZoom();
            } else {
                getProperBaseMatrix(getDrawable(), this.mBaseMatrix);
                setMinZoom(getMinZoom());
                minZoom = getMinZoom();
            }
            setImageMatrix(getImageViewMatrix());
            zoomTo(minZoom);
        }
    }
}
