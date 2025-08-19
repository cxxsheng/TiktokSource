package com.lynx.tasm.gesture.handler;

import android.os.Handler;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.event.LynxTouchEvent;
import com.lynx.tasm.gesture.GestureArenaMember;
import com.lynx.tasm.gesture.detector.GestureDetector;
import com.lynx.tasm.utils.PixelUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* loaded from: classes46.dex */
public class LongPressGestureHandler extends BaseGestureHandler {
    public final Runnable mDelayActivateRunnable;
    public Handler mHandler;
    public boolean mIsInvokedEnd;
    public float mLastX;
    public float mLastY;
    public LynxTouchEvent mLynxTouchEvent;
    public float mMaxDistance;
    public long mMinDuration;
    public float mStartX;
    public float mStartY;

    @Override // com.lynx.tasm.gesture.handler.BaseGestureHandler
    public void onUpdate(float f, float f2, LynxTouchEvent lynxTouchEvent) {
    }

    @Override // com.lynx.tasm.gesture.handler.BaseGestureHandler
    public void reset() {
        super.reset();
        this.mIsInvokedEnd = false;
    }

    private void endLongPress() {
        Handler handler = this.mHandler;
        if (handler != null) {
            QmiHandler.removeCallbacksAndMessages2(handler, null);
            this.mHandler = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0() {
        int i = this.mStatus;
        if (i != 3 && i != 2) {
            activate();
            onStart(this.mLastX, this.mLastY, this.mLynxTouchEvent);
        }
    }

    private boolean shouldFail() {
        float fAbs = Math.abs(this.mLastX - this.mStartX);
        float fAbs2 = Math.abs(this.mLastY - this.mStartY);
        float f = this.mMaxDistance;
        if (fAbs <= f && fAbs2 <= f) {
            return false;
        }
        return true;
    }

    @Override // com.lynx.tasm.gesture.handler.BaseGestureHandler
    public void end() {
        if (this.mStatus != 4) {
            this.mStatus = 4;
            onEnd(this.mLastX, this.mLastY, this.mLynxTouchEvent);
        }
    }

    @Override // com.lynx.tasm.gesture.handler.BaseGestureHandler
    public void fail() {
        if (this.mStatus != 3) {
            this.mStatus = 3;
            onEnd(this.mLastX, this.mLastY, this.mLynxTouchEvent);
        }
    }

    private void startLongPress() {
        Handler handler = this.mHandler;
        if (handler == null) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "LongPressGestureHandler_startLongPress_mHandler");
            this.mHandler = transmitHandler;
        } else {
            QmiHandler.removeCallbacksAndMessages2(handler, null);
        }
        this.mHandler.postDelayed(this.mDelayActivateRunnable, this.mMinDuration);
    }

    @Override // com.lynx.tasm.gesture.handler.BaseGestureHandler
    public void handleConfigMap(ReadableMap readableMap) {
        if (readableMap == null) {
            return;
        }
        this.mMinDuration = readableMap.getLong("minDuration", 500L);
        this.mMaxDistance = PixelUtils.dipToPx(readableMap.getLong("maxDistance", 10L));
    }

    @Override // com.lynx.tasm.gesture.handler.BaseGestureHandler
    public void onBegin(float f, float f2, LynxTouchEvent lynxTouchEvent) {
        if (!isOnBeginEnable()) {
            return;
        }
        sendGestureEvent("onBegin", getEventParamsFromTouchEvent(lynxTouchEvent));
    }

    @Override // com.lynx.tasm.gesture.handler.BaseGestureHandler
    public void onEnd(float f, float f2, LynxTouchEvent lynxTouchEvent) {
        if (isOnEndEnable() && !this.mIsInvokedEnd) {
            this.mIsInvokedEnd = true;
            sendGestureEvent("onEnd", getEventParamsFromTouchEvent(lynxTouchEvent));
        }
    }

    @Override // com.lynx.tasm.gesture.handler.BaseGestureHandler
    public void onStart(float f, float f2, LynxTouchEvent lynxTouchEvent) {
        if (!isOnStartEnable()) {
            return;
        }
        sendGestureEvent("onStart", getEventParamsFromTouchEvent(lynxTouchEvent));
    }

    public LongPressGestureHandler(int i, LynxContext lynxContext, GestureDetector gestureDetector, GestureArenaMember gestureArenaMember) {
        super(i, lynxContext, gestureDetector, gestureArenaMember);
        this.mMinDuration = 500L;
        this.mMaxDistance = PixelUtils.dipToPx(10.0f);
        this.mHandler = null;
        this.mStartX = 0.0f;
        this.mStartY = 0.0f;
        this.mLastX = 0.0f;
        this.mLastY = 0.0f;
        this.mLynxTouchEvent = null;
        this.mIsInvokedEnd = false;
        this.mDelayActivateRunnable = new Runnable() { // from class: X.1Ehb
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$new$0();
            }
        };
        handleConfigMap(gestureDetector.getConfigMap());
    }

    @Override // com.lynx.tasm.gesture.handler.BaseGestureHandler
    public void onHandle(MotionEvent motionEvent, LynxTouchEvent lynxTouchEvent, float f, float f2) {
        this.mLynxTouchEvent = lynxTouchEvent;
        if (motionEvent == null) {
            ignore();
            return;
        }
        if (this.mStatus >= 3) {
            endLongPress();
            return;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    this.mLastX = motionEvent.getX();
                    this.mLastY = motionEvent.getY();
                    if (shouldFail()) {
                        fail();
                        endLongPress();
                        return;
                    }
                    return;
                }
                return;
            }
            endLongPress();
            fail();
            return;
        }
        this.mStartX = motionEvent.getX();
        this.mStartY = motionEvent.getY();
        this.mIsInvokedEnd = false;
        begin();
        onBegin(this.mStartX, this.mStartY, lynxTouchEvent);
        startLongPress();
    }
}
