package com.ss.android.excitingvideo.sdk;

import X.C0XNL;
import X.C21475618uN;
import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.excitingvideo.utils.FlavorUtils;
import com.ss.android.excitingvideo.utils.UIUtils;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import defpackage.v2;

/* loaded from: classes40.dex */
public class DownloadProgressView extends TextView {
    public float mAnimationProgress;
    public int mBorderColor;
    public int mDownloadingBackground;
    public Paint mDownloadingBorderPaint;
    public Path mDownloadingBorderPath;
    public int mDownloadingTextColor;
    public int mFinishBackground;
    public int mFinishTextColor;
    public Bitmap mFlashBitmap;
    public int mIdleBackground;
    public int mIdleTextColor;
    public boolean mIsAnimating;
    public boolean mIsDyStyle;
    public volatile float mProgress;
    public int mRadius;
    public int mReachedColor;
    public Paint mReachedPaint;
    public Path mReachedPath;
    public RectF mRectF;
    public Path mRoundedRectPath;
    public volatile Status mStatus;
    public int mUnreachedColor;
    public Paint mUnreachedPaint;
    public Path mUnreachedPath;

    public enum Status {
        IDLE,
        DOWNLOADING,
        PAUSE,
        FINISH
    }

    public boolean com_ss_android_excitingvideo_sdk_DownloadProgressView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_ss_android_excitingvideo_sdk_DownloadProgressView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public float getProgress() {
        return this.mProgress;
    }

    public Status getStatus() {
        return this.mStatus;
    }

