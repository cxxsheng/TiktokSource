package com.lynx.tasm.gesture.handler;

import android.view.MotionEvent;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.event.LynxTouchEvent;
import com.lynx.tasm.gesture.GestureArenaMember;
import com.lynx.tasm.gesture.detector.GestureDetector;
import java.util.HashMap;

/* loaded from: classes46.dex */
public class DefaultGestureHandler extends BaseGestureHandler {
    public final HashMap<String, Object> mEventParams;
    public boolean mIsInvokedBegin;
    public boolean mIsInvokedEnd;
    public boolean mIsInvokedStart;
    public LynxTouchEvent mLastTouchEvent;
    public float mLastX;
    public float mLastY;
    public int mTapSlop;

    @Override // com.lynx.tasm.gesture.handler.BaseGestureHandler
    public void activate() {
        super.activate();
    }

    @Override // com.lynx.tasm.gesture.handler.BaseGestureHandler
    public void reset() {
        super.reset();
        this.mLastX = 0.0f;
        this.mLastY = 0.0f;
        this.mIsInvokedBegin = false;
        this.mIsInvokedStart = false;
        this.mIsInvokedEnd = false;
    }

    @Override // com.lynx.tasm.gesture.handler.BaseGestureHandler
    public void end() {
        super.end();
        LynxTouchEvent lynxTouchEvent = this.mLastTouchEvent;
        if (lynxTouchEvent == null) {
            onEnd(0.0f, 0.0f, null);
        } else {
            onEnd(this.mLastX, this.mLastY, lynxTouchEvent);
        }
    }

    @Override // com.lynx.tasm.gesture.handler.BaseGestureHandler
    public void fail() {
        super.fail();
        LynxTouchEvent lynxTouchEvent = this.mLastTouchEvent;
        if (lynxTouchEvent == null) {
            onEnd(0.0f, 0.0f, null);
        } else {
            onEnd(this.mLastX, this.mLastY, lynxTouchEvent);
        }
    }

    @Override // com.lynx.tasm.gesture.handler.BaseGestureHandler
    public void handleConfigMap(ReadableMap readableMap) {
        if (readableMap == null) {
            return;
        }
        this.mTapSlop = readableMap.getInt("tapSlop", 3);
    }

    private boolean shouldFail(float f, float f2) {
        return !this.mGestureArenaMember.canConsumeGesture(f, f2);
    }

    public HashMap<String, Object> getEventParamsInActive(float f, float f2) {
        this.mEventParams.put("scrollX", Integer.valueOf(px2dip(this.mGestureArenaMember.getMemberScrollX())));
        this.mEventParams.put("scrollY", Integer.valueOf(px2dip(this.mGestureArenaMember.getMemberScrollY())));
        this.mEventParams.put("deltaX", Integer.valueOf(px2dip(f)));
        this.mEventParams.put("deltaY", Integer.valueOf(px2dip(f2)));
        this.mEventParams.put("isAtStart", Boolean.valueOf(this.mGestureArenaMember.isAtBorder(true)));
        this.mEventParams.put("isAtEnd", Boolean.valueOf(this.mGestureArenaMember.isAtBorder(false)));
        return this.mEventParams;
    }

    @Override // com.lynx.tasm.gesture.handler.BaseGestureHandler
    public void onBegin(float f, float f2, LynxTouchEvent lynxTouchEvent) {
        if (isOnBeginEnable() && !this.mIsInvokedBegin) {
            this.mIsInvokedBegin = true;
            sendGestureEvent("onBegin", getEventParamsInActive(0.0f, 0.0f));
        }
    }

    @Override // com.lynx.tasm.gesture.handler.BaseGestureHandler
    public void onEnd(float f, float f2, LynxTouchEvent lynxTouchEvent) {
        if (isOnEndEnable() && !this.mIsInvokedEnd && this.mIsInvokedBegin) {
            this.mIsInvokedEnd = true;
            sendGestureEvent("onEnd", getEventParamsInActive(0.0f, 0.0f));
        }
    }

