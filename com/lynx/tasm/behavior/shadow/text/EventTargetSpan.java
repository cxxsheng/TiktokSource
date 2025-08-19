package com.lynx.tasm.behavior.shadow.text;

import android.graphics.Matrix;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
import android.view.View;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.event.EventTarget;
import com.lynx.tasm.behavior.event.EventTargetBase;
import com.lynx.tasm.behavior.ui.UIBody;
import com.lynx.tasm.event.EventsListener;
import com.lynx.tasm.event.LynxEventDetail;
import com.lynx.tasm.gesture.detector.GestureDetector;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes46.dex */
public class EventTargetSpan extends ClickableSpan implements EventTarget {
    public ReadableMap mDataset;
    public boolean mEnableTouchPseudoPropagation;
    public EventTarget.EnableStatus mEventThrough;
    public Map<String, EventsListener> mEvents;
    public EventTarget.EnableStatus mIgnoreFocus;
    public int mPseudoStatus;
    public int mSign;
    public Matrix mTransformMatrix = new Matrix();
    public WeakReference<EventTarget> mParent = null;

    @Override // com.lynx.tasm.behavior.event.EventTarget
    public boolean blockNativeEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // com.lynx.tasm.behavior.event.EventTarget
    public boolean consumeSlideEvent(float f) {
        return false;
    }

    @Override // com.lynx.tasm.behavior.event.EventTarget
    public boolean containsPoint(float f, float f2) {
        return true;
    }

    @Override // com.lynx.tasm.behavior.event.EventTarget
    public boolean containsPoint(float f, float f2, boolean z) {
        return true;
    }

    @Override // com.lynx.tasm.behavior.event.EventTarget
    public boolean dispatchEvent(LynxEventDetail lynxEventDetail) {
        return false;
    }

    @Override // com.lynx.tasm.behavior.event.EventTarget
    public boolean dispatchTouch(MotionEvent motionEvent) {
        return false;
    }

    @Override // com.lynx.tasm.behavior.event.EventTarget
    public HashMap<String, EventTarget> getChildrenLynxPageUI() {
        return null;
    }

    @Override // com.lynx.tasm.behavior.event.EventTarget
    public int getGestureArenaMemberId() {
        return 0;
    }

    @Override // com.lynx.tasm.behavior.event.EventTarget
    public Map<Integer, GestureDetector> getGestureDetectorMap() {
        return null;
    }

    @Override // com.lynx.tasm.behavior.event.EventTarget
    public EventTarget getParentLynxPageUI() {
        return null;
    }

    @Override // com.lynx.tasm.behavior.event.EventTarget
    public EventTarget getRootLynxPageUI() {
        return null;
    }

    @Override // com.lynx.tasm.behavior.event.EventTarget
    public boolean hasConsumeSlideEventAngles() {
        return false;
    }

    @Override // com.lynx.tasm.behavior.event.EventTarget
    public EventTarget hitTest(float f, float f2, boolean z) {
        return this;
    }

    @Override // com.lynx.tasm.behavior.event.EventTarget
    public boolean isFocusable() {
        return false;
    }

    @Override // com.lynx.tasm.behavior.event.EventTarget
    public boolean isOnResponseChain() {
        return false;
    }

    @Override // com.lynx.tasm.behavior.event.EventTarget
    public boolean isScrollable() {
        return false;
    }

    @Override // com.lynx.tasm.behavior.event.EventTarget
    public boolean isUserInteractionEnabled() {
        return true;
    }

    @Override // com.lynx.tasm.behavior.event.EventTarget
    public void offResponseChain() {
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
    }

    @Override // com.lynx.tasm.behavior.event.EventTarget
    public void onEventBubble(boolean z, long j) {
    }

    @Override // com.lynx.tasm.behavior.event.EventTarget
    public void onEventCapture(boolean z, long j) {
    }

    @Override // com.lynx.tasm.behavior.event.EventTarget
    public void onEventFire(boolean z, long j) {
    }

    @Override // com.lynx.tasm.behavior.event.EventTarget
    public void onFocusChanged(boolean z, boolean z2) {
    }

    @Override // com.lynx.tasm.behavior.event.EventTarget
    public void onResponseChain() {
    }

    @Override // com.lynx.tasm.behavior.event.EventTarget
    public void setChildrenLynxPageUI(HashMap<String, EventTarget> map) {
    }

    @Override // com.lynx.tasm.behavior.event.EventTarget
    public void setEventID(long j) {
    }

