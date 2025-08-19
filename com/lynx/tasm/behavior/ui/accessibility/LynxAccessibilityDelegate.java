package com.lynx.tasm.behavior.ui.accessibility;

import X.C1CWG;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityRecordCompat;
import com.lynx.tasm.behavior.event.EventTarget;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxFlattenUI;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.behavior.ui.UIGroup;
import com.lynx.tasm.behavior.ui.accessibility.LynxNodeProvider;
import com.lynx.tasm.event.EventsListener;
import com.lynx.tasm.event.LynxTouchEvent;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import java.util.Map;

/* loaded from: classes43.dex */
public class LynxAccessibilityDelegate extends AccessibilityDelegateCompat {
    public final AccessibilityManager mAccessibilityManager;
    public LynxBaseUI mFocusedUI;
    public final UIGroup mHostUI;
    public final View mHostView;
    public LynxNodeProvider mNodeProvider;
    public int mAccessibilityFocusedVirtualViewId = Integer.MIN_VALUE;
    public int mHoveredVirtualId = Integer.MIN_VALUE;
    public boolean mEnableAccessibilityElement = true;

    public int getAccessibilityFocusedVirtualViewId() {
        return this.mAccessibilityFocusedVirtualViewId;
    }

    public LynxBaseUI getFocusedUI() {
        return this.mFocusedUI;
    }

    public UIGroup getHostUI() {
        return this.mHostUI;
    }

    public View getHostView() {
        return this.mHostView;
    }

    private boolean isSystemAccessibilityEnable() {
        LynxAccessibilityWrapper lynxAccessibilityWrapper = getLynxAccessibilityWrapper();
        if (lynxAccessibilityWrapper != null) {
            return lynxAccessibilityWrapper.isSystemAccessibilityEnable();
        }
        return false;
    }

    private LynxAccessibilityWrapper getLynxAccessibilityWrapper() {
        UIGroup uIGroup = this.mHostUI;
        if (uIGroup != null && uIGroup.getLynxContext() != null) {
            return this.mHostUI.getLynxContext().getLynxAccessibilityWrapper();
        }
        return null;
    }

    public void setConfigEnableAccessibilityElement(boolean z) {
        this.mEnableAccessibilityElement = z;
    }

    private AccessibilityEvent createEventForHost(int i) {
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i);
        this.mHostView.onInitializeAccessibilityEvent(accessibilityEventObtain);
        return accessibilityEventObtain;
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    public C1CWG getAccessibilityNodeProvider(View view) {
        if (this.mNodeProvider == null) {
            this.mNodeProvider = new LynxNodeProvider(this);
        }
        return this.mNodeProvider;
    }

    private boolean clearAccessibilityFocus(int i) {
        if (this.mAccessibilityFocusedVirtualViewId == i) {
            this.mAccessibilityFocusedVirtualViewId = Integer.MIN_VALUE;
            this.mHostView.invalidate();
            this.mFocusedUI = null;
            sendEventForVirtualView(i, LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP);
            return true;
        }
        return false;
    }

    private void updateHoveredVirtualView(int i) {
        if (this.mHoveredVirtualId == i) {
            return;
        }
        sendEventForVirtualView(i, 128);
        sendEventForVirtualView(this.mHoveredVirtualId, 256);
        this.mHoveredVirtualId = i;
    }

    public boolean requestAccessibilityFocus(LynxBaseUI lynxBaseUI) {
        int iFindVirtualViewIdByUi;
        if (lynxBaseUI == null || !isSystemAccessibilityEnable() || !this.mNodeProvider.isAccessibilityElement(lynxBaseUI) || (iFindVirtualViewIdByUi = this.mNodeProvider.findVirtualViewIdByUi(lynxBaseUI)) == -1) {
            return false;
        }
        return requestAccessibilityFocus(iFindVirtualViewIdByUi);
    }

