package com.lynx.tasm.behavior;

import X.InterfaceC2292461EhV;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.lynx.devtoolwrapper.LogBoxLogLevel;
import com.lynx.devtoolwrapper.LynxBaseInspectorOwner;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.tasm.EventEmitter;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.GestureRecognizer;
import com.lynx.tasm.behavior.event.EventTarget;
import com.lynx.tasm.behavior.event.EventTargetBase;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.UIGroup;
import com.lynx.tasm.behavior.ui.utils.LynxUIHelper;
import com.lynx.tasm.event.LynxTouchEvent;
import com.lynx.tasm.gesture.arena.GestureArenaManager;
import com.lynx.tasm.utils.PixelUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.regex.Matcher;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public class TouchEventDispatcher {
    public LinkedList<EventTarget> mActiveClickList;
    public HashMap<Integer, EventTargetBase> mActiveTargetMap;
    public EventTarget mActiveUI;
    public LinkedList<EventTarget> mActiveUIList;
    public HashMap<Integer, EventTargetDetail> mActiveUIMap;
    public boolean mCanConsumeSlideEvent;
    public EventTarget.EnableStatus mConsumeSlideEvent = EventTarget.EnableStatus.Undefined;
    public GestureRecognizer mDetector;
    public PointF mDownPoint;
    public boolean mEnableMultiTouch;
    public LynxTouchEvent mFirstLynxTouchEvent;
    public EventTarget mFocusedUI;
    public GestureArenaManager mGestureArenaManager;
    public boolean mGestureRecognized;
    public final HashSet<Integer> mGestureRecognizedUISet;
    public boolean mHasMultiTouch;
    public boolean mHasTouchPseudo;
    public float mMoveSlop;
    public PointF mPrePoint;
    public EventTarget mPreTarget;
    public String mPreTargetInlineCSSText;
    public final HashSet<Integer> mPropsChangedUISet;
    public boolean mShouldCheckMove;
    public float mTapSlop;
    public LynxTouchEvent.Point mTargetPoint;
    public long mTimestamp;
    public boolean mTouchMoved;
    public boolean mTouchMoving;
    public boolean mTouchOutSide;
    public LynxUIOwner mUIOwner;

    public void destroy() {
    }

    public static class EventTargetDetail {
        public final EventTarget mActiveUI;
        public final PointF mDownPoint;
        public PointF mPrePoint;

        public PointF getDownPoint() {
            return this.mDownPoint;
        }

        public PointF getPrePoint() {
            return this.mPrePoint;
        }

        public EventTarget getUI() {
            return this.mActiveUI;
        }

        public void setPrePoint(PointF pointF) {
            this.mPrePoint = pointF;
        }

        public EventTargetDetail(EventTarget eventTarget, float f, float f2) {
            this.mActiveUI = eventTarget;
            this.mDownPoint = new PointF(f, f2);
            this.mPrePoint = new PointF(f, f2);
        }
    }

    public boolean isTouchMoving() {
        return this.mTouchMoving;
    }

    private EventEmitter eventEmitter() {
        return this.mUIOwner.getContext().getEventEmitter();
    }

    public boolean eventThrough() {
        EventTarget eventTarget = this.mActiveUI;
        if (eventTarget == null) {
            return false;
        }
        return eventTarget.eventThrough();
    }

    public void reset() {
        this.mActiveUI = null;
        this.mFocusedUI = null;
        this.mActiveClickList.clear();
    }

    public void onGestureRecognized() {
        this.mGestureRecognized = true;
        if (!this.mActiveUIList.isEmpty()) {
            deactivatePseudoState(8);
        }
    }

    private void initClickEnv() {
        this.mActiveClickList.clear();
        EventTarget eventTargetParent = this.mActiveUI;
        if (eventTargetParent == null) {
            return;
        }
        do {
            this.mActiveClickList.push(eventTargetParent);
            eventTargetParent = eventTargetParent.parent();
        } while (eventTargetParent != null);
        while (!this.mActiveClickList.isEmpty() && (this.mActiveClickList.getLast().getEvents() == null || !this.mActiveClickList.getLast().getEvents().containsKey("click"))) {
            this.mActiveClickList.removeLast();
        }
        Iterator<EventTarget> it = this.mActiveClickList.iterator();
        while (it.hasNext()) {
            it.next().onResponseChain();
        }
        if (this.mActiveClickList.isEmpty()) {
            this.mTouchOutSide = true;
        } else {
            this.mTouchOutSide = false;
        }
    }

    private void resetEnv() {
        Iterator<EventTarget> it = this.mActiveClickList.iterator();
        while (it.hasNext()) {
            it.next().offResponseChain();
        }
        this.mActiveUIList.clear();
        this.mActiveClickList.clear();
        this.mGestureRecognizedUISet.clear();
        this.mPropsChangedUISet.clear();
        this.mTouchMoved = false;
        this.mTouchMoving = false;
        this.mShouldCheckMove = true;
        this.mHasMultiTouch = false;
        this.mActiveUIMap.clear();
        this.mActiveTargetMap.clear();
        this.mPreTarget = this.mActiveUI;
    }

    private void inspectHitTarget() throws JSONException {
        final LynxBaseInspectorOwner baseInspectorOwner;
        if (!LynxEnv.inst().isHighlightTouchEnabled() || this.mActiveUI == null || this.mUIOwner.getRootUI() == null || this.mUIOwner.getRootUI().getBodyView() == null || (baseInspectorOwner = ((LynxView) this.mUIOwner.getRootUI().getBodyView()).getBaseInspectorOwner()) == null) {
            return;
        }
        try {
            final JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", 1);
            jSONObject.put("method", "DOM.setAttributesAsText");
            if (this.mPreTarget != null && this.mPreTargetInlineCSSText != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("nodeId", this.mPreTarget.getSign());
                jSONObject2.put("text", String.format("style=\"%s\"", this.mPreTargetInlineCSSText));
                jSONObject2.put("name", "style");
                jSONObject.put("params", jSONObject2);
                baseInspectorOwner.invokeCDPFromSDK(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), new InterfaceC2292461EhV() { // from class: com.lynx.tasm.behavior.TouchEventDispatcher.1
                    public void onResult(String str) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("DOM.setAttributesAsText:");
                        sb.append(str);
                        LLog.i("LynxTouchEventDispatcher", StringBuilderCache.release(sb));
                    }
                });
            }
            jSONObject.put("method", "CSS.getInlineStylesForNode");
            final JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("nodeId", this.mActiveUI.getSign());
            jSONObject.put("params", jSONObject3);
            baseInspectorOwner.invokeCDPFromSDK(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), new InterfaceC2292461EhV() { // from class: com.lynx.tasm.behavior.TouchEventDispatcher.2
                public void onResult(String str) {
                    try {
                        TouchEventDispatcher.this.setAttributeByInvokeCDP(jSONObject, jSONObject3, baseInspectorOwner, str);
                    } catch (JSONException e) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("setAttributeByInvokeCDP error:");
                        sb.append(e.toString());
                        LLog.e("LynxTouchEventDispatcher", StringBuilderCache.release(sb));
                    }
                }
            });
        } catch (Exception unused) {
            LLog.e("LynxTouchEventDispatcher", "inspectHitTarget json generate error");
        }
    }

    public void setEnableMultiTouch(boolean z) {
        this.mEnableMultiTouch = z;
    }

    public void setFocusedUI(LynxBaseUI lynxBaseUI) {
        this.mFocusedUI = lynxBaseUI;
    }

    public void setGestureArenaManager(GestureArenaManager gestureArenaManager) {
        this.mGestureArenaManager = gestureArenaManager;
    }

    public void setTapSlop(float f) {
        this.mTapSlop = f;
    }

    public class Listener extends GestureRecognizer.SimpleOnGestureListener {
        public Listener() {
        }

        @Override // com.lynx.tasm.behavior.GestureRecognizer.SimpleOnGestureListener, com.lynx.tasm.behavior.GestureRecognizer.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) throws JSONException {
            TouchEventDispatcher.this.fireLongpress(motionEvent);
            super.onLongPress(motionEvent);
        }
    }

    private int canRespondTapOrClick(EventTarget eventTarget) {
        return checkCanRespondTapOrClick(eventTarget, this.mGestureRecognizedUISet);
    }

    private int canRespondTapOrClickWhenUISlideWithProps(EventTarget eventTarget) {
        return checkCanRespondTapOrClick(eventTarget, this.mPropsChangedUISet);
    }

    private void onActionUpOrCancel(MotionEvent motionEvent) {
        deactivatePseudoState(-1);
    }

    public void attachContext(Context context) {
        GestureRecognizer gestureRecognizer = this.mDetector;
        if (gestureRecognizer != null) {
            gestureRecognizer.updateTouchSlop(context);
        }
    }

    public void onGestureRecognized(LynxBaseUI lynxBaseUI) {
        HashSet<Integer> hashSet = this.mGestureRecognizedUISet;
        if (hashSet != null) {
            hashSet.add(Integer.valueOf(lynxBaseUI.getSign()));
        }
    }

    public void onPropsChanged(LynxBaseUI lynxBaseUI) {
        HashSet<Integer> hashSet = this.mPropsChangedUISet;
        if (hashSet != null) {
            hashSet.add(Integer.valueOf(lynxBaseUI.getSign()));
        }
    }

    public void setHasTouchPseudo(boolean z) {
        boolean z2;
        if (!this.mHasTouchPseudo && !z) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.mHasTouchPseudo = z2;
    }

    public boolean blockNativeEvent(MotionEvent motionEvent) {
        EventTarget eventTargetParent = this.mActiveUI;
        if (eventTargetParent == null) {
            return false;
        }
        while (eventTargetParent.parent() != eventTargetParent) {
            if (eventTargetParent.blockNativeEvent(motionEvent)) {
                return true;
            }
            eventTargetParent = eventTargetParent.parent();
            if (eventTargetParent == null) {
                break;
            }
        }
        return false;
    }

    public void onGestureRecognized(int i) {
        HashSet<Integer> hashSet = this.mGestureRecognizedUISet;
        if (hashSet != null) {
            hashSet.add(Integer.valueOf(i));
        }
    }

    private void initTouchEnv(MotionEvent motionEvent) {
        this.mTouchMoved = false;
        this.mTouchMoving = false;
        this.mShouldCheckMove = true;
        this.mDownPoint = new PointF(motionEvent.getX(), motionEvent.getY());
        this.mGestureRecognized = false;
        this.mPrePoint = new PointF(motionEvent.getX(), motionEvent.getY());
        this.mGestureRecognizedUISet.clear();
        this.mPropsChangedUISet.clear();
        this.mHasMultiTouch = false;
        this.mActiveUIMap.clear();
        this.mActiveTargetMap.clear();
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v6, types: [android.view.View] */
    private boolean requestNativeDisallowIntercept(boolean z) {
        if (this.mUIOwner.getRootUI() != null && this.mUIOwner.getRootUI().getView().getParent() != null) {
            this.mUIOwner.getRootUI().getView().getParent().requestDisallowInterceptTouchEvent(z);
            return z;
        }
        LLog.e("LynxTouchEventDispatcher", "requestNativeDisallowIntercept failed, root ui or root ui'parent is null.");
        return false;
    }

    private boolean shouldTriggerMove(MotionEvent motionEvent) {
        if (this.mShouldCheckMove) {
            float x = motionEvent.getX(0) - this.mDownPoint.x;
            float y = motionEvent.getY(0) - this.mDownPoint.y;
            if (Math.abs(x) <= this.mMoveSlop && Math.abs(y) <= this.mMoveSlop) {
                return false;
            }
            this.mShouldCheckMove = false;
        }
        return true;
    }

    public TouchEventDispatcher(LynxUIOwner lynxUIOwner) {
        this.mUIOwner = lynxUIOwner;
        Listener listener = new Listener();
        LynxContext context = this.mUIOwner.getContext();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "TouchEventDispatcher_<init>");
        this.mDetector = new GestureRecognizer(context, listener, transmitHandler);
        this.mActiveUIList = new LinkedList<>();
        this.mActiveClickList = new LinkedList<>();
        this.mDownPoint = new PointF(Float.MIN_VALUE, Float.MIN_VALUE);
        this.mTapSlop = PixelUtils.dipToPx(50.0f);
        this.mMoveSlop = 0.0f;
        this.mShouldCheckMove = true;
        this.mGestureRecognizedUISet = new HashSet<>();
        this.mPropsChangedUISet = new HashSet<>();
        this.mHasTouchPseudo = false;
        this.mHasMultiTouch = false;
        this.mEnableMultiTouch = false;
        this.mActiveUIMap = new HashMap<>();
        this.mActiveTargetMap = new HashMap<>();
        this.mGestureArenaManager = lynxUIOwner.getGestureArenaManager();
    }

    private void deactivatePseudoState(int i) {
        if (eventEmitter() == null) {
            return;
        }
        Iterator<EventTarget> it = this.mActiveUIList.iterator();
        while (it.hasNext()) {
            EventTarget next = it.next();
            if (this.mHasTouchPseudo) {
                eventEmitter().onPseudoStatusChanged(next.getSign(), next.getPseudoStatus(), next.getPseudoStatus() & (~i));
            }
            next.onPseudoStatusChanged(next.getPseudoStatus(), next.getPseudoStatus() & (~i));
        }
    }

    private void onActionDown(MotionEvent motionEvent) {
        if (eventEmitter() == null) {
            return;
        }
        for (EventTarget eventTargetParent = this.mActiveUI; eventTargetParent != null; eventTargetParent = eventTargetParent.parent()) {
            this.mActiveUIList.push(eventTargetParent);
            if (!eventTargetParent.enableTouchPseudoPropagation()) {
                break;
            }
        }
        for (int i = 0; i < this.mActiveUIList.size(); i++) {
            EventTarget eventTarget = this.mActiveUIList.get(i);
            if (this.mHasTouchPseudo) {
                eventEmitter().onPseudoStatusChanged(eventTarget.getSign(), 0, 8);
            }
            eventTarget.onPseudoStatusChanged(0, 8);
        }
    }

    public void fireLongpress(MotionEvent motionEvent) throws JSONException {
        EventTarget eventTarget;
        LynxBaseUI lynxBaseUI;
        int iCanRespondTapOrClick = canRespondTapOrClick(this.mActiveUI);
        int iCanRespondTapOrClickWhenUISlideWithProps = canRespondTapOrClickWhenUISlideWithProps(this.mActiveUI);
        if ((!this.mEnableMultiTouch || !this.mHasMultiTouch) && (eventTarget = this.mActiveUI) != null && iCanRespondTapOrClick == -1 && iCanRespondTapOrClickWhenUISlideWithProps == -1) {
            dispatchEvent(eventTarget, "longpress", motionEvent);
        }
        EventTarget eventTarget2 = this.mActiveUI;
        if (eventTarget2 != null && eventTarget2.getChildrenLynxPageUI() != null && (lynxBaseUI = (LynxBaseUI) this.mActiveUI.getChildrenLynxPageUI().get(String.valueOf(System.identityHashCode(this.mActiveUI)))) != null && lynxBaseUI.getLynxContext() != null && lynxBaseUI.getLynxContext().getTouchEventDispatcher() != null) {
            motionEvent.setLocation(this.mFirstLynxTouchEvent.getViewPoint().getX(), this.mFirstLynxTouchEvent.getViewPoint().getY());
            lynxBaseUI.getLynxContext().getTouchEventDispatcher().fireLongpress(motionEvent);
        }
    }

    public void handleOtherTouchUp(MotionEvent motionEvent) {
        LynxBaseUI lynxBaseUI;
        int actionIndex = motionEvent.getActionIndex();
        if (this.mEnableMultiTouch) {
            if (motionEvent.getPointerId(actionIndex) == 0) {
                onActionUpOrCancel(motionEvent);
            }
            JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
            addMap(javaOnlyMap, motionEvent, actionIndex);
            dispatchEvent("touchend", motionEvent, javaOnlyMap);
        }
        this.mActiveUIMap.remove(Integer.valueOf(motionEvent.getPointerId(actionIndex)));
        EventTarget eventTarget = this.mActiveUI;
        if (eventTarget != null && eventTarget.getChildrenLynxPageUI() != null && (lynxBaseUI = (LynxBaseUI) this.mActiveUI.getChildrenLynxPageUI().get(String.valueOf(System.identityHashCode(this.mActiveUI)))) != null && lynxBaseUI.getLynxContext() != null && lynxBaseUI.getLynxContext().getTouchEventDispatcher() != null) {
            motionEvent.setLocation(this.mFirstLynxTouchEvent.getViewPoint().getX(), this.mFirstLynxTouchEvent.getViewPoint().getY());
            lynxBaseUI.getLynxContext().getTouchEventDispatcher().handleOtherTouchUp(motionEvent);
        }
    }

    public boolean consumeSlideEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        boolean z = true;
        if (action != 0) {
            if (action == 2) {
                if (!this.mCanConsumeSlideEvent) {
                    return false;
                }
                float x = motionEvent.getX() - this.mDownPoint.x;
                float y = motionEvent.getY() - this.mDownPoint.y;
                if (Math.abs(x) <= PixelUtils.dipToPx(10.0f) && Math.abs(y) <= PixelUtils.dipToPx(10.0f)) {
                    requestNativeDisallowIntercept(true);
                    return false;
                }
                if (this.mConsumeSlideEvent == EventTarget.EnableStatus.Undefined) {
                    this.mConsumeSlideEvent = EventTarget.EnableStatus.Disable;
                    double dAtan2 = (Math.atan2(y, x) * 180.0f) / 3.141592653589793d;
                    EventTarget eventTargetParent = this.mActiveUI;
                    while (true) {
                        if (eventTargetParent == null || eventTargetParent.parent() == eventTargetParent) {
                            break;
                        }
                        if (eventTargetParent.consumeSlideEvent((float) dAtan2)) {
                            this.mConsumeSlideEvent = EventTarget.EnableStatus.Enable;
                            break;
                        }
                        eventTargetParent = eventTargetParent.parent();
                    }
                }
            }
            if (this.mConsumeSlideEvent != EventTarget.EnableStatus.Enable) {
                z = false;
            }
            return requestNativeDisallowIntercept(z);
        }
        this.mConsumeSlideEvent = EventTarget.EnableStatus.Undefined;
        this.mCanConsumeSlideEvent = false;
        EventTarget eventTargetParent2 = this.mActiveUI;
        if (eventTargetParent2 != null) {
            while (eventTargetParent2.parent() != eventTargetParent2) {
                if (eventTargetParent2.hasConsumeSlideEventAngles()) {
                    this.mCanConsumeSlideEvent = true;
                }
                eventTargetParent2 = eventTargetParent2.parent();
                if (eventTargetParent2 == null) {
                    break;
                }
            }
        }
        boolean z2 = this.mCanConsumeSlideEvent;
        if (z2) {
            requestNativeDisallowIntercept(z2);
        }
        return false;
    }

    public void fireClick(MotionEvent motionEvent) throws JSONException {
        LynxBaseUI lynxBaseUI;
        if (!this.mActiveClickList.isEmpty() && this.mActiveClickList.getLast() != null) {
            int iCanRespondTapOrClick = canRespondTapOrClick(this.mActiveClickList.getLast());
            int iCanRespondTapOrClickWhenUISlideWithProps = canRespondTapOrClickWhenUISlideWithProps(this.mActiveClickList.getLast());
            if ((!this.mEnableMultiTouch || !this.mHasMultiTouch) && !this.mTouchOutSide && !this.mGestureRecognized && !this.mActiveClickList.isEmpty() && this.mActiveClickList.getLast() != null && iCanRespondTapOrClick == -1 && iCanRespondTapOrClickWhenUISlideWithProps == -1) {
                dispatchEvent(this.mActiveClickList.getLast(), "click", motionEvent);
            }
            EventTarget eventTarget = this.mActiveUI;
            if (eventTarget != null && eventTarget.getChildrenLynxPageUI() != null && (lynxBaseUI = (LynxBaseUI) this.mActiveUI.getChildrenLynxPageUI().get(String.valueOf(System.identityHashCode(this.mActiveUI)))) != null && lynxBaseUI.getLynxContext() != null && lynxBaseUI.getLynxContext().getTouchEventDispatcher() != null) {
                motionEvent.setLocation(this.mFirstLynxTouchEvent.getViewPoint().getX(), this.mFirstLynxTouchEvent.getViewPoint().getY());
                lynxBaseUI.getLynxContext().getTouchEventDispatcher().fireClick(motionEvent);
            }
        }
    }

    public void handleFirstTouchUp(MotionEvent motionEvent) throws JSONException {
        LynxBaseUI lynxBaseUI;
        boolean z;
        EventTarget eventTarget = this.mActiveUI;
        if (eventTarget != null && !eventTarget.ignoreFocus() && !this.mGestureRecognized && canRespondTapOrClick(this.mActiveUI) == -1 && canRespondTapOrClickWhenUISlideWithProps(this.mActiveUI) == -1) {
            EventTarget eventTarget2 = this.mFocusedUI;
            EventTarget eventTarget3 = this.mActiveUI;
            this.mFocusedUI = eventTarget3;
            if (eventTarget3 != eventTarget2) {
                boolean z2 = true;
                if (eventTarget3 != null && eventTarget3.isFocusable()) {
                    EventTarget eventTarget4 = this.mActiveUI;
                    if (eventTarget2 != null && eventTarget2.isFocusable()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    eventTarget4.onFocusChanged(true, z);
                }
                if (eventTarget2 != null && eventTarget2.isFocusable()) {
                    EventTarget eventTarget5 = this.mActiveUI;
                    if (eventTarget5 == null || !eventTarget5.isFocusable()) {
                        z2 = false;
                    }
                    eventTarget2.onFocusChanged(false, z2);
                }
            }
        }
        if (this.mEnableMultiTouch) {
            JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
            addMap(javaOnlyMap, motionEvent, 0);
            dispatchEvent("touchend", motionEvent, javaOnlyMap);
        } else {
            dispatchEvent(this.mActiveUI, "touchend", motionEvent);
        }
        EventTarget eventTarget6 = this.mActiveUI;
        if (eventTarget6 != null && eventTarget6.getChildrenLynxPageUI() != null && (lynxBaseUI = (LynxBaseUI) this.mActiveUI.getChildrenLynxPageUI().get(String.valueOf(System.identityHashCode(this.mActiveUI)))) != null && lynxBaseUI.getLynxContext() != null && lynxBaseUI.getLynxContext().getTouchEventDispatcher() != null) {
            motionEvent.setLocation(this.mFirstLynxTouchEvent.getViewPoint().getX(), this.mFirstLynxTouchEvent.getViewPoint().getY());
            lynxBaseUI.getLynxContext().getTouchEventDispatcher().handleFirstTouchUp(motionEvent);
        }
    }

    public void handleTouchCancel(MotionEvent motionEvent) throws JSONException {
        LynxBaseUI lynxBaseUI;
        if (this.mEnableMultiTouch) {
            JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
            Iterator<EventTargetDetail> it = this.mActiveUIMap.values().iterator();
            while (it.hasNext()) {
                it.next();
                addMap(javaOnlyMap, motionEvent, 0);
            }
            dispatchEvent("touchcancel", motionEvent, javaOnlyMap);
        } else {
            dispatchEvent(this.mActiveUI, "touchcancel", motionEvent);
        }
        onActionUpOrCancel(motionEvent);
        resetEnv();
        EventTarget eventTarget = this.mActiveUI;
        if (eventTarget != null && eventTarget.getChildrenLynxPageUI() != null && (lynxBaseUI = (LynxBaseUI) this.mActiveUI.getChildrenLynxPageUI().get(String.valueOf(System.identityHashCode(this.mActiveUI)))) != null && lynxBaseUI.getLynxContext() != null && lynxBaseUI.getLynxContext().getTouchEventDispatcher() != null) {
            motionEvent.setLocation(this.mFirstLynxTouchEvent.getViewPoint().getX(), this.mFirstLynxTouchEvent.getViewPoint().getY());
            lynxBaseUI.getLynxContext().getTouchEventDispatcher().handleTouchCancel(motionEvent);
        }
    }

    public void handleTouchMove(MotionEvent motionEvent) throws JSONException {
        LynxBaseUI lynxBaseUI;
        if (shouldTriggerMove(motionEvent)) {
            this.mTouchMoving = true;
            if (this.mEnableMultiTouch) {
                JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
                for (int i = 0; i < motionEvent.getPointerCount(); i++) {
                    if (onTouchMove(motionEvent, i)) {
                        addMap(javaOnlyMap, motionEvent, i);
                    }
                }
                dispatchEvent("touchmove", motionEvent, javaOnlyMap);
            } else if (onTouchMove(motionEvent, 0)) {
                dispatchEvent(this.mActiveUI, "touchmove", motionEvent);
            }
        }
        EventTarget eventTarget = this.mActiveUI;
        if (eventTarget != null && eventTarget.getChildrenLynxPageUI() != null && (lynxBaseUI = (LynxBaseUI) this.mActiveUI.getChildrenLynxPageUI().get(String.valueOf(System.identityHashCode(this.mActiveUI)))) != null && lynxBaseUI.getLynxContext() != null && lynxBaseUI.getLynxContext().getTouchEventDispatcher() != null) {
            motionEvent.setLocation(this.mFirstLynxTouchEvent.getViewPoint().getX(), this.mFirstLynxTouchEvent.getViewPoint().getY());
            lynxBaseUI.getLynxContext().getTouchEventDispatcher().handleTouchMove(motionEvent);
        }
    }

    public void fireTap(MotionEvent motionEvent) throws JSONException {
        LynxBaseUI lynxBaseUI;
        int iCanRespondTapOrClick = canRespondTapOrClick(this.mActiveUI);
        int iCanRespondTapOrClickWhenUISlideWithProps = canRespondTapOrClickWhenUISlideWithProps(this.mActiveUI);
        if ((!this.mEnableMultiTouch || !this.mHasMultiTouch) && !this.mGestureRecognized && !this.mTouchMoved && iCanRespondTapOrClick == -1 && iCanRespondTapOrClickWhenUISlideWithProps == -1) {
            if (LynxEnv.inst().isHighlightTouchEnabled()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("LynxTouchEventDispatcher: fire tap for target ");
                sb.append(this.mActiveUI.getSign());
                showMessageOnConsole(StringBuilderCache.release(sb), LogBoxLogLevel.Info.ordinal());
            }
            dispatchEvent(this.mActiveUI, "tap", motionEvent);
        } else {
            if (LynxEnv.inst().isHighlightTouchEnabled()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("LynxTouchEventDispatcher: tap failed due to [gesture] ");
                sb2.append(this.mGestureRecognized);
                sb2.append(", [move] ");
                sb2.append(this.mTouchMoved);
                sb2.append(", [slide] ");
                sb2.append(iCanRespondTapOrClick);
                sb2.append(", [props] ");
                sb2.append(iCanRespondTapOrClickWhenUISlideWithProps);
                showMessageOnConsole(StringBuilderCache.release(sb2), LogBoxLogLevel.Warn.ordinal());
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("tap failed:");
            sb3.append(this.mGestureRecognized);
            sb3.append(" ");
            sb3.append(this.mTouchMoved);
            sb3.append(" ");
            sb3.append(iCanRespondTapOrClick);
            sb3.append(" ");
            sb3.append(iCanRespondTapOrClickWhenUISlideWithProps);
            LLog.i("LynxTouchEventDispatcher", StringBuilderCache.release(sb3));
        }
        EventTarget eventTarget = this.mActiveUI;
        if (eventTarget != null && eventTarget.getChildrenLynxPageUI() != null && (lynxBaseUI = (LynxBaseUI) this.mActiveUI.getChildrenLynxPageUI().get(String.valueOf(System.identityHashCode(this.mActiveUI)))) != null && lynxBaseUI.getLynxContext() != null && lynxBaseUI.getLynxContext().getTouchEventDispatcher() != null) {
            motionEvent.setLocation(this.mFirstLynxTouchEvent.getViewPoint().getX(), this.mFirstLynxTouchEvent.getViewPoint().getY());
            lynxBaseUI.getLynxContext().getTouchEventDispatcher().fireTap(motionEvent);
        }
    }

    private int checkCanRespondTapOrClick(EventTarget eventTarget, HashSet hashSet) {
        if (eventTarget == null) {
            return 0;
        }
        if (hashSet != null && !hashSet.isEmpty()) {
            while (eventTarget.parent() != eventTarget) {
                if (hashSet.contains(Integer.valueOf(eventTarget.getSign()))) {
                    return eventTarget.getSign();
                }
                eventTarget = eventTarget.parent();
                if (eventTarget == null) {
                    break;
                }
            }
        }
        return -1;
    }

    private LynxTouchEvent.Point convertToViewPoint(EventTarget eventTarget, LynxTouchEvent.Point point) {
        if (eventTarget instanceof LynxBaseUI) {
            RectF rectFConvertRectFromUIToRootUI = LynxUIHelper.convertRectFromUIToRootUI((LynxBaseUI) eventTarget, new RectF(0.0f, 0.0f, r6.getWidth(), r6.getHeight()));
            return new LynxTouchEvent.Point(point.getX() - rectFConvertRectFromUIToRootUI.left, point.getY() - rectFConvertRectFromUIToRootUI.top);
        }
        return point;
    }

    private void showMessageOnConsole(String str, int i) {
        LynxBaseInspectorOwner baseInspectorOwner;
        if (this.mUIOwner.getRootUI() == null || this.mUIOwner.getRootUI().getBodyView() == null || (baseInspectorOwner = ((LynxView) this.mUIOwner.getRootUI().getBodyView()).getBaseInspectorOwner()) == null) {
            return;
        }
        baseInspectorOwner.showMessageOnConsole(str, i);
    }

    private boolean eventOutSideActiveList(MotionEvent motionEvent, EventTarget eventTarget) {
        LynxUIOwner lynxUIOwner = this.mUIOwner;
        if (lynxUIOwner == null || lynxUIOwner.getRootUI() == null) {
            return true;
        }
        LinkedList linkedList = new LinkedList();
        while (eventTarget != null) {
            linkedList.push(eventTarget);
            eventTarget = eventTarget.parent();
        }
        if (linkedList.size() < this.mActiveClickList.size()) {
            return true;
        }
        for (int i = 0; i < this.mActiveClickList.size(); i++) {
            EventTarget eventTarget2 = this.mActiveClickList.get(i);
            if (eventTarget2 == null || eventTarget2 != linkedList.get(i)) {
                return true;
            }
        }
        return false;
    }

    public boolean onTouchEvent(MotionEvent motionEvent, UIGroup uIGroup) throws JSONException {
        this.mTimestamp = System.currentTimeMillis();
        if (motionEvent.getActionMasked() == 0) {
            if (!handleFirstTouchDown(motionEvent, uIGroup)) {
                return false;
            }
        } else if (motionEvent.getActionMasked() == 5) {
            handleOtherTouchDown(motionEvent, uIGroup);
        } else if (this.mActiveUI != null && !this.mActiveUIMap.isEmpty()) {
            if (this.mActiveUI.eventThrough()) {
                return false;
            }
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        if (actionMasked == 6) {
                            handleOtherTouchUp(motionEvent);
                        }
                    } else {
                        handleTouchCancel(motionEvent);
                    }
                } else {
                    handleTouchMove(motionEvent);
                }
            } else {
                handleFirstTouchUp(motionEvent);
                onActionUpOrCancel(motionEvent);
                fireClick(motionEvent);
                fireTap(motionEvent);
                resetEnv();
            }
        }
        EventTarget eventTarget = this.mActiveUI;
        if (eventTarget != null && eventTarget.eventThrough()) {
            return false;
        }
        EventTarget eventTarget2 = this.mActiveUI;
        if (eventTarget2 != null) {
            eventTarget2.dispatchTouch(motionEvent);
        }
        this.mDetector.onTouchEvent(motionEvent);
        GestureArenaManager gestureArenaManager = this.mGestureArenaManager;
        if (gestureArenaManager != null) {
            gestureArenaManager.dispatchTouchEventToArena(motionEvent, this.mFirstLynxTouchEvent);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean onTouchMove(android.view.MotionEvent r8, int r9) {
        /*
            r7 = this;
            java.util.HashMap<java.lang.Integer, com.lynx.tasm.behavior.TouchEventDispatcher$EventTargetDetail> r1 = r7.mActiveUIMap
            int r0 = r8.getPointerId(r9)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r6 = r1.get(r0)
            com.lynx.tasm.behavior.TouchEventDispatcher$EventTargetDetail r6 = (com.lynx.tasm.behavior.TouchEventDispatcher.EventTargetDetail) r6
            r3 = 1
            if (r6 == 0) goto Ld8
            android.graphics.PointF r2 = r6.getPrePoint()
            android.graphics.PointF r4 = r6.getDownPoint()
            boolean r0 = r7.mEnableMultiTouch
            if (r0 != 0) goto L21
            android.graphics.PointF r4 = r7.mDownPoint
        L21:
            float r1 = r2.x
            float r0 = r8.getX(r9)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 != 0) goto L9a
            float r1 = r2.y
            float r0 = r8.getY(r9)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 != 0) goto L9a
            r5 = 0
            r4 = 0
        L37:
            r6.setPrePoint(r2)
            if (r4 == 0) goto L99
            com.lynx.tasm.behavior.LynxUIOwner r0 = r7.mUIOwner
            com.lynx.tasm.behavior.ui.UIBody r0 = r0.getRootUI()
            com.lynx.tasm.behavior.event.EventTarget r2 = r7.findUI(r8, r9, r0)
            boolean r0 = r7.mGestureRecognized
            r1 = -1
            if (r0 != 0) goto L6c
            java.util.LinkedList<com.lynx.tasm.behavior.event.EventTarget> r0 = r7.mActiveClickList
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L61
            java.util.LinkedList<com.lynx.tasm.behavior.event.EventTarget> r0 = r7.mActiveClickList
            java.lang.Object r0 = r0.getLast()
            com.lynx.tasm.behavior.event.EventTarget r0 = (com.lynx.tasm.behavior.event.EventTarget) r0
            int r0 = r7.canRespondTapOrClick(r0)
            if (r0 != r1) goto L6c
        L61:
            boolean r0 = r7.mTouchOutSide
            if (r0 != 0) goto L6c
            boolean r0 = r7.eventOutSideActiveList(r8, r2)
            if (r0 != 0) goto L6c
            r3 = 0
        L6c:
            r7.mTouchOutSide = r3
            java.util.LinkedList<com.lynx.tasm.behavior.event.EventTarget> r0 = r7.mActiveUIList
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L7e
            boolean r0 = r7.mEnableMultiTouch
            if (r0 != 0) goto L7e
            boolean r0 = r7.mTouchMoved
            if (r0 != 0) goto L94
        L7e:
            boolean r0 = r7.mEnableMultiTouch
            if (r0 == 0) goto L84
            if (r5 != 0) goto L94
        L84:
            com.lynx.tasm.behavior.event.EventTarget r0 = r7.mActiveUI
            int r0 = r7.canRespondTapOrClick(r0)
            if (r0 != r1) goto L94
            com.lynx.tasm.behavior.event.EventTarget r0 = r7.mActiveUI
            int r0 = r7.canRespondTapOrClickWhenUISlideWithProps(r0)
            if (r0 == r1) goto L99
        L94:
            r0 = 8
            r7.deactivatePseudoState(r0)
        L99:
            return r4
        L9a:
            float r1 = r4.x
            float r0 = r8.getX(r9)
            float r1 = r1 - r0
            float r1 = java.lang.Math.abs(r1)
            float r0 = r7.mTapSlop
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 > 0) goto Lbc
            float r1 = r4.y
            float r0 = r8.getY(r9)
            float r1 = r1 - r0
            float r1 = java.lang.Math.abs(r1)
            float r0 = r7.mTapSlop
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto Ld6
        Lbc:
            r7.mTouchMoved = r3
            int r0 = r8.getPointerId(r9)
            if (r0 != 0) goto Ld6
            r5 = 1
        Lc5:
            float r0 = r8.getX(r9)
            r2.x = r0
            float r0 = r8.getY(r9)
            r2.y = r0
            r7.mPrePoint = r2
            r4 = 1
            goto L37
        Ld6:
            r5 = 0
            goto Lc5
        Ld8:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.behavior.TouchEventDispatcher.onTouchMove(android.view.MotionEvent, int):boolean");
    }

    public boolean handleFirstTouchDown(MotionEvent motionEvent, UIGroup uIGroup) throws JSONException {
        UIGroup uIGroup2;
        EventTarget eventTargetFindUI = findUI(motionEvent, 0, uIGroup);
        this.mActiveUI = eventTargetFindUI;
        if (eventTargetFindUI != null && eventTargetFindUI.eventThrough()) {
            return false;
        }
        initTouchEnv(motionEvent);
        initClickEnv();
        this.mActiveUIMap.put(Integer.valueOf(motionEvent.getPointerId(0)), new EventTargetDetail(this.mActiveUI, motionEvent.getX(0), motionEvent.getY(0)));
        this.mActiveTargetMap.put(Integer.valueOf(this.mActiveUI.getSign()), this.mActiveUI);
        GestureArenaManager gestureArenaManager = this.mGestureArenaManager;
        if (gestureArenaManager != null) {
            gestureArenaManager.setActiveUIToArenaAtDownEvent(this.mActiveUI);
        }
        int longPressTimeout = ViewConfiguration.getLongPressTimeout();
        if (this.mUIOwner.getContext().getLongPressDuration() >= 0) {
            longPressTimeout = this.mUIOwner.getContext().getLongPressDuration();
        }
        this.mDetector.setLongPressTimeout(longPressTimeout);
        if (this.mEnableMultiTouch) {
            JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
            addMap(javaOnlyMap, motionEvent, 0);
            dispatchEvent("touchstart", motionEvent, javaOnlyMap);
        } else {
            dispatchEvent(this.mActiveUI, "touchstart", motionEvent);
        }
        onActionDown(motionEvent);
        EventTarget eventTarget = this.mActiveUI;
        if (eventTarget != null && eventTarget.getChildrenLynxPageUI() != null && (uIGroup2 = (UIGroup) this.mActiveUI.getChildrenLynxPageUI().get(String.valueOf(System.identityHashCode(this.mActiveUI)))) != null && uIGroup2.getLynxContext() != null && uIGroup2.getLynxContext().getTouchEventDispatcher() != null) {
            motionEvent.setLocation(this.mFirstLynxTouchEvent.getViewPoint().getX(), this.mFirstLynxTouchEvent.getViewPoint().getY());
            uIGroup2.getLynxContext().getTouchEventDispatcher().handleFirstTouchDown(motionEvent, uIGroup2);
            return true;
        }
        return true;
    }

    public void handleOtherTouchDown(MotionEvent motionEvent, UIGroup uIGroup) {
        UIGroup uIGroup2;
        this.mHasMultiTouch = true;
        int actionIndex = motionEvent.getActionIndex();
        EventTarget eventTargetFindUI = findUI(motionEvent, actionIndex, uIGroup);
        this.mActiveUIMap.put(Integer.valueOf(motionEvent.getPointerId(actionIndex)), new EventTargetDetail(eventTargetFindUI, motionEvent.getX(actionIndex), motionEvent.getY(actionIndex)));
        this.mActiveTargetMap.put(Integer.valueOf(eventTargetFindUI.getSign()), eventTargetFindUI);
        if (this.mEnableMultiTouch) {
            JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
            addMap(javaOnlyMap, motionEvent, actionIndex);
            dispatchEvent("touchstart", motionEvent, javaOnlyMap);
        }
        EventTarget eventTarget = this.mActiveUI;
        if (eventTarget != null && eventTarget.getChildrenLynxPageUI() != null && (uIGroup2 = (UIGroup) this.mActiveUI.getChildrenLynxPageUI().get(String.valueOf(System.identityHashCode(this.mActiveUI)))) != null && uIGroup2.getLynxContext() != null && uIGroup2.getLynxContext().getTouchEventDispatcher() != null) {
            motionEvent.setLocation(this.mFirstLynxTouchEvent.getViewPoint().getX(), this.mFirstLynxTouchEvent.getViewPoint().getY());
            uIGroup2.getLynxContext().getTouchEventDispatcher().handleOtherTouchDown(motionEvent, uIGroup2);
        }
    }

    public void onActionMove(MotionEvent motionEvent, EventTarget eventTarget) {
        LynxUIOwner lynxUIOwner = this.mUIOwner;
        if (lynxUIOwner != null && lynxUIOwner.getRootUI() != null && !this.mActiveUIList.isEmpty() && eventEmitter() != null) {
            LinkedList linkedList = new LinkedList();
            while (eventTarget != null) {
                linkedList.push(eventTarget);
                if (!eventTarget.enableTouchPseudoPropagation()) {
                    break;
                } else {
                    eventTarget = eventTarget.parent();
                }
            }
            int i = -1;
            for (int i2 = 0; i2 < this.mActiveUIList.size() && i2 < linkedList.size(); i2++) {
                if (this.mActiveUIList.get(i2).getSign() != ((EventTarget) linkedList.get(i2)).getSign()) {
                    break;
                }
                i = i2;
            }
            for (int size = this.mActiveUIList.size() - 1; size >= i + 1; size--) {
                EventTarget eventTarget2 = this.mActiveUIList.get(size);
                if (this.mHasTouchPseudo) {
                    eventEmitter().onPseudoStatusChanged(eventTarget2.getSign(), 8, 0);
                }
                eventTarget2.onPseudoStatusChanged(8, 0);
                this.mActiveUIList.remove(size);
            }
        }
    }

    private EventTarget findUI(MotionEvent motionEvent, int i, UIGroup uIGroup) {
        if (uIGroup == null) {
            uIGroup = this.mUIOwner.getRootUI();
        }
        return uIGroup.hitTest(motionEvent.getX(i), motionEvent.getY(i));
    }

    private void dispatchEvent(String str, MotionEvent motionEvent, JavaOnlyMap javaOnlyMap) {
        LynxTouchEvent lynxTouchEventInitialFirstLynxTouchEvent = initialFirstLynxTouchEvent(this.mActiveUI, str, motionEvent);
        this.mFirstLynxTouchEvent = lynxTouchEventInitialFirstLynxTouchEvent;
        lynxTouchEventInitialFirstLynxTouchEvent.setMotionEvent(motionEvent);
        LynxTouchEvent lynxTouchEvent = new LynxTouchEvent(str, javaOnlyMap);
        lynxTouchEvent.setMotionEvent(motionEvent);
        lynxTouchEvent.setActiveTargetMap(this.mActiveTargetMap);
        lynxTouchEvent.setTarget(this.mActiveUI);
        lynxTouchEvent.setTimestamp(this.mTimestamp);
        GestureArenaManager gestureArenaManager = this.mGestureArenaManager;
        if (gestureArenaManager != null) {
            gestureArenaManager.dispatchBubbleTouchEvent(str, this.mFirstLynxTouchEvent);
        }
        eventEmitter().sendMultiTouchEvent(lynxTouchEvent);
    }

    private LynxTouchEvent initialFirstLynxTouchEvent(EventTarget eventTarget, String str, MotionEvent motionEvent) {
        LynxTouchEvent.Point point = new LynxTouchEvent.Point(motionEvent.getX(), motionEvent.getY());
        PointF pointFConvertPointFromUIToScreen = LynxUIHelper.convertPointFromUIToScreen(this.mUIOwner.getRootUI(), new PointF(point.getX(), point.getY()));
        return new LynxTouchEvent(eventTarget.getSign(), str, new LynxTouchEvent.Point(pointFConvertPointFromUIToScreen.x, pointFConvertPointFromUIToScreen.y), point, this.mTargetPoint);
    }

    private void addMap(JavaOnlyMap javaOnlyMap, MotionEvent motionEvent, int i) {
        LynxTouchEvent.Point pointConvertToViewPoint;
        EventTargetDetail eventTargetDetail = this.mActiveUIMap.get(Integer.valueOf(motionEvent.getPointerId(i)));
        if (eventTargetDetail == null) {
            return;
        }
        EventTarget ui = eventTargetDetail.getUI();
        String strValueOf = String.valueOf(ui.getSign());
        ReadableArray array = javaOnlyMap.getArray(strValueOf);
        JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
        LynxTouchEvent.Point point = new LynxTouchEvent.Point(motionEvent.getX(i), motionEvent.getY(i));
        if (ui instanceof LynxBaseUI) {
            pointConvertToViewPoint = convertToViewPoint(ui, point);
        } else {
            pointConvertToViewPoint = point;
        }
        PointF pointFConvertPointFromUIToScreen = LynxUIHelper.convertPointFromUIToScreen(this.mUIOwner.getRootUI(), new PointF(point.getX(), point.getY()));
        LynxTouchEvent.Point point2 = new LynxTouchEvent.Point(pointFConvertPointFromUIToScreen.x, pointFConvertPointFromUIToScreen.y);
        javaOnlyArray.add(Integer.valueOf(motionEvent.getPointerId(i)));
        javaOnlyArray.add(Float.valueOf(point2.getX()));
        javaOnlyArray.add(Float.valueOf(point2.getY()));
        javaOnlyArray.add(Float.valueOf(point.getX()));
        javaOnlyArray.add(Float.valueOf(point.getY()));
        javaOnlyArray.add(Float.valueOf(pointConvertToViewPoint.getX()));
        javaOnlyArray.add(Float.valueOf(pointConvertToViewPoint.getY()));
        if (array != null) {
            array.asArrayList().add(javaOnlyArray);
            return;
        }
        JavaOnlyArray javaOnlyArray2 = new JavaOnlyArray();
        javaOnlyArray2.add(javaOnlyArray);
        javaOnlyMap.putArray(strValueOf, javaOnlyArray2);
    }

    private void dispatchEvent(EventTarget eventTarget, String str, MotionEvent motionEvent) throws JSONException {
        this.mTargetPoint = convertToViewPoint(this.mActiveUI, new LynxTouchEvent.Point(motionEvent.getX(0), motionEvent.getY(0)));
        LynxTouchEvent.Point point = new LynxTouchEvent.Point(motionEvent.getX(0), motionEvent.getY(0));
        PointF pointFConvertPointFromUIToScreen = LynxUIHelper.convertPointFromUIToScreen(this.mUIOwner.getRootUI(), new PointF(point.getX(), point.getY()));
        LynxTouchEvent lynxTouchEvent = new LynxTouchEvent(eventTarget.getSign(), str, new LynxTouchEvent.Point(pointFConvertPointFromUIToScreen.x, pointFConvertPointFromUIToScreen.y), point, this.mTargetPoint);
        this.mFirstLynxTouchEvent = lynxTouchEvent;
        lynxTouchEvent.setMotionEvent(motionEvent);
        this.mFirstLynxTouchEvent.setTarget(this.mActiveUI);
        this.mFirstLynxTouchEvent.setTimestamp(this.mTimestamp);
        if ("touchstart".equals(str)) {
            inspectHitTarget();
            if (LynxEnv.inst().isHighlightTouchEnabled()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("LynxTouchEventDispatcher: hit the target with sign = ");
                sb.append(eventTarget.getSign());
                showMessageOnConsole(StringBuilderCache.release(sb), LogBoxLogLevel.Info.ordinal());
            }
        }
        if (eventEmitter() == null) {
            LLog.i("LynxTouchEventDispatcher", "dispatchEvent failed since eventEmitter() null");
            return;
        }
        GestureArenaManager gestureArenaManager = this.mGestureArenaManager;
        if (gestureArenaManager != null) {
            gestureArenaManager.dispatchBubbleTouchEvent(str, this.mFirstLynxTouchEvent);
        }
        eventEmitter().sendTouchEvent(this.mFirstLynxTouchEvent);
    }

    public void setAttributeByInvokeCDP(JSONObject jSONObject, JSONObject jSONObject2, LynxBaseInspectorOwner lynxBaseInspectorOwner, String str) throws JSONException {
        Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("\"cssText\"\\s*:\\s*\"([^\"]*)\"").matcher(str);
        if (matcher.find()) {
            this.mPreTargetInlineCSSText = matcher.group(1);
        }
        StringBuilder sb = StringBuilderCache.get();
        String str2 = this.mPreTargetInlineCSSText;
        if (str2 == null) {
            str2 = "";
        }
        sb.append(str2);
        sb.append("background-color:#9CC4E6;border-width:2px;border-color:red;");
        String strRelease = StringBuilderCache.release(sb);
        jSONObject.put("method", "DOM.setAttributesAsText");
        jSONObject2.put("text", String.format("style=\"%s\"", strRelease));
        jSONObject2.put("name", "style");
        jSONObject.put("params", jSONObject2);
        lynxBaseInspectorOwner.invokeCDPFromSDK(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), new InterfaceC2292461EhV() { // from class: com.lynx.tasm.behavior.TouchEventDispatcher.3
            public void onResult(String str3) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("DOM.setAttributesAsText:");
                sb2.append(str3);
                LLog.i("LynxTouchEventDispatcher", StringBuilderCache.release(sb2));
            }
        });
    }
}