    @Override // com.lynx.tasm.behavior.event.EventTarget
    public void setParentLynxPageUI(EventTarget eventTarget) {
    }

    @Override // com.lynx.tasm.behavior.event.EventTarget
    public void startEventBubble(long j) {
    }

    @Override // com.lynx.tasm.behavior.event.EventTarget
    public void startEventCapture(long j) {
    }

    @Override // com.lynx.tasm.behavior.event.EventTarget
    public void startEventFire(boolean z, long j) {
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
    }

    @Override // com.lynx.tasm.behavior.event.EventTarget
    public boolean enableTouchPseudoPropagation() {
        return this.mEnableTouchPseudoPropagation;
    }

    @Override // com.lynx.tasm.behavior.event.EventTargetBase
    public ReadableMap getDataset() {
        return this.mDataset;
    }

    @Override // com.lynx.tasm.behavior.event.EventTarget
    public Map<String, EventsListener> getEvents() {
        return this.mEvents;
    }

    @Override // com.lynx.tasm.behavior.event.EventTarget
    public int getPseudoStatus() {
        return this.mPseudoStatus;
    }

    @Override // com.lynx.tasm.behavior.event.EventTarget
    public int getSign() {
        return this.mSign;
    }

    @Override // com.lynx.tasm.behavior.event.EventTarget
    public Matrix getTransformMatrix() {
        this.mTransformMatrix.reset();
        return this.mTransformMatrix;
    }

    @Override // com.lynx.tasm.behavior.event.EventTarget
    public boolean isClickable() {
        Map<String, EventsListener> map = this.mEvents;
        if (map != null && map.containsKey("tap")) {
            return true;
        }
        return false;
    }

    @Override // com.lynx.tasm.behavior.event.EventTarget
    public boolean isLongClickable() {
        Map<String, EventsListener> map = this.mEvents;
        if (map != null && map.containsKey("longpress")) {
            return true;
        }
        return false;
    }

    @Override // com.lynx.tasm.behavior.event.EventTarget
    public EventTarget parent() {
        return this.mParent.get();
    }

    @Override // com.lynx.tasm.behavior.event.EventTargetBase
    public EventTargetBase parentResponder() {
        WeakReference<EventTarget> weakReference = this.mParent;
        if (weakReference instanceof EventTargetBase) {
            return weakReference.get();
        }
        return null;
    }

    @Override // com.lynx.tasm.behavior.event.EventTarget
    public boolean eventThrough() {
        EventTarget eventTargetParent;
        EventTarget.EnableStatus enableStatus = this.mEventThrough;
        if (enableStatus == EventTarget.EnableStatus.Enable) {
            return true;
        }
        if (enableStatus == EventTarget.EnableStatus.Disable || (eventTargetParent = parent()) == null) {
            return false;
        }
        return eventTargetParent.eventThrough();
    }

    @Override // com.lynx.tasm.behavior.event.EventTarget
    public boolean ignoreFocus() {
        EventTarget.EnableStatus enableStatus = this.mIgnoreFocus;
        if (enableStatus == EventTarget.EnableStatus.Enable) {
            return true;
        }
        if (enableStatus == EventTarget.EnableStatus.Disable || parent() == null) {
            return false;
        }
        EventTarget eventTargetParent = parent();
        if (eventTargetParent instanceof UIBody) {
            return false;
        }
        return eventTargetParent.ignoreFocus();
    }

    public void setParent(EventTarget eventTarget) {
        this.mParent = new WeakReference<>(eventTarget);
    }

    @Override // com.lynx.tasm.behavior.event.EventTarget
    public void onPseudoStatusChanged(int i, int i2) {
        this.mPseudoStatus = i2;
    }

    @Override // com.lynx.tasm.behavior.event.EventTarget
    public EventTarget hitTest(float f, float f2) {
        hitTest(f, f2, false);
        return this;
    }

    public EventTargetSpan(int i, Map<String, EventsListener> map, EventTarget.EnableStatus enableStatus, boolean z, EventTarget.EnableStatus enableStatus2, ReadableMap readableMap) {
        this.mDataset = new JavaOnlyMap();
        this.mSign = i;
        this.mIgnoreFocus = enableStatus;
        this.mEventThrough = enableStatus2;
        this.mDataset = readableMap;
        this.mEnableTouchPseudoPropagation = z;
        if (map != null) {
            HashMap map2 = new HashMap();
            this.mEvents = map2;
            map2.putAll(map);
            return;
        }
        this.mEvents = null;
    }
}