    private void recycleBitmap() {
        Bitmap bitmap = this.mFlashBitmap;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.mFlashBitmap.recycle();
        }
        this.mFlashBitmap = null;
    }

    private void safeInvalidate() {
        if (ThreadMethodProxy.currentThread() == ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            invalidate();
        } else {
            postInvalidate();
        }
    }

    public void refreshTheme() throws Resources.NotFoundException {
        Drawable drawable;
        this.mReachedPaint.setColor(this.mReachedColor);
        this.mUnreachedPaint.setColor(this.mUnreachedColor);
        int i = C21475618uN.LIZ[this.mStatus.ordinal()];
        if (i != 1) {
            if (i != 2 && i != 3) {
                if (i == 4) {
                    setBackgroundDrawable(getResources().getDrawable(this.mFinishBackground));
                    setTextColor(this.mFinishTextColor);
                }
            } else {
                if (this.mDownloadingBackground != 0) {
                    drawable = getResources().getDrawable(this.mDownloadingBackground);
                } else {
                    drawable = null;
                }
                setBackgroundDrawable(drawable);
                setTextColor(this.mDownloadingTextColor);
            }
        } else {
            setBackgroundDrawable(getResources().getDrawable(this.mIdleBackground));
            setTextColor(this.mIdleTextColor);
        }
        invalidate();
    }

    public void setBorderColor(int i) {
        this.mBorderColor = i;
        this.mDownloadingBorderPaint.setColor(i);
    }

    public void setRadius(int i) {
        this.mRadius = i;
        safeInvalidate();
    }

    public void setReachedColor(int i) {
        this.mReachedColor = i;
        this.mReachedPaint.setColor(i);
    }

    public void setUnreachedColor(int i) {
        this.mUnreachedColor = i;
        this.mUnreachedPaint.setColor(i);
    }

    public void setFinishTextColor(int i) {
        this.mFinishTextColor = i;
        if (this.mStatus == Status.FINISH) {
            setTextColor(i);
        }
    }

    public void setIdleTextColor(int i) {
        this.mIdleTextColor = i;
        if (this.mStatus == Status.IDLE) {
            setTextColor(i);
        }
    }

    public void setDownloadingTextColor(int i) {
        this.mDownloadingTextColor = i;
        if (this.mStatus == Status.DOWNLOADING || this.mStatus == Status.PAUSE) {
            setTextColor(i);
        }
    }

    public void setFinishBackroundRes(int i) {
        this.mFinishBackground = i;
        if (this.mStatus == Status.FINISH) {
            setBackgroundDrawable(getResources().getDrawable(i));
        }
    }

    public void setIdleBackroundRes(int i) {
        this.mIdleBackground = i;
        if (this.mStatus == Status.IDLE) {
            setBackgroundDrawable(getResources().getDrawable(i));
        }
    }

    public void setProgressFloat(float f) {
        if (this.mStatus == Status.DOWNLOADING || this.mStatus == Status.PAUSE) {
            this.mProgress = f;
            safeInvalidate();
        }
    }

    public void setProgressInt(int i) {
        if (this.mStatus == Status.DOWNLOADING || this.mStatus == Status.PAUSE) {
            this.mProgress = i / 100.0f;
            safeInvalidate();
        }
    }

    public DownloadProgressView(Context context) {
        super(context, null, R.attr.borderlessButtonStyle);
        this.mReachedPath = new Path();
        this.mUnreachedPath = new Path();
        this.mRoundedRectPath = new Path();
        this.mDownloadingBorderPath = new Path();
        this.mRectF = new RectF();
        this.mStatus = Status.IDLE;
        this.mIsDyStyle = FlavorUtils.isAweme();
        init(context);
    }

    public void setStatus(Status status) {
        Drawable drawable;
        int i = C21475618uN.LIZ[status.ordinal()];
        if (i != 1) {
            if (i != 2 && i != 3) {
                if (i == 4) {
                    setBackgroundDrawable(getResources().getDrawable(this.mFinishBackground));
                    setTextColor(this.mFinishTextColor);
                    this.mProgress = 1.0f;
                }
            } else {
                if (this.mDownloadingBackground != 0) {
                    drawable = getResources().getDrawable(this.mDownloadingBackground);
                } else {
                    drawable = null;
                }
                setBackgroundDrawable(drawable);
                setTextColor(this.mDownloadingTextColor);
                if (this.mStatus != Status.DOWNLOADING || this.mStatus != Status.PAUSE) {
                    this.mProgress = 0.0f;
                }
            }
        } else {
            setBackgroundDrawable(getResources().getDrawable(this.mIdleBackground));
            setTextColor(this.mIdleTextColor);
            this.mProgress = 0.0f;
        }
        this.mStatus = status;
    }

    private void init(Context context) {
        String str;
        this.mIdleBackground = com.ss.android.ugc.aweme.R.drawable.__res_0x7f081a98;
        this.mFinishBackground = com.ss.android.ugc.aweme.R.drawable.__res_0x7f081a98;
        if (this.mIsDyStyle) {
            str = "#fe2c55";
        } else {
            str = "#F04142";
        }
        this.mReachedColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
        this.mUnreachedColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26161823");
        this.mBorderColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#33ffffff");
        this.mIdleTextColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ffffffff");
        this.mDownloadingTextColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ffffffff");
        this.mFinishTextColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ffffffff");
        this.mRadius = (int) UIUtils.dip2Px(context, 4.0f);
        setMaxLines(1);
        setGravity(17);
        setTextColor(this.mIdleTextColor);
        setBackgroundDrawable(getResources().getDrawable(this.mIdleBackground));
        Paint paint = new Paint(5);
        this.mReachedPaint = paint;
        paint.setColor(this.mReachedColor);
        this.mReachedPaint.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint(5);
        this.mUnreachedPaint = paint2;
        paint2.setColor(this.mUnreachedColor);
        this.mUnreachedPaint.setStyle(Paint.Style.FILL);
        Paint paint3 = new Paint(7);
        this.mDownloadingBorderPaint = paint3;
        paint3.setColor(this.mBorderColor);
        this.mDownloadingBorderPaint.setStrokeWidth(UIUtils.dip2Px(getContext(), 1.0f) / 2.0f);
        this.mDownloadingBorderPaint.setStyle(Paint.Style.STROKE);
        this.mDownloadingBorderPaint.setAntiAlias(true);
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        if (this.mStatus == Status.DOWNLOADING || this.mStatus == Status.PAUSE) {
            int width = (int) (getWidth() * this.mProgress);
            this.mUnreachedPath.reset();
            this.mReachedPath.reset();
            this.mDownloadingBorderPath.reset();
            this.mDownloadingBorderPath.moveTo(this.mRadius, 0.0f);
            this.mDownloadingBorderPath.lineTo(getWidth() - this.mRadius, 0.0f);
            this.mRectF.set(getWidth() - (this.mRadius * 2), 0.0f, getWidth(), this.mRadius * 2);
            this.mDownloadingBorderPath.arcTo(this.mRectF, 270.0f, 90.0f, false);
            this.mDownloadingBorderPath.lineTo(getWidth(), getHeight() - this.mRadius);
            this.mRectF.set(getWidth() - (this.mRadius * 2), getHeight() - (this.mRadius * 2), getWidth(), getHeight());
            this.mDownloadingBorderPath.arcTo(this.mRectF, 0.0f, 90.0f, false);
            this.mDownloadingBorderPath.lineTo(this.mRadius, getHeight());
            RectF rectF = this.mRectF;
            int height = getHeight();
            int i = this.mRadius;
            rectF.set(0.0f, height - (i * 2), i * 2, getHeight());
            this.mDownloadingBorderPath.arcTo(this.mRectF, 90.0f, 90.0f, false);
            this.mDownloadingBorderPath.lineTo(0.0f, this.mRadius);
            RectF rectF2 = this.mRectF;
            int i2 = this.mRadius;
            rectF2.set(0.0f, 0.0f, i2 * 2, i2 * 2);
            this.mDownloadingBorderPath.arcTo(this.mRectF, 180.0f, 90.0f, false);
            if (width >= this.mRadius && width <= getWidth() - this.mRadius) {
                float f = width;
                this.mReachedPath.moveTo(f, getHeight());
                this.mReachedPath.lineTo(this.mRadius, getHeight());
                RectF rectF3 = this.mRectF;
                int height2 = getHeight();
                int i3 = this.mRadius;
                rectF3.set(0.0f, height2 - (i3 * 2), i3 * 2, getHeight());
                this.mReachedPath.arcTo(this.mRectF, 90.0f, 90.0f, false);
                this.mReachedPath.lineTo(0.0f, this.mRadius);
                RectF rectF4 = this.mRectF;
                int i4 = this.mRadius;
                rectF4.set(0.0f, 0.0f, i4 * 2, i4 * 2);
                this.mReachedPath.arcTo(this.mRectF, 180.0f, 90.0f, false);
                this.mReachedPath.lineTo(f, 0.0f);
                this.mUnreachedPath.moveTo(f, 0.0f);
                this.mUnreachedPath.lineTo(getWidth() - this.mRadius, 0.0f);
                this.mRectF.set(getWidth() - (this.mRadius * 2), 0.0f, getWidth(), this.mRadius * 2);
                this.mUnreachedPath.arcTo(this.mRectF, 270.0f, 90.0f, false);
                this.mUnreachedPath.lineTo(getWidth(), getHeight() - this.mRadius);
                this.mRectF.set(getWidth() - (this.mRadius * 2), getHeight() - (this.mRadius * 2), getWidth(), getHeight());
                this.mUnreachedPath.arcTo(this.mRectF, 0.0f, 90.0f, false);
                this.mUnreachedPath.lineTo(f, getHeight());
            } else {
                if (width < this.mRadius) {
                    float fAcos = (float) ((Math.acos((r3 - width) / r3) * 180.0d) / 3.141592653589793d);
                    RectF rectF5 = this.mRectF;
                    int height3 = getHeight();
                    int i5 = this.mRadius;
                    rectF5.set(0.0f, height3 - (i5 * 2), i5 * 2, getHeight());
                    this.mReachedPath.addArc(this.mRectF, 180.0f - fAcos, fAcos);
                    this.mReachedPath.lineTo(0.0f, this.mRadius);
                    RectF rectF6 = this.mRectF;
                    int i6 = this.mRadius;
                    rectF6.set(0.0f, 0.0f, i6 * 2, i6 * 2);
                    this.mReachedPath.arcTo(this.mRectF, 180.0f, fAcos, false);
                    RectF rectF7 = this.mRectF;
                    int i7 = this.mRadius;
                    rectF7.set(0.0f, 0.0f, i7 * 2, i7 * 2);
                    float f2 = 180.0f + fAcos;
                    float f3 = 90.0f - fAcos;
                    this.mUnreachedPath.addArc(this.mRectF, f2, f3);
                    this.mUnreachedPath.lineTo(getWidth() - this.mRadius, 0.0f);
                    this.mRectF.set(getWidth() - (this.mRadius * 2), 0.0f, getWidth(), this.mRadius * 2);
                    this.mUnreachedPath.arcTo(this.mRectF, 270.0f, 90.0f, false);
                    this.mUnreachedPath.lineTo(getWidth(), getHeight() - this.mRadius);
                    this.mRectF.set(getWidth() - (this.mRadius * 2), getHeight() - (this.mRadius * 2), getWidth(), getHeight());
                    this.mUnreachedPath.arcTo(this.mRectF, 0.0f, 90.0f, false);
                    this.mUnreachedPath.lineTo(this.mRadius, getHeight());
                    RectF rectF8 = this.mRectF;
                    int height4 = getHeight();
                    int i8 = this.mRadius;
                    rectF8.set(0.0f, height4 - (i8 * 2), i8 * 2, getHeight());
                    this.mUnreachedPath.arcTo(this.mRectF, 90.0f, f3, false);
                } else {
                    if (width > getWidth() - this.mRadius) {
                        float fAcos2 = (float) ((Math.acos(((r1 + width) - getWidth()) / this.mRadius) * 180.0d) / 3.141592653589793d);
                        this.mRectF.set(getWidth() - (this.mRadius * 2), getHeight() - (this.mRadius * 2), getWidth(), getHeight());
                        float f4 = 90.0f - fAcos2;
                        this.mReachedPath.addArc(this.mRectF, fAcos2, f4);
                        this.mReachedPath.lineTo(this.mRadius, getHeight());
                        RectF rectF9 = this.mRectF;
                        int height5 = getHeight();
                        int i9 = this.mRadius;
                        rectF9.set(0.0f, height5 - (i9 * 2), i9 * 2, getHeight());
                        this.mReachedPath.arcTo(this.mRectF, 90.0f, 90.0f, false);
                        this.mReachedPath.lineTo(0.0f, this.mRadius);
                        RectF rectF10 = this.mRectF;
                        int i10 = this.mRadius;
                        rectF10.set(0.0f, 0.0f, i10 * 2, i10 * 2);
                        this.mReachedPath.arcTo(this.mRectF, 180.0f, 90.0f, false);
                        this.mReachedPath.lineTo(getWidth() - this.mRadius, 0.0f);
                        this.mRectF.set(getWidth() - (this.mRadius * 2), 0.0f, getWidth(), this.mRadius * 2);
                        this.mReachedPath.arcTo(this.mRectF, -90.0f, f4, false);
                        this.mRectF.set(getWidth() - (this.mRadius * 2), 0.0f, getWidth(), this.mRadius * 2);
                        this.mUnreachedPath.addArc(this.mRectF, -fAcos2, fAcos2);
                        this.mUnreachedPath.lineTo(getWidth(), getHeight() - this.mRadius);
                        this.mRectF.set(getWidth() - (this.mRadius * 2), getHeight() - (this.mRadius * 2), getWidth(), getHeight());
                        this.mUnreachedPath.arcTo(this.mRectF, 0.0f, fAcos2, false);
                    }
                }
            }
            canvas.drawPath(this.mUnreachedPath, this.mUnreachedPaint);
            canvas.drawPath(this.mReachedPath, this.mReachedPaint);
            canvas.drawPath(this.mDownloadingBorderPath, this.mDownloadingBorderPaint);
        }
        try {
            super.onDraw(canvas);
        } catch (ArrayIndexOutOfBoundsException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.exc.sd.DownloadProgressView", "odra", "java/lang/ArrayIndexOutOfBoundsException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            setText(getText());
        }
        if (this.mFlashBitmap != null) {
            canvas.save();
            canvas.clipPath(this.mRoundedRectPath);
            float height6 = getHeight() / this.mFlashBitmap.getHeight();
            canvas.scale(height6, height6);
            canvas.drawBitmap(this.mFlashBitmap, ((-this.mFlashBitmap.getWidth()) + (this.mAnimationProgress * (getWidth() + this.mFlashBitmap.getWidth()))) / height6, 0.0f, (Paint) null);
            canvas.restore();
        }
    }

    public void resetIdleTextColorAndBackgroundRes(int i, int i2) {
        this.mIdleTextColor = i;
        this.mIdleBackground = i2;
    }

    public DownloadProgressView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mReachedPath = new Path();
        this.mUnreachedPath = new Path();
        this.mRoundedRectPath = new Path();
        this.mDownloadingBorderPath = new Path();
        this.mRectF = new RectF();
        this.mStatus = Status.IDLE;
        this.mIsDyStyle = FlavorUtils.isAweme();
        init(context);
    }

    public static boolean com_ss_android_excitingvideo_sdk_DownloadProgressView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(DownloadProgressView downloadProgressView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(downloadProgressView.com_ss_android_excitingvideo_sdk_DownloadProgressView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, downloadProgressView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.exc.sd.DownloadProgressView", "com_ss_android_excitingvideo_sdk_DownloadProgressView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != 0 && i2 != 0) {
            this.mRoundedRectPath.reset();
            this.mRectF.set(0.0f, 0.0f, i, i2);
            Path path = this.mRoundedRectPath;
            RectF rectF = this.mRectF;
            int i5 = this.mRadius;
            path.addRoundRect(rectF, i5, i5, Path.Direction.CW);
        }
    }
}
