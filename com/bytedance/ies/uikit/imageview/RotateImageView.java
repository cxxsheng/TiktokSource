package com.bytedance.ies.uikit.imageview;

import X.C0XNL;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;

/* loaded from: classes12.dex */
public class RotateImageView extends ImageView {
    public int mBitmapHeight;
    public int mBitmapWidth;
    public int mDegree;
    public Bitmap mOriginBitmap;
    public float mScale;
    public int mViewHeight;
    public int mViewWidth;

    public void com_bytedance_ies_uikit_imageview_RotateImageView__onDetachedFromWindow$___twin___() {
        super.onDetachedFromWindow();
    }

    public boolean com_bytedance_ies_uikit_imageview_RotateImageView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        com_bytedance_ies_uikit_imageview_RotateImageView_com_ss_android_ugc_aweme_lancet_ImageStopLossLanect_imageViewOnDetachedFromWindow(this);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_ies_uikit_imageview_RotateImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public Rect getRotateImageRect() {
        Rect rect = new Rect();
        float scale = getScale();
        this.mScale = scale;
        int i = this.mBitmapWidth;
        int i2 = (int) (i * scale);
        int i3 = this.mBitmapHeight;
        int i4 = (int) (i3 * scale);
        int i5 = this.mDegree;
        if (i5 == 90 || i5 == 270) {
            i2 = (int) (i3 * scale);
            i4 = (int) (i * scale);
        }
        int i6 = this.mViewWidth;
        rect.left = (i6 - i2) / 2;
        int i7 = this.mViewHeight;
        rect.top = (i7 - i4) / 2;
        rect.right = (i6 + i2) / 2;
        rect.bottom = (i7 + i4) / 2;
        return rect;
    }

    public float getScale() {
        float f;
        int i = this.mBitmapWidth;
        int i2 = this.mBitmapHeight;
        int i3 = this.mDegree;
        if (i3 == 90 || i3 == 270) {
            i2 = i;
            i = i2;
        }
        int i4 = this.mViewWidth;
        float f2 = 1.0f;
        if (i > i4) {
            f = (i4 * 1.0f) / i;
        } else {
            f = 1.0f;
        }
        int i5 = this.mViewHeight;
        if (i2 > i5) {
            f2 = (i5 * 1.0f) / i2;
        }
        if (f > f2) {
            return f2;
        }
        return f;
    }

    private void onRotateBitmap() {
        if (this.mViewWidth * this.mViewHeight * this.mBitmapHeight * this.mBitmapWidth == 0) {
            return;
        }
        Matrix matrix = new Matrix();
        float scale = getScale();
        this.mScale = scale;
        matrix.postScale(scale, scale);
        float f = this.mBitmapWidth;
        float f2 = this.mScale;
        matrix.postTranslate((this.mViewWidth - ((int) (f * f2))) / 2.0f, (this.mViewHeight - ((int) (this.mBitmapHeight * f2))) / 2.0f);
        matrix.postRotate(this.mDegree, this.mViewWidth / 2, this.mViewHeight / 2);
        setImageMatrix(matrix);
    }

    public Bitmap getCurrentRotateBitmap() {
        Matrix matrix = new Matrix();
        float scale = getScale();
        this.mScale = scale;
        matrix.postScale(scale, scale);
        float f = this.mBitmapWidth;
        float f2 = this.mScale;
        matrix.postTranslate((this.mViewWidth - ((int) (f * f2))) / 2.0f, (this.mViewHeight - ((int) (this.mBitmapHeight * f2))) / 2.0f);
        matrix.postRotate(this.mDegree, this.mViewWidth / 2, this.mViewHeight / 2);
        Bitmap bitmap = this.mOriginBitmap;
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, 0, bitmap.getWidth(), this.mOriginBitmap.getHeight(), matrix, true);
    }

    public static void com_bytedance_ies_uikit_imageview_RotateImageView_com_ss_android_ugc_aweme_lancet_ImageStopLossLanect_imageViewOnDetachedFromWindow(RotateImageView rotateImageView) {
        rotateImageView.com_bytedance_ies_uikit_imageview_RotateImageView__onDetachedFromWindow$___twin___();
        ImageStopLossLanect.clearImage(rotateImageView);
    }

    public void rotateBitmap(int i) {
        this.mDegree = i;
        onRotateBitmap();
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        if (bitmap != null) {
            this.mBitmapWidth = bitmap.getWidth();
            this.mBitmapHeight = bitmap.getHeight();
        }
        this.mOriginBitmap = bitmap;
    }

    public RotateImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public static boolean com_bytedance_ies_uikit_imageview_RotateImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(RotateImageView rotateImageView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(rotateImageView.com_bytedance_ies_uikit_imageview_RotateImageView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, rotateImageView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.uik.imageview.RotateImageView", "com_bytedance_ies_uikit_imageview_RotateImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.mViewWidth = i3 - i;
        this.mViewHeight = i4 - i2;
        onRotateBitmap();
    }
}
