package com.bytedance.ies.uikit.imageview.imagezoom;

import X.C0XNL;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewConfiguration;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;

/* loaded from: classes48.dex */
public class ImageViewTouch extends ImageViewTouchBase {
    public float mCurrentScaleFactor;
    public int mDoubleTapDirection;
    public boolean mDoubleTapEnabled;
    public OnImageViewTouchDoubleTapListener mDoubleTapListener;
    public GestureDetector mGestureDetector;
    public GestureDetector.OnGestureListener mGestureListener;
    public View.OnClickListener mListener;
    public ScaleGestureDetector mScaleDetector;
    public boolean mScaleEnabled;
    public float mScaleFactor;
    public ScaleGestureDetector.OnScaleGestureListener mScaleListener;
    public boolean mScrollEnabled;
    public boolean mSingleMode;
    public int mTouchSlop;

    public interface OnImageViewTouchDoubleTapListener {
        void onDoubleTap();
    }

    public void com_bytedance_ies_uikit_imageview_imagezoom_ImageViewTouch__onDetachedFromWindow$___twin___() {
        super.onDetachedFromWindow();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        com_bytedance_ies_uikit_imageview_imagezoom_ImageViewTouch_com_ss_android_ugc_aweme_lancet_ImageStopLossLanect_imageViewOnDetachedFromWindow(this);
    }

