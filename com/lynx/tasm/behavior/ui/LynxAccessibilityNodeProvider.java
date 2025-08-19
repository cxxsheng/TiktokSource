package com.lynx.tasm.behavior.ui;

import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.LynxUIOwner;
import com.lynx.tasm.behavior.event.EventTarget;
import com.lynx.tasm.event.EventsListener;
import com.lynx.tasm.event.LynxTouchEvent;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes43.dex */
public class LynxAccessibilityNodeProvider extends AccessibilityNodeProvider {
    public static String TAG = "LynxAccessibilityNodeProvider";
    public final AccessibilityManager mAccessibilityManager;
    public final UIGroup mHost;
    public final View mHostView;
    public LynxAccessibilityNodeInfo mLastHoveredChild;
    public int mPixelPerSection;
    public boolean mSendingHoverAccessibilityEvents;
    public final int SECTION_COUNT = 50;
    public final ArrayList<LynxAccessibilityNodeInfo> mChildren = new ArrayList<>();
    public boolean mHasHierarchyElement = false;
    public boolean mEnableAccessibilityElement = true;
    public boolean mEnableOverlapForAccessibilityElement = true;

    private void findAllAccessibilityNodeOfLynx() {
        this.mChildren.clear();
        findAllAccessibilityNodeOfLynxDeep(this.mHost, new ArrayList());
        Collections.sort(this.mChildren, new Comparator() { // from class: com.lynx.tasm.behavior.ui.LynxAccessibilityNodeProvider.1
            @Override // java.util.Comparator
            public int compare(Object obj, Object obj2) {
                int i;
                Rect rect = ((LynxAccessibilityNodeInfo) obj).mRectOnScreen;
                Rect rect2 = ((LynxAccessibilityNodeInfo) obj2).mRectOnScreen;
                int i2 = LynxAccessibilityNodeProvider.this.mPixelPerSection;
                if (i2 == 0) {
                    i = rect.top - rect2.top;
                } else {
                    i = (rect.top / i2) - (rect2.top / i2);
                }
                int i3 = rect.left - rect2.left;
                if (i == 0) {
                    return i3;
                }
                return i;
            }
        });
        if (this.mHasHierarchyElement) {
            findAllAccessibilityNodeOfHierarchy();
            this.mHasHierarchyElement = false;
        }
    }

    private void findAllAccessibilityNodeOfHierarchy() {
        ArrayList arrayList = new ArrayList();
        Iterator<LynxAccessibilityNodeInfo> it = this.mChildren.iterator();
        while (it.hasNext()) {
            LynxAccessibilityNodeInfo next = it.next();
            LynxBaseUI lynxBaseUI = next.mUI;
            if (lynxBaseUI != null && next.mIsHierarchy) {
                ArrayList<String> accessibilityElements = lynxBaseUI.getAccessibilityElements();
                if (accessibilityElements != null && this.mHost.getLynxContext() != null && this.mHost.getLynxContext().getLynxUIOwner() != null) {
                    LynxUIOwner lynxUIOwner = this.mHost.getLynxContext().getLynxUIOwner();
                    Iterator<String> it2 = accessibilityElements.iterator();
                    while (it2.hasNext()) {
                        LynxBaseUI lynxBaseUIFindLynxUIByIdSelector = lynxUIOwner.findLynxUIByIdSelector(it2.next());
                        if (lynxBaseUIFindLynxUIByIdSelector != null && (!(lynxBaseUIFindLynxUIByIdSelector instanceof LynxUI) || ViewCompat.isAttachedToWindow(((LynxUI) lynxBaseUIFindLynxUIByIdSelector).getView()))) {
                            if (lynxBaseUIFindLynxUIByIdSelector instanceof UIShadowProxy) {
                                lynxBaseUIFindLynxUIByIdSelector = ((UIShadowProxy) lynxBaseUIFindLynxUIByIdSelector).getChild();
                            }
                            if (isAccessibilityElement(lynxBaseUIFindLynxUIByIdSelector)) {
                                arrayList.add(new LynxAccessibilityNodeInfo(lynxBaseUIFindLynxUIByIdSelector, getBoundsOnScreenOfLynxBaseUI(lynxBaseUIFindLynxUIByIdSelector)));
                            }
                        }
                    }
                }
            } else {
                arrayList.add(next);
            }
        }
        this.mChildren.clear();
        this.mChildren.addAll(arrayList);
    }

