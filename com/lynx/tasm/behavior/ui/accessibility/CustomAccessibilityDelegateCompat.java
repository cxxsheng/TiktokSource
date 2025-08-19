package com.lynx.tasm.behavior.ui.accessibility;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.Switch;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.behavior.ui.UIBody;
import com.lynx.tasm.behavior.ui.UIShadowProxy;
import com.lynx.tasm.behavior.ui.accessibility.LynxAccessibilityHelper;
import com.lynx.tasm.event.EventsListener;
import com.lynx.tasm.event.LynxDetailEvent;
import com.lynx.tasm.event.LynxTouchEvent;
import com.ss.android.ugc.aweme.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes43.dex */
public class CustomAccessibilityDelegateCompat extends AccessibilityDelegateCompat {
    public static List<Integer> idList;
    public static final Map<String, String> mClassNameMap = new HashMap<String, String>() { // from class: com.lynx.tasm.behavior.ui.accessibility.CustomAccessibilityDelegateCompat.1
        {
            put("button", Button.class.getName());
            put("switch", Switch.class.getName());
            put("checkbox", CheckBox.class.getName());
            put("image", ImageView.class.getName());
            put("progressbar", ProgressBar.class.getName());
        }
    };
    public Rect mGlobalBoundRect;
    public Rect mParentBoundRect;
    public WeakReference<LynxUI> mWeakUI;

    private LynxAccessibilityHelper getLynxAccessibilityHelper() {
        LynxAccessibilityWrapper lynxAccessibilityWrapper = getLynxAccessibilityWrapper();
        if (lynxAccessibilityWrapper != null) {
            return lynxAccessibilityWrapper.getLynxAccessibilityHelper();
        }
        return null;
    }

    private LynxAccessibilityWrapper getLynxAccessibilityWrapper() {
        LynxContext lynxContext;
        if (getLynxUI() != null && (lynxContext = getLynxUI().getLynxContext()) != null) {
            return lynxContext.getLynxAccessibilityWrapper();
        }
        return null;
    }

    private LynxUI getLynxUI() {
        WeakReference<LynxUI> weakReference = this.mWeakUI;
        if (weakReference != null && weakReference.get() != null) {
            return this.mWeakUI.get();
        }
        return null;
    }

    private boolean isClickableUI() {
        LynxUI lynxUI = getLynxUI();
        if (lynxUI != null && lynxUI.getEvents() != null) {
            if (lynxUI.getEvents().containsKey("click") || lynxUI.getEvents().containsKey("tap")) {
                return true;
            }
            return false;
        }
        return false;
    }

