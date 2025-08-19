package com.bytedance.ies.uikit.imageview;

import X.C0XNL;
import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import defpackage.v2;

/* loaded from: classes12.dex */
public class NumberDotImageView extends ImageView {
    public Context mContext;
    public int mCurrentPosition;
    public int mDotRadius;
    public int mMaxNumber;
    public Paint mSelectPaint;
    public int mSelfHeight;
    public int mSpace;
    public Paint mUnSelectPaint;
    public int mUnSelectedDotRadius;

    public void com_bytedance_ies_uikit_imageview_NumberDotImageView__onDetachedFromWindow$___twin___() {
        super.onDetachedFromWindow();
    }

    public boolean com_bytedance_ies_uikit_imageview_NumberDotImageView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        com_bytedance_ies_uikit_imageview_NumberDotImageView_com_ss_android_ugc_aweme_lancet_ImageStopLossLanect_imageViewOnDetachedFromWindow(this);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_ies_uikit_imageview_NumberDotImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    private void refreshWidthHeight() {
        int i = (this.mDotRadius * 2) + 4;
        this.mSelfHeight = i;
        setMaxHeight(i);
        setMinimumHeight(this.mSelfHeight);
    }

    private void init() {
        this.mSpace = (int) UIUtils.dip2Px(this.mContext, 5.0f);
        this.mDotRadius = (int) UIUtils.dip2Px(this.mContext, 8.0f);
        this.mUnSelectedDotRadius = (int) UIUtils.dip2Px(this.mContext, 3.0f);
        refreshWidthHeight();
        Paint paint = new Paint();
        this.mUnSelectPaint = paint;
        paint.setAntiAlias(true);
        this.mUnSelectPaint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.white));
        this.mUnSelectPaint.setAlpha(125);
        Paint paint2 = new Paint();
        this.mSelectPaint = paint2;
        paint2.reset();
        this.mSelectPaint.setAntiAlias(true);
        this.mSelectPaint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.black));
        this.mSelectPaint.setAlpha(255);
        invalidate();
    }

    public static void com_bytedance_ies_uikit_imageview_NumberDotImageView_com_ss_android_ugc_aweme_lancet_ImageStopLossLanect_imageViewOnDetachedFromWindow(NumberDotImageView numberDotImageView) {
        numberDotImageView.com_bytedance_ies_uikit_imageview_NumberDotImageView__onDetachedFromWindow$___twin___();
        ImageStopLossLanect.clearImage(numberDotImageView);
    }

    public NumberDotImageView(Context context) {
        super(context);
        this.mContext = context;
        init();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        int i;
        super.onDraw(canvas);
        int i2 = 0;
        while (true) {
            int i3 = this.mMaxNumber;
            if (i2 < i3) {
                int i4 = this.mDotRadius;
                int i5 = i3 * 2 * i4;
                if (i3 - 1 >= 0) {
                    i = i3 - 1;
                } else {
                    i = 0;
                }
                int i6 = this.mSpace;
                int width = ((getWidth() / 2) - ((i5 + (i * i6)) / 2)) + (((i4 * 2) + i6) * i2) + i4;
                int i7 = this.mDotRadius + 2;
                if (i2 == this.mCurrentPosition) {
                    this.mSelectPaint.reset();
                    this.mSelectPaint.setColor(-1);
                    this.mSelectPaint.setAlpha(255);
                    this.mSelectPaint.setAntiAlias(true);
                    this.mSelectPaint.setStyle(Paint.Style.STROKE);
                    this.mSelectPaint.setStrokeWidth(2.0f);
                    canvas.drawCircle(width, i7, this.mDotRadius, this.mSelectPaint);
                    this.mSelectPaint.reset();
                    this.mSelectPaint.setColor(-1);
                    this.mSelectPaint.setAlpha(255);
                    this.mSelectPaint.setAntiAlias(true);
                    this.mSelectPaint.setTextSize(this.mDotRadius * 2);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(i2 + 1);
                    sb.append("");
                    String strRelease = StringBuilderCache.release(sb);
                    int i8 = this.mDotRadius;
                    canvas.drawText(strRelease, width - (i8 / 2), i7 + ((i8 * 2) / 3), this.mSelectPaint);
                } else {
                    this.mUnSelectPaint.reset();
                    this.mUnSelectPaint.setColor(-1);
                    this.mUnSelectPaint.setAlpha(CameraPositionSearchWaitTime.DEFAULT);
                    this.mSelectPaint.setAntiAlias(true);
                    canvas.drawCircle(width, i7, this.mUnSelectedDotRadius, this.mUnSelectPaint);
                }
                i2++;
            } else {
                return;
            }
        }
    }

    public void refresh(int i, int i2) {
        if (i2 >= i) {
            return;
        }
        this.mMaxNumber = i;
        this.mCurrentPosition = i2;
        refreshWidthHeight();
        invalidate();
    }

    public NumberDotImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mContext = context;
        init();
    }

    public static boolean com_bytedance_ies_uikit_imageview_NumberDotImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(NumberDotImageView numberDotImageView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(numberDotImageView.com_bytedance_ies_uikit_imageview_NumberDotImageView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, numberDotImageView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.uik.imageview.NumberDotImageView", "com_bytedance_ies_uikit_imageview_NumberDotImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public NumberDotImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mContext = context;
        init();
    }
}
