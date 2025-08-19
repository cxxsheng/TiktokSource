package com.sina.weibo.sdk.web.view;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import defpackage.v2;

/* loaded from: classes45.dex */
public class WbSdkProgressBar extends View {
    public boolean addStart;
    public double growTime;
    public double growTimeMax;
    public Handler handler;
    public long lastTime;
    public float length;
    public final int maxLength;
    public final int minLength;
    public int miniSize;
    public int padding;
    public Paint paint;
    public int paintWidth;
    public float progress;
    public RectF rect;
    public boolean showView;
    public float speed;
    public long stopGrowTime;
    public long stopGrowTimeMax;
    public int stopNum;

    public boolean com_sina_weibo_sdk_web_view_WbSdkProgressBar__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_sina_weibo_sdk_web_view_WbSdkProgressBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public WbSdkProgressBar(Context context) {
        this(context, null);
    }

    public void setProgressColor(int i) {
        this.paint.setColor(i);
    }

    private void calculateProgress(long j) {
        long j2 = this.stopGrowTime;
        if (j2 >= this.stopGrowTimeMax) {
            double d = this.growTime + j;
            this.growTime = d;
            double d2 = this.growTimeMax;
            if (d >= d2) {
                this.growTime = d - d2;
                this.stopGrowTime = 0L;
                this.addStart = !this.addStart;
            }
            float fCos = (((float) Math.cos(((this.growTime / d2) + 1.0d) * 3.141592653589793d)) / 2.0f) + 0.5f;
            if (!this.addStart) {
                this.length = fCos * 280;
                return;
            }
            float f = 280 * (1.0f - fCos);
            this.progress += this.length - f;
            this.length = f;
            return;
        }
        this.stopGrowTime = j2 + j;
    }

    @Override // android.view.View
    public synchronized void onDraw(Canvas canvas) {
        long jAbs = Math.abs(SystemClock.uptimeMillis() - this.lastTime) % 360;
        float f = (this.speed * jAbs) / 1000.0f;
        calculateProgress(jAbs);
        this.lastTime = SystemClock.uptimeMillis();
        float f2 = this.progress + f;
        this.progress = f2;
        if (f2 >= 360.0f) {
            this.progress = f2 - 360.0f;
        }
        canvas.drawArc(this.rect, this.progress - 90.0f, 20.0f + this.length, false, this.paint);
        if (this.showView) {
            postInvalidate();
        }
    }

    public WbSdkProgressBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private int dip2px(Context context, int i) {
        return (int) (context.getResources().getDisplayMetrics().density * i);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int i3 = this.miniSize;
        setMeasuredDimension(i3, i3);
    }

    public static boolean com_sina_weibo_sdk_web_view_WbSdkProgressBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(WbSdkProgressBar wbSdkProgressBar, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(wbSdkProgressBar.com_sina_weibo_sdk_web_view_WbSdkProgressBar__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, wbSdkProgressBar);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (i == 8) {
            this.handler.sendEmptyMessageDelayed(0, 1000L);
        } else {
            if (i != 0 || getVisibility() != 0) {
                return;
            }
            QmiHandler.removeMessages2(this.handler, 0);
            this.showView = true;
            invalidate();
        }
    }

    public WbSdkProgressBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.minLength = 20;
        this.maxLength = 300;
        this.speed = 200.0f;
        this.stopGrowTimeMax = 180L;
        this.growTimeMax = 490.0d;
        this.showView = true;
        TransmitHandler transmitHandler = new TransmitHandler() { // from class: com.sina.weibo.sdk.web.view.WbSdkProgressBar.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    com_sina_weibo_sdk_web_view_WbSdkProgressBar$1_fork_by_async_handleMessage(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public void com_sina_weibo_sdk_web_view_WbSdkProgressBar$1_fork_by_async_handleMessage(Message message) {
                super.handleMessage(message);
                if (message.what == 0) {
                    WbSdkProgressBar.this.showView = false;
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "WbSdkProgressBar_<init>_handler");
        this.handler = transmitHandler;
        this.miniSize = dip2px(context, 50);
        this.paintWidth = dip2px(context, 5);
        this.padding = dip2px(context, 3);
        Paint paint = new Paint();
        this.paint = paint;
        paint.setAntiAlias(true);
        this.paint.setColor(-48861);
        this.paint.setStyle(Paint.Style.STROKE);
        this.paint.setStrokeWidth(this.paintWidth);
        int i2 = this.padding;
        int i3 = this.miniSize;
        this.rect = new RectF(i2, i2, i3 - i2, i3 - i2);
    }
}
