package com.lynx.tasm.behavior.ui.accessibility;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeProvider;
import androidx.core.view.ViewCompat;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.react.bridge.ReadableMapKeySetIterator;
import com.lynx.tasm.PageConfig;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.LynxAccessibilityNodeProvider;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.UIBody;
import com.lynx.tasm.behavior.ui.accessibility.LynxAccessibilityStateHelper;
import com.lynx.tasm.behavior.ui.text.FlattenUIText;
import com.lynx.tasm.behavior.ui.text.UIText;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.lang.ref.WeakReference;

/* loaded from: classes43.dex */
public class LynxAccessibilityWrapper implements LynxAccessibilityStateHelper.OnStateListener {
    public static final Rect INVALID_BOUNDS = new Rect(UserPublishActiveness.INVALID_VALUE, UserPublishActiveness.INVALID_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
    public boolean mAccessibilityEnable;
    public AccessibilityManager mAccessibilityManager;
    public boolean mConfigEnableA11y;
    public boolean mConfigEnableA11yIDMutationObserver;
    public boolean mConfigEnableAccessibilityElement;
    public boolean mConfigEnableNewAccessibility;
    public boolean mConfigEnableOverlap;
    public LynxAccessibilityDelegate mDelegate;
    public LynxAccessibilityHelper mHelper;
    public boolean mIsEmbeddedModeOn;
    public LynxAccessibilityMutationHelper mMutationHelper;
    public LynxAccessibilityNodeProvider mNodeProvider;
    public LynxAccessibilityStateHelper mStateHelper;
    public boolean mTouchExplorationEnable;
    public WeakReference<UIBody> mWeakHostUI;

    public LynxAccessibilityHelper getLynxAccessibilityHelper() {
        return this.mHelper;
    }

    public void onDestroy() {
        LynxAccessibilityStateHelper lynxAccessibilityStateHelper = this.mStateHelper;
        if (lynxAccessibilityStateHelper != null) {
            lynxAccessibilityStateHelper.removeAllListeners();
        }
    }

    private boolean enableNodeProvider() {
        if (!this.mConfigEnableNewAccessibility && !this.mConfigEnableA11y && this.mNodeProvider != null) {
            return true;
        }
        return false;
    }

    private UIBody getUIBody() {
        WeakReference<UIBody> weakReference = this.mWeakHostUI;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public boolean enableDelegate() {
        if (this.mConfigEnableNewAccessibility && !this.mConfigEnableA11y && this.mDelegate != null) {
            return true;
        }
        return false;
    }

    public boolean enableHelper() {
        if (!this.mConfigEnableNewAccessibility && this.mConfigEnableA11y && this.mHelper != null) {
            return true;
        }
        return false;
    }

    public boolean isSystemAccessibilityEnable() {
        if (this.mAccessibilityManager != null && this.mAccessibilityEnable && this.mTouchExplorationEnable) {
            return true;
        }
        return false;
    }

    public void onLayoutFinish() {
        flushA11yMutationEvents();
        if (enableHelper()) {
            this.mHelper.applyAccessibilityElements();
        }
    }

    public boolean shouldCreateNoFlattenUI() {
        if (enableHelper() && isSystemAccessibilityEnable()) {
            return true;
        }
        return false;
    }

    public boolean shouldHandleA11yMutation() {
        if (this.mConfigEnableA11yIDMutationObserver && isSystemAccessibilityEnable()) {
            if (enableDelegate() || enableHelper()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public void flushA11yMutationEvents() {
        if (this.mMutationHelper != null && shouldHandleA11yMutation() && getUIBody() != null && getUIBody().getLynxContext() != null) {
            this.mMutationHelper.flushA11yMutationEvents(getUIBody().getLynxContext());
        }
    }

    private void createAccessibilityDelegateForLynxViewIfNeeded() {
        UIBody uIBody;
        if (isSystemAccessibilityEnable() && (uIBody = getUIBody()) != null && uIBody.getBodyView() != null) {
            if (!this.mConfigEnableA11y && !this.mConfigEnableNewAccessibility) {
                createDefaultA11yDelegate(uIBody);
                if (enableNodeProvider()) {
                    this.mNodeProvider.setConfigEnableAccessibilityElement(this.mConfigEnableAccessibilityElement);
                    this.mNodeProvider.setConfigEnableOverlapForAccessibilityElement(this.mConfigEnableOverlap);
                    return;
                }
                return;
            }
            if (this.mMutationHelper == null) {
                this.mMutationHelper = new LynxAccessibilityMutationHelper();
            }
            if (this.mConfigEnableA11y) {
                initHelperIfNeeded(uIBody, uIBody.getBodyView());
            } else {
                if (!this.mConfigEnableNewAccessibility) {
                    return;
                }
                initDelegateIfNeeded(uIBody);
            }
        }
    }

    public void addAccessibilityElementsA11yUI(LynxBaseUI lynxBaseUI) {
        if (lynxBaseUI != null && enableHelper()) {
            this.mHelper.addAccessibilityElementsA11yUI(lynxBaseUI);
        }
    }

    public void addAccessibilityElementsUI(LynxBaseUI lynxBaseUI) {
        if (lynxBaseUI != null && enableHelper()) {
            this.mHelper.addAccessibilityElementsUI(lynxBaseUI);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.accessibility.LynxAccessibilityStateHelper.OnStateListener
    public void onAccessibilityEnable(boolean z) {
        this.mAccessibilityEnable = z;
        if (this.mIsEmbeddedModeOn) {
            createAccessibilityDelegateForLynxViewIfNeeded();
        }
    }

    @Override // com.lynx.tasm.behavior.ui.accessibility.LynxAccessibilityStateHelper.OnStateListener
    public void onTouchExplorationEnable(boolean z) {
        this.mTouchExplorationEnable = z;
        if (this.mIsEmbeddedModeOn) {
            createAccessibilityDelegateForLynxViewIfNeeded();
        }
    }

    private void createDefaultA11yDelegate(UIBody uIBody) {
        if (this.mNodeProvider == null && uIBody != null) {
            this.mNodeProvider = new LynxAccessibilityNodeProvider(uIBody);
            UIBody.UIBodyView bodyView = uIBody.getBodyView();
            if (bodyView != null) {
                bodyView.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.lynx.tasm.behavior.ui.accessibility.LynxAccessibilityWrapper.1
                    @Override // android.view.View.AccessibilityDelegate
                    public AccessibilityNodeProvider getAccessibilityNodeProvider(View view) {
                        return LynxAccessibilityWrapper.this.mNodeProvider;
                    }
                });
            }
        }
    }

    private void initDelegateIfNeeded(UIBody uIBody) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init LynxAccessibilityDelegate with ");
        sb.append(this.mConfigEnableNewAccessibility);
        sb.append(", ");
        sb.append(this.mConfigEnableA11y);
        LLog.i("LynxAccessibilityWrapper", StringBuilderCache.release(sb));
        if (this.mDelegate == null) {
            this.mDelegate = new LynxAccessibilityDelegate(uIBody);
        }
        this.mDelegate.setConfigEnableAccessibilityElement(this.mConfigEnableAccessibilityElement);
        ViewCompat.setAccessibilityDelegate(uIBody.getBodyView(), this.mDelegate);
    }

    public LynxAccessibilityWrapper(UIBody uIBody) {
        if (uIBody != null && uIBody.getBodyView() != null) {
            this.mWeakHostUI = new WeakReference<>(uIBody);
            LynxContext lynxContext = uIBody.getLynxContext();
            if (lynxContext != null) {
                this.mIsEmbeddedModeOn = lynxContext.isEmbeddedModeOn();
                this.mAccessibilityManager = (AccessibilityManager) uIBody.getLynxContext().getSystemService("accessibility");
            }
            if (this.mIsEmbeddedModeOn) {
                this.mStateHelper = new LynxAccessibilityStateHelper(this.mAccessibilityManager, this);
                return;
            } else {
                LLog.i("LynxAccessibilityWrapper", "Construct LynxAccessibilityNodeProvider and set default delegate.");
                createDefaultA11yDelegate(uIBody);
                return;
            }
        }
        LLog.e("LynxAccessibilityWrapper", "Construct LynxAccessibilityWrapper with null host");
    }

    public void onPageConfigDecoded(PageConfig pageConfig) {
        if (pageConfig == null) {
            return;
        }
        this.mConfigEnableNewAccessibility = pageConfig.getEnableNewAccessibility();
        this.mConfigEnableA11y = pageConfig.getEnableA11y();
        this.mConfigEnableAccessibilityElement = pageConfig.getEnableAccessibilityElement();
        this.mConfigEnableOverlap = pageConfig.getEnableOverlapForAccessibilityElement();
        this.mConfigEnableA11yIDMutationObserver = pageConfig.getEnableA11yIDMutationObserver();
        if (this.mIsEmbeddedModeOn) {
            createAccessibilityDelegateForLynxViewIfNeeded();
            return;
        }
        if (enableNodeProvider()) {
            this.mNodeProvider.setConfigEnableAccessibilityElement(this.mConfigEnableAccessibilityElement);
            this.mNodeProvider.setConfigEnableOverlapForAccessibilityElement(this.mConfigEnableOverlap);
            return;
        }
        UIBody uIBody = getUIBody();
        if (uIBody == null || uIBody.getBodyView() == null || this.mAccessibilityManager == null) {
            return;
        }
        if (this.mStateHelper == null) {
            this.mStateHelper = new LynxAccessibilityStateHelper(this.mAccessibilityManager, this);
        }
        if (this.mMutationHelper == null) {
            this.mMutationHelper = new LynxAccessibilityMutationHelper();
        }
        if (this.mConfigEnableA11y) {
            initHelperIfNeeded(uIBody, uIBody.getBodyView());
        } else {
            if (!this.mConfigEnableNewAccessibility) {
                return;
            }
            initDelegateIfNeeded(uIBody);
        }
    }

    public void insertA11yMutationEvent(int i, LynxBaseUI lynxBaseUI) {
        if (this.mMutationHelper != null && shouldHandleA11yMutation()) {
            this.mMutationHelper.insertA11yMutationEvent(i, lynxBaseUI);
        }
    }

    public void addOrRemoveUIFromExclusiveMap(LynxBaseUI lynxBaseUI, boolean z) {
        if (!enableHelper()) {
            return;
        }
        if (z) {
            this.mHelper.addUIToExclusiveMap(lynxBaseUI);
        } else {
            this.mHelper.removeUIFromExclusiveMap(lynxBaseUI);
        }
    }

    private void initHelperIfNeeded(UIBody uIBody, View view) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init LynxAccessibilityHelper with ");
        sb.append(this.mConfigEnableNewAccessibility);
        sb.append(", ");
        sb.append(this.mConfigEnableA11y);
        LLog.i("LynxAccessibilityWrapper", StringBuilderCache.release(sb));
        if (this.mHelper == null) {
            this.mHelper = new LynxAccessibilityHelper(uIBody);
        }
        this.mHelper.setConfigEnableAccessibilityElement(this.mConfigEnableAccessibilityElement);
        ViewCompat.setImportantForAccessibility(view, 2);
        ViewCompat.setAccessibilityDelegate(view, null);
    }

    public void handleMutationStyleUpdate(LynxBaseUI lynxBaseUI, StylesDiffMap stylesDiffMap) {
        if (this.mMutationHelper != null && shouldHandleA11yMutation() && lynxBaseUI != null && stylesDiffMap != null) {
            ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = stylesDiffMap.mBackingMap.keySetIterator();
            while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
                this.mMutationHelper.insertA11yMutationEvent(4, lynxBaseUI, readableMapKeySetIteratorKeySetIterator.nextKey());
            }
        }
    }

    public void onAccessibilityFocused(int i, LynxBaseUI lynxBaseUI) {
        if (lynxBaseUI != null && lynxBaseUI.getLynxContext() != null) {
            JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
            javaOnlyMap.put("element-id", Integer.valueOf(lynxBaseUI.getSign()));
            javaOnlyMap.put("a11y-id", lynxBaseUI.getAccessibilityId());
            JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
            javaOnlyArray.pushMap(javaOnlyMap);
            lynxBaseUI.getLynxContext().sendGlobalEvent("activeElement", javaOnlyArray);
        }
    }

    public boolean onHoverEvent(UIBody.UIBodyView uIBodyView, MotionEvent motionEvent) {
        if (uIBodyView != null) {
            if (!enableNodeProvider() || !this.mNodeProvider.onHover(uIBodyView, motionEvent)) {
                if (enableDelegate() && this.mDelegate.dispatchHoverEvent(motionEvent)) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public void registerMutationStyleInner(ReadableMap readableMap, JavaOnlyMap javaOnlyMap) {
        if (this.mMutationHelper == null || (!enableDelegate() && !enableHelper())) {
            javaOnlyMap.putString("msg", "Fail: init accessibility mutation env error");
            return;
        }
        ReadableArray array = readableMap.getArray("mutation_styles", null);
        if (array == null) {
            javaOnlyMap.putString("msg", "Fail: params error with keymutation_styles");
        } else {
            this.mMutationHelper.registerMutationStyle(array);
            javaOnlyMap.putString("msg", "Success: finish register");
        }
    }

    public void fetchAccessibilityTargets(LynxBaseUI lynxBaseUI, Callback callback) {
        if (lynxBaseUI != null) {
            if (!enableDelegate() && !enableHelper()) {
                callback.invoke(1, "fetch accessibility targets fail!");
                return;
            }
            JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
            fetchAccessibilityTargetsInternal(lynxBaseUI, false, javaOnlyArray);
            callback.invoke(0, javaOnlyArray);
            return;
        }
        callback.invoke(1, "No accessibility element found!");
    }

    public void innerText(LynxBaseUI lynxBaseUI, Callback callback) {
        if (lynxBaseUI != null) {
            if (!enableDelegate() && !enableHelper()) {
                callback.invoke(1, "fetch accessibility inner text fail!");
                return;
            }
            JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
            fetchAccessibilityTargetsInternal(lynxBaseUI, true, javaOnlyArray);
            callback.invoke(0, javaOnlyArray);
            return;
        }
        callback.invoke(1, "No accessibility element found!");
    }

    public void requestAccessibilityFocus(LynxBaseUI lynxBaseUI, Callback callback) {
        if (!isSystemAccessibilityEnable()) {
            callback.invoke(1, "System accessibility is disable!");
            return;
        }
        if (lynxBaseUI == null) {
            callback.invoke(1, "Focus node is null!");
            return;
        }
        if ((enableHelper() && this.mHelper.requestAccessibilityFocus(lynxBaseUI)) || (enableDelegate() && this.mDelegate.requestAccessibilityFocus(lynxBaseUI))) {
            callback.invoke(0, "Accessibility element on focused");
        } else {
            callback.invoke(1, "Request accessibility focus fail!");
        }
    }

    private void fetchAccessibilityTargetsInternal(LynxBaseUI lynxBaseUI, boolean z, JavaOnlyArray javaOnlyArray) {
        if (lynxBaseUI != null && javaOnlyArray != null) {
            if (!z) {
                JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
                javaOnlyMap.putInt("element-id", lynxBaseUI.getSign());
                javaOnlyMap.putString("a11y-id", lynxBaseUI.getAccessibilityId());
                javaOnlyArray.add(javaOnlyMap);
            } else {
                String string = "";
                if (lynxBaseUI instanceof UIText) {
                    CharSequence originText = ((UIText) lynxBaseUI).getOriginText();
                    if (originText != null) {
                        string = originText.toString();
                    }
                    javaOnlyArray.pushString(string);
                } else if (lynxBaseUI instanceof FlattenUIText) {
                    CharSequence originText2 = ((FlattenUIText) lynxBaseUI).getOriginText();
                    if (originText2 != null) {
                        string = originText2.toString();
                    }
                    javaOnlyArray.pushString(string);
                }
            }
            for (int i = 0; i < lynxBaseUI.getChildren().size(); i++) {
                fetchAccessibilityTargetsInternal(lynxBaseUI.getChildren().get(i), z, javaOnlyArray);
            }
        }
    }
}