    @Override // com.lynx.tasm.gesture.handler.BaseGestureHandler
    public void onStart(float f, float f2, LynxTouchEvent lynxTouchEvent) {
        if (isOnStartEnable() && !this.mIsInvokedStart && this.mIsInvokedBegin) {
            this.mIsInvokedStart = true;
            sendGestureEvent("onStart", getEventParamsInActive(f, f2));
        }
    }

    @Override // com.lynx.tasm.gesture.handler.BaseGestureHandler
    public void onUpdate(float f, float f2, LynxTouchEvent lynxTouchEvent) {
        GestureArenaMember gestureArenaMember = this.mGestureArenaMember;
        if (gestureArenaMember != null) {
            gestureArenaMember.onGestureScrollBy(f, f2);
        }
        if (Math.abs((int) f) > this.mTapSlop || Math.abs((int) f2) > this.mTapSlop) {
            this.mLynxContext.onGestureRecognized(this.mSign);
        }
        if (!isOnUpdateEnable()) {
            return;
        }
        sendGestureEvent("onUpdate", getEventParamsInActive(f, f2));
    }

    public DefaultGestureHandler(int i, LynxContext lynxContext, GestureDetector gestureDetector, GestureArenaMember gestureArenaMember) {
        super(i, lynxContext, gestureDetector, gestureArenaMember);
        this.mTapSlop = 3;
        handleConfigMap(gestureDetector.getConfigMap());
        this.mEventParams = new HashMap<>();
    }

    @Override // com.lynx.tasm.gesture.handler.BaseGestureHandler
    public void onHandle(MotionEvent motionEvent, LynxTouchEvent lynxTouchEvent, float f, float f2) {
        this.mLastTouchEvent = lynxTouchEvent;
        if (this.mStatus >= 3) {
            onEnd(this.mLastX, this.mLastY, lynxTouchEvent);
            return;
        }
        if (motionEvent != null) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked == 2) {
                        float x = this.mLastX - motionEvent.getX();
                        float y = this.mLastY - motionEvent.getY();
                        if (this.mStatus == 0) {
                            onBegin(this.mLastX, this.mLastY, lynxTouchEvent);
                            if (this.mStatus <= 1) {
                                activate();
                            }
                        } else if (shouldFail(x, y)) {
                            onUpdate(x, y, lynxTouchEvent);
                            fail();
                            onEnd(this.mLastX, this.mLastY, lynxTouchEvent);
                        } else {
                            activate();
                            onUpdate(x, y, lynxTouchEvent);
                        }
                        this.mLastX = motionEvent.getX();
                        this.mLastY = motionEvent.getY();
                        return;
                    }
                    return;
                }
                if (this.mStatus != 2 || f != Float.MIN_VALUE || f2 != Float.MIN_VALUE) {
                    return;
                }
                fail();
                onEnd(0.0f, 0.0f, null);
                return;
            }
            this.mLastX = motionEvent.getX();
            this.mLastY = motionEvent.getY();
            this.mIsInvokedEnd = false;
            begin();
            onBegin(this.mLastX, this.mLastY, lynxTouchEvent);
            return;
        }
        GestureArenaMember gestureArenaMember = this.mGestureArenaMember;
        if (gestureArenaMember != null) {
            gestureArenaMember.onInvalidate();
        }
        if (this.mStatus == 2 && f == Float.MIN_VALUE && f2 == Float.MIN_VALUE) {
            fail();
            onEnd(0.0f, 0.0f, null);
            return;
        }
        if (shouldFail(f, f2)) {
            onUpdate(f, f2, null);
            fail();
            onEnd(f, f2, null);
        } else {
            if (this.mStatus == 0) {
                onBegin(this.mLastX, this.mLastY, lynxTouchEvent);
                if (this.mStatus <= 1) {
                    activate();
                    return;
                }
                return;
            }
            onUpdate(f, f2, null);
        }
        GestureArenaMember gestureArenaMember2 = this.mGestureArenaMember;
        if (gestureArenaMember2 == null) {
            return;
        }
        gestureArenaMember2.onInvalidate();
    }
}
