package com.lynx.tasm.gesture.handler;

import android.view.MotionEvent;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.event.LynxTouchEvent;
import com.lynx.tasm.gesture.GestureArenaMember;
import com.lynx.tasm.gesture.detector.GestureDetector;
import com.lynx.tasm.utils.PixelUtils;
import java.util.HashMap;

/* loaded from: classes46.dex */
public class PanGestureHandler extends BaseGestureHandler {
    public final HashMap<String, Object> mEventParams;
    public boolean mIsInvokedBegin;
    public boolean mIsInvokedEnd;
    public boolean mIsInvokedStart;
    public LynxTouchEvent mLastTouchEvent;
    public float mLastX;
    public float mLastY;
    public float mMinDistance;
    public float mStartX;
    public float mStartY;

    @Override // com.lynx.tasm.gesture.handler.BaseGestureHandler
    public void end() {
        super.end();
        onEnd(this.mLastX, this.mLastY, this.mLastTouchEvent);
    }

    @Override // com.lynx.tasm.gesture.handler.BaseGestureHandler
    public void fail() {
        super.fail();
        onEnd(this.mLastX, this.mLastY, this.mLastTouchEvent);
    }

    @Override // com.lynx.tasm.gesture.handler.BaseGestureHandler
    public void reset() {
        super.reset();
        this.mIsInvokedBegin = false;
        this.mIsInvokedStart = false;
        this.mIsInvokedEnd = false;
    }

    private boolean shouldActive() {
        if (this.mStatus >= 3) {
            return false;
        }
        float fAbs = Math.abs(this.mLastX - this.mStartX);
        float fAbs2 = Math.abs(this.mLastY - this.mStartY);
        float f = this.mMinDistance;
        if (fAbs <= f && fAbs2 <= f) {
            return false;
        }
        return true;
    }

    @Override // com.lynx.tasm.gesture.handler.BaseGestureHandler
    public void handleConfigMap(ReadableMap readableMap) {
        if (readableMap == null) {
            return;
        }
        this.mMinDistance = PixelUtils.dipToPx(readableMap.getLong("minDistance", 0L), 0.0f);
    }

    public HashMap<String, Object> getEventParamsInActive(LynxTouchEvent lynxTouchEvent) {
        this.mEventParams.put("scrollX", Integer.valueOf(px2dip(this.mGestureArenaMember.getMemberScrollX())));
        this.mEventParams.put("scrollY", Integer.valueOf(px2dip(this.mGestureArenaMember.getMemberScrollY())));
        this.mEventParams.put("isAtStart", Boolean.valueOf(this.mGestureArenaMember.isAtBorder(true)));
        this.mEventParams.put("isAtEnd", Boolean.valueOf(this.mGestureArenaMember.isAtBorder(false)));
        this.mEventParams.putAll(getEventParamsFromTouchEvent(lynxTouchEvent));
        return this.mEventParams;
    }

    @Override // com.lynx.tasm.gesture.handler.BaseGestureHandler
    public void onBegin(float f, float f2, LynxTouchEvent lynxTouchEvent) {
        if (isOnBeginEnable() && !this.mIsInvokedBegin) {
            this.mIsInvokedBegin = true;
            sendGestureEvent("onBegin", getEventParamsInActive(lynxTouchEvent));
        }
    }

    @Override // com.lynx.tasm.gesture.handler.BaseGestureHandler
    public void onEnd(float f, float f2, LynxTouchEvent lynxTouchEvent) {
        if (isOnEndEnable() && !this.mIsInvokedEnd && this.mIsInvokedBegin) {
            this.mIsInvokedEnd = true;
            sendGestureEvent("onEnd", getEventParamsInActive(lynxTouchEvent));
        }
    }

    @Override // com.lynx.tasm.gesture.handler.BaseGestureHandler
    public void onStart(float f, float f2, LynxTouchEvent lynxTouchEvent) {
        if (isOnStartEnable() && !this.mIsInvokedStart && this.mIsInvokedBegin) {
            this.mIsInvokedStart = true;
            sendGestureEvent("onStart", getEventParamsInActive(lynxTouchEvent));
        }
    }

    @Override // com.lynx.tasm.gesture.handler.BaseGestureHandler
    public void onUpdate(float f, float f2, LynxTouchEvent lynxTouchEvent) {
        if (!isOnUpdateEnable()) {
            return;
        }
        sendGestureEvent("onUpdate", getEventParamsInActive(lynxTouchEvent));
    }

    public PanGestureHandler(int i, LynxContext lynxContext, GestureDetector gestureDetector, GestureArenaMember gestureArenaMember) {
        super(i, lynxContext, gestureDetector, gestureArenaMember);
        this.mMinDistance = PixelUtils.dipToPx(0.0f);
        this.mStartX = 0.0f;
        this.mStartY = 0.0f;
        this.mLastX = 0.0f;
        this.mLastY = 0.0f;
        this.mIsInvokedBegin = false;
        this.mIsInvokedStart = false;
        this.mIsInvokedEnd = false;
        handleConfigMap(gestureDetector.getConfigMap());
        this.mEventParams = new HashMap<>();
    }

    @Override // com.lynx.tasm.gesture.handler.BaseGestureHandler
    public void onHandle(MotionEvent motionEvent, LynxTouchEvent lynxTouchEvent, float f, float f2) {
        this.mLastTouchEvent = lynxTouchEvent;
        if (motionEvent == null) {
            ignore();
            return;
        }
        if (this.mStatus >= 3) {
            return;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    this.mLastX = motionEvent.getX();
                    this.mLastY = motionEvent.getY();
                    if (this.mStatus == 0) {
                        begin();
                        onBegin(this.mLastX, this.mLastY, lynxTouchEvent);
                    }
                    if (shouldActive()) {
                        onStart(this.mLastX, this.mStartY, lynxTouchEvent);
                        activate();
                    }
                    int i = this.mStatus;
                    if (i == 2) {
                        onUpdate(this.mLastX, this.mLastY, lynxTouchEvent);
                        return;
                    } else {
                        if (i < 3) {
                            return;
                        }
                        onEnd(this.mLastX, this.mLastY, lynxTouchEvent);
                        return;
                    }
                }
                return;
            }
            fail();
            onEnd(this.mLastX, this.mLastY, lynxTouchEvent);
            return;
        }
        this.mStartX = motionEvent.getX();
        this.mStartY = motionEvent.getY();
        this.mIsInvokedEnd = false;
        begin();
        onBegin(this.mStartX, this.mStartY, lynxTouchEvent);
    }
}
