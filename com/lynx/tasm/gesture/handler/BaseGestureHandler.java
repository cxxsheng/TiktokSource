package com.lynx.tasm.gesture.handler;

import android.view.MotionEvent;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.event.LynxCustomEvent;
import com.lynx.tasm.event.LynxTouchEvent;
import com.lynx.tasm.gesture.GestureArenaMember;
import com.lynx.tasm.gesture.detector.GestureDetector;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes46.dex */
public abstract class BaseGestureHandler {
    public final Map<String, Boolean> mEnableFlags = new HashMap();
    public final GestureArenaMember mGestureArenaMember;
    public final GestureDetector mGestureDetector;
    public final LynxContext mLynxContext;
    public int mSign;
    public int mStatus;

    public void activate() {
        this.mStatus = 2;
    }

    public void begin() {
        this.mStatus = 1;
    }

    public void end() {
        this.mStatus = 4;
    }

    public void fail() {
        this.mStatus = 3;
    }

    public abstract void handleConfigMap(ReadableMap readableMap);

    public void ignore() {
        this.mStatus = 5;
    }

    public abstract void onBegin(float f, float f2, LynxTouchEvent lynxTouchEvent);

    public abstract void onEnd(float f, float f2, LynxTouchEvent lynxTouchEvent);

    public abstract void onHandle(MotionEvent motionEvent, LynxTouchEvent lynxTouchEvent, float f, float f2);

    public abstract void onStart(float f, float f2, LynxTouchEvent lynxTouchEvent);

    public abstract void onUpdate(float f, float f2, LynxTouchEvent lynxTouchEvent);

    public void reset() {
        this.mStatus = 0;
    }

    public GestureDetector getGestureDetector() {
        return this.mGestureDetector;
    }

    public int getGestureStatus() {
        return this.mStatus;
    }

    public boolean isActive() {
        if (this.mStatus == 2) {
            return true;
        }
        return false;
    }

    public boolean isEnd() {
        if (this.mStatus == 4) {
            return true;
        }
        return false;
    }

    public boolean isOnBeginEnable() {
        return this.mEnableFlags.get("onBegin").booleanValue();
    }

    public boolean isOnEndEnable() {
        return this.mEnableFlags.get("onEnd").booleanValue();
    }

    public boolean isOnStartEnable() {
        return this.mEnableFlags.get("onStart").booleanValue();
    }

    public boolean isOnUpdateEnable() {
        return this.mEnableFlags.get("onUpdate").booleanValue();
    }

    public void onTouchesCancel(LynxTouchEvent lynxTouchEvent) {
        if (this.mEnableFlags.get("onTouchesCancel").booleanValue()) {
            sendGestureEvent("onTouchesCancel", getEventParamsFromTouchEvent(lynxTouchEvent));
        }
    }

    public void onTouchesDown(LynxTouchEvent lynxTouchEvent) {
        if (this.mEnableFlags.get("onTouchesDown").booleanValue()) {
            sendGestureEvent("onTouchesDown", getEventParamsFromTouchEvent(lynxTouchEvent));
        }
    }

    public void onTouchesMove(LynxTouchEvent lynxTouchEvent) {
        if (this.mEnableFlags.get("onTouchesMove").booleanValue()) {
            sendGestureEvent("onTouchesMove", getEventParamsFromTouchEvent(lynxTouchEvent));
        }
    }

    public void onTouchesUp(LynxTouchEvent lynxTouchEvent) {
        if (this.mEnableFlags.get("onTouchesUp").booleanValue()) {
            sendGestureEvent("onTouchesUp", getEventParamsFromTouchEvent(lynxTouchEvent));
        }
    }

    public int px2dip(float f) {
        LynxContext lynxContext = this.mLynxContext;
        if (lynxContext != null && lynxContext.getResources() != null && lynxContext.getResources().getDisplayMetrics() != null) {
            return (int) ((f / lynxContext.getResources().getDisplayMetrics().density) + 0.5d);
        }
        return (int) f;
    }

    private void handleEnableGestureCallback(List<String> list) {
        Map<String, Boolean> map = this.mEnableFlags;
        Boolean bool = Boolean.FALSE;
        map.put("onTouchesDown", bool);
        this.mEnableFlags.put("onTouchesMove", bool);
        this.mEnableFlags.put("onTouchesUp", bool);
        this.mEnableFlags.put("onTouchesCancel", bool);
        this.mEnableFlags.put("onBegin", bool);
        this.mEnableFlags.put("onUpdate", bool);
        this.mEnableFlags.put("onStart", bool);
        this.mEnableFlags.put("onEnd", bool);
        if (list != null) {
            for (String str : list) {
                if (this.mEnableFlags.containsKey(str)) {
                    this.mEnableFlags.put(str, Boolean.TRUE);
                }
            }
        }
    }