    public void setConfigEnableAccessibilityElement(boolean z) {
        this.mEnableAccessibilityElement = z;
    }

    public void setConfigEnableOverlapForAccessibilityElement(boolean z) {
        this.mEnableOverlapForAccessibilityElement = z;
    }

    public static String getAccessibilityLabel(LynxBaseUI lynxBaseUI) {
        CharSequence accessibilityLabel = lynxBaseUI.getAccessibilityLabel();
        if (accessibilityLabel == null) {
            accessibilityLabel = "";
        }
        return accessibilityLabel.toString();
    }

    private boolean isAccessibilityElement(LynxBaseUI lynxBaseUI) {
        if (lynxBaseUI == null) {
            return false;
        }
        if (lynxBaseUI.getAccessibilityElementStatus() == -1) {
            return this.mEnableAccessibilityElement;
        }
        if (lynxBaseUI.getAccessibilityElementStatus() != 1) {
            return false;
        }
        return true;
    }

    private boolean isUIClickable(LynxBaseUI lynxBaseUI) {
        Map<String, EventsListener> map;
        if (lynxBaseUI != null && (map = lynxBaseUI.mEvents) != null) {
            if (map.containsKey("click") || lynxBaseUI.mEvents.containsKey("tap")) {
                return true;
            }
            return false;
        }
        return false;
    }

    public LynxAccessibilityNodeProvider(UIGroup uIGroup) {
        this.mHost = uIGroup;
        this.mHostView = uIGroup.getRealParentView();
        this.mAccessibilityManager = (AccessibilityManager) uIGroup.mContext.getSystemService("accessibility");
        this.mPixelPerSection = uIGroup.getLynxContext().getScreenMetrics().heightPixels / 50;
    }

