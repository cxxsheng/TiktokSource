package com.lynx.tasm.behavior.ui;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.lynx.tasm.LynxBooleanOption;
import com.lynx.tasm.PageConfig;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.event.EventTarget;
import com.lynx.tasm.behavior.ui.IDrawChildHook;
import com.lynx.tasm.behavior.ui.accessibility.LynxAccessibilityWrapper;
import com.lynx.tasm.performance.TimingCollector;
import com.lynx.tasm.performance.longtasktiming.LynxLongTaskMonitor;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* loaded from: classes46.dex */
public class UIBody extends UIGroup<UIBodyView> {
    public LynxAccessibilityWrapper mA11yWrapper;
    public UIBodyView mBodyView;
    public HashMap<String, EventTarget> mChildrenLynxPageUI;
    public EventTarget mParentLynxPageUI;

    public static class UIBodyView extends FrameLayout implements IDrawChildHook.IDrawChildHookBinding {
        public LynxAccessibilityWrapper mA11yWrapper;
        public IDrawChildHook mDrawChildHook;
        public boolean mHasMeaningfulLayout;
        public boolean mHasMeaningfulPaint;
        public boolean mHasPendingRequestLayout;
        public int mInstanceId;
        public boolean mInterceptRequestLayout;
        public boolean mIsChildLynxPageUI;
        public long mMeaningfulPaintTiming;
        public WeakReference<TimingCollector> mTimingCollector;

        public interface attachLynxPageUICallback {
            void attachLynxPageUI(WeakReference<Object> weakReference);
        }

        public boolean com_lynx_tasm_behavior_ui_UIBody$UIBodyView__onTouchEvent$___twin___(MotionEvent motionEvent) {
            return super.onTouchEvent(motionEvent);
        }

        public boolean isAccessibilityDisabled() {
            return false;
        }

        public void notifyMeaningfulLayout() {
            this.mHasMeaningfulLayout = true;
        }

        @Override // android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            return com_lynx_tasm_behavior_ui_UIBody$UIBodyView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
        }

        public void setAttachLynxPageUICallback(attachLynxPageUICallback attachlynxpageuicallback) {
        }

        public boolean HasPendingRequestLayout() {
            return this.mHasPendingRequestLayout;
        }

        public long getMeaningfulPaintTiming() {
            return this.mMeaningfulPaintTiming;
        }

        public boolean isChildLynxPageUI() {
            return this.mIsChildLynxPageUI;
        }

        public void clearMeaningfulFlag() {
            this.mHasMeaningfulLayout = false;
            this.mHasMeaningfulPaint = false;
            this.mMeaningfulPaintTiming = 0L;
        }

        @Override // android.view.View, android.view.ViewParent
        public void requestLayout() {
            if (this.mInterceptRequestLayout) {
                this.mHasPendingRequestLayout = true;
            } else {
                this.mHasPendingRequestLayout = false;
                super.requestLayout();
            }
        }

        public LynxBooleanOption getLongTaskMonitorEnabled() {
            LynxBooleanOption lynxBooleanOption = LynxBooleanOption.UNSET;
            Context context = getContext();
            if (context instanceof LynxContext) {
                return ((LynxContext) context).getLongTaskMonitorEnabled();
            }
            return lynxBooleanOption;
        }

        public void SetShouldInterceptRequestLayout(boolean z) {
            this.mInterceptRequestLayout = z;
        }

        public void bindDrawChildHook(IDrawChildHook iDrawChildHook) {
            this.mDrawChildHook = iDrawChildHook;
        }

        @Override // android.view.ViewGroup
        public void setChildrenDrawingOrderEnabled(boolean z) {
            super.setChildrenDrawingOrderEnabled(z);
        }

        public void setInstanceId(int i) {
            this.mInstanceId = i;
        }

        public void setIsChildLynxPageUI(boolean z) {
            this.mIsChildLynxPageUI = z;
        }

        public void setLynxAccessibilityWrapper(LynxAccessibilityWrapper lynxAccessibilityWrapper) {
            this.mA11yWrapper = lynxAccessibilityWrapper;
        }