    public LynxAccessibilityDelegate(UIGroup uIGroup) {
        if (uIGroup != null && uIGroup.getAccessibilityHostView() != null) {
            this.mHostUI = uIGroup;
            View accessibilityHostView = uIGroup.getAccessibilityHostView();
            this.mHostView = accessibilityHostView;
            this.mAccessibilityManager = (AccessibilityManager) uIGroup.getLynxContext().getSystemService("accessibility");
            this.mNodeProvider = new LynxNodeProvider(this);
            accessibilityHostView.setFocusable(true);
            if (ViewCompat.getImportantForAccessibility(accessibilityHostView) == 0) {
                ViewCompat.setImportantForAccessibility(accessibilityHostView, 1);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("host ui or host view is null");
    }

    private boolean requestAccessibilityFocus(int i) {
        int i2;
        if (!isSystemAccessibilityEnable() || (i2 = this.mAccessibilityFocusedVirtualViewId) == i) {
            return false;
        }
        if (i2 != Integer.MIN_VALUE) {
            clearAccessibilityFocus(i2);
        }
        this.mAccessibilityFocusedVirtualViewId = i;
        this.mFocusedUI = this.mNodeProvider.mVirtualChildren.get(i).mUI;
        this.mHostView.invalidate();
        sendEventForVirtualView(i, 32768);
        LynxAccessibilityWrapper lynxAccessibilityWrapper = getLynxAccessibilityWrapper();
        if (lynxAccessibilityWrapper != null) {
            lynxAccessibilityWrapper.onAccessibilityFocused(this.mAccessibilityFocusedVirtualViewId, this.mFocusedUI);
            return true;
        }
        return true;
    }

    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        if (!isSystemAccessibilityEnable()) {
            return false;
        }
        EventTarget eventTargetHitTest = this.mHostUI.hitTest((int) motionEvent.getX(), (int) motionEvent.getY());
        while (true) {
            if (eventTargetHitTest == null) {
                break;
            }
            if (!(eventTargetHitTest instanceof LynxBaseUI)) {
                eventTargetHitTest = eventTargetHitTest.parent();
            } else if (eventTargetHitTest instanceof LynxBaseUI) {
                LynxBaseUI parentBaseUI = (LynxBaseUI) eventTargetHitTest;
                while (!this.mNodeProvider.isAccessibilityElement(parentBaseUI)) {
                    parentBaseUI = parentBaseUI.getParentBaseUI();
                    if (parentBaseUI == null) {
                        return false;
                    }
                }
                int iFindVirtualViewIdByUi = this.mNodeProvider.findVirtualViewIdByUi(parentBaseUI);
                if (iFindVirtualViewIdByUi == -1) {
                    return false;
                }
                int action = motionEvent.getAction();
                if (action != 9) {
                    if (action != 10) {
                        return false;
                    }
                    if (this.mHoveredVirtualId != Integer.MIN_VALUE) {
                        updateHoveredVirtualView(Integer.MIN_VALUE);
                    }
                    return true;
                }
                if (this.mHoveredVirtualId != iFindVirtualViewIdByUi) {
                    sendEventForVirtualView(iFindVirtualViewIdByUi, 128);
                    sendEventForVirtualView(this.mHoveredVirtualId, 256);
                    this.mHoveredVirtualId = iFindVirtualViewIdByUi;
                }
                return true;
            }
        }
        return false;
    }

    private boolean fireActionClick(int i) {
        LynxNodeProvider.LynxCustomNodeInfo lynxCustomNodeInfo;
        LynxBaseUI lynxBaseUI;
        if (i >= 0 && (lynxBaseUI = (lynxCustomNodeInfo = this.mNodeProvider.mVirtualChildren.get(i)).mUI) != null && lynxBaseUI.getLynxContext() != null && lynxBaseUI.getLynxContext().getEventEmitter() != null && lynxBaseUI.getAccessibilityEnableTap()) {
            Rect rect = lynxCustomNodeInfo.mRectOnScreen;
            LynxTouchEvent.Point point = new LynxTouchEvent.Point(rect.centerX(), rect.centerY());
            LynxTouchEvent.Point point2 = new LynxTouchEvent.Point(rect.centerX() - rect.left, rect.centerY() - rect.top);
            if (lynxBaseUI.getEvents() != null) {
                Map<String, EventsListener> events = lynxBaseUI.getEvents();
                if (events.containsKey("tap")) {
                    lynxBaseUI.getLynxContext().getEventEmitter().sendTouchEvent(new LynxTouchEvent(lynxBaseUI.getSign(), "tap", point2, point2, point));
                }
                if (events.containsKey("click")) {
                    lynxBaseUI.getLynxContext().getEventEmitter().sendTouchEvent(new LynxTouchEvent(lynxBaseUI.getSign(), "click", point2, point2, point));
                    return true;
                }
                return true;
            }
            return true;
        }
        return false;
    }

    public boolean performActionForHost(int i, Bundle bundle) {
        return ViewCompat.performAccessibilityAction(this.mHostView, i, bundle);
    }

    private AccessibilityEvent createEvent(int i, int i2) {
        if (i != -1) {
            return createEventForChild(i, i2);
        }
        return createEventForHost(i2);
    }

    private final boolean sendEventForVirtualView(int i, int i2) {
        ViewParent parent;
        if (i == Integer.MIN_VALUE || !isSystemAccessibilityEnable() || (parent = this.mHostView.getParent()) == null) {
            return false;
        }
        return parent.requestSendAccessibilityEvent(this.mHostView, createEvent(i, i2));
    }

    private AccessibilityEvent createEventForChild(int i, int i2) {
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i2);
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompatCreateNodeForChild = this.mNodeProvider.createNodeForChild(i);
        if (accessibilityNodeInfoCompatCreateNodeForChild != null) {
            accessibilityEventObtain.getText().add(accessibilityNodeInfoCompatCreateNodeForChild.getText());
            accessibilityEventObtain.setContentDescription(accessibilityNodeInfoCompatCreateNodeForChild.getContentDescription());
            accessibilityEventObtain.setScrollable(accessibilityNodeInfoCompatCreateNodeForChild.isScrollable());
            accessibilityEventObtain.setPassword(accessibilityNodeInfoCompatCreateNodeForChild.isPassword());
            accessibilityEventObtain.setEnabled(accessibilityNodeInfoCompatCreateNodeForChild.isEnabled());
            accessibilityEventObtain.setChecked(accessibilityNodeInfoCompatCreateNodeForChild.isChecked());
            accessibilityEventObtain.setClassName(accessibilityNodeInfoCompatCreateNodeForChild.getClassName());
        }
        AccessibilityRecordCompat.setSource(accessibilityEventObtain, this.mHostView, i);
        accessibilityEventObtain.setPackageName(this.mHostView.getContext().getPackageName());
        return accessibilityEventObtain;
    }

