package com.lynx.tasm.behavior.ui.accessibility;

import android.view.accessibility.AccessibilityManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.base.LLog;
import java.lang.ref.WeakReference;

/* loaded from: classes44.dex */
public class LynxAccessibilityStateHelper {
    public AccessibilityManager mAccessibilityManager;
    public LynxAccessibilityStateChangeListener mLynxAccessibilityStateChangeListener;
    public LynxTouchExplorationStateChangeListener mLynxTouchExplorationStateChangeListener;

    public interface OnStateListener {
        void onAccessibilityEnable(boolean z);

        void onTouchExplorationEnable(boolean z);
    }

    public void removeAllListeners() {
        AccessibilityManager accessibilityManager = this.mAccessibilityManager;
        if (accessibilityManager != null) {
            LynxAccessibilityStateChangeListener lynxAccessibilityStateChangeListener = this.mLynxAccessibilityStateChangeListener;
            if (lynxAccessibilityStateChangeListener != null) {
                accessibilityManager.removeAccessibilityStateChangeListener(lynxAccessibilityStateChangeListener);
            }
            LynxTouchExplorationStateChangeListener lynxTouchExplorationStateChangeListener = this.mLynxTouchExplorationStateChangeListener;
            if (lynxTouchExplorationStateChangeListener != null) {
                this.mAccessibilityManager.removeTouchExplorationStateChangeListener(lynxTouchExplorationStateChangeListener);
            }
        }
    }

    public static class LynxAccessibilityStateChangeListener implements AccessibilityManager.AccessibilityStateChangeListener {
        public WeakReference<OnStateListener> mStateListenerRef;

        public LynxAccessibilityStateChangeListener(OnStateListener onStateListener) {
            this.mStateListenerRef = new WeakReference<>(onStateListener);
        }

        @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
        public void onAccessibilityStateChanged(boolean z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onAccessibilityStateChanged: ");
            sb.append(z);
            LLog.i("LynxAccessibilityStateHelper", StringBuilderCache.release(sb));
            WeakReference<OnStateListener> weakReference = this.mStateListenerRef;
            if (weakReference != null && weakReference.get() != null) {
                this.mStateListenerRef.get().onAccessibilityEnable(z);
            }
        }
    }

    public static class LynxTouchExplorationStateChangeListener implements AccessibilityManager.TouchExplorationStateChangeListener {
        public WeakReference<OnStateListener> mStateListenerRef;

        public LynxTouchExplorationStateChangeListener(OnStateListener onStateListener) {
            this.mStateListenerRef = new WeakReference<>(onStateListener);
        }

        @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
        public void onTouchExplorationStateChanged(boolean z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onTouchExplorationStateChanged: ");
            sb.append(z);
            LLog.i("LynxAccessibilityStateHelper", StringBuilderCache.release(sb));
            WeakReference<OnStateListener> weakReference = this.mStateListenerRef;
            if (weakReference != null && weakReference.get() != null) {
                this.mStateListenerRef.get().onTouchExplorationEnable(z);
            }
        }
    }

    public LynxAccessibilityStateHelper(AccessibilityManager accessibilityManager, OnStateListener onStateListener) {
        if (accessibilityManager != null && onStateListener != null) {
            this.mAccessibilityManager = accessibilityManager;
            boolean zIsEnabled = accessibilityManager.isEnabled();
            boolean zIsTouchExplorationEnabled = this.mAccessibilityManager.isTouchExplorationEnabled();
            onStateListener.onAccessibilityEnable(zIsEnabled);
            onStateListener.onTouchExplorationEnable(zIsTouchExplorationEnabled);
            LynxAccessibilityStateChangeListener lynxAccessibilityStateChangeListener = new LynxAccessibilityStateChangeListener(onStateListener);
            this.mLynxAccessibilityStateChangeListener = lynxAccessibilityStateChangeListener;
            this.mAccessibilityManager.addAccessibilityStateChangeListener(lynxAccessibilityStateChangeListener);
            LynxTouchExplorationStateChangeListener lynxTouchExplorationStateChangeListener = new LynxTouchExplorationStateChangeListener(onStateListener);
            this.mLynxTouchExplorationStateChangeListener = lynxTouchExplorationStateChangeListener;
            this.mAccessibilityManager.addTouchExplorationStateChangeListener(lynxTouchExplorationStateChangeListener);
        }
    }
}
