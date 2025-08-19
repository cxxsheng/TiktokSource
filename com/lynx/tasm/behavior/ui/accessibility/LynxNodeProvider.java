package com.lynx.tasm.behavior.ui.accessibility;

import X.C1CWG;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.LynxUIOwner;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxFlattenUI;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.behavior.ui.UIGroup;
import com.lynx.tasm.behavior.ui.UIShadowProxy;
import com.lynx.tasm.behavior.ui.list.UIList;
import com.lynx.tasm.behavior.ui.view.UIComponent;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes43.dex */
public class LynxNodeProvider extends C1CWG {
    public WeakReference<LynxAccessibilityDelegate> mDelegateWeakRef;
    public boolean mHasHierarchyElement;
    public UIGroup mHostUI;
    public View mHostView;
    public ArrayList<LynxCustomNodeInfo> mVirtualChildren;
    public int mXPixelPerSection;
    public int mYPixelPerSection;

    public static class LynxCustomNodeInfo {
        public UIGroup mHostUI;
        public boolean mIsHierarchy;
        public boolean mIsNodeContainer;
        public Rect mRectOnScreen;
        public LynxBaseUI mUI;
        public View mView;

        public void invalid() {
            this.mUI = null;
            this.mHostUI = null;
            this.mView = null;
            this.mRectOnScreen = LynxAccessibilityWrapper.INVALID_BOUNDS;
        }

        public LynxCustomNodeInfo(View view, Rect rect) {
            this.mView = view;
            this.mRectOnScreen = rect;
        }

        public LynxCustomNodeInfo(LynxBaseUI lynxBaseUI, UIGroup uIGroup, Rect rect) {
            this.mUI = lynxBaseUI;
            this.mHostUI = uIGroup;
            this.mRectOnScreen = rect;
        }
    }