    public boolean performActionForChild(int i, LynxBaseUI lynxBaseUI, int i2, Bundle bundle) {
        if (i2 != 16) {
            if (i2 != 64) {
                if (i2 != 128) {
                    if (i2 != 16908342) {
                        return false;
                    }
                    return requestUIRectOnScreen(lynxBaseUI, true, i2, bundle);
                }
                return clearAccessibilityFocus(i);
            }
            return requestAccessibilityFocus(i);
        }
        return fireActionClick(i);
    }

    private boolean requestUIRectOnScreen(LynxBaseUI lynxBaseUI, boolean z, int i, Bundle bundle) {
        boolean zRequestChildUIRectangleOnScreen = false;
        if (lynxBaseUI == null) {
            return false;
        }
        if (lynxBaseUI instanceof LynxUI) {
            return ((LynxUI) lynxBaseUI).getView().performAccessibilityAction(i, bundle);
        }
        if (lynxBaseUI instanceof LynxFlattenUI) {
            LynxBaseUI parentBaseUI = lynxBaseUI.getParentBaseUI();
            Rect rect = new Rect(0, 0, lynxBaseUI.getWidth(), lynxBaseUI.getHeight());
            Rect rect2 = new Rect();
            while (true) {
                LynxBaseUI lynxBaseUI2 = lynxBaseUI;
                lynxBaseUI = parentBaseUI;
                if (parentBaseUI == null || parentBaseUI == this.mHostUI) {
                    break;
                }
                rect2.set(rect);
                zRequestChildUIRectangleOnScreen |= parentBaseUI.requestChildUIRectangleOnScreen(lynxBaseUI2, rect2, z);
                rect.offset(lynxBaseUI2.getOriginLeft() - lynxBaseUI2.getScrollX(), lynxBaseUI2.getOriginTop() - lynxBaseUI2.getScrollY());
                parentBaseUI = parentBaseUI.getParentBaseUI();
            }
        }
        return zRequestChildUIRectangleOnScreen;
    }
}
