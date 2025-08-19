package com.lynx.tasm.behavior.ui.accessibility;

import android.view.View;
import androidx.core.view.ViewCompat;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.LynxUIOwner;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.behavior.ui.UIGroup;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes43.dex */
public class LynxAccessibilityHelper {
    public ArrayList<WeakReference<LynxBaseUI>> mAccessibilityElementsA11yUI;
    public ArrayList<WeakReference<LynxBaseUI>> mAccessibilityElementsUI;
    public boolean mConfigEnableAccessibilityElement;
    public HashMap<Integer, WeakReference<LynxBaseUI>> mExclusiveUIMap;
    public WeakReference<UIGroup> mWeakHostUI;

    public static void android_view_View_fork_by_sceneContext_setId(View view, int i) {
        view.setId(i);
        SceneContextHookUtil.setViewInvokePoint(view, "com.lynx.tasm.behavior.ui.accessibility.LynxAccessibilityHelper.setAccessibilityElementsInternal()");
    }

    private UIGroup getHostUI() {
        WeakReference<UIGroup> weakReference = this.mWeakHostUI;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    /* renamed from: com.lynx.tasm.behavior.ui.accessibility.LynxAccessibilityHelper$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$lynx$tasm$behavior$ui$accessibility$LynxAccessibilityHelper$LynxAccessibilityTraits;

        static {
            int[] iArr = new int[LynxAccessibilityTraits.values().length];
            $SwitchMap$com$lynx$tasm$behavior$ui$accessibility$LynxAccessibilityHelper$LynxAccessibilityTraits = iArr;
            try {
                iArr[LynxAccessibilityTraits.IMAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$lynx$tasm$behavior$ui$accessibility$LynxAccessibilityHelper$LynxAccessibilityTraits[LynxAccessibilityTraits.BUTTON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private LynxUIOwner getLynxUIOwner() {
        UIGroup uIGroup;
        WeakReference<UIGroup> weakReference = this.mWeakHostUI;
        if (weakReference != null && weakReference.get() != null && (uIGroup = this.mWeakHostUI.get()) != null && uIGroup.getLynxContext() != null) {
            return uIGroup.getLynxContext().getLynxUIOwner();
        }
        return null;
    }

    public void applyAccessibilityElements() {
        if (!this.mAccessibilityElementsA11yUI.isEmpty()) {
            Iterator<WeakReference<LynxBaseUI>> it = this.mAccessibilityElementsA11yUI.iterator();
            while (it.hasNext()) {
                WeakReference<LynxBaseUI> next = it.next();
                if (next != null && next.get() != null) {
                    setAccessibilityElementsInternal(next.get());
                }
            }
            this.mAccessibilityElementsA11yUI.clear();
        }
        if (!this.mAccessibilityElementsUI.isEmpty()) {
            Iterator<WeakReference<LynxBaseUI>> it2 = this.mAccessibilityElementsUI.iterator();
            while (it2.hasNext()) {
                WeakReference<LynxBaseUI> next2 = it2.next();
                if (next2 != null && next2.get() != null) {
                    setAccessibilityElementsInternal(next2.get());
                }
            }
            this.mAccessibilityElementsUI.clear();
        }
    }

    public void setConfigEnableAccessibilityElement(boolean z) {
        this.mConfigEnableAccessibilityElement = z;
    }

    public void addAccessibilityElementsA11yUI(LynxBaseUI lynxBaseUI) {
        if (lynxBaseUI != null) {
            this.mAccessibilityElementsA11yUI.add(new WeakReference<>(lynxBaseUI));
        }
    }

    public void addAccessibilityElementsUI(LynxBaseUI lynxBaseUI) {
        if (lynxBaseUI != null) {
            this.mAccessibilityElementsUI.add(new WeakReference<>(lynxBaseUI));
        }
    }

    public boolean isImportantForAccessibility(int i) {
        if (i == -1) {
            return this.mConfigEnableAccessibilityElement;
        }
        if (i == 1) {
            return true;
        }
        return false;
    }

    public enum LynxAccessibilityTraits {
        NONE,
        IMAGE,
        BUTTON;

        public static String TRAITS_CLASS_NONE = "android.view.View";
        public static String TRAITS_CLASS_IMAGE = "android.widget.ImageView";
        public static String TRAITS_CLASS_BUTTON = "android.widget.Button";

        public static LynxAccessibilityTraits fromValue(String str) {
            if (str != null) {
                for (LynxAccessibilityTraits lynxAccessibilityTraits : values()) {
                    if (lynxAccessibilityTraits.name().equalsIgnoreCase(str)) {
                        return lynxAccessibilityTraits;
                    }
                }
            }
            return NONE;
        }

        public static String getValue(LynxAccessibilityTraits lynxAccessibilityTraits) {
            int i = AnonymousClass1.$SwitchMap$com$lynx$tasm$behavior$ui$accessibility$LynxAccessibilityHelper$LynxAccessibilityTraits[lynxAccessibilityTraits.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    return TRAITS_CLASS_NONE;
                }
                return TRAITS_CLASS_BUTTON;
            }
            return TRAITS_CLASS_IMAGE;
        }
    }

    public void addUIToExclusiveMap(LynxBaseUI lynxBaseUI) {
        this.mExclusiveUIMap.put(Integer.valueOf(lynxBaseUI.getSign()), new WeakReference<>(lynxBaseUI));
    }

    public LynxAccessibilityHelper(UIGroup uIGroup) {
        if (uIGroup != null && uIGroup.getView() != 0) {
            this.mWeakHostUI = new WeakReference<>(uIGroup);
            this.mAccessibilityElementsA11yUI = new ArrayList<>();
            this.mAccessibilityElementsUI = new ArrayList<>();
            this.mExclusiveUIMap = new HashMap<>();
            return;
        }
        LLog.e("LynxAccessibilityHelper", "Construct LynxAccessibilityHelper with null host ui or view");
    }

    private void setChildrenNoImportantForAccessibility(LynxBaseUI lynxBaseUI) {
        if (lynxBaseUI != null && lynxBaseUI.getChildren() != null) {
            int size = lynxBaseUI.getChildren().size();
            for (int i = 0; i < size; i++) {
                LynxBaseUI childAt = lynxBaseUI.getChildAt(i);
                if (childAt instanceof LynxUI) {
                    ViewCompat.setImportantForAccessibility(((LynxUI) childAt).getView(), 2);
                }
                setChildrenNoImportantForAccessibility(childAt);
            }
        }
    }

    public boolean isImportantForAccessibility(LynxBaseUI lynxBaseUI) {
        if (lynxBaseUI == null) {
            return false;
        }
        boolean zIsImportantForAccessibility = isImportantForAccessibility(lynxBaseUI.getAccessibilityElementStatus());
        UIGroup hostUI = getHostUI();
        if (zIsImportantForAccessibility && hostUI != null && !this.mExclusiveUIMap.isEmpty()) {
            while (lynxBaseUI != hostUI) {
                if (this.mExclusiveUIMap.containsKey(Integer.valueOf(lynxBaseUI.getSign()))) {
                    return true;
                }
                lynxBaseUI = lynxBaseUI.getParentBaseUI();
                if (lynxBaseUI == null) {
                    break;
                }
            }
            return false;
        }
        return zIsImportantForAccessibility;
    }

    public void removeUIFromExclusiveMap(LynxBaseUI lynxBaseUI) {
        LynxBaseUI lynxBaseUI2;
        int sign = lynxBaseUI.getSign();
        HashMap<Integer, WeakReference<LynxBaseUI>> map = this.mExclusiveUIMap;
        if (map != null && map.get(Integer.valueOf(sign)) != null && (lynxBaseUI2 = this.mExclusiveUIMap.get(Integer.valueOf(sign)).get()) != null && lynxBaseUI2 == lynxBaseUI) {
            this.mExclusiveUIMap.remove(Integer.valueOf(sign));
        }
    }

    public boolean requestAccessibilityFocus(LynxBaseUI lynxBaseUI) {
        if (lynxBaseUI instanceof LynxUI) {
            LynxUI lynxUI = (LynxUI) lynxBaseUI;
            if (lynxUI.getView() == null || !isImportantForAccessibility(lynxBaseUI)) {
                return false;
            }
            lynxUI.getView().sendAccessibilityEvent(128);
            return true;
        }
        return false;
    }

    private void setAccessibilityElementsInternal(LynxBaseUI lynxBaseUI) {
        boolean z;
        LynxBaseUI lynxBaseUIFindLynxUIByIdSelector;
        LynxUIOwner lynxUIOwner = getLynxUIOwner();
        if (lynxBaseUI != null && lynxUIOwner != null) {
            if (lynxBaseUI.getAccessibilityElementsA11y() == null && lynxBaseUI.getAccessibilityElements() == null) {
                return;
            }
            setChildrenNoImportantForAccessibility(lynxBaseUI);
            ArrayList<String> accessibilityElementsA11y = lynxBaseUI.getAccessibilityElementsA11y();
            int i = 0;
            if (accessibilityElementsA11y == null) {
                accessibilityElementsA11y = lynxBaseUI.getAccessibilityElements();
                z = false;
            } else {
                z = true;
            }
            ArrayList arrayList = new ArrayList();
            Iterator<String> it = accessibilityElementsA11y.iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (next != null) {
                    if (z) {
                        lynxBaseUIFindLynxUIByIdSelector = lynxUIOwner.findLynxUIByA11yId(next);
                    } else {
                        lynxBaseUIFindLynxUIByIdSelector = lynxUIOwner.findLynxUIByIdSelector(next);
                    }
                    if (lynxBaseUIFindLynxUIByIdSelector instanceof LynxUI) {
                        LynxUI lynxUI = (LynxUI) lynxBaseUIFindLynxUIByIdSelector;
                        if (lynxUI.getView() != null) {
                            ViewCompat.setImportantForAccessibility(lynxUI.getView(), 1);
                            arrayList.add(lynxUI);
                        }
                    }
                }
            }
            if (arrayList.isEmpty() || arrayList.size() == 1) {
                return;
            }
            int size = arrayList.size();
            while (i < size - 1) {
                LynxUI lynxUI2 = (LynxUI) arrayList.get(i);
                i++;
                LynxUI lynxUI3 = (LynxUI) arrayList.get(i);
                View view = lynxUI2.getView();
                View view2 = lynxUI3.getView();
                android_view_View_fork_by_sceneContext_setId(view, lynxUI2.getSign());
                android_view_View_fork_by_sceneContext_setId(view2, lynxUI3.getSign());
                view.setAccessibilityTraversalBefore(lynxUI3.getSign());
            }
        }
    }
}
