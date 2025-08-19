package com.bytedance.ies.uikit.progressview;

import X.C0XNL;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AnimationUtils;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes14.dex */
public class CircleProgress extends View {
    public int[] COLORS;
    public final double DEGREE;
    public ArcPoint[] mArcPoint;
    public Point mCenter;
    public long mDuration;
    public TimeInterpolator mInterpolator;
    public Paint mPaint;
    public long mPlayTime;
    public int mPointRadius;
    public boolean mStartAnim;
    public long mStartTime;
    public int mViewSize;

    public static class EaseInOutCubicInterpolator implements TimeInterpolator {
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f * 2.0f;
            if (f2 < 1.0f) {
                return 0.5f * f2 * f2 * f2;
            }
            float f3 = f2 - 2.0f;
            return (0.5f * f3 * f3 * f3) + 1.0f;
        }
    }

    public boolean com_bytedance_ies_uikit_progressview_CircleProgress__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_ies_uikit_progressview_CircleProgress_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public void stopAnim() {
        this.mStartAnim = false;
    }

    public void reset() {
        stopAnim();
        this.mPlayTime = 0L;
        postInvalidate();
    }

    private float getFactor() {
        if (this.mStartAnim) {
            this.mPlayTime = AnimationUtils.currentAnimationTimeMillis() - this.mStartTime;
        }
        return (this.mPlayTime / this.mDuration) % 5.0f;
    }

    public void startAnim() {
        this.mPlayTime %= this.mDuration;
        this.mStartTime = AnimationUtils.currentAnimationTimeMillis();
        this.mStartAnim = true;
        postInvalidate();
    }

    public void setDuration(long j) {
        this.mDuration = j;
    }

    public void setInterpolator(TimeInterpolator timeInterpolator) {
        this.mInterpolator = timeInterpolator;
    }

    public void setRadius(float f) {
        stopAnim();
        calPoints(f);
        startAnim();
    }

    private void calPoints(float f) {
        int i = (int) ((this.mViewSize / 3) * f);
        this.mPointRadius = i / 6;
        int i2 = 0;
        do {
            float f2 = i;
            double d = i2 * 0.7853981633974483d;
            this.mArcPoint[i2] = new ArcPoint((-((float) Math.sin(d))) * f2, f2 * (-((float) Math.cos(d))), this.COLORS[i2 % 3]);
            i2++;
        } while (i2 < 8);
    }

    public CircleProgress(Context context) {
        super(context);
        this.mInterpolator = new EaseInOutCubicInterpolator();
        this.DEGREE = 0.017453292519943295d;
        this.mStartAnim = false;
        this.mCenter = new Point();
        this.mDuration = 3600L;
        init(null, 0);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        canvas.save();
        Point point = this.mCenter;
        canvas.translate(point.x, point.y);
        float factor = getFactor();
        canvas.rotate(36.0f * factor);
        int i = 0;
        do {
            this.mPaint.setColor(this.mArcPoint[i].color);
            float itemFactor = getItemFactor(i, factor);
            ArcPoint arcPoint = this.mArcPoint[i];
            float f = arcPoint.x;
            float f2 = arcPoint.y;
            canvas.drawCircle(f - ((f * 2.0f) * itemFactor), f2 - ((2.0f * f2) * itemFactor), this.mPointRadius, this.mPaint);
            i++;
        } while (i < 8);
        canvas.restore();
        if (this.mStartAnim) {
            postInvalidate();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0014 A[PHI: r1
      0x0014: PHI (r1v2 float) = (r1v1 float), (r1v3 float) binds: [B:3:0x000c, B:5:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private float getItemFactor(int r3, float r4) {
        /*
            r2 = this;
            r1 = 1034483139(0x3da8f5c3, float:0.0825)
            float r0 = (float) r3
            float r0 = r0 * r1
            float r4 = r4 - r0
            r0 = 1077936128(0x40400000, float:3.0)
            float r4 = r4 * r0
            r1 = 0
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 < 0) goto L14
            r1 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 <= 0) goto L15
        L14:
            r4 = r1
        L15:
            android.animation.TimeInterpolator r0 = r2.mInterpolator
            float r0 = r0.getInterpolation(r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.uikit.progressview.CircleProgress.getItemFactor(int, float):float");
    }

    public CircleProgress(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mInterpolator = new EaseInOutCubicInterpolator();
        this.DEGREE = 0.017453292519943295d;
        this.mStartAnim = false;
        this.mCenter = new Point();
        this.mDuration = 3600L;
        init(attributeSet, 0);
    }

    public static boolean com_bytedance_ies_uikit_progressview_CircleProgress_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(CircleProgress circleProgress, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(circleProgress.com_bytedance_ies_uikit_progressview_CircleProgress__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, circleProgress);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.uik.progressview.CircleProgress", "com_bytedance_ies_uikit_progressview_CircleProgress_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) throws Resources.NotFoundException {
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.__res_0x7f070337);
        int iMin = Math.min(View.getDefaultSize(dimensionPixelSize, i), View.getDefaultSize(dimensionPixelSize, i2));
        this.mViewSize = iMin;
        setMeasuredDimension(iMin, iMin);
        Point point = this.mCenter;
        int i3 = this.mViewSize;
        point.set(i3 / 2, i3 / 2);
        calPoints(1.0f);
    }

    private void init(AttributeSet attributeSet, int i) {
        this.mArcPoint = new ArcPoint[8];
        Paint paint = new Paint();
        this.mPaint = paint;
        paint.setAntiAlias(true);
        this.mPaint.setStyle(Paint.Style.FILL);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0403cb, R.attr.__res_0x7f0403cc, R.attr.__res_0x7f0403cd}, i, 0);
        int color = typedArrayObtainStyledAttributes.getColor(0, -1759188);
        int color2 = typedArrayObtainStyledAttributes.getColor(1, -14708582);
        int color3 = typedArrayObtainStyledAttributes.getColor(2, -221678);
        typedArrayObtainStyledAttributes.recycle();
        this.COLORS = new int[]{color, color2, color3};
    }

    public static class ArcPoint {
        public int color;
        public float x;
        public float y;

        public ArcPoint(float f, float f2, int i) {
            this.x = f;
            this.y = f2;
            this.color = i;
        }
    }

    public CircleProgress(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mInterpolator = new EaseInOutCubicInterpolator();
        this.DEGREE = 0.017453292519943295d;
        this.mStartAnim = false;
        this.mCenter = new Point();
        this.mDuration = 3600L;
        init(attributeSet, i);
    }
}