        public void setTimingCollector(TimingCollector timingCollector) {
            this.mTimingCollector = new WeakReference<>(timingCollector);
        }

        public UIBodyView(Context context) {
            super(context);
            this.mTimingCollector = new WeakReference<>(null);
            this.mInstanceId = -1;
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchHoverEvent(MotionEvent motionEvent) {
            if (isAccessibilityDisabled()) {
                return super.dispatchHoverEvent(motionEvent);
            }
            LynxAccessibilityWrapper lynxAccessibilityWrapper = this.mA11yWrapper;
            if (lynxAccessibilityWrapper != null) {
                if (lynxAccessibilityWrapper.enableHelper()) {
                    return super.dispatchHoverEvent(motionEvent);
                }
                if (this.mA11yWrapper.onHoverEvent(this, motionEvent)) {
                    return true;
                }
            }
            return onHoverEvent(motionEvent);
        }

        @Override // android.view.ViewGroup, android.view.View
        public void dispatchDraw(Canvas canvas) {
            if (TraceEvent.enableTrace()) {
                HashMap map = new HashMap();
                map.put("instance_id", String.valueOf(this.mInstanceId));
                TraceEvent.beginSection("LynxTemplateRender.Draw", map);
            }
            boolean zWillProcessTask = LynxLongTaskMonitor.willProcessTask("LynxTemplateRender.Draw", this.mInstanceId, getLongTaskMonitorEnabled());
            IDrawChildHook iDrawChildHook = this.mDrawChildHook;
            if (iDrawChildHook != null) {
                iDrawChildHook.beforeDispatchDraw(canvas);
            }
            super.dispatchDraw(canvas);
            IDrawChildHook iDrawChildHook2 = this.mDrawChildHook;
            if (iDrawChildHook2 != null) {
                iDrawChildHook2.afterDispatchDraw(canvas);
            }
            if (this.mHasMeaningfulLayout && !this.mHasMeaningfulPaint) {
                TraceEvent.instant(1L, "FirstMeaningfulPaint");
                this.mMeaningfulPaintTiming = System.currentTimeMillis();
                this.mHasMeaningfulPaint = true;
            }
            TimingCollector timingCollector = this.mTimingCollector.get();
            if (timingCollector != null) {
                timingCollector.markDrawEndTimingIfNeeded();
            }
            if (zWillProcessTask) {
                LynxLongTaskMonitor.didProcessTask();
            }
            TraceEvent.endSection("LynxTemplateRender.Draw");
        }

        @Override // android.view.ViewGroup
        public int getChildDrawingOrder(int i, int i2) {
            IDrawChildHook iDrawChildHook = this.mDrawChildHook;
            if (iDrawChildHook != null) {
                return iDrawChildHook.getChildDrawingOrder(i, i2);
            }
            return super.getChildDrawingOrder(i, i2);
        }

        public UIBodyView(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.mTimingCollector = new WeakReference<>(null);
            this.mInstanceId = -1;
        }

        public static boolean com_lynx_tasm_behavior_ui_UIBody$UIBodyView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(UIBodyView uIBodyView, MotionEvent motionEvent) {
            Boolean boolValueOf = Boolean.valueOf(uIBodyView.com_lynx_tasm_behavior_ui_UIBody$UIBodyView__onTouchEvent$___twin___(motionEvent));
            if (boolValueOf != null) {
                boolean zBooleanValue = boolValueOf.booleanValue();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        v2.LIZJ(zBooleanValue, motionEvent, uIBodyView);
                    }
                } catch (Exception unused) {
                }
                return zBooleanValue;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
        }

