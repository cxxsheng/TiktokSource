package com.ss.android.downloadlib.guide.install;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ImageView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;

/* loaded from: classes12.dex */
public class ClipImageView extends ImageView {
    public boolean mClip;
    public Paint mPaint;
    public Path mPath;
    public float[] mRadius;
    public RectF mRectF;

    public void com_ss_android_downloadlib_guide_install_ClipImageView__onDetachedFromWindow$___twin___() {
        super.onDetachedFromWindow();
    }

    public boolean com_ss_android_downloadlib_guide_install_ClipImageView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        com_ss_android_downloadlib_guide_install_ClipImageView_com_ss_android_ugc_aweme_lancet_ImageStopLossLanect_imageViewOnDetachedFromWindow(this);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_ss_android_downloadlib_guide_install_ClipImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public boolean isClip() {
        return this.mClip;
    }

    public void setClip(boolean z) {
        this.mClip = z;
    }

    public static void com_ss_android_downloadlib_guide_install_ClipImageView_com_ss_android_ugc_aweme_lancet_ImageStopLossLanect_imageViewOnDetachedFromWindow(ClipImageView clipImageView) {
        clipImageView.com_ss_android_downloadlib_guide_install_ClipImageView__onDetachedFromWindow$___twin___();
        ImageStopLossLanect.clearImage(clipImageView);
    }

    public void init(Context context) {
        this.mPath = new Path();
        this.mRectF = new RectF();
    }

    public void setRadius(float[] fArr) {
        if (fArr != null && fArr.length == 8) {
            this.mRadius = fArr;
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        Paint paint = new Paint(1);
        this.mPaint = paint;
        paint.setStyle(Paint.Style.FILL);
        this.mPaint.setColor(i);
    }

    public ClipImageView(Context context) {
        super(context);
        this.mClip = true;
        init(context);
    }

    public void setRoundRadius(int i) {
        if (i > 0) {
            float f = i;
            setRadius(new float[]{f, f, f, f, f, f, f, f});
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        if (this.mClip) {
            this.mPath.reset();
            this.mRectF.set(0.0f, 0.0f, getWidth(), getHeight());
            float[] fArr = this.mRadius;
            if (fArr != null) {
                this.mPath.addRoundRect(this.mRectF, fArr, Path.Direction.CW);
            }
            canvas.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
            canvas.clipPath(this.mPath);
            Paint paint = this.mPaint;
            if (paint != null) {
                canvas.drawPath(this.mPath, paint);
            }
        }
        super.onDraw(canvas);
    }

    public ClipImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mClip = true;
        init(context);
    }

    public static boolean com_ss_android_downloadlib_guide_install_ClipImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(ClipImageView clipImageView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(clipImageView.com_ss_android_downloadlib_guide_install_ClipImageView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, clipImageView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.gu.ins.ClipImageView", "com_ss_android_downloadlib_guide_install_ClipImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public ClipImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mClip = true;
        init(context);
    }
}
