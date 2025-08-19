package com.lynx.tasm.gesture.handler;

import android.view.MotionEvent;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.event.LynxTouchEvent;
import com.lynx.tasm.gesture.GestureArenaMember;
import com.lynx.tasm.gesture.detector.GestureDetector;
import java.util.HashMap;

/* loaded from: classes46.dex */
public class FlingGestureHandler extends BaseGestureHandler {
    public final HashMap<String, Object> mEventParams;
    public boolean mIsInvokedBegin;
    public boolean mIsInvokedEnd;
    public boolean mIsInvokedStart;

    @Override // com.lynx.tasm.gesture.handler.BaseGestureHandler
    public void handleConfigMap(ReadableMap readableMap) {
    }

    @Override // com.lynx.tasm.gesture.handler.BaseGestureHandler
    public void end() {
        super.end();
        onEnd(0.0f, 0.0f, null);
    }

    @Override // com.lynx.tasm.gesture.handler.BaseGestureHandler
    public void fail() {
        super.fail();
        onEnd(0.0f, 0.0f, null);
    }

    @Override // com.lynx.tasm.gesture.handler.BaseGestureHandler
    public void reset() {
        super.reset();
        this.mIsInvokedBegin = false;
        this.mIsInvokedStart = false;
        this.mIsInvokedEnd = false;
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
            sendGestureEvent("onBegin", getEventParamsInActive(f, f2));
        }
    }

    @Override // com.lynx.tasm.gesture.handler.BaseGestureHandler
    public void onEnd(float f, float f2, LynxTouchEvent lynxTouchEvent) {
        if (isOnEndEnable() && !this.mIsInvokedEnd && this.mIsInvokedBegin) {
            this.mIsInvokedEnd = true;
            sendGestureEvent("onEnd", getEventParamsInActive(f, f2));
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
        if (!isOnUpdateEnable()) {
            return;
        }
        sendGestureEvent("onUpdate", getEventParamsInActive(f, f2));
    }

    public FlingGestureHandler(int i, LynxContext lynxContext, GestureDetector gestureDetector, GestureArenaMember gestureArenaMember) {
        super(i, lynxContext, gestureDetector, gestureArenaMember);
        handleConfigMap(gestureDetector.getConfigMap());
        this.mEventParams = new HashMap<>();
    }

    @Override // com.lynx.tasm.gesture.handler.BaseGestureHandler
    public void onHandle(MotionEvent motionEvent, LynxTouchEvent lynxTouchEvent, float f, float f2) {
        GestureArenaMember gestureArenaMember = this.mGestureArenaMember;
        if (gestureArenaMember != null) {
            gestureArenaMember.onInvalidate();
        }
        if (motionEvent != null && (motionEvent.getActionMasked() == 0 || motionEvent.getActionMasked() == 2)) {
            ignore();
            return;
        }
        if (motionEvent != null && motionEvent.getActionMasked() == 1) {
            begin();
            onBegin(0.0f, 0.0f, null);
            return;
        }
        int i = this.mStatus;
        if (i >= 3 && i <= 4) {
            onEnd(0.0f, 0.0f, null);
            return;
        }
        if (f == Float.MIN_VALUE && f2 == Float.MIN_VALUE) {
            fail();
            onEnd(0.0f, 0.0f, null);
        } else {
            if (i != 0 && i != 5) {
                onUpdate(f, f2, null);
                return;
            }
            begin();
            activate();
            onBegin(0.0f, 0.0f, null);
            onStart(0.0f, 0.0f, null);
        }
    }
}