        @Override // android.view.ViewGroup, android.view.ViewParent
        public boolean requestSendAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            if (isAccessibilityDisabled()) {
                return super.requestSendAccessibilityEvent(view, accessibilityEvent);
            }
            LynxAccessibilityWrapper lynxAccessibilityWrapper = this.mA11yWrapper;
            if (lynxAccessibilityWrapper != null && !lynxAccessibilityWrapper.enableHelper() && accessibilityEvent.getEventType() == 2048) {
                accessibilityEvent.setSource(this);
            }
            return super.requestSendAccessibilityEvent(view, accessibilityEvent);
        }

        @Override // android.view.ViewGroup
        public boolean drawChild(Canvas canvas, View view, long j) {
            boolean zDrawChild;
            Rect rectBeforeDrawChild;
            IDrawChildHook iDrawChildHook = this.mDrawChildHook;
            if (iDrawChildHook != null && (rectBeforeDrawChild = iDrawChildHook.beforeDrawChild(canvas, view, j)) != null) {
                canvas.save();
                canvas.clipRect(rectBeforeDrawChild);
                zDrawChild = super.drawChild(canvas, view, j);
                canvas.restore();
            } else {
                zDrawChild = super.drawChild(canvas, view, j);
            }
            IDrawChildHook iDrawChildHook2 = this.mDrawChildHook;
            if (iDrawChildHook2 != null) {
                iDrawChildHook2.afterDrawChild(canvas, view, j);
            }
            return zDrawChild;
        }
    }

    public UIBodyView getBodyView() {
        return this.mBodyView;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.behavior.event.EventTarget
    public HashMap<String, EventTarget> getChildrenLynxPageUI() {
        return this.mChildrenLynxPageUI;
    }

    public LynxAccessibilityWrapper getLynxAccessibilityWrapper() {
        return this.mA11yWrapper;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.behavior.event.EventTarget
    public EventTarget getParentLynxPageUI() {
        return this.mParentLynxPageUI;
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup
    public View getRealParentView() {
        return this.mBodyView;
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void initialize() {
        super.initialize();
        initAccessibility();
    }

    public boolean enableNewAccessibility() {
        LynxAccessibilityWrapper lynxAccessibilityWrapper = this.mA11yWrapper;
        if (lynxAccessibilityWrapper != null && lynxAccessibilityWrapper.enableDelegate()) {
            return true;
        }
        return false;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.behavior.event.EventTarget
    public boolean eventThrough() {
        boolean zEventThrough = super.eventThrough();
        if (!zEventThrough) {
            return zEventThrough | this.mContext.enableEventThrough();
        }
        return zEventThrough;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onLayoutUpdated() {
        super.onLayoutUpdated();
        UIBodyView uIBodyView = this.mBodyView;
        if (uIBodyView != null) {
            uIBodyView.notifyMeaningfulLayout();
        }
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup
    public void removeAll() {
        super.removeAll();
        UIBodyView uIBodyView = this.mBodyView;
        if (uIBodyView != null) {
            uIBodyView.clearMeaningfulFlag();
        }
    }

    public void initAccessibility() {
        UIBodyView bodyView = getBodyView();
        if (bodyView != null && !bodyView.isAccessibilityDisabled()) {
            if (this.mA11yWrapper == null) {
                this.mA11yWrapper = new LynxAccessibilityWrapper(this);
            }
            this.mAccessibilityElementStatus = 1;
            bodyView.setLynxAccessibilityWrapper(this.mA11yWrapper);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public UIBodyView createView(Context context) {
        return this.mBodyView;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.behavior.event.EventTarget
    public void setChildrenLynxPageUI(HashMap<String, EventTarget> map) {
        this.mChildrenLynxPageUI = map;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.behavior.event.EventTarget
    public void setParentLynxPageUI(EventTarget eventTarget) {
        this.mParentLynxPageUI = eventTarget;
    }

    public void attachUIBodyView(UIBodyView uIBodyView) {
        this.mBodyView = uIBodyView;
        initialize();
    }

    public void onPageConfigDecoded(PageConfig pageConfig) {
        if (this.mA11yWrapper != null) {
            this.mA11yWrapper.onPageConfigDecoded(pageConfig);
        }
    }

    public UIBody(LynxContext lynxContext, UIBodyView uIBodyView) {
        super(lynxContext);
        this.mBodyView = uIBodyView;
        initialize();
    }
}