    @Override // com.bytedance.ies.uikit.imageview.imagezoom.ImageViewTouchBase, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_ies_uikit_imageview_imagezoom_ImageViewTouch_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public boolean getDoubleTapEnabled() {
        return this.mDoubleTapEnabled;
    }

    public GestureDetector.OnGestureListener getGestureListener() {
        return new GestureListener();
    }

    public ScaleGestureDetector.OnScaleGestureListener getScaleListener() {
        return new ScaleListener();
    }

    @Override // com.bytedance.ies.uikit.imageview.imagezoom.ImageViewTouchBase
    public void init() {
        super.init();
        this.mTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.mGestureListener = getGestureListener();
        this.mScaleListener = getScaleListener();
        this.mScaleDetector = new ScaleGestureDetector(getContext().getApplicationContext(), this.mScaleListener);
        this.mGestureDetector = new GestureDetector(getContext().getApplicationContext(), this.mGestureListener, null, true);
        this.mCurrentScaleFactor = 1.0f;
        this.mDoubleTapDirection = 1;
    }

    public void setDoubleTapEnabled(boolean z) {
        this.mDoubleTapEnabled = z;
    }

    public void setDoubleTapListener(OnImageViewTouchDoubleTapListener onImageViewTouchDoubleTapListener) {
        this.mDoubleTapListener = onImageViewTouchDoubleTapListener;
    }

    public void setMyOnClickListener(View.OnClickListener onClickListener) {
        this.mListener = onClickListener;
    }

    public void setScaleEnabled(boolean z) {
        this.mScaleEnabled = z;
    }

    public void setScrollEnabled(boolean z) {
        this.mScrollEnabled = z;
    }

    public class GestureListener extends GestureDetector.SimpleOnGestureListener {
        public GestureListener() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            if (ImageViewTouch.this.isLongClickable() && !ImageViewTouch.this.mScaleDetector.isInProgress()) {
                ImageViewTouch.this.setPressed(true);
                ImageViewTouch.this.performLongClick();
            }
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            ImageViewTouch imageViewTouch = ImageViewTouch.this;
            View.OnClickListener onClickListener = imageViewTouch.mListener;
            if (onClickListener != null && imageViewTouch.mSingleMode) {
                onClickListener.onClick(imageViewTouch);
                return true;
            }
            return super.onSingleTapConfirmed(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            ImageViewTouch imageViewTouch = ImageViewTouch.this;
            if (imageViewTouch.mDoubleTapEnabled) {
                float scale = imageViewTouch.getScale();
                ImageViewTouch imageViewTouch2 = ImageViewTouch.this;
                float fMin = Math.min(ImageViewTouch.this.getMaxZoom(), Math.max(imageViewTouch2.onDoubleTapPost(scale, imageViewTouch2.getMaxZoom()), ImageViewTouch.this.getMinZoom()));
                ImageViewTouch imageViewTouch3 = ImageViewTouch.this;
                imageViewTouch3.mCurrentScaleFactor = fMin;
                imageViewTouch3.zoomTo(fMin, motionEvent.getX(), motionEvent.getY(), 200.0f);
                ImageViewTouch.this.invalidate();
            }
            OnImageViewTouchDoubleTapListener onImageViewTouchDoubleTapListener = ImageViewTouch.this.mDoubleTapListener;
            if (onImageViewTouchDoubleTapListener != null) {
                onImageViewTouchDoubleTapListener.onDoubleTap();
            }
            return super.onDoubleTap(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            return ImageViewTouch.this.onFling(motionEvent, motionEvent2, f, f2);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            return ImageViewTouch.this.onScroll(motionEvent, motionEvent2, f, f2);
        }
    }

    public class ScaleListener extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        public ScaleListener() {
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            scaleGestureDetector.getCurrentSpan();
            scaleGestureDetector.getPreviousSpan();
            float scaleFactor = ImageViewTouch.this.mCurrentScaleFactor * scaleGestureDetector.getScaleFactor();
            ImageViewTouch imageViewTouch = ImageViewTouch.this;
            if (imageViewTouch.mScaleEnabled) {
                float fMin = Math.min(imageViewTouch.getMaxZoom(), Math.max(scaleFactor, ImageViewTouch.this.getMinZoom() - 0.1f));
                ImageViewTouch.this.zoomTo(fMin, scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
                ImageViewTouch imageViewTouch2 = ImageViewTouch.this;
                imageViewTouch2.mCurrentScaleFactor = Math.min(imageViewTouch2.getMaxZoom(), Math.max(fMin, ImageViewTouch.this.getMinZoom() - 1.0f));
                ImageViewTouch imageViewTouch3 = ImageViewTouch.this;
                imageViewTouch3.mDoubleTapDirection = 1;
                imageViewTouch3.invalidate();
                return true;
            }
            return false;
        }
    }

    public static void com_bytedance_ies_uikit_imageview_imagezoom_ImageViewTouch_com_ss_android_ugc_aweme_lancet_ImageStopLossLanect_imageViewOnDetachedFromWindow(ImageViewTouch imageViewTouch) {
        imageViewTouch.com_bytedance_ies_uikit_imageview_imagezoom_ImageViewTouch__onDetachedFromWindow$___twin___();
        ImageStopLossLanect.clearImage(imageViewTouch);
    }

    @Override // com.bytedance.ies.uikit.imageview.imagezoom.ImageViewTouchBase
    public void onZoom(float f) {
        super.onZoom(f);
        if (!this.mScaleDetector.isInProgress()) {
            this.mCurrentScaleFactor = f;
        }
    }

    @Override // com.bytedance.ies.uikit.imageview.imagezoom.ImageViewTouchBase
    public void onBitmapChanged(Drawable drawable) {
        super.onBitmapChanged(drawable);
        float[] fArr = new float[9];
        this.mSuppMatrix.getValues(fArr);
        this.mCurrentScaleFactor = fArr[0];
    }

    @Override // com.bytedance.ies.uikit.imageview.imagezoom.ImageViewTouchBase
    public void onZoomAnimationCompleted(float f) {
        super.onZoomAnimationCompleted(f);
        if (!this.mScaleDetector.isInProgress()) {
            this.mCurrentScaleFactor = f;
        }
        if (f < getMinZoom()) {
            zoomTo(getMinZoom(), 50.0f);
        }
    }

    public boolean canScroll(int i) {
        RectF bitmapRect;
        if (getDrawable() == null || (bitmapRect = getBitmapRect()) == null) {
            return false;
        }
        updateRect(bitmapRect, this.mScrollRect);
        Rect rect = new Rect();
        getGlobalVisibleRect(rect);
        float f = bitmapRect.right;
        int i2 = rect.right;
        if (f >= i2 && i < 0) {
            if (Math.abs(f - i2) <= 1.0f) {
                return false;
            }
            return true;
        }
        if (Math.abs(bitmapRect.left - this.mScrollRect.left) <= 1.0d) {
            return false;
        }
        return true;
    }

    public boolean com_bytedance_ies_uikit_imageview_imagezoom_ImageViewTouch__onTouchEvent$___twin___(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.mSingleMode = true;
        }
        if (motionEvent.getPointerCount() > 1) {
            this.mSingleMode = false;
        }
        this.mScaleDetector.onTouchEvent(motionEvent);
        if (!this.mScaleDetector.isInProgress()) {
            this.mGestureDetector.onTouchEvent(motionEvent);
        }
        if (action != 0) {
            if (action == 1 && getScale() < getMinZoom()) {
                zoomTo(getMinZoom(), 50.0f);
            }
            return true;
        }
        this.mIsAnimationFinished = false;
        return true;
    }

    public ImageViewTouch(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mDoubleTapEnabled = true;
        this.mScaleEnabled = true;
        this.mScrollEnabled = true;
        this.mSingleMode = true;
    }

    public float onDoubleTapPost(float f, float f2) {
        if (this.mDoubleTapDirection == 1) {
            float f3 = this.mScaleFactor;
            if ((2.0f * f3) + f <= f2) {
                return f + f3;
            }
            this.mDoubleTapDirection = -1;
            return f2;
        }
        this.mDoubleTapDirection = 1;
        return 1.0f;
    }

    public static boolean com_bytedance_ies_uikit_imageview_imagezoom_ImageViewTouch_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(ImageViewTouch imageViewTouch, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(imageViewTouch.com_bytedance_ies_uikit_imageview_imagezoom_ImageViewTouch__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, imageViewTouch);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.uik.imageview.imagezoom.ImageViewTouch", "com_bytedance_ies_uikit_imageview_imagezoom_ImageViewTouch_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.ies.uikit.imageview.imagezoom.ImageViewTouchBase
    public void _setImageDrawable(Drawable drawable, boolean z, Matrix matrix, float f) {
        super._setImageDrawable(drawable, z, matrix, f);
        this.mScaleFactor = getMaxZoom() / 3.0f;
    }

    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        if (!this.mScrollEnabled || motionEvent == null || motionEvent2 == null || motionEvent.getPointerCount() > 1 || motionEvent2.getPointerCount() > 1 || this.mScaleDetector.isInProgress()) {
            return false;
        }
        float scale = getScale();
        Logger.debug();
        if (scale == 1.0f && !this.mFitToWidth) {
            return false;
        }
        scrollBy(-f, -f2);
        invalidate();
        return true;
    }

    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        if (!this.mScrollEnabled) {
            return false;
        }
        Logger.debug();
        if (motionEvent.getPointerCount() > 1 || motionEvent2.getPointerCount() > 1 || this.mScaleDetector.isInProgress()) {
            return false;
        }
        float x = motionEvent2.getX() - motionEvent.getX();
        float y = motionEvent2.getY() - motionEvent.getY();
        if (Math.abs(f) <= 800.0f && Math.abs(f2) <= 800.0f) {
            return false;
        }
        scrollBy(x / 2.0f, y / 2.0f, 300.0d);
        invalidate();
        return true;
    }
}
