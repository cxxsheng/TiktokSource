package com.tt.miniapp.titlemenu.Indicator;

import X.C0XNL;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.tt.miniapp.view.interpolator.CubicBezierInterpolator;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import t.TimonTransmit;

/* loaded from: classes30.dex */
public class CircleNavigator extends View implements IPagerNavigator {
    public List<Point> mCirclePoints;
    public int mCircleRadius;
    public int mCircleSpacing;
    public int mCurrentIndex;
    public ValueAnimator mCurrentNavigatorAnimator;
    public int mLastIndex;
    public ValueAnimator mLastNavigatorAnimator;
    public Paint mPaint;
    public int mSelectedColor;
    public int mTotalCount;
    public int mUnselectedColor;

    public boolean com_tt_miniapp_titlemenu_Indicator_CircleNavigator__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.tt.miniapp.titlemenu.Indicator.IPagerNavigator
    public void onAttachToMagicIndicator() {
    }

    @Override // com.tt.miniapp.titlemenu.Indicator.IPagerNavigator
    public void onDetachFromMagicIndicator() {
    }

    @Override // com.tt.miniapp.titlemenu.Indicator.IPagerNavigator
    public void onPageScrollStateChanged(int i) {
    }

    @Override // com.tt.miniapp.titlemenu.Indicator.IPagerNavigator
    public void onPageScrolled(int i, float f, int i2) {
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_titlemenu_Indicator_CircleNavigator_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public int getCircleCount() {
        return this.mTotalCount;
    }

    public int getCurrentIndex() {
        return this.mCurrentIndex;
    }

    public int getRadius() {
        return this.mCircleRadius;
    }

    public int getSelectedColor() {
        return this.mSelectedColor;
    }

    public int getSpacing() {
        return this.mCircleSpacing;
    }

    public int getUnselectedColor() {
        return this.mUnselectedColor;
    }

    @Override // com.tt.miniapp.titlemenu.Indicator.IPagerNavigator
    public void notifyDataSetChanged() {
        prepareCirclePoints();
        invalidate();
    }

    private void prepareCirclePoints() {
        this.mCirclePoints.clear();
        if (this.mTotalCount > 0) {
            int height = (int) ((getHeight() / 2.0f) + 0.5f);
            int i = this.mCircleRadius;
            int i2 = (i * 2) + this.mCircleSpacing;
            int paddingLeft = i + getPaddingLeft();
            for (int i3 = 0; i3 < this.mTotalCount; i3++) {
                this.mCirclePoints.add(new Point(new PointF(paddingLeft, height), this.mUnselectedColor));
                paddingLeft += i2;
            }
            this.mCirclePoints.get(this.mCurrentIndex).color = this.mSelectedColor;
        }
    }

    private void startAnimation() {
        if (this.mLastNavigatorAnimator == null) {
            ValueAnimator valueAnimatorOfArgb = ValueAnimator.ofArgb(this.mSelectedColor, this.mUnselectedColor);
            this.mLastNavigatorAnimator = valueAnimatorOfArgb;
            valueAnimatorOfArgb.setInterpolator(new CubicBezierInterpolator(0.25f, 0.1f, 0.25f, 0.1f));
            this.mLastNavigatorAnimator.setDuration(400L);
            this.mLastNavigatorAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.tt.miniapp.titlemenu.Indicator.CircleNavigator.1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                    CircleNavigator circleNavigator = CircleNavigator.this;
                    circleNavigator.mCirclePoints.get(circleNavigator.mLastIndex).color = iIntValue;
                }
            });
        }
        if (this.mCurrentNavigatorAnimator == null) {
            ValueAnimator valueAnimatorOfArgb2 = ValueAnimator.ofArgb(this.mUnselectedColor, this.mSelectedColor);
            this.mCurrentNavigatorAnimator = valueAnimatorOfArgb2;
            valueAnimatorOfArgb2.setInterpolator(new CubicBezierInterpolator(0.25d, 0.1d, 0.25d, 0.1d));
            this.mCurrentNavigatorAnimator.setDuration(400L);
            TimonTransmit.android_animation_Animator_addListener(this.mCurrentNavigatorAnimator, new AnimatorListenerAdapter() { // from class: com.tt.miniapp.titlemenu.Indicator.CircleNavigator.2
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    BdpThreadUtil.runOnUIThread(new Runnable() { // from class: com.tt.miniapp.titlemenu.Indicator.CircleNavigator.2.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            for (int i = 0; i < CircleNavigator.this.mCirclePoints.size(); i++) {
                                CircleNavigator.this.mCirclePoints.get(i).color = CircleNavigator.this.mUnselectedColor;
                            }
                            CircleNavigator circleNavigator = CircleNavigator.this;
                            Point point = circleNavigator.mCirclePoints.get(circleNavigator.mCurrentIndex);
                            CircleNavigator circleNavigator2 = CircleNavigator.this;
                            point.color = circleNavigator2.mSelectedColor;
                            circleNavigator2.invalidate();
                        }
                    });
                }
            });
            this.mCurrentNavigatorAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.tt.miniapp.titlemenu.Indicator.CircleNavigator.3
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                    CircleNavigator circleNavigator = CircleNavigator.this;
                    circleNavigator.mCirclePoints.get(circleNavigator.mCurrentIndex).color = iIntValue;
                    CircleNavigator.this.invalidate();
                }
            });
        }
        this.mLastNavigatorAnimator.start();
        this.mCurrentNavigatorAnimator.start();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        drawCircles(canvas);
    }

    @Override // com.tt.miniapp.titlemenu.Indicator.IPagerNavigator
    public void onPageSelected(int i) {
        setCurrentIndex(i);
    }

    public void setUnselectedColor(int i) {
        this.mUnselectedColor = i;
    }

    public void setSelectedColor(int i) {
        this.mSelectedColor = i;
        invalidate();
    }

    public void setCircleCount(int i) {
        this.mTotalCount = i;
        prepareCirclePoints();
        invalidate();
    }

    public void setCurrentIndex(int i) {
        this.mLastIndex = this.mCurrentIndex;
        this.mCurrentIndex = i;
        startAnimation();
    }

    public void setRadius(int i) {
        this.mCircleRadius = i;
        prepareCirclePoints();
        invalidate();
    }

    public void setSpacing(int i) {
        this.mCircleSpacing = i;
        prepareCirclePoints();
        invalidate();
    }

    public CircleNavigator(Context context) {
        super(context);
        this.mPaint = new Paint(1);
        this.mCirclePoints = new ArrayList();
        init(context);
    }

    private void drawCircles(Canvas canvas) {
        this.mPaint.setStyle(Paint.Style.FILL);
        int size = this.mCirclePoints.size();
        for (int i = 0; i < size; i++) {
            PointF pointF = this.mCirclePoints.get(i).pointF;
            this.mPaint.setColor(this.mCirclePoints.get(i).color);
            canvas.drawCircle(pointF.x, pointF.y, this.mCircleRadius, this.mPaint);
        }
    }

    private void init(Context context) {
        this.mCircleRadius = (int) UIUtils.dip2Px(context, 3.0f);
        this.mCircleSpacing = (int) UIUtils.dip2Px(context, 8.0f);
        this.mSelectedColor = ResUtils.getColor(context, R.color.__res_0x7f060e1c);
        this.mUnselectedColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1A000000");
    }

    private int measureHeight(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode != Integer.MIN_VALUE && mode != 0) {
            if (mode != 1073741824) {
                return 0;
            }
            return size;
        }
        return (this.mCircleRadius * 2) + getPaddingTop() + getPaddingBottom();
    }

    private int measureWidth(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode != Integer.MIN_VALUE && mode != 0) {
            if (mode != 1073741824) {
                return 0;
            }
            return size;
        }
        int i2 = this.mTotalCount;
        return getPaddingRight() + (this.mCircleRadius * i2 * 2) + ((i2 - 1) * this.mCircleSpacing) + getPaddingLeft();
    }

    public static class Point {
        public int color;
        public PointF pointF;

        public Point(PointF pointF, int i) {
            this.pointF = pointF;
            this.color = i;
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        setMeasuredDimension(measureWidth(i), measureHeight(i2));
    }

    public static boolean com_tt_miniapp_titlemenu_Indicator_CircleNavigator_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(CircleNavigator circleNavigator, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(circleNavigator.com_tt_miniapp_titlemenu_Indicator_CircleNavigator__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, circleNavigator);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.tit2.Indicator.CircleNavigator", "com_tt_miniapp_titlemenu_Indicator_CircleNavigator_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        prepareCirclePoints();
    }
}