    public AccessibilityNodeInfoCompat createNodeForHost() {
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompatObtain = AccessibilityNodeInfoCompat.obtain(this.mHostView);
        ViewCompat.onInitializeAccessibilityNodeInfo(this.mHostView, accessibilityNodeInfoCompatObtain);
        findAllAccessibilityNode(this.mHostUI, this.mVirtualChildren);
        if (accessibilityNodeInfoCompatObtain.getChildCount() > 0 && this.mVirtualChildren.size() > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Views cannot have both real and virtual children, with real child count = ");
            sb.append(accessibilityNodeInfoCompatObtain.getChildCount());
            sb.append("and virtual child count = ");
            sb.append(this.mVirtualChildren.size());
            LLog.e("LynxA11yNodeProvider", StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("createNodeForHost with child count = ");
        sb2.append(this.mVirtualChildren.size());
        LLog.i("LynxA11yNodeProvider", StringBuilderCache.release(sb2));
        for (int i = 0; i < this.mVirtualChildren.size(); i++) {
            accessibilityNodeInfoCompatObtain.addChild(this.mHostView, i);
        }
        LynxBaseUI focusedUI = this.mDelegateWeakRef.get().getFocusedUI();
        int accessibilityFocusedVirtualViewId = this.mDelegateWeakRef.get().getAccessibilityFocusedVirtualViewId();
        if (focusedUI != null && focusedUI.getAccessibilityKeepFocused() && accessibilityFocusedVirtualViewId != -1) {
            for (int i2 = 0; i2 < this.mVirtualChildren.size(); i2++) {
                LynxBaseUI lynxBaseUI = this.mVirtualChildren.get(i2).mUI;
                if (lynxBaseUI != null && lynxBaseUI == focusedUI && i2 != accessibilityFocusedVirtualViewId && getScreenVisibleRectOfUI(lynxBaseUI, new Rect())) {
                    performAction(i2, 64, null);
                }
            }
        }
        return accessibilityNodeInfoCompatObtain;
    }

    public static String getAccessibilityLabel(LynxBaseUI lynxBaseUI) {
        CharSequence accessibilityLabel = lynxBaseUI.getAccessibilityLabel();
        if (accessibilityLabel == null) {
            accessibilityLabel = "";
        }
        return accessibilityLabel.toString();
    }

    public int findVirtualViewIdByUi(LynxBaseUI lynxBaseUI) {
        ArrayList<LynxCustomNodeInfo> arrayList;
        if (lynxBaseUI != null && (arrayList = this.mVirtualChildren) != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (this.mVirtualChildren.get(size).mUI == lynxBaseUI) {
                    return size;
                }
            }
        }
        return -1;
    }

    private String getAccessibilityLabelWithChild(LynxBaseUI lynxBaseUI) {
        if (!isAccessibilityElement(lynxBaseUI)) {
            return "";
        }
        String accessibilityLabel = getAccessibilityLabel(lynxBaseUI);
        if (TextUtils.isEmpty(accessibilityLabel)) {
            for (LynxBaseUI lynxBaseUI2 : lynxBaseUI.getChildren()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append((Object) accessibilityLabel);
                sb.append(getAccessibilityLabel(lynxBaseUI2));
                accessibilityLabel = StringBuilderCache.release(sb);
            }
        }
        accessibilityLabel.toString();
        return accessibilityLabel;
    }

    private boolean isUIClickable(LynxBaseUI lynxBaseUI) {
        if (lynxBaseUI != null && lynxBaseUI.getEvents() != null) {
            if (lynxBaseUI.getEvents().containsKey("click") || lynxBaseUI.getEvents().containsKey("tap")) {
                return true;
            }
            return false;
        }
        return false;
    }

    private void setImportantForAccessibilityNo(int i) {
        LynxCustomNodeInfo lynxCustomNodeInfo;
        if (i != -1 && i < this.mVirtualChildren.size() && (lynxCustomNodeInfo = this.mVirtualChildren.get(i)) != null) {
            LynxBaseUI lynxBaseUI = lynxCustomNodeInfo.mUI;
            if ((lynxBaseUI instanceof LynxUI) && ((LynxUI) lynxBaseUI).getView() != null) {
                ViewCompat.setImportantForAccessibility(((LynxUI) lynxCustomNodeInfo.mUI).getView(), 2);
            }
        }
    }

    public boolean isAccessibilityElement(LynxBaseUI lynxBaseUI) {
        if (lynxBaseUI == null) {
            return false;
        }
        if (lynxBaseUI.getAccessibilityElementStatus() == -1 && this.mDelegateWeakRef.get() != null) {
            return this.mDelegateWeakRef.get().mEnableAccessibilityElement;
        }
        if (lynxBaseUI.getAccessibilityElementStatus() != 1) {
            return false;
        }
        return true;
    }

    public LynxNodeProvider(LynxAccessibilityDelegate lynxAccessibilityDelegate) {
        if (lynxAccessibilityDelegate != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Create LynxNodeProvider for ");
            sb.append(lynxAccessibilityDelegate.getHostUI());
            LLog.i("LynxA11yNodeProvider", StringBuilderCache.release(sb));
            this.mDelegateWeakRef = new WeakReference<>(lynxAccessibilityDelegate);
            this.mHostUI = lynxAccessibilityDelegate.getHostUI();
            this.mHostView = lynxAccessibilityDelegate.getHostView();
            this.mVirtualChildren = new ArrayList<>();
            this.mXPixelPerSection = this.mHostUI.getLynxContext().getScreenMetrics().widthPixels / 50;
            this.mYPixelPerSection = this.mHostUI.getLynxContext().getScreenMetrics().heightPixels / 50;
        }
    }

    @Override // X.C1CWG
    public AccessibilityNodeInfoCompat createAccessibilityNodeInfo(int i) {
        try {
            if (-1 == i) {
                return AccessibilityNodeInfoCompat.obtain(createNodeForHost());
            }
            AccessibilityNodeInfoCompat accessibilityNodeInfoCompatObtain = AccessibilityNodeInfoCompat.obtain(createNodeForChild(i));
            setImportantForAccessibilityNo(i);
            return accessibilityNodeInfoCompatObtain;
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("createAccessibilityNodeInfo with virtual view id = ");
            sb.append(i);
            sb.append(" with virtual children size = ");
            sb.append(this.mVirtualChildren.size());
            sb.append(", and exception msg = ");
            sb.append(e.getMessage());
            LLog.e("LynxA11yNodeProvider", StringBuilderCache.release(sb));
            return AccessibilityNodeInfoCompat.obtain();
        }
    }

    private void findAllAccessibilityNodeOfHierarchy(ArrayList<LynxCustomNodeInfo> arrayList) {
        boolean z;
        LynxBaseUI lynxBaseUIFindLynxUIByIdSelector;
        ArrayList<LynxCustomNodeInfo> arrayList2 = new ArrayList<>();
        Iterator<LynxCustomNodeInfo> it = arrayList.iterator();
        while (it.hasNext()) {
            LynxCustomNodeInfo next = it.next();
            LynxBaseUI lynxBaseUI = next.mUI;
            if (lynxBaseUI != null && next.mIsHierarchy) {
                ArrayList<String> accessibilityElementsA11y = lynxBaseUI.getAccessibilityElementsA11y();
                if (accessibilityElementsA11y == null) {
                    accessibilityElementsA11y = next.mUI.getAccessibilityElements();
                    z = false;
                    if (accessibilityElementsA11y != null) {
                    }
                } else {
                    z = true;
                }
                if (this.mHostUI.getLynxContext() != null && this.mHostUI.getLynxContext().getLynxUIOwner() != null) {
                    LynxUIOwner lynxUIOwner = this.mHostUI.getLynxContext().getLynxUIOwner();
                    Iterator<String> it2 = accessibilityElementsA11y.iterator();
                    while (it2.hasNext()) {
                        String next2 = it2.next();
                        if (z) {
                            lynxBaseUIFindLynxUIByIdSelector = lynxUIOwner.findLynxUIByA11yId(next2);
                        } else {
                            lynxBaseUIFindLynxUIByIdSelector = lynxUIOwner.findLynxUIByIdSelector(next2);
                        }
                        if (lynxBaseUIFindLynxUIByIdSelector != null && (!(lynxBaseUIFindLynxUIByIdSelector instanceof LynxUI) || ViewCompat.isAttachedToWindow(((LynxUI) lynxBaseUIFindLynxUIByIdSelector).getView()))) {
                            insertNodeInfo(lynxBaseUIFindLynxUIByIdSelector, arrayList2);
                        }
                    }
                }
            } else {
                arrayList2.add(next);
            }
        }
        arrayList.clear();
        arrayList.addAll(arrayList2);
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
                        view2 = ((UIGroup) parentBaseUI).getAccessibilityHostView();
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

    public AccessibilityNodeInfoCompat createNodeForChild(int i) {
        View accessibilityHostView;
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompatObtain = AccessibilityNodeInfoCompat.obtain();
        if (i != -1 && i < this.mVirtualChildren.size()) {
            accessibilityNodeInfoCompatObtain.setEnabled(true);
            accessibilityNodeInfoCompatObtain.setFocusable(true);
            accessibilityNodeInfoCompatObtain.setClassName(this.mHostUI.getClass().getName());
            Rect rect = LynxAccessibilityWrapper.INVALID_BOUNDS;
            accessibilityNodeInfoCompatObtain.setBoundsInParent(rect);
            accessibilityNodeInfoCompatObtain.setBoundsInScreen(rect);
            accessibilityNodeInfoCompatObtain.setParent(this.mHostView);
            accessibilityNodeInfoCompatObtain.setSource(this.mHostView, i);
            accessibilityNodeInfoCompatObtain.setPackageName(this.mHostView.getContext().getPackageName());
            LynxCustomNodeInfo lynxCustomNodeInfo = this.mVirtualChildren.get(i);
            LynxBaseUI lynxBaseUI = lynxCustomNodeInfo.mUI;
            if (lynxBaseUI != null) {
                while (true) {
                    if (lynxBaseUI != this.mHostUI) {
                        if ((lynxBaseUI instanceof UIGroup) && lynxBaseUI.isScrollContainer() && (accessibilityHostView = ((UIGroup) lynxBaseUI).getAccessibilityHostView()) != null) {
                            accessibilityNodeInfoCompatObtain.setParent(accessibilityHostView);
                            break;
                        }
                        lynxBaseUI = (LynxBaseUI) lynxBaseUI.getParent();
                        if (lynxBaseUI == null) {
                            break;
                        }
                    } else {
                        break;
                    }
                }
                String accessibilityLabelWithChild = getAccessibilityLabelWithChild(lynxCustomNodeInfo.mUI);
                accessibilityNodeInfoCompatObtain.setText(accessibilityLabelWithChild);
                accessibilityNodeInfoCompatObtain.setContentDescription(accessibilityLabelWithChild);
                accessibilityNodeInfoCompatObtain.setClassName(lynxCustomNodeInfo.mUI.getClass().getName());
                accessibilityNodeInfoCompatObtain.setClickable(isUIClickable(lynxCustomNodeInfo.mUI));
                if (lynxCustomNodeInfo.mUI.getAccessibilityEnableTap()) {
                    accessibilityNodeInfoCompatObtain.addAction(16);
                }
                accessibilityNodeInfoCompatObtain.setBoundsInParent(lynxCustomNodeInfo.mUI.getBoundingClientRect());
                Rect rect2 = new Rect();
                boolean screenVisibleRectOfUI = getScreenVisibleRectOfUI(lynxCustomNodeInfo.mUI, rect2);
                accessibilityNodeInfoCompatObtain.setVisibleToUser(screenVisibleRectOfUI);
                if (screenVisibleRectOfUI) {
                    accessibilityNodeInfoCompatObtain.setBoundsInScreen(rect2);
                }
                if (this.mDelegateWeakRef.get().getAccessibilityFocusedVirtualViewId() == i) {
                    accessibilityNodeInfoCompatObtain.setAccessibilityFocused(true);
                    accessibilityNodeInfoCompatObtain.addAction(128);
                } else {
                    accessibilityNodeInfoCompatObtain.setAccessibilityFocused(false);
                    accessibilityNodeInfoCompatObtain.addAction(64);
                    return accessibilityNodeInfoCompatObtain;
                }
            }
            return accessibilityNodeInfoCompatObtain;
        }
        LLog.e("LynxA11yNodeProvider", "createNodeForChild: check virtualViewId failed");
        return accessibilityNodeInfoCompatObtain;
    }

    private void findAllAccessibilityNode(final LynxBaseUI lynxBaseUI, ArrayList<LynxCustomNodeInfo> arrayList) {
        if (lynxBaseUI != null && arrayList != null) {
            arrayList.clear();
            findAllAccessibilityNodeOfLynxDeepInternal(lynxBaseUI, arrayList);
            Collections.sort(arrayList, new Comparator() { // from class: com.lynx.tasm.behavior.ui.accessibility.LynxNodeProvider.1
                @Override // java.util.Comparator
                public int compare(Object obj, Object obj2) {
                    int i;
                    int i2;
                    Rect rect = ((LynxCustomNodeInfo) obj).mRectOnScreen;
                    Rect rect2 = ((LynxCustomNodeInfo) obj2).mRectOnScreen;
                    if (lynxBaseUI.isAccessibilityDirectionVertical()) {
                        int i3 = rect.left - rect2.left;
                        int i4 = LynxNodeProvider.this.mYPixelPerSection;
                        int i5 = rect.top;
                        if (i4 == 0) {
                            i2 = rect2.top;
                        } else {
                            i5 /= i4;
                            i2 = rect2.top / i4;
                        }
                        int i6 = i5 - i2;
                        if (i6 != 0) {
                            return i6;
                        }
                        return i3;
                    }
                    int i7 = LynxNodeProvider.this.mXPixelPerSection;
                    if (i7 == 0) {
                        i = rect.left - rect2.left;
                    } else {
                        i = (rect.left / i7) - (rect2.left / i7);
                    }
                    int i8 = rect.top - rect2.top;
                    if (i == 0) {
                        return i8;
                    }
                    return i;
                }
            });
            if (this.mHasHierarchyElement) {
                findAllAccessibilityNodeOfHierarchy(arrayList);
                this.mHasHierarchyElement = false;
            }
            findAllAccessibilityNodeOfContainerUI(lynxBaseUI, arrayList);
        }
    }

    public static void getLeftAndTopOfBoundsInScreen(View view, Rect rect) {
        rect.set(0, 0, view.getRight() - view.getLeft(), view.getBottom() - view.getTop());
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        rect.offset(iArr[0], iArr[1]);
    }

    private void insertNodeInfo(LynxBaseUI lynxBaseUI, ArrayList<LynxCustomNodeInfo> arrayList) {
        if (lynxBaseUI != null && lynxBaseUI != this.mHostUI) {
            if (lynxBaseUI instanceof UIShadowProxy) {
                lynxBaseUI = ((UIShadowProxy) lynxBaseUI).getChild();
            }
            if (isAccessibilityElement(lynxBaseUI)) {
                arrayList.add(new LynxCustomNodeInfo(lynxBaseUI, this.mHostUI, getBoundsOnScreenOfLynxBaseUI(lynxBaseUI)));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void findAllAccessibilityNodeOfLynxDeepInternal(com.lynx.tasm.behavior.ui.LynxBaseUI r7, java.util.ArrayList<com.lynx.tasm.behavior.ui.accessibility.LynxNodeProvider.LynxCustomNodeInfo> r8) {
        /*
            r6 = this;
            if (r8 == 0) goto L7f
            if (r7 == 0) goto L7f
            boolean r0 = r7 instanceof com.lynx.tasm.behavior.ui.LynxUI
            if (r0 == 0) goto L15
            r0 = r7
            com.lynx.tasm.behavior.ui.LynxUI r0 = (com.lynx.tasm.behavior.ui.LynxUI) r0
            android.view.View r0 = r0.getView()
            boolean r0 = androidx.core.view.ViewCompat.isAttachedToWindow(r0)
            if (r0 == 0) goto L7f
        L15:
            boolean r0 = r7 instanceof com.lynx.tasm.behavior.ui.LynxViewVisibleHelper
            if (r0 != 0) goto L7f
            java.util.ArrayList r1 = r7.getAccessibilityElements()
            java.util.ArrayList r0 = r7.getAccessibilityElementsA11y()
            r5 = 1
            if (r1 != 0) goto L6d
            if (r0 != 0) goto L6d
            java.util.List r0 = r7.getChildren()
            int r4 = r0.size()
            int r4 = r4 - r5
        L2f:
            if (r4 < 0) goto L69
            java.util.List r0 = r7.getChildren()
            java.lang.Object r3 = r0.get(r4)
            com.lynx.tasm.behavior.ui.LynxBaseUI r3 = (com.lynx.tasm.behavior.ui.LynxBaseUI) r3
            boolean r0 = r3 instanceof com.lynx.tasm.behavior.ui.LynxUI
            if (r0 == 0) goto L65
            r0 = r3
            com.lynx.tasm.behavior.ui.LynxUI r0 = (com.lynx.tasm.behavior.ui.LynxUI) r0
            android.view.View r0 = r0.getView()
            boolean r0 = androidx.core.view.ViewCompat.isAttachedToWindow(r0)
            if (r0 == 0) goto L62
            boolean r0 = r3.isAccessibilityHostUI()
            if (r0 == 0) goto L65
            android.graphics.Rect r2 = r6.getBoundsOnScreenOfLynxBaseUI(r3)
            com.lynx.tasm.behavior.ui.accessibility.LynxNodeProvider$LynxCustomNodeInfo r1 = new com.lynx.tasm.behavior.ui.accessibility.LynxNodeProvider$LynxCustomNodeInfo
            com.lynx.tasm.behavior.ui.UIGroup r0 = r6.mHostUI
            r1.<init>(r3, r0, r2)
            r1.mIsNodeContainer = r5
            r8.add(r1)
        L62:
            int r4 = r4 + (-1)
            goto L2f
        L65:
            r6.findAllAccessibilityNodeOfLynxDeepInternal(r3, r8)
            goto L62
        L69:
            r6.insertNodeInfo(r7, r8)
            return
        L6d:
            android.graphics.Rect r2 = r6.getBoundsOnScreenOfLynxBaseUI(r7)
            com.lynx.tasm.behavior.ui.accessibility.LynxNodeProvider$LynxCustomNodeInfo r1 = new com.lynx.tasm.behavior.ui.accessibility.LynxNodeProvider$LynxCustomNodeInfo
            com.lynx.tasm.behavior.ui.UIGroup r0 = r6.mHostUI
            r1.<init>(r7, r0, r2)
            r1.mIsHierarchy = r5
            r8.add(r1)
            r6.mHasHierarchyElement = r5
        L7f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.behavior.ui.accessibility.LynxNodeProvider.findAllAccessibilityNodeOfLynxDeepInternal(com.lynx.tasm.behavior.ui.LynxBaseUI, java.util.ArrayList):void");
    }

    private void findAllAccessibilityNodeOfViews(View view, ArrayList<LynxCustomNodeInfo> arrayList) {
        boolean z;
        boolean z2 = true;
        if (view.getImportantForAccessibility() == 1 || (view.getImportantForAccessibility() != 2 && !TextUtils.isEmpty(view.getContentDescription()))) {
            z = true;
        } else {
            z = false;
        }
        if (view.getVisibility() != 0) {
            z2 = false;
        }
        if (z && z2) {
            Rect rect = new Rect();
            getLeftAndTopOfBoundsInScreen(view, rect);
            arrayList.add(new LynxCustomNodeInfo(view, rect));
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                findAllAccessibilityNodeOfViews(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i), arrayList);
            }
        }
    }

    @Override // X.C1CWG
    public List<AccessibilityNodeInfoCompat> findAccessibilityNodeInfosByText(String str, int i) {
        LynxBaseUI lynxBaseUI;
        String accessibilityLabel;
        String accessibilityLabel2;
        ArrayList arrayList = new ArrayList();
        if (str == null) {
            return arrayList;
        }
        String lowerCase = str.toLowerCase();
        if (i == -1) {
            for (int i2 = 0; i2 < this.mVirtualChildren.size(); i2++) {
                if (this.mVirtualChildren.get(i2).mUI != null && (accessibilityLabel2 = getAccessibilityLabel(this.mVirtualChildren.get(i2).mUI)) != null) {
                    accessibilityLabel2.toString();
                    if (accessibilityLabel2.toLowerCase().contains(lowerCase)) {
                        arrayList.add(createAccessibilityNodeInfo(i2));
                    }
                }
            }
        } else if (i > -1 && i < this.mVirtualChildren.size() && (lynxBaseUI = this.mVirtualChildren.get(i).mUI) != null && (accessibilityLabel = getAccessibilityLabel(lynxBaseUI)) != null) {
            accessibilityLabel.toString();
            if (accessibilityLabel.toLowerCase().contains(lowerCase)) {
                arrayList.add(createAccessibilityNodeInfo(i));
            }
        }
        return arrayList;
    }

    private void findAllAccessibilityNodeOfContainerUI(LynxBaseUI lynxBaseUI, ArrayList<LynxCustomNodeInfo> arrayList) {
        if (arrayList != null && lynxBaseUI != null) {
            boolean z = lynxBaseUI instanceof UIList;
            if (z) {
                ((UIList) lynxBaseUI).initNodeInfo();
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator<LynxCustomNodeInfo> it = arrayList.iterator();
            while (it.hasNext()) {
                LynxCustomNodeInfo next = it.next();
                if (next.mIsNodeContainer) {
                    ArrayList<LynxCustomNodeInfo> arrayList3 = new ArrayList<>();
                    findAllAccessibilityNode(next.mUI, arrayList3);
                    LynxBaseUI lynxBaseUI2 = next.mUI;
                    if ((lynxBaseUI2 instanceof UIComponent) && (lynxBaseUI2.getParent() instanceof UIList)) {
                        ((UIList) lynxBaseUI2.getParent()).updateNodeInfo(((UIComponent) lynxBaseUI2).getItemKey(), arrayList3);
                    } else {
                        arrayList2.addAll(arrayList3);
                    }
                } else {
                    arrayList2.add(next);
                }
            }
            arrayList.clear();
            if (z) {
                UIList uIList = (UIList) lynxBaseUI;
                Iterator<String> it2 = uIList.getComponentAccessibilityOrder().iterator();
                while (it2.hasNext()) {
                    arrayList2.addAll(uIList.getCustomNodeMap().get(it2.next()));
                }
            }
            arrayList.addAll(arrayList2);
        }
    }

    private boolean getScreenVisibleRectOfUI(LynxBaseUI lynxBaseUI, Rect rect) {
        if (lynxBaseUI == null) {
            return false;
        }
        Rect rect2 = new Rect();
        if (lynxBaseUI instanceof LynxUI) {
            View view = ((LynxUI) lynxBaseUI).getView();
            if (lynxBaseUI instanceof UIShadowProxy) {
                LynxBaseUI child = ((UIShadowProxy) lynxBaseUI).getChild();
                if (child instanceof LynxUI) {
                    view = ((LynxUI) child).getView();
                }
            }
            if (view.getGlobalVisibleRect(rect)) {
                int[] iArr = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
                rect.offset(iArr[0] - rect.left, iArr[1] - rect.top);
                return true;
            }
        } else if (lynxBaseUI instanceof LynxFlattenUI) {
            LynxBaseUI parentBaseUI = lynxBaseUI;
            while ((parentBaseUI instanceof LynxFlattenUI) && parentBaseUI != this.mHostUI) {
                rect2.left += parentBaseUI.getOriginLeft();
                rect2.top += parentBaseUI.getOriginTop();
                parentBaseUI = parentBaseUI.getParentBaseUI();
            }
            if (parentBaseUI != null && (parentBaseUI instanceof LynxUI)) {
                View view2 = ((LynxUI) parentBaseUI).getView();
                if (parentBaseUI instanceof UIGroup) {
                    view2 = ((UIGroup) parentBaseUI).getAccessibilityHostView();
                }
                Rect rect3 = new Rect();
                int[] iArr2 = new int[2];
                if (view2.getLocalVisibleRect(rect3)) {
                    rect2.right = rect2.left + lynxBaseUI.getWidth();
                    rect2.bottom = rect2.top + lynxBaseUI.getHeight();
                    if (rect2.intersect(rect3)) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view2, iArr2);
                        rect.set(rect2);
                        rect.offset(iArr2[0] - view2.getScrollX(), iArr2[1] - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(view2));
                        return true;
                    }
                }
            }
        }
        rect.set(0, 0, lynxBaseUI.getWidth(), lynxBaseUI.getHeight());
        return false;
    }

    @Override // X.C1CWG
    public boolean performAction(int i, int i2, Bundle bundle) {
        if (i >= -1 && i < this.mVirtualChildren.size()) {
            WeakReference<LynxAccessibilityDelegate> weakReference = this.mDelegateWeakRef;
            if (weakReference == null || weakReference.get() == null) {
                return false;
            }
            LynxAccessibilityDelegate lynxAccessibilityDelegate = this.mDelegateWeakRef.get();
            if (i != -1) {
                return lynxAccessibilityDelegate.performActionForChild(i, this.mVirtualChildren.get(i).mUI, i2, bundle);
            }
            return lynxAccessibilityDelegate.performActionForHost(i2, bundle);
        }
        LLog.e("LynxA11yNodeProvider", "performAction: check virtualViewId failed");
        return false;
    }
}
