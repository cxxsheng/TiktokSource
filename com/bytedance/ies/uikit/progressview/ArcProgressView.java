package com.bytedance.ies.uikit.progressview;

import X.C0XNL;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes12.dex */
public class ArcProgressView extends View {
    public int mBackgroud;
    public RectF mBigOval;
    public Paint mPaint;
    public int mProgress;
    public int mRadius;
    public int mSweepingColor;
    public Paint mSweepingPaint;

    public boolean com_bytedance_ies_uikit_progressview_ArcProgressView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_ies_uikit_progressview_ArcProgressView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    private void init() {
        Paint paint = new Paint();
        this.mPaint = paint;
        paint.setColor(this.mBackgroud);
        this.mPaint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.mSweepingPaint = paint2;
        paint2.setColor(this.mSweepingColor);
        this.mPaint.setAntiAlias(true);
        this.mBigOval = new RectF();
    }

    public void setProgress(int i) {
        if (i >= 0 && i <= 100) {
            this.mProgress = i;
            invalidate();
        }
    }

    public ArcProgressView(Context context) throws Resources.NotFoundException {
        super(context);
        this.mRadius = 50;
        Resources resources = context.getResources();
        this.mBackgroud = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f06038c);
        this.mSweepingColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f06038d);
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.__res_0x7f070122);
        this.mRadius = dimensionPixelSize;
        if (dimensionPixelSize < 50) {
            this.mRadius = 50;
        }
        init();
    }

    private int measureHeight(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode != 1073741824) {
            int paddingTop = (this.mRadius * 2) + getPaddingTop() + getPaddingBottom();
            if (mode == Integer.MIN_VALUE) {
                return Math.min(paddingTop, size);
            }
            return paddingTop;
        }
        return size;
    }

    private int measureWidth(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode != 1073741824) {
            int paddingTop = (this.mRadius * 2) + getPaddingTop() + getPaddingBottom();
            if (mode == Integer.MIN_VALUE) {
                return Math.min(paddingTop, size);
            }
            return paddingTop;
        }
        return size;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawCircle(getWidth() / 2, getHeight() / 2, this.mRadius, this.mPaint);
        int i = (int) ((this.mProgress / 100.0d) * 360.0d);
        int width = getWidth() - (this.mRadius * 2);
        this.mBigOval.set(width / 2, (getHeight() - (this.mRadius * 2)) / 2, r1 + (r7 * 2), r3 + (r7 * 2));
        if (i > 360) {
            i -= 360;
        }
        canvas.drawArc(this.mBigOval, 0, i, true, this.mSweepingPaint);
    }

    public ArcProgressView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        setMeasuredDimension(measureWidth(i), measureHeight(i2));
    }

    public static boolean com_bytedance_ies_uikit_progressview_ArcProgressView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(ArcProgressView arcProgressView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(arcProgressView.com_bytedance_ies_uikit_progressview_ArcProgressView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, arcProgressView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.uik.progressview.ArcProgressView", "com_bytedance_ies_uikit_progressview_ArcProgressView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public ArcProgressView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mRadius = 50;
        Resources resources = context.getResources();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040180, R.attr.__res_0x7f04093b, R.attr.__res_0x7f040d2b}, i, 0);
        this.mBackgroud = typedArrayObtainStyledAttributes.getColor(0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f06038c));
        this.mSweepingColor = typedArrayObtainStyledAttributes.getColor(2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f06038d));
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, resources.getDimensionPixelSize(R.dimen.__res_0x7f070122));
        this.mRadius = dimensionPixelSize;
        if (dimensionPixelSize < 50) {
            this.mRadius = 50;
        }
        typedArrayObtainStyledAttributes.recycle();
        init();
    }
}
