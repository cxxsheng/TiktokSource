package com.bytedance.minigame.merge.appbase.ui.image;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatImageView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;

/* loaded from: classes14.dex */
public class RoundedImageView extends AppCompatImageView {
    public boolean isCircle;
    public int mBorderColor;
    public float[] mBorderRad;
    public RectF mBorderRectF;
    public int mBorderWidth;
    public int mBottomLeftRadius;
    public int mBottomRightRadius;
    public int mHeight;
    public Paint mPaint;
    public Path mPath;
    public float[] mSrcRad;
    public RectF mSrcRectF;
    public int mTopLeftRadius;
    public int mTopRightRadius;
    public int mWidth;

    public void com_bytedance_minigame_merge_appbase_ui_image_RoundedImageView__onDetachedFromWindow$___twin___() {
        super.onDetachedFromWindow();
    }

    public boolean com_bytedance_minigame_merge_appbase_ui_image_RoundedImageView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        com_bytedance_minigame_merge_appbase_ui_image_RoundedImageView_com_ss_android_ugc_aweme_lancet_ImageStopLossLanect_imageViewOnDetachedFromWindow(this);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_minigame_merge_appbase_ui_image_RoundedImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    private void init() {
        this.mSrcRectF = new RectF();
        this.mBorderRectF = new RectF();
        this.mBorderRad = new float[8];
        this.mSrcRad = new float[8];
    }

    private void calculateRadius() {
        float[] fArr = this.mBorderRad;
        int i = this.mTopLeftRadius;
        fArr[0] = i;
        fArr[1] = i;
        float[] fArr2 = this.mSrcRad;
        int i2 = this.mBorderWidth;
        fArr2[0] = i - (i2 / 2.0f);
        fArr2[1] = i - (i2 / 2.0f);
        int i3 = this.mTopRightRadius;
        fArr[2] = i3;
        fArr[3] = i3;
        fArr2[2] = i3 - (i2 / 2.0f);
        fArr2[3] = i3 - (i2 / 2.0f);
        int i4 = this.mBottomRightRadius;
        fArr[4] = i4;
        fArr[5] = i4;
        fArr2[4] = i4 - (i2 / 2.0f);
        fArr2[5] = i4 - (i2 / 2.0f);
        int i5 = this.mBottomLeftRadius;
        fArr[6] = i5;
        fArr[7] = i5;
        fArr2[6] = i5 - (i2 / 2.0f);
        fArr2[7] = i5 - (i2 / 2.0f);
    }

    public void setBorderColor(int i) {
        this.mBorderColor = i;
    }

    public void setBorderWidth(float f) {
        this.mBorderWidth = (int) f;
    }

    public void setCornerRadius(int i) {
        setCornerRadius(i, i, i, i);
    }

    public void setIsOval(boolean z) {
        this.isCircle = z;
    }

    public static void com_bytedance_minigame_merge_appbase_ui_image_RoundedImageView_com_ss_android_ugc_aweme_lancet_ImageStopLossLanect_imageViewOnDetachedFromWindow(RoundedImageView roundedImageView) {
        roundedImageView.com_bytedance_minigame_merge_appbase_ui_image_RoundedImageView__onDetachedFromWindow$___twin___();
        ImageStopLossLanect.clearImage(roundedImageView);
    }

    private void drawBorders(Canvas canvas) {
        drawRectFBorder(canvas, this.mBorderWidth, this.mBorderColor, this.mBorderRectF, this.mBorderRad);
    }

    public RoundedImageView(Context context) {
        super(context);
        this.mBorderColor = -1;
        this.mPath = new Path();
        this.mPaint = new Paint();
        init();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        canvas.saveLayer(this.mSrcRectF, null, 31);
        int i = this.mWidth;
        int i2 = this.mBorderWidth;
        int i3 = this.mHeight;
        canvas.scale(((i - (i2 * 2)) * 1.0f) / i, ((i3 - (i2 * 2)) * 1.0f) / i3, i / 2.0f, i3 / 2.0f);
        if (this.isCircle) {
            this.mPath.addCircle(this.mWidth * 0.5f, this.mHeight * 0.5f, Math.min(r1, r0) * 0.5f, Path.Direction.CCW);
        } else {
            this.mPath.addRoundRect(this.mSrcRectF, this.mSrcRad, Path.Direction.CCW);
        }
        canvas.clipPath(this.mPath);
        super.onDraw(canvas);
        canvas.restore();
        if (this.mBorderWidth > 0) {
            drawBorders(canvas);
        }
    }

    public RoundedImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mBorderColor = -1;
        this.mPath = new Path();
        this.mPaint = new Paint();
        init();
    }

    public static boolean com_bytedance_minigame_merge_appbase_ui_image_RoundedImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(RoundedImageView roundedImageView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(roundedImageView.com_bytedance_minigame_merge_appbase_ui_image_RoundedImageView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, roundedImageView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.app.ui.ima.RoundedImageView", "com_bytedance_minigame_merge_appbase_ui_image_RoundedImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private void initBorderPaint(int i, int i2) {
        this.mPath.reset();
        this.mPaint.reset();
        this.mPaint.setAntiAlias(true);
        this.mPaint.setStyle(Paint.Style.FILL);
        this.mPaint.setStrokeWidth(i);
        this.mPaint.setColor(i2);
        this.mPaint.setStyle(Paint.Style.STROKE);
    }

    public RoundedImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mBorderColor = -1;
        this.mPath = new Path();
        this.mPaint = new Paint();
        init();
    }

    public void setCornerRadius(int i, int i2, int i3, int i4) {
        this.mTopLeftRadius = i;
        this.mTopRightRadius = i2;
        this.mBottomLeftRadius = i3;
        this.mBottomRightRadius = i4;
        calculateRadius();
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.mWidth = i;
        this.mHeight = i2;
        float f = i;
        float f2 = i2;
        this.mSrcRectF.set(0.0f, 0.0f, f, f2);
        RectF rectF = this.mBorderRectF;
        int i5 = this.mBorderWidth;
        rectF.set(i5 / 2.0f, i5 / 2.0f, f - (i5 / 2.0f), f2 - (i5 / 2.0f));
        calculateRadius();
    }

    private void drawRectFBorder(Canvas canvas, int i, int i2, RectF rectF, float[] fArr) {
        initBorderPaint(i, i2);
        if (this.isCircle) {
            this.mPath.addCircle(this.mWidth * 0.5f, this.mHeight * 0.5f, (Math.min(r1, r0) - this.mBorderWidth) * 0.5f, Path.Direction.CCW);
        } else {
            this.mPath.addRoundRect(rectF, fArr, Path.Direction.CCW);
        }
        canvas.drawPath(this.mPath, this.mPaint);
    }
}
