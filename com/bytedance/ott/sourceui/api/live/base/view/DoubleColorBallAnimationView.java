package com.bytedance.ott.sourceui.api.live.base.view;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ott.sourceui.api.bean.ICastLoadingView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes12.dex */
public class DoubleColorBallAnimationView extends View implements ICastLoadingView {
    public boolean autoProgress;
    public int cycleBias;
    public boolean dataReady;
    public long mAnimateStartTime;
    public boolean mAnimating;
    public final float mBaseHorizon;
    public final float mBaseP;
    public float mBaseR;
    public float mBaseX;
    public int mColor1;
    public int mColor2;
    public final long mDelay;
    public float mDistance;
    public final float mDuration;
    public final float mMaxScale;
    public final float mMinScale;
    public Paint mPaint;
    public int mSide;
    public float mSideCenter;
    public final PorterDuffXfermode mode;
    public float progress;

    private float getRealProgress(float f) {
        return ((double) f) < 0.5d ? 2.0f * f * f : ((f * 2.0f) * (2.0f - f)) - 1.0f;
    }

    public boolean com_bytedance_ott_sourceui_api_live_base_view_DoubleColorBallAnimationView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.bytedance.ott.sourceui.api.bean.ICastLoadingView
    public View getView() {
        return this;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_ott_sourceui_api_live_base_view_DoubleColorBallAnimationView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // com.bytedance.ott.sourceui.api.bean.ICastLoadingView
    public boolean isAnimating() {
        return this.mAnimating;
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        stopAnimation();
    }

    @Override // com.bytedance.ott.sourceui.api.bean.ICastLoadingView
    public void startAnimation() {
        checkData();
        this.mAnimating = true;
        this.autoProgress = true;
        postInvalidate();
    }

    @Override // com.bytedance.ott.sourceui.api.bean.ICastLoadingView
    public void stopAnimation() {
        this.mAnimating = false;
        this.dataReady = false;
        this.progress = 0.0f;
    }

    private Paint createPaint() {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setDither(true);
        paint.setStyle(Paint.Style.FILL);
        return paint;
    }

    private void checkData() {
        this.mAnimateStartTime = -1L;
        if (this.mSide <= 0) {
            setProgressBarInfo(getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070340));
        }
        int iMin = Math.min(getMeasuredHeight(), getMeasuredWidth());
        if (this.mSide > iMin && iMin > 0) {
            setProgressBarInfo(iMin);
        }
        if (this.mPaint == null) {
            this.mPaint = createPaint();
        }
        this.dataReady = true;
    }

    public void setCycleBias(int i) {
        this.cycleBias = i;
    }

    public DoubleColorBallAnimationView(Context context) {
        this(context, null);
        init(context);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 0) {
            startAnimation();
        } else {
            stopAnimation();
        }
    }

    private void init(Context context) {
        this.mColor1 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f062449);
        this.mColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f06244a);
    }

    public void setProgress(float f) {
        if (!this.dataReady) {
            checkData();
        }
        this.progress = f;
        this.mAnimating = false;
        this.autoProgress = false;
        postInvalidate();
    }

    public void setProgressBarInfo(int i) {
        if (i > 0) {
            this.mSide = i;
            this.mSideCenter = i / 2.0f;
            float f = (i >> 1) * 0.32f;
            this.mBaseR = f;
            float f2 = (i * 0.16f) + f;
            this.mBaseX = f2;
            this.mDistance = i - (f2 * 2.0f);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        float f;
        int i;
        int i2;
        super.onDraw(canvas);
        if ((isAnimating() || !this.autoProgress) && this.dataReady) {
            boolean z = false;
            if (this.autoProgress) {
                long jNanoTime = System.nanoTime() / 1000000;
                if (this.mAnimateStartTime < 0) {
                    this.mAnimateStartTime = jNanoTime;
                }
                float f2 = (jNanoTime - this.mAnimateStartTime) / 400.0f;
                this.progress = f2;
                int i3 = (int) f2;
                if (((this.cycleBias + i3) & 1) == 1) {
                    z = true;
                }
                this.progress = f2 - i3;
            }
            float realProgress = getRealProgress(this.progress);
            int i4 = this.mSide;
            int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, i4, i4, this.mPaint, 31);
            float f3 = (this.mDistance * realProgress) + this.mBaseX;
            if (realProgress < 0.5d) {
                f = realProgress * 2.0f;
            } else {
                f = 2.0f - (realProgress * 2.0f);
            }
            float f4 = this.mBaseR;
            float f5 = (0.25f * f * f4) + f4;
            Paint paint = this.mPaint;
            if (z) {
                i = this.mColor2;
            } else {
                i = this.mColor1;
            }
            paint.setColor(i);
            canvas.drawCircle(f3, this.mSideCenter, f5, this.mPaint);
            float f6 = this.mSide - f3;
            float f7 = this.mBaseR;
            float f8 = f7 - ((f * 0.375f) * f7);
            Paint paint2 = this.mPaint;
            if (z) {
                i2 = this.mColor1;
            } else {
                i2 = this.mColor2;
            }
            paint2.setColor(i2);
            this.mPaint.setXfermode(this.mode);
            canvas.drawCircle(f6, this.mSideCenter, f8, this.mPaint);
            this.mPaint.setXfermode(null);
            canvas.restoreToCount(iSaveLayer);
            postInvalidateDelayed(17L);
        }
    }

    public DoubleColorBallAnimationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        init(context);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int iMin = Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        if (this.mSide > iMin && iMin > 0) {
            setProgressBarInfo(iMin);
        }
    }

    public static boolean com_bytedance_ott_sourceui_api_live_base_view_DoubleColorBallAnimationView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(DoubleColorBallAnimationView doubleColorBallAnimationView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(doubleColorBallAnimationView.com_bytedance_ott_sourceui_api_live_base_view_DoubleColorBallAnimationView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, doubleColorBallAnimationView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ott.sou1.api.l.ba.v.DoubleColorBallAnimationView", "com_bytedance_ott_sourceui_api_live_base_view_DoubleColorBallAnimationView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public DoubleColorBallAnimationView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mMaxScale = 0.25f;
        this.mMinScale = 0.375f;
        this.mBaseHorizon = 0.16f;
        this.mBaseP = 0.32f;
        this.mDuration = 400.0f;
        this.mDelay = 17L;
        this.mode = new PorterDuffXfermode(PorterDuff.Mode.XOR);
        this.autoProgress = false;
        this.dataReady = false;
        this.cycleBias = 0;
        this.mAnimating = false;
        this.mAnimateStartTime = -1L;
        this.mSide = -1;
        init(context);
    }
}