    private boolean fireActionClick() {
        LynxAccessibilityWrapper lynxAccessibilityWrapper = getLynxAccessibilityWrapper();
        WeakReference<LynxUI> weakReference = this.mWeakUI;
        boolean z = false;
        if (weakReference != null && weakReference.get() != null && lynxAccessibilityWrapper != null && lynxAccessibilityWrapper.enableHelper()) {
            LynxUI lynxUI = this.mWeakUI.get();
            Rect rect = this.mGlobalBoundRect;
            Rect rect2 = LynxAccessibilityWrapper.INVALID_BOUNDS;
            if (!rect.equals(rect2) && !this.mParentBoundRect.equals(rect2)) {
                LynxTouchEvent.Point point = new LynxTouchEvent.Point(this.mGlobalBoundRect.centerX(), this.mGlobalBoundRect.centerY());
                LynxTouchEvent.Point point2 = new LynxTouchEvent.Point(this.mParentBoundRect.centerX(), this.mParentBoundRect.centerY());
                if (lynxUI.getEvents() != null) {
                    Map<String, EventsListener> events = lynxUI.getEvents();
                    if (events.containsKey("tap")) {
                        lynxUI.getLynxContext().getEventEmitter().sendTouchEvent(new LynxTouchEvent(lynxUI.getSign(), "tap", point2, point2, point));
                        z = true;
                    }
                    if (events.containsKey("click")) {
                        lynxUI.getLynxContext().getEventEmitter().sendTouchEvent(new LynxTouchEvent(lynxUI.getSign(), "click", point2, point2, point));
                        return true;
                    }
                    return z;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    public CustomAccessibilityDelegateCompat(LynxUI lynxUI) {
        ?? IsImportantForAccessibility;
        Rect rect = LynxAccessibilityWrapper.INVALID_BOUNDS;
        this.mGlobalBoundRect = new Rect(rect);
        this.mParentBoundRect = new Rect(rect);
        if (lynxUI != null && lynxUI.getView() != null) {
            this.mWeakUI = new WeakReference<>(lynxUI);
            LynxAccessibilityHelper lynxAccessibilityHelper = getLynxAccessibilityHelper();
            if (lynxAccessibilityHelper != null) {
                IsImportantForAccessibility = lynxAccessibilityHelper.isImportantForAccessibility(-1);
            } else {
                IsImportantForAccessibility = 0;
            }
            ViewCompat.setImportantForAccessibility(lynxUI.getView(), IsImportantForAccessibility);
            return;
        }
        LLog.e("CustomAccessibilityDelegateCompat", "Construct with null ui or view");
    }

    private int genA11yCustomActionID(int i) {
        if (idList == null) {
            idList = new ArrayList(Arrays.asList(Integer.valueOf(R.id.fi7), Integer.valueOf(R.id.fje), Integer.valueOf(R.id.fjp), Integer.valueOf(R.id.fjq), Integer.valueOf(R.id.fjr), Integer.valueOf(R.id.fjs), Integer.valueOf(R.id.fjt), Integer.valueOf(R.id.fju), Integer.valueOf(R.id.fjv), Integer.valueOf(R.id.fjw), Integer.valueOf(R.id.fi8), Integer.valueOf(R.id.fi9), Integer.valueOf(R.id.fi__res_0x7f0a2824), Integer.valueOf(R.id.fi_), Integer.valueOf(R.id.fi__res_0x7f0a2826), Integer.valueOf(R.id.fi__res_0x7f0a2827), Integer.valueOf(R.id.fja), Integer.valueOf(R.id.fjb), Integer.valueOf(R.id.fjc), Integer.valueOf(R.id.fjd), Integer.valueOf(R.id.fjf), Integer.valueOf(R.id.fjg), Integer.valueOf(R.id.fjh), Integer.valueOf(R.id.fji), Integer.valueOf(R.id.fjj), Integer.valueOf(R.id.fjk), Integer.valueOf(R.id.fjl), Integer.valueOf(R.id.fjm), Integer.valueOf(R.id.fjn), Integer.valueOf(R.id.fjo)));
        }
        return idList.get(i).intValue();
    }

    private String concatA11yStatusAndLabel(CharSequence charSequence, CharSequence charSequence2) {
        StringBuilder sb = new StringBuilder();
        if (charSequence != null) {
            sb.append(charSequence);
        }
        if (charSequence2 != null) {
            if (sb.length() != 0) {
                sb.append(", ");
            }
            sb.append(charSequence2);
        }
        return sb.toString();
    }

    private void setRoleDescriptionIfNeeded(LynxUI lynxUI, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        String accessibilityRoleDescription;
        if (lynxUI != null && accessibilityNodeInfoCompat != null && (accessibilityRoleDescription = lynxUI.getAccessibilityRoleDescription()) != null) {
            Map<String, String> map = mClassNameMap;
            if (map.containsKey(accessibilityRoleDescription)) {
                accessibilityNodeInfoCompat.setClassName(map.get(accessibilityRoleDescription));
            } else {
                accessibilityNodeInfoCompat.setRoleDescription(accessibilityRoleDescription);
            }
        }
    }

    private void setTraitsIfNeeded(LynxUI lynxUI, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        if (lynxUI != null && accessibilityNodeInfoCompat != null) {
            LynxAccessibilityHelper.LynxAccessibilityTraits accessibilityTraits = lynxUI.getAccessibilityTraits();
            accessibilityNodeInfoCompat.setClassName(LynxAccessibilityHelper.LynxAccessibilityTraits.getValue(accessibilityTraits));
            if (accessibilityTraits == LynxAccessibilityHelper.LynxAccessibilityTraits.NONE) {
                accessibilityNodeInfoCompat.setRoleDescription("");
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [android.view.ViewParent] */
    private void setTraversalOrder(LynxUI lynxUI, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        LynxContext lynxContext = lynxUI.getLynxContext();
        View view = lynxUI.getView();
        if (lynxContext != null && view != null && lynxContext.getUIBody() != null) {
            UIBody.UIBodyView bodyView = lynxContext.getUIBody().getBodyView();
            if (bodyView != null) {
                for (UIBody.UIBodyView parent = view.getParent(); parent != null && parent != bodyView; parent = parent.getParent()) {
                    if (parent instanceof UIShadowProxy.ShadowView) {
                        UIBody.UIBodyView uIBodyView = parent;
                        if (uIBodyView.getParent() instanceof ViewGroup) {
                            ViewGroup viewGroup = (ViewGroup) uIBodyView.getParent();
                            int childCount = viewGroup.getChildCount();
                            for (int i = 0; i < childCount; i++) {
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i);
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != uIBodyView) {
                                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                                        accessibilityNodeInfoCompat.setTraversalAfter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                                    }
                                } else {
                                    return;
                                }
                            }
                            return;
                        }
                        return;
                    }
                }
            }
        }
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        WeakReference<LynxUI> weakReference;
        String strConcatA11yStatusAndLabel;
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
        LynxAccessibilityWrapper lynxAccessibilityWrapper = getLynxAccessibilityWrapper();
        if (lynxAccessibilityWrapper != null && (weakReference = this.mWeakUI) != null && weakReference.get() != null && lynxAccessibilityWrapper.enableHelper()) {
            LynxUI lynxUI = this.mWeakUI.get();
            boolean zIsImportantForAccessibility = getLynxAccessibilityHelper().isImportantForAccessibility(lynxUI);
            CharSequence accessibilityLabel = lynxUI.getAccessibilityLabel();
            boolean zIsClickableUI = isClickableUI();
            accessibilityNodeInfoCompat.setScreenReaderFocusable(zIsImportantForAccessibility);
            if (zIsImportantForAccessibility) {
                strConcatA11yStatusAndLabel = concatA11yStatusAndLabel(lynxUI.getAccessibilityStatus(), accessibilityLabel);
            } else {
                strConcatA11yStatusAndLabel = null;
            }
            accessibilityNodeInfoCompat.setContentDescription(strConcatA11yStatusAndLabel);
            if (!zIsImportantForAccessibility) {
                accessibilityLabel = null;
            }
            accessibilityNodeInfoCompat.setText(accessibilityLabel);
            accessibilityNodeInfoCompat.setClickable(zIsClickableUI);
            ArrayList<String> accessibilityActions = lynxUI.getAccessibilityActions();
            if (accessibilityActions != null) {
                Iterator<String> it = accessibilityActions.iterator();
                int i = 0;
                while (it.hasNext()) {
                    accessibilityNodeInfoCompat.addAction(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(genA11yCustomActionID(i), it.next()));
                    i++;
                }
            } else {
                Iterator<AccessibilityNodeInfoCompat.AccessibilityActionCompat> it2 = accessibilityNodeInfoCompat.getActionList().iterator();
                while (it2.hasNext()) {
                    accessibilityNodeInfoCompat.removeAction(it2.next());
                }
            }
            if (zIsClickableUI) {
                accessibilityNodeInfoCompat.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLICK);
            } else {
                accessibilityNodeInfoCompat.removeAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLICK);
            }
            if (!zIsImportantForAccessibility) {
                accessibilityNodeInfoCompat.removeAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_ACCESSIBILITY_FOCUS);
                accessibilityNodeInfoCompat.setVisibleToUser(false);
            }
            accessibilityNodeInfoCompat.getBoundsInScreen(this.mGlobalBoundRect);
            accessibilityNodeInfoCompat.getBoundsInParent(this.mParentBoundRect);
            setTraversalOrder(lynxUI, accessibilityNodeInfoCompat);
            setTraitsIfNeeded(lynxUI, accessibilityNodeInfoCompat);
            setRoleDescriptionIfNeeded(lynxUI, accessibilityNodeInfoCompat);
        }
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        boolean zPerformAccessibilityAction = super.performAccessibilityAction(view, i, bundle);
        if (i == AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLICK.getId()) {
            return fireActionClick();
        }
        if (i == AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_ACCESSIBILITY_FOCUS.getId() && getLynxAccessibilityWrapper() != null) {
            getLynxAccessibilityWrapper().onAccessibilityFocused(-1, this.mWeakUI.get());
            return zPerformAccessibilityAction;
        }
        ArrayList<String> accessibilityActions = this.mWeakUI.get().getAccessibilityActions();
        if (accessibilityActions == null) {
            return zPerformAccessibilityAction;
        }
        Iterator<String> it = accessibilityActions.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            String next = it.next();
            int i3 = i2 + 1;
            if (i == genA11yCustomActionID(i2)) {
                LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(this.mWeakUI.get().getSign(), "accessibilityaction");
                lynxDetailEvent.addDetail("name", next);
                this.mWeakUI.get().getLynxContext().getEventEmitter().sendCustomEvent(lynxDetailEvent);
                return zPerformAccessibilityAction;
            }
            i2 = i3;
        }
        return zPerformAccessibilityAction;
    }
}