    private String getAccessibilityLabelWithChild(LynxBaseUI lynxBaseUI) {
        if (!isAccessibilityElement(lynxBaseUI)) {
            return "";
        }
        String accessibilityLabel = getAccessibilityLabel(lynxBaseUI);
        if (TextUtils.isEmpty(accessibilityLabel)) {
            for (LynxBaseUI lynxBaseUI2 : lynxBaseUI.mChildren) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append((Object) accessibilityLabel);
                sb.append(getAccessibilityLabel(lynxBaseUI2));
                accessibilityLabel = StringBuilderCache.release(sb);
            }
        }
        accessibilityLabel.toString();
        return accessibilityLabel;
    }

    private void findAllAccessibilityNodeOfViews(View view) {
        boolean z;
        boolean z2 = true;
        if (view.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (view.getImportantForAccessibility() != 1 && (view.getImportantForAccessibility() == 2 || TextUtils.isEmpty(view.getContentDescription()))) {
            z2 = false;
        }
        if (z && z2) {
            Rect rect = new Rect();
            getLeftAndTopOfBoundsInScreen(view, rect);
            this.mChildren.add(new LynxAccessibilityNodeInfo(view, rect));
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                findAllAccessibilityNodeOfViews(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i));
            }
        }
    }

    private Rect getBoundsOnScreenOfLynxBaseUI(LynxBaseUI lynxBaseUI) {
        Rect rect = new Rect();
        if (lynxBaseUI instanceof LynxUI) {
            View view = ((LynxUI) lynxBaseUI).getView();
            if (lynxBaseUI instanceof UIShadowProxy) {
                LynxBaseUI child = ((UIShadowProxy) lynxBaseUI).getChild();
                if (child instanceof LynxUI) {
                    view = ((LynxUI) child).getView();
                }
            }
            getLeftAndTopOfBoundsInScreen(view, rect);
            int i = rect.left;
            rect.set(i, rect.top, lynxBaseUI.getWidth() + i, rect.top + lynxBaseUI.getHeight());
        } else if (lynxBaseUI instanceof LynxFlattenUI) {
            for (LynxBaseUI parentBaseUI = lynxBaseUI.getParentBaseUI(); parentBaseUI != null; parentBaseUI = parentBaseUI.getParentBaseUI()) {
                if (parentBaseUI instanceof LynxUI) {
                    View view2 = ((LynxUI) parentBaseUI).getView();
                    if (parentBaseUI instanceof UIGroup) {
                        view2 = ((UIGroup) parentBaseUI).getRealParentView();
                    }
                    getLeftAndTopOfBoundsInScreen(view2, rect);
                    rect.offset(-view2.getScrollX(), -GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(view2));
                    rect.offset(lynxBaseUI.getLeft(), lynxBaseUI.getTop());
                    int i2 = rect.left;
                    rect.set(i2, rect.top, lynxBaseUI.getWidth() + i2, rect.top + lynxBaseUI.getHeight());
                    return rect;
                }
            }
        }
        return rect;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public AccessibilityNodeInfo createAccessibilityNodeInfo(int i) {
        int i2;
        boolean z;
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createAccessibilityNodeInfo: ");
        sb.append(i);
        LLog.i(str, StringBuilderCache.release(sb));
        boolean z2 = false;
        if (i == -1) {
            AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain(this.mHostView);
            findAllAccessibilityNodeOfLynx();
            this.mHostView.onInitializeAccessibilityNodeInfo(accessibilityNodeInfoObtain);
            for (int i3 = 0; i3 < this.mChildren.size(); i3++) {
                accessibilityNodeInfoObtain.addChild(this.mHostView, i3);
            }
            Rect rect = new Rect();
            getLeftAndTopOfBoundsInScreen(this.mHostView, rect);
            int i4 = rect.left;
            rect.set(i4, rect.top, this.mHost.getWidth() + i4, rect.top + this.mHost.getHeight());
            return accessibilityNodeInfoObtain;
        }
        if (i >= 0 && i < this.mChildren.size()) {
            LynxAccessibilityNodeInfo lynxAccessibilityNodeInfo = this.mChildren.get(i);
            AccessibilityNodeInfo accessibilityNodeInfoObtain2 = AccessibilityNodeInfo.obtain(this.mHostView, i);
            this.mHostView.onInitializeAccessibilityNodeInfo(accessibilityNodeInfoObtain2);
            LynxBaseUI lynxBaseUI = lynxAccessibilityNodeInfo.mUI;
            if (lynxBaseUI != null) {
                Rect boundsOnScreenOfLynxBaseUI = getBoundsOnScreenOfLynxBaseUI(lynxBaseUI);
                lynxAccessibilityNodeInfo.mRectOnScreen = boundsOnScreenOfLynxBaseUI;
                accessibilityNodeInfoObtain2.setBoundsInScreen(boundsOnScreenOfLynxBaseUI);
                accessibilityNodeInfoObtain2.setClassName(lynxAccessibilityNodeInfo.mUI.getClass().getName());
                String accessibilityLabelWithChild = getAccessibilityLabelWithChild(lynxAccessibilityNodeInfo.mUI);
                accessibilityNodeInfoObtain2.setContentDescription(accessibilityLabelWithChild);
                accessibilityNodeInfoObtain2.setText(accessibilityLabelWithChild);
                accessibilityNodeInfoObtain2.setScrollable(lynxAccessibilityNodeInfo.mUI.isScrollable());
                accessibilityNodeInfoObtain2.setLongClickable(lynxAccessibilityNodeInfo.mUI.isLongClickable());
                accessibilityNodeInfoObtain2.setFocusable(lynxAccessibilityNodeInfo.mUI.isFocusable());
                accessibilityNodeInfoObtain2.setClickable(isUIClickable(lynxAccessibilityNodeInfo.mUI));
                String str2 = TAG;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Label for UI: ");
                sb2.append(i);
                sb2.append(", ");
                sb2.append(accessibilityLabelWithChild);
                LLog.i(str2, StringBuilderCache.release(sb2));
                if (lynxAccessibilityNodeInfo.mUI.getAccessibilityEnableTap() && isUIClickable(lynxAccessibilityNodeInfo.mUI)) {
                    accessibilityNodeInfoObtain2.addAction(16);
                }
            } else {
                View view = lynxAccessibilityNodeInfo.mView;
                if (view != null && ViewCompat.isAttachedToWindow(view)) {
                    lynxAccessibilityNodeInfo.mView.onInitializeAccessibilityNodeInfo(accessibilityNodeInfoObtain2);
                    accessibilityNodeInfoObtain2.setSource(this.mHostView, i);
                }
            }
            accessibilityNodeInfoObtain2.setParent(this.mHostView);
            if (this.mLastHoveredChild != lynxAccessibilityNodeInfo) {
                i2 = 64;
            } else {
                i2 = 128;
            }
            accessibilityNodeInfoObtain2.addAction(i2);
            if (this.mLastHoveredChild == lynxAccessibilityNodeInfo) {
                z = true;
            } else {
                z = false;
            }
            accessibilityNodeInfoObtain2.setAccessibilityFocused(z);
            if (this.mLastHoveredChild == lynxAccessibilityNodeInfo) {
                z2 = true;
            }
            accessibilityNodeInfoObtain2.setFocused(z2);
            accessibilityNodeInfoObtain2.addAction(4096);
            accessibilityNodeInfoObtain2.addAction(8192);
            accessibilityNodeInfoObtain2.setVisibleToUser(true);
            return accessibilityNodeInfoObtain2;
        }
        return null;
    }

    public static class LynxAccessibilityNodeInfo {
        public boolean mIsHierarchy;
        public Rect mRectOnScreen;
        public LynxBaseUI mUI;
        public View mView;

        public LynxAccessibilityNodeInfo(LynxBaseUI lynxBaseUI, Rect rect) {
            this.mUI = lynxBaseUI;
            this.mRectOnScreen = rect;
        }

        public LynxAccessibilityNodeInfo(View view, Rect rect) {
            this.mView = view;
            this.mRectOnScreen = rect;
        }
    }

    public static void getLeftAndTopOfBoundsInScreen(View view, Rect rect) {
        rect.set(0, 0, view.getRight() - view.getLeft(), view.getBottom() - view.getTop());
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        rect.offset(iArr[0], iArr[1]);
    }

    private void onHoverLynxUI(int i, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (!this.mSendingHoverAccessibilityEvents) {
            if (action == 9 || action == 7) {
                sendAccessibilityEventForLynxUI(i, 128);
                this.mSendingHoverAccessibilityEvents = true;
            }
        } else if (action == 10 || action == 7) {
            this.mSendingHoverAccessibilityEvents = false;
            sendAccessibilityEventForLynxUI(i, 256);
        }
        if (action != 9) {
            if (action == 10) {
                this.mHostView.setHovered(false);
                return;
            }
            return;
        }
        this.mHostView.setHovered(true);
    }

    private void sendAccessibilityEventForLynxUI(int i, int i2) {
        if (this.mAccessibilityManager.isTouchExplorationEnabled()) {
            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i2);
            if (i >= 0) {
                LynxAccessibilityNodeInfo lynxAccessibilityNodeInfo = this.mChildren.get(i);
                if (lynxAccessibilityNodeInfo.mUI != null) {
                    accessibilityEventObtain.setPackageName(this.mHostView.getContext().getPackageName());
                    accessibilityEventObtain.setClassName(lynxAccessibilityNodeInfo.mUI.getClass().getName());
                    accessibilityEventObtain.setEnabled(true);
                    accessibilityEventObtain.setContentDescription(getAccessibilityLabelWithChild(lynxAccessibilityNodeInfo.mUI));
                } else {
                    View view = lynxAccessibilityNodeInfo.mView;
                    if (view != null) {
                        view.onInitializeAccessibilityEvent(accessibilityEventObtain);
                    } else {
                        return;
                    }
                }
                accessibilityEventObtain.setSource(this.mHostView, i);
                this.mHostView.invalidate();
                if (this.mHostView.getParent() == null) {
                    LLog.e(TAG, "sendAccessibilityEventForLynxUI failed, parent is null.");
                } else {
                    this.mHostView.getParent().requestSendAccessibilityEvent(this.mHostView, accessibilityEventObtain);
                }
            }
        }
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public List<AccessibilityNodeInfo> findAccessibilityNodeInfosByText(String str, int i) {
        LynxBaseUI lynxBaseUI;
        String accessibilityLabel;
        String accessibilityLabel2;
        ArrayList arrayList = new ArrayList();
        if (str == null) {
            return arrayList;
        }
        String lowerCase = str.toLowerCase();
        if (i == -1) {
            for (int i2 = 0; i2 < this.mChildren.size(); i2++) {
                if (this.mChildren.get(i2).mUI != null && (accessibilityLabel2 = getAccessibilityLabel(this.mChildren.get(i2).mUI)) != null) {
                    accessibilityLabel2.toString();
                    if (accessibilityLabel2.toLowerCase().contains(lowerCase)) {
                        arrayList.add(createAccessibilityNodeInfo(i2));
                    }
                }
            }
        } else if (i > 0 && i < this.mChildren.size() && (lynxBaseUI = this.mChildren.get(i).mUI) != null && (accessibilityLabel = getAccessibilityLabel(lynxBaseUI)) != null) {
            accessibilityLabel.toString();
            if (accessibilityLabel.toLowerCase().contains(lowerCase)) {
                arrayList.add(createAccessibilityNodeInfo(i));
            }
        }
        return arrayList;
    }

    private void findAllAccessibilityNodeOfLynxDeep(LynxBaseUI lynxBaseUI, List<Rect> list) {
        if (lynxBaseUI.getAccessibilityElements() != null) {
            LynxAccessibilityNodeInfo lynxAccessibilityNodeInfo = new LynxAccessibilityNodeInfo(lynxBaseUI, getBoundsOnScreenOfLynxBaseUI(lynxBaseUI));
            lynxAccessibilityNodeInfo.mIsHierarchy = true;
            this.mChildren.add(lynxAccessibilityNodeInfo);
            this.mHasHierarchyElement = true;
            return;
        }
        for (int size = lynxBaseUI.getChildren().size() - 1; size >= 0; size--) {
            LynxBaseUI lynxBaseUI2 = lynxBaseUI.getChildren().get(size);
            if ((!(lynxBaseUI2 instanceof LynxUI) || ViewCompat.isAttachedToWindow(((LynxUI) lynxBaseUI2).getView())) && !(lynxBaseUI2 instanceof LynxViewVisibleHelper)) {
                findAllAccessibilityNodeOfLynxDeep(lynxBaseUI2, list);
            }
        }
        if (lynxBaseUI != this.mHost) {
            if (lynxBaseUI instanceof UIShadowProxy) {
                lynxBaseUI = ((UIShadowProxy) lynxBaseUI).getChild();
            }
            if (isAccessibilityElement(lynxBaseUI)) {
                Rect boundsOnScreenOfLynxBaseUI = getBoundsOnScreenOfLynxBaseUI(lynxBaseUI);
                if (!this.mEnableOverlapForAccessibilityElement) {
                    Iterator<Rect> it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (it.next().contains(boundsOnScreenOfLynxBaseUI)) {
                                break;
                            }
                        } else {
                            this.mChildren.add(new LynxAccessibilityNodeInfo(lynxBaseUI, boundsOnScreenOfLynxBaseUI));
                            break;
                        }
                    }
                    list.add(boundsOnScreenOfLynxBaseUI);
                } else {
                    this.mChildren.add(new LynxAccessibilityNodeInfo(lynxBaseUI, boundsOnScreenOfLynxBaseUI));
                }
            }
            if ((lynxBaseUI instanceof LynxUI) && lynxBaseUI.mChildren.isEmpty()) {
                LynxUI lynxUI = (LynxUI) lynxBaseUI;
                if (lynxUI.getView() instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) lynxUI.getView();
                    for (int i = 0; i < viewGroup.getChildCount(); i++) {
                        findAllAccessibilityNodeOfViews(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i));
                    }
                }
            }
        }
    }

    public boolean onHover(View view, MotionEvent motionEvent) {
        EventTarget eventTargetHitTest = this.mHost.hitTest((int) motionEvent.getX(), (int) motionEvent.getY());
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onHover with target = ");
        sb.append(eventTargetHitTest);
        sb.append(" event: [");
        sb.append((int) motionEvent.getX());
        sb.append(", ");
        sb.append((int) motionEvent.getY());
        sb.append("]");
        LLog.i(str, StringBuilderCache.release(sb));
        while (eventTargetHitTest != null && !(eventTargetHitTest instanceof LynxBaseUI)) {
            eventTargetHitTest = eventTargetHitTest.parent();
        }
        if (eventTargetHitTest == null || !(eventTargetHitTest instanceof LynxBaseUI)) {
            return false;
        }
        LynxBaseUI parentBaseUI = (LynxBaseUI) eventTargetHitTest;
        while (!isAccessibilityElement(parentBaseUI)) {
            parentBaseUI = parentBaseUI.getParentBaseUI();
            if (parentBaseUI == null) {
                return false;
            }
        }
        int size = this.mChildren.size() - 1;
        while (true) {
            if (size >= 0) {
                if (this.mChildren.get(size).mUI == parentBaseUI) {
                    break;
                }
                size--;
            } else {
                size = -1;
                break;
            }
        }
        Rect rect = new Rect();
        getLeftAndTopOfBoundsInScreen(this.mHostView, rect);
        int x = ((int) motionEvent.getX()) + rect.left;
        int y = ((int) motionEvent.getY()) + rect.top;
        for (int size2 = this.mChildren.size() - 1; size2 >= size && size2 >= 0; size2--) {
            if (this.mChildren.get(size2).mRectOnScreen.contains(x, y)) {
                size = size2;
                break;
            }
        }
        if (size < 0) {
            return false;
        }
        String str2 = TAG;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onHover confirm virtualViewId = ");
        sb2.append(size);
        LLog.i(str2, StringBuilderCache.release(sb2));
        int action = motionEvent.getAction();
        if (action != 7) {
            if (action != 9) {
                if (action == 10) {
                    this.mLastHoveredChild = null;
                    onHoverLynxUI(size, motionEvent);
                }
                return true;
            }
            motionEvent.setAction(9);
            onHoverLynxUI(size, motionEvent);
            this.mLastHoveredChild = null;
            return true;
        }
        if (this.mLastHoveredChild == null) {
            onHoverLynxUI(size, motionEvent);
            return true;
        }
        motionEvent.setAction(9);
        onHoverLynxUI(size, motionEvent);
        this.mLastHoveredChild = null;
        return true;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public boolean performAction(int i, int i2, Bundle bundle) {
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("performAction on virtualViewId ");
        sb.append(i);
        sb.append(" action ");
        sb.append(i2);
        LLog.i(str, StringBuilderCache.release(sb));
        if (i != -1 && i >= 0 && i < this.mChildren.size()) {
            if (i2 != 16) {
                if (i2 != 64) {
                    if (i2 == 128) {
                        sendAccessibilityEventForLynxUI(i, LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP);
                        return true;
                    }
                } else {
                    sendAccessibilityEventForLynxUI(i, 32768);
                    sendAccessibilityEventForLynxUI(i, 4);
                    return true;
                }
            } else {
                LynxAccessibilityNodeInfo lynxAccessibilityNodeInfo = this.mChildren.get(i);
                LynxBaseUI lynxBaseUI = lynxAccessibilityNodeInfo.mUI;
                if (lynxBaseUI != null && lynxBaseUI.getLynxContext() != null && lynxBaseUI.getLynxContext().getEventEmitter() != null && lynxBaseUI.getAccessibilityEnableTap()) {
                    Rect rect = lynxAccessibilityNodeInfo.mRectOnScreen;
                    LynxTouchEvent.Point point = new LynxTouchEvent.Point(rect.centerX(), rect.centerY());
                    LynxTouchEvent.Point point2 = new LynxTouchEvent.Point(rect.centerX() - rect.left, rect.centerY() - rect.top);
                    Map<String, EventsListener> map = lynxBaseUI.mEvents;
                    if (map != null) {
                        if (map.containsKey("tap")) {
                            lynxBaseUI.getLynxContext().getEventEmitter().sendTouchEvent(new LynxTouchEvent(lynxBaseUI.getSign(), "tap", point2, point2, point));
                        } else if (lynxBaseUI.mEvents.containsKey("click")) {
                            lynxBaseUI.getLynxContext().getEventEmitter().sendTouchEvent(new LynxTouchEvent(lynxBaseUI.getSign(), "click", point2, point2, point));
                            return true;
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }
}
