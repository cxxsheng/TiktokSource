package com.lynx.tasm.event;

import android.view.MotionEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.event.EventTargetBase;
import com.lynx.tasm.event.LynxEvent;
import com.lynx.tasm.event.LynxTouchEvent;
import java.util.HashMap;

/* loaded from: classes46.dex */
public class LynxEventDetail {
    public static String TAG = "LynxEventDetail";
    public LynxEvent mEvent;
    public EventTargetBase mEventTarget;
    public LynxView mLynxView;
    public MotionEvent mMotionEvent;

    /* loaded from: classes30.dex */
    public enum EVENT_TYPE {
        TOUCH_EVENT,
        CUSTOM_EVENT
    }

    public EventTargetBase getEventTarget() {
        return this.mEventTarget;
    }

    public LynxView getLynxView() {
        return this.mLynxView;
    }

    public String getEventName() {
        return this.mEvent.getName();
    }

    /* renamed from: com.lynx.tasm.event.LynxEventDetail$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$lynx$tasm$event$LynxEvent$LynxEventType;

        static {
            int[] iArr = new int[LynxEvent.LynxEventType.values().length];
            $SwitchMap$com$lynx$tasm$event$LynxEvent$LynxEventType = iArr;
            try {
                iArr[LynxEvent.LynxEventType.kTouch.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    public EVENT_TYPE getEventType() {
        if (AnonymousClass1.$SwitchMap$com$lynx$tasm$event$LynxEvent$LynxEventType[this.mEvent.getType().ordinal()] != 1) {
            return EVENT_TYPE.CUSTOM_EVENT;
        }
        return EVENT_TYPE.TOUCH_EVENT;
    }

    public HashMap<String, Object> getEventParams() {
        if (this.mEvent.getType() != LynxEvent.LynxEventType.kCustom) {
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getEventParams error, event type is not custom event. type is");
            sb.append(this.mEvent.getType());
            LLog.w(str, StringBuilderCache.release(sb));
            return new HashMap<>();
        }
        HashMap<String, Object> map = (HashMap) ((LynxCustomEvent) this.mEvent).eventParams();
        if (map == null) {
            return new HashMap<>();
        }
        return map;
    }

    public boolean getIsMultiTouch() {
        if (this.mEvent.getType() != LynxEvent.LynxEventType.kTouch) {
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getIsMultiTouch error, event type is not touch event. type is ");
            sb.append(this.mEvent.getType());
            LLog.w(str, StringBuilderCache.release(sb));
            return false;
        }
        return ((LynxTouchEvent) this.mEvent).getIsMultiTouch();
    }

    public MotionEvent getMotionEvent() {
        if (this.mEvent.getType() != LynxEvent.LynxEventType.kTouch) {
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getMotionEvent error, event type is not touch event. type is ");
            sb.append(this.mEvent.getType());
            LLog.w(str, StringBuilderCache.release(sb));
        }
        return this.mMotionEvent;
    }

    public LynxTouchEvent.Point getTargetPoint() {
        if (this.mEvent.getType() != LynxEvent.LynxEventType.kTouch) {
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getTargetPoint error, event type is not touch event. type is ");
            sb.append(this.mEvent.getType());
            LLog.w(str, StringBuilderCache.release(sb));
            return new LynxTouchEvent.Point(0.0f, 0.0f);
        }
        LynxTouchEvent.Point viewPoint = ((LynxTouchEvent) this.mEvent).getViewPoint();
        if (viewPoint == null) {
            return new LynxTouchEvent.Point(0.0f, 0.0f);
        }
        return viewPoint;
    }

    public HashMap<Integer, LynxTouchEvent.Point> getTargetPointMap() {
        boolean isMultiTouch = ((LynxTouchEvent) this.mEvent).getIsMultiTouch();
        if (this.mEvent.getType() == LynxEvent.LynxEventType.kTouch && isMultiTouch) {
            HashMap<Integer, LynxTouchEvent.Point> map = (HashMap) ((LynxTouchEvent) this.mEvent).getTouchMap();
            if (map == null) {
                return new HashMap<>();
            }
            return map;
        }
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getTargetPointMap error, event type is not touch event. type is ");
        sb.append(this.mEvent.getType());
        sb.append(", isMultiTouch:");
        sb.append(isMultiTouch);
        LLog.w(str, StringBuilderCache.release(sb));
        return new HashMap<>();
    }

    public void setMotionEvent(MotionEvent motionEvent) {
        this.mMotionEvent = motionEvent;
    }

    public LynxEventDetail(LynxEvent lynxEvent, EventTargetBase eventTargetBase, LynxView lynxView) {
        this.mEvent = lynxEvent;
        this.mEventTarget = eventTargetBase;
        this.mLynxView = lynxView;
    }
}
