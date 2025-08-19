package com.tt.miniapp.view;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.view.animation.Transformation;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* loaded from: classes7.dex */
public class LaunchLoadingIconBorderView extends View {
    public float angle;
    public CustomAnimation animation;
    public Paint borderPaint;
    public RectF borderRect;
    public float centerX;
    public float centerY;
    public float circleRadius;
    public Paint curvePaint;
    public DisplayMetrics displayMetrics;
    public Path path;
    public float progress;

    public boolean com_tt_miniapp_view_LaunchLoadingIconBorderView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_view_LaunchLoadingIconBorderView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public void startAnimation() {
        if (this.animation == null) {
            CustomAnimation customAnimation = new CustomAnimation();
            this.animation = customAnimation;
            customAnimation.setDuration(1200L);
            customAnimation.setInterpolator(new LinearInterpolator());
            customAnimation.setRepeatCount(-1);
            customAnimation.setRepeatMode(1);
            startAnimation(customAnimation);
        }
    }

    private void init() {
        Paint paint = new Paint();
        this.borderPaint = paint;
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1618231e"));
        this.borderPaint.setStyle(Paint.Style.STROKE);
        this.borderPaint.setStrokeWidth(dpToPx(0.5f));
        Paint paint2 = new Paint();
        this.curvePaint = paint2;
        paint2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55"));
        this.curvePaint.setStyle(Paint.Style.STROKE);
        this.curvePaint.setStrokeWidth(dpToPx(3.0f));
        this.curvePaint.setStrokeCap(Paint.Cap.ROUND);
        this.progress = 0.0f;
        this.angle = 0.0f;
    }

    public class CustomAnimation extends Animation {
        public CustomAnimation() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f, Transformation transformation) {
            LaunchLoadingIconBorderView launchLoadingIconBorderView = LaunchLoadingIconBorderView.this;
            launchLoadingIconBorderView.angle = f * 360.0f;
            launchLoadingIconBorderView.invalidate();
        }
    }

    public LaunchLoadingIconBorderView(Context context) {
        super(context);
        init();
    }

    private float dpToPx(float f) {
        if (this.displayMetrics == null) {
            this.displayMetrics = getResources().getDisplayMetrics();
        }
        return TypedValue.applyDimension(1, f, this.displayMetrics);
    }

    public void setProgress(float f) {
        if (f < 0.0f) {
            this.progress = 0.0f;
        } else if (f >= 100.0f) {
            this.progress = 100.0f;
        } else {
            this.progress = f;
        }
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        CustomAnimation customAnimation;
        super.onDraw(canvas);
        Paint paint = this.borderPaint;
        if (paint != null && this.borderRect != null && this.curvePaint != null) {
            canvas.drawCircle(this.centerX, this.centerY, this.circleRadius, paint);
            Path path = this.path;
            if (path == null) {
                this.path = new Path();
            } else {
                path.reset();
            }
            this.path.addArc(this.borderRect, this.angle - 90.0f, (this.progress * 360.0f) / 100.0f);
            canvas.drawPath(this.path, this.curvePaint);
        }
        if (this.progress >= 100.0f && (customAnimation = this.animation) != null) {
            customAnimation.cancel();
        }
    }

    public LaunchLoadingIconBorderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init();
    }

    public static boolean com_tt_miniapp_view_LaunchLoadingIconBorderView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(LaunchLoadingIconBorderView launchLoadingIconBorderView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(launchLoadingIconBorderView.com_tt_miniapp_view_LaunchLoadingIconBorderView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, launchLoadingIconBorderView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.v.LaunchLoadingIconBorderView", "com_tt_miniapp_view_LaunchLoadingIconBorderView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.centerX = i / 2.0f;
        this.centerY = i2 / 2.0f;
        this.circleRadius = dpToPx(36.0f);
        float f = this.centerX;
        float f2 = this.circleRadius;
        float f3 = this.centerY;
        this.borderRect = new RectF(f - f2, f3 - f2, f + f2, f3 + f2);
    }
}
