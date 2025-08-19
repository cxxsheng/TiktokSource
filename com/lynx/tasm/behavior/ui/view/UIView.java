package com.lynx.tasm.behavior.ui.view;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.ui.accessibility.CustomAccessibilityDelegateCompat;
import com.lynx.tasm.behavior.ui.utils.LynxMask;
import com.lynx.tasm.behavior.ui.utils.MaskDrawable;
import com.lynx.tasm.event.EventsListener;
import com.lynx.tasm.event.LynxImpressionEvent;
import com.lynx.tasm.gesture.GestureArenaMember;
import com.lynx.tasm.gesture.detector.GestureDetector;
import com.lynx.tasm.gesture.handler.BaseGestureHandler;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes46.dex */
public class UIView extends UISimpleView<AndroidView> implements GestureArenaMember {
    @Override // com.lynx.tasm.gesture.GestureArenaMember
    public boolean canConsumeGesture(float f, float f2) {
        return true;
    }

    @LynxProp(name = "copyable")
    public void copyable(boolean z) {
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup
    public boolean enableAutoClipRadius() {
        return true;
    }

    @Override // com.lynx.tasm.gesture.GestureArenaMember
    public int getMemberScrollX() {
        return 0;
    }

    @Override // com.lynx.tasm.gesture.GestureArenaMember
    public int getMemberScrollY() {
        return 0;
    }

    @Override // com.lynx.tasm.gesture.GestureArenaMember
    public boolean isAtBorder(boolean z) {
        return false;
    }

    @Override // com.lynx.tasm.gesture.GestureArenaMember
    public void onGestureScrollBy(float f, float f2) {
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void destroy() {
        super.destroy();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.gesture.GestureArenaMember
    public Map<Integer, BaseGestureHandler> getGestureHandlers() {
        return super.getGestureHandlers();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public int getInitialOverflowType() {
        return !this.mContext.getDefaultOverflowVisible() ? 1 : 0;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public void initAccessibilityDelegate() {
        super.initAccessibilityDelegate();
        T t2 = this.mView;
        if (t2 != 0) {
            ViewCompat.setAccessibilityDelegate(t2, new CustomAccessibilityDelegateCompat(this));
        }
    }

    @Override // com.lynx.tasm.gesture.GestureArenaMember
    public void onInvalidate() {
        if (!isEnableNewGesture()) {
            return;
        }
        ViewCompat.postInvalidateOnAnimation(this.mView);
    }

    private MaskDrawable getMaskDrawable() {
        LynxMask lynxMask = this.mLynxMask;
        if (lynxMask != null && lynxMask.getDrawable() != null) {
            return this.mLynxMask.getDrawable();
        }
        return null;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onPropsUpdated() {
        T t2 = this.mView;
        if (t2 != 0) {
            ((AndroidView) t2).setNativeInteractionEnabled(this.nativeInteractionEnabled);
            ((AndroidView) this.mView).setConsumeHoverEvent(this.mConsumeHoverEvent);
        }
        super.onPropsUpdated();
    }

    public UIView(Context context) {
        super((LynxContext) context);
    }

    public AndroidView onCreateView(Context context) {
        return new AndroidView(context);
    }

    @LynxProp(defaultInt = 0, name = "blur-sampling")
    public void setBlurSampling(int i) {
        ((AndroidView) this.mView).setBlurSampling(i);
    }

    @LynxProp(name = "impression_id")
    public void setImpressionId(String str) {
        ((AndroidView) this.mView).setImpressionId(str);
    }

    public UIView(LynxContext lynxContext) {
        super(lynxContext);
        if (lynxContext.getDefaultOverflowVisible()) {
            this.mOverflow = 3;
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public AndroidView createView(Context context) {
        AndroidView androidViewOnCreateView = onCreateView(context);
        androidViewOnCreateView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.lynx.tasm.behavior.ui.view.UIView.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                Map<String, EventsListener> map;
                if (view == UIView.this.getView() && (map = UIView.this.mEvents) != null && map.containsKey("attach")) {
                    LynxImpressionEvent lynxImpressionEventCreateAttachEvent = LynxImpressionEvent.createAttachEvent(UIView.this.getSign());
                    HashMap<String, Object> map2 = new HashMap<>();
                    map2.put("impression_id", ((AndroidView) UIView.this.getView()).getImpressionId());
                    lynxImpressionEventCreateAttachEvent.setParmas("params", map2);
                    if (UIView.this.getLynxContext().getEventEmitter() != null) {
                        UIView.this.getLynxContext().getEventEmitter().sendCustomEvent(lynxImpressionEventCreateAttachEvent);
                    }
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                Map<String, EventsListener> map;
                if (view == UIView.this.getView() && (map = UIView.this.mEvents) != null && map.containsKey("detach")) {
                    LynxImpressionEvent lynxImpressionEventCreateDetachEvent = LynxImpressionEvent.createDetachEvent(UIView.this.getSign());
                    HashMap<String, Object> map2 = new HashMap<>();
                    map2.put("impression_id", ((AndroidView) UIView.this.getView()).getImpressionId());
                    lynxImpressionEventCreateDetachEvent.setParmas("params", map2);
                    if (UIView.this.getLynxContext().getEventEmitter() != null) {
                        UIView.this.getLynxContext().getEventEmitter().sendCustomEvent(lynxImpressionEventCreateDetachEvent);
                    }
                }
            }
        });
        return androidViewOnCreateView;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void interceptGesture(boolean z) {
        super.interceptGesture(z);
        ((AndroidView) this.mView).interceptGesture(z);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setGestureDetectors(Map<Integer, GestureDetector> map) {
        super.setGestureDetectors(map);
        if (map != null && !map.isEmpty()) {
            ((AndroidView) this.mView).setGestureManager(getGestureArenaManager());
        }
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.IDrawChildHook
    public void afterDraw(Canvas canvas) {
        super.afterDraw(canvas);
        if (getMaskDrawable() != null) {
            getMaskDrawable().setBounds(0, 0, getWidth(), getHeight());
            getMaskDrawable().draw(canvas);
        }
    }
}
