package com.sina.weibo.sdk.web.view;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.TextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;

/* loaded from: classes12.dex */
public class LoadingBar extends TextView {
    public Handler mHander;
    public Paint mPaint;
    public int mProgress;
    public int mProgressColor;
    public Runnable mRunnable;

    public boolean com_sina_weibo_sdk_web_view_LoadingBar__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_sina_weibo_sdk_web_view_LoadingBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public void initSkin() {
        this.mProgressColor = -11693826;
    }

    private Rect getRect() {
        int left = getLeft();
        int top = getTop();
        return new Rect(0, 0, (getLeft() + (((getRight() - getLeft()) * this.mProgress) / 100)) - left, getBottom() - top);
    }

    public LoadingBar(Context context) {
        super(context);
        this.mRunnable = new Runnable() { // from class: com.sina.weibo.sdk.web.view.LoadingBar.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                LoadingBar loadingBar = LoadingBar.this;
                int i = loadingBar.mProgress + 1;
                loadingBar.mProgress = i;
                loadingBar.drawProgress(i);
            }
        };
        init(context);
    }

    private void init(Context context) {
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "LoadingBar_init_mHander");
        this.mHander = transmitHandler;
        this.mPaint = new Paint();
        initSkin();
    }

    public void drawProgress(int i) {
        if (i < 7) {
            this.mHander.postDelayed(this.mRunnable, 70L);
        } else {
            QmiHandler.removeCallbacks2(this.mHander, this.mRunnable);
            this.mProgress = i;
        }
        invalidate();
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.mPaint.setColor(this.mProgressColor);
        canvas.drawRect(getRect(), this.mPaint);
    }

    public LoadingBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mRunnable = new Runnable() { // from class: com.sina.weibo.sdk.web.view.LoadingBar.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                LoadingBar loadingBar = LoadingBar.this;
                int i = loadingBar.mProgress + 1;
                loadingBar.mProgress = i;
                loadingBar.drawProgress(i);
            }
        };
        init(context);
    }

    public static boolean com_sina_weibo_sdk_web_view_LoadingBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(LoadingBar loadingBar, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(loadingBar.com_sina_weibo_sdk_web_view_LoadingBar__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, loadingBar);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public LoadingBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mRunnable = new Runnable() { // from class: com.sina.weibo.sdk.web.view.LoadingBar.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                LoadingBar loadingBar = LoadingBar.this;
                int i2 = loadingBar.mProgress + 1;
                loadingBar.mProgress = i2;
                loadingBar.drawProgress(i2);
            }
        };
        init(context);
    }
}
