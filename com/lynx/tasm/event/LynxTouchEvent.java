package com.lynx.tasm.event;

import android.graphics.Rect;
import android.view.MotionEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.tasm.behavior.event.EventTargetBase;
import com.lynx.tasm.event.LynxEvent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes46.dex */
public class LynxTouchEvent extends LynxEvent {
    public HashMap<Integer, EventTargetBase> mActiveTargetMap;
    public Point mClientPoint;
    public boolean mIsMultiTouch;
    public MotionEvent mMotionEvent;
    public Point mPagePoint;
    public Map<Integer, Point> mTouchMap;
    public JavaOnlyMap mUITouchMap;
    public Point mViewPoint;

    public static class Point {
        public float x;
        public float y;

        public Point() {
        }

        public float getX() {
            return this.x;
        }

        public float getY() {
            return this.y;
        }

        public int hashCode() {
            return Arrays.hashCode(new float[]{this.x, this.y});
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Point{x=");
            sb.append(this.x);
            sb.append(", y=");
            sb.append(this.y);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Point)) {
                return false;
            }
            Point point = (Point) obj;
            if (Float.compare(point.x, this.x) == 0 && Float.compare(point.y, this.y) == 0) {
                return true;
            }
            return false;
        }

        public Point(float f, float f2) {
            this.x = f;
            this.y = f2;
        }

        public Point convert(Rect rect, Rect rect2) {
            return new Point((rect.left - rect2.left) + this.x, (rect.top - rect2.top) + this.y);
        }
    }

    public HashMap<Integer, EventTargetBase> getActiveTargetMap() {
        return this.mActiveTargetMap;
    }

    public Point getClientPoint() {
        return this.mClientPoint;
    }

    public boolean getIsMultiTouch() {
        return this.mIsMultiTouch;
    }

    public MotionEvent getMotionEvent() {
        return this.mMotionEvent;
    }

    public Point getPagePoint() {
        return this.mPagePoint;
    }

    public Map<Integer, Point> getTouchMap() {
        return this.mTouchMap;
    }

    public JavaOnlyMap getUITouchMap() {
        return this.mUITouchMap;
    }

    public Point getViewPoint() {
        return this.mViewPoint;
    }

    @Override // com.lynx.tasm.event.LynxEvent
    public ArrayList<Object> getEventParams() {
        ArrayList<Object> eventParams = super.getEventParams();
        ArrayList arrayList = new ArrayList();
        arrayList.add(Boolean.valueOf(this.mIsMultiTouch));
        if (this.mIsMultiTouch) {
            arrayList.add(this.mUITouchMap);
        } else {
            arrayList.add(Float.valueOf(this.mClientPoint.x));
            arrayList.add(Float.valueOf(this.mClientPoint.y));
            arrayList.add(Float.valueOf(this.mPagePoint.x));
            arrayList.add(Float.valueOf(this.mPagePoint.y));
            arrayList.add(Float.valueOf(this.mViewPoint.x));
            arrayList.add(Float.valueOf(this.mViewPoint.y));
        }
        eventParams.add(arrayList);
        return eventParams;
    }

    public void setActiveTargetMap(HashMap<Integer, EventTargetBase> map) {
        this.mActiveTargetMap = map;
    }

    public void setMotionEvent(MotionEvent motionEvent) {
        this.mMotionEvent = motionEvent;
    }

    public LynxTouchEvent(int i, String str) {
        super(i, str, LynxEvent.LynxEventType.kTouch);
    }

    public LynxTouchEvent(String str, JavaOnlyMap javaOnlyMap) {
        super(-1, str, LynxEvent.LynxEventType.kTouch);
        this.mIsMultiTouch = true;
        this.mUITouchMap = javaOnlyMap;
    }

    public LynxTouchEvent(int i, String str, Map<Integer, Point> map) {
        super(i, str, LynxEvent.LynxEventType.kTouch);
        this.mIsMultiTouch = true;
        this.mTouchMap = map;
    }

    public LynxTouchEvent(int i, String str, float f, float f2) {
        super(i, str, LynxEvent.LynxEventType.kTouch);
        Point point = new Point(f, f2);
        this.mClientPoint = point;
        this.mPagePoint = point;
        this.mViewPoint = point;
    }

    public LynxTouchEvent(int i, String str, Point point, Point point2, Point point3) {
        super(i, str, LynxEvent.LynxEventType.kTouch);
        this.mClientPoint = point;
        this.mPagePoint = point2;
        this.mViewPoint = point3;
    }
}