    public HashMap<String, Object> getEventParamsFromTouchEvent(LynxTouchEvent lynxTouchEvent) {
        HashMap<String, Object> map = new HashMap<>();
        if (lynxTouchEvent != null) {
            map.put("timestamp", Long.valueOf(System.currentTimeMillis()));
            map.put("type", lynxTouchEvent.getName());
            if (lynxTouchEvent.getViewPoint() != null) {
                map.put("x", Integer.valueOf(px2dip(lynxTouchEvent.getViewPoint().getX())));
                map.put("y", Integer.valueOf(px2dip(lynxTouchEvent.getViewPoint().getY())));
            }
            if (lynxTouchEvent.getPagePoint() != null) {
                map.put("pageX", Integer.valueOf(px2dip(lynxTouchEvent.getPagePoint().getX())));
                map.put("pageY", Integer.valueOf(px2dip(lynxTouchEvent.getPagePoint().getY())));
            }
            if (lynxTouchEvent.getClientPoint() != null) {
                map.put("clientX", Integer.valueOf(px2dip(lynxTouchEvent.getClientPoint().getX())));
                map.put("clientY", Integer.valueOf(px2dip(lynxTouchEvent.getClientPoint().getY())));
            }
        }
        return map;
    }

    public void sendGestureEvent(String str, HashMap<String, Object> map) {
        if (this.mGestureDetector == null) {
            return;
        }
        this.mLynxContext.getEventEmitter().sendGestureEvent(this.mGestureDetector.getGestureID(), new LynxCustomEvent(this.mSign, str, map));
    }

    public void handleMotionEvent(MotionEvent motionEvent, LynxTouchEvent lynxTouchEvent, float f, float f2) {
        onHandle(motionEvent, lynxTouchEvent, f, f2);
    }

    public BaseGestureHandler(int i, LynxContext lynxContext, GestureDetector gestureDetector, GestureArenaMember gestureArenaMember) {
        this.mSign = i;
        this.mLynxContext = lynxContext;
        this.mGestureDetector = gestureDetector;
        this.mGestureArenaMember = gestureArenaMember;
        handleEnableGestureCallback(gestureDetector.getGestureCallbackNames());
    }

    public static Map<Integer, BaseGestureHandler> convertToGestureHandler(int i, LynxContext lynxContext, GestureArenaMember gestureArenaMember, Map<Integer, GestureDetector> map) {
        HashMap map2 = new HashMap();
        Iterator<Integer> it = map.keySet().iterator();
        while (it.hasNext()) {
            GestureDetector gestureDetector = map.get(Integer.valueOf(it.next().intValue()));
            if (gestureDetector != null) {
                if (gestureDetector.getGestureType() == 0) {
                    map2.put(Integer.valueOf(gestureDetector.getGestureType()), new PanGestureHandler(i, lynxContext, gestureDetector, gestureArenaMember));
                } else if (gestureDetector.getGestureType() == 2) {
                    map2.put(Integer.valueOf(gestureDetector.getGestureType()), new DefaultGestureHandler(i, lynxContext, gestureDetector, gestureArenaMember));
                } else if (gestureDetector.getGestureType() == 1) {
                    map2.put(Integer.valueOf(gestureDetector.getGestureType()), new FlingGestureHandler(i, lynxContext, gestureDetector, gestureArenaMember));
                } else if (gestureDetector.getGestureType() == 3) {
                    map2.put(Integer.valueOf(gestureDetector.getGestureType()), new TapGestureHandler(i, lynxContext, gestureDetector, gestureArenaMember));
                } else if (gestureDetector.getGestureType() == 4) {
                    map2.put(Integer.valueOf(gestureDetector.getGestureType()), new LongPressGestureHandler(i, lynxContext, gestureDetector, gestureArenaMember));
                } else if (gestureDetector.getGestureType() == 7) {
                    map2.put(Integer.valueOf(gestureDetector.getGestureType()), new NativeGestureHandler(i, lynxContext, gestureDetector, gestureArenaMember));
                }
            }
        }
        return map2;
    }
}
