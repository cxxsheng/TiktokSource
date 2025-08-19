package com.bytedance.dux.panel;

import X.C1EDE;
import Y.ACListenerS40S0100000_2;
import Y.ATListenerS257S0000000_49;
import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.accessibility.AccessibilityEvent;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatDialog;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.bytedance.dux.common.DuxConfig;
import com.bytedance.dux.common.PadAdaptScene;
import com.bytedance.dux.panel.BottomSheetDialog;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes46.dex */
public class BottomSheetDialog extends AppCompatDialog {
    public boolean adaptFoldBlackEnable;
    public BottomSheetBehavior<FrameLayout> behavior;
    public FrameLayout bottomSheet;
    public C1EDE bottomSheetCallback;
    public final List<C1EDE> callbacks;
    public boolean cancelable;
    public boolean canceledOnTouchOutside;
    public boolean canceledOnTouchOutsideSet;
    public FrameLayout container;
    public CoordinatorLayout coordinator;
    public boolean dismissWithAnimation;
    public boolean is69Expandable;

    public boolean isPadCompatEnabled() {
        return false;
    }

    public boolean getDismissWithAnimation() {
        return this.dismissWithAnimation;
    }

    public boolean getIs69Expandable() {
        return this.is69Expandable;
    }

    public void clearBottomSheetCallback() {
        this.callbacks.clear();
    }

    public BottomSheetBehavior<FrameLayout> getBehavior() {
        if (this.behavior == null) {
            ensureContainerAndBehavior();
        }
        return this.behavior;
    }

    public FrameLayout getBottomSheet() {
        if (this.bottomSheet == null) {
            ensureContainerAndBehavior();
        }
        return this.bottomSheet;
    }

    public void removeDefaultCallback() {
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.behavior;
        bottomSheetBehavior.A.remove(this.bottomSheetCallback);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        BottomSheetBehavior<FrameLayout> behavior = getBehavior();
        if (this.dismissWithAnimation && behavior.o != 5) {
            behavior.setState(5);
        } else {
            super.cancel();
        }
    }

    public boolean isFoldBreakPointAdapt() {
        if (DuxConfig.LIZLLL == 1) {
            if (DuxConfig.LIZIZ(PadAdaptScene.PANEL) && !this.adaptFoldBlackEnable) {
                return true;
            }
            return false;
        }
        return DuxConfig.LIZIZ(PadAdaptScene.PANEL);
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onStart() {
        INVOKESPECIAL_com_bytedance_dux_panel_BottomSheetDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.behavior;
        if (bottomSheetBehavior != null && bottomSheetBehavior.o == 5) {
            if (this.is69Expandable) {
                bottomSheetBehavior.setState(4);
            } else {
                bottomSheetBehavior.setState(3);
            }
        }
    }

    public boolean shouldWindowCloseOnTouchOutside() {
        if (!this.canceledOnTouchOutsideSet) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(new int[]{R.attr.windowCloseOnTouchOutside});
            this.canceledOnTouchOutside = typedArrayObtainStyledAttributes.getBoolean(0, true);
            typedArrayObtainStyledAttributes.recycle();
            this.canceledOnTouchOutsideSet = true;
        }
        return this.canceledOnTouchOutside;
    }

    private FrameLayout ensureContainerAndBehavior() {
        int i;
        if (this.container == null) {
            Context context = getContext();
            if (isFoldBreakPointAdapt()) {
                i = com.ss.android.ugc.aweme.R.layout.__res_0x7f0d0beb;
            } else if (isPadCompatEnabled()) {
                i = com.ss.android.ugc.aweme.R.layout.__res_0x7f0d0be9;
            } else {
                i = com.ss.android.ugc.aweme.R.layout.__res_0x7f0d0be8;
            }
            FrameLayout frameLayout = (FrameLayout) View.inflate(context, i, null);
            this.container = frameLayout;
            this.coordinator = (CoordinatorLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, com.ss.android.ugc.aweme.R.id.d2u);
            FrameLayout frameLayout2 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.container, com.ss.android.ugc.aweme.R.id.ehu);
            this.bottomSheet = frameLayout2;
            if (Build.VERSION.SDK_INT >= 28) {
                frameLayout2.setAccessibilityPaneTitle("");
            }
            BottomSheetBehavior<FrameLayout> bottomSheetBehaviorLJI = BottomSheetBehavior.LJI(this.bottomSheet);
            this.behavior = bottomSheetBehaviorLJI;
            C1EDE c1ede = this.bottomSheetCallback;
            bottomSheetBehaviorLJI.A.clear();
            if (c1ede != null) {
                bottomSheetBehaviorLJI.A.add(c1ede);
            }
            this.behavior.l = this.cancelable;
        }
        return this.container;
    }

    public void setAdaptFoldBlackEnable(boolean z) {
        this.adaptFoldBlackEnable = z;
    }

    public void setDismissWithAnimation(boolean z) {
        this.dismissWithAnimation = z;
    }

    public void setIs69Expandable(boolean z) {
        this.is69Expandable = z;
    }

    public BottomSheetDialog(Context context) {
        this(context, 0);
    }

    public void adaptPortraitRLSlide(boolean z) {
        getBehavior().K = z;
    }

    public void addBottomSheetCallback(C1EDE c1ede) {
        this.callbacks.add(c1ede);
    }

    public void removeBottomSheetCallback(C1EDE c1ede) {
        this.callbacks.remove(c1ede);
    }

    public void setBottomSheetCallback(C1EDE c1ede) {
        this.callbacks.add(c1ede);
    }

    public static void INVOKESPECIAL_com_bytedance_dux_panel_BottomSheetDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(AppCompatDialog appCompatDialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(appCompatDialog);
        }
        super.onStart();
    }

    @Override // android.app.Dialog
    public void setCancelable(boolean z) {
        super.setCancelable(z);
        if (this.cancelable != z) {
            this.cancelable = z;
            BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.behavior;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.l = z;
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void setContentView(int i) {
        super.setContentView(wrapInBottomSheet(i, null, null));
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setStatusBarColor(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            window.setLayout(-1, -1);
        }
    }

    @Override // android.app.Dialog
    public void setCanceledOnTouchOutside(boolean z) {
        super.setCanceledOnTouchOutside(z);
        if (z && !this.cancelable) {
            this.cancelable = true;
        }
        this.canceledOnTouchOutside = z;
        this.canceledOnTouchOutsideSet = true;
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void setContentView(View view) {
        super.setContentView(wrapInBottomSheet(0, view, null));
    }

    public static int getThemeResId(Context context, int i) {
        if (i == 0) {
            TypedValue typedValue = new TypedValue();
            if (context.getTheme().resolveAttribute(com.ss.android.ugc.aweme.R.attr.bottomSheetDialogTheme, typedValue, true)) {
                return typedValue.resourceId;
            }
            return com.ss.android.ugc.aweme.R.style.Theme_Design_Light_BottomSheetDialog;
        }
        return i;
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(wrapInBottomSheet(0, view, layoutParams));
    }

    public BottomSheetDialog(Context context, int i) {
        super(context, getThemeResId(context, i));
        this.cancelable = true;
        this.canceledOnTouchOutside = true;
        this.is69Expandable = false;
        this.adaptFoldBlackEnable = false;
        this.callbacks = new ArrayList();
        this.bottomSheetCallback = new C1EDE() { // from class: X.1EDJ
            @Override // X.C1EDE
            public final void LIZJ(View view, float f) {
                Iterator<C1EDE> it = this.a.callbacks.iterator();
                while (it.hasNext()) {
                    it.next().LIZJ(view, f);
                }
            }

            @Override // X.C1EDE
            public final void LIZLLL(View view, int i2) {
                Iterator<C1EDE> it = this.a.callbacks.iterator();
                while (it.hasNext()) {
                    it.next().LIZLLL(view, i2);
                }
                if (i2 == 5) {
                    this.a.cancel();
                }
            }
        };
        supportRequestWindowFeature(1);
    }

    public BottomSheetDialog(Context context, boolean z, DialogInterface.OnCancelListener onCancelListener) {
        super(context, z, onCancelListener);
        this.cancelable = true;
        this.canceledOnTouchOutside = true;
        this.callbacks = new ArrayList();
        this.bottomSheetCallback = new C1EDE() { // from class: X.1EDJ
            @Override // X.C1EDE
            public final void LIZJ(View view, float f) {
                Iterator<C1EDE> it = this.a.callbacks.iterator();
                while (it.hasNext()) {
                    it.next().LIZJ(view, f);
                }
            }

            @Override // X.C1EDE
            public final void LIZLLL(View view, int i2) {
                Iterator<C1EDE> it = this.a.callbacks.iterator();
                while (it.hasNext()) {
                    it.next().LIZLLL(view, i2);
                }
                if (i2 == 5) {
                    this.a.cancel();
                }
            }
        };
        supportRequestWindowFeature(1);
        this.cancelable = z;
    }

    private View wrapInBottomSheet(int i, View view, ViewGroup.LayoutParams layoutParams) throws Throwable {
        ensureContainerAndBehavior();
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.container, com.ss.android.ugc.aweme.R.id.d2u);
        if (i != 0 && view == null) {
            view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(getLayoutInflater(), i, viewGroup, false);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.bottomSheet);
        if (this.is69Expandable) {
            if (layoutParams == null) {
                layoutParams = new FrameLayout.LayoutParams(-1, -1);
            }
        } else {
            if (layoutParams == null) {
                this.bottomSheet.addView(view);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, com.ss.android.ugc.aweme.R.id.v9__res_0x7f0a9185), new ACListenerS40S0100000_2(this, 1047));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, com.ss.android.ugc.aweme.R.id.v9__res_0x7f0a9185).setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: X.05Gx
                @Override // android.view.View.AccessibilityDelegate
                public void onPopulateAccessibilityEvent(View view2, AccessibilityEvent accessibilityEvent) {
                    int i2;
                    super.onPopulateAccessibilityEvent(view2, accessibilityEvent);
                    int i3 = Build.VERSION.SDK_INT;
                    if (i3 >= 24) {
                        if (this.LIZ.cancelable) {
                            i2 = 1;
                        } else {
                            i2 = 2;
                        }
                        view2.setImportantForAccessibility(i2);
                        if (i3 >= 28) {
                            view2.setScreenReaderFocusable(this.LIZ.cancelable);
                        }
                    }
                    view2.setContentDescription("关闭");
                    ViewCompat.setAccessibilityDelegate(view2, new AccessibilityDelegateCompat() { // from class: X.1CW7
                        @Override // androidx.core.view.AccessibilityDelegateCompat
                        public final void onInitializeAccessibilityNodeInfo(View view3, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                            super.onInitializeAccessibilityNodeInfo(view3, accessibilityNodeInfoCompat);
                            accessibilityNodeInfoCompat.addAction(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(16, "关闭面板"));
                        }
                    });
                }
            });
            ViewCompat.setAccessibilityDelegate(this.bottomSheet, new AccessibilityDelegateCompat() { // from class: X.05Gw
                @Override // androidx.core.view.AccessibilityDelegateCompat
                public final void onInitializeAccessibilityNodeInfo(View view2, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                    super.onInitializeAccessibilityNodeInfo(view2, accessibilityNodeInfoCompat);
                    if (this.a.cancelable) {
                        accessibilityNodeInfoCompat.addAction(1048576);
                        accessibilityNodeInfoCompat.setDismissable(true);
                    } else {
                        accessibilityNodeInfoCompat.setDismissable(false);
                    }
                }

                @Override // androidx.core.view.AccessibilityDelegateCompat
                public final boolean performAccessibilityAction(View view2, int i2, Bundle bundle) {
                    if (i2 == 1048576) {
                        BottomSheetDialog bottomSheetDialog = this.a;
                        if (bottomSheetDialog.cancelable) {
                            bottomSheetDialog.cancel();
                            return true;
                        }
                    }
                    return super.performAccessibilityAction(view2, i2, bundle);
                }
            });
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.bottomSheet, new ATListenerS257S0000000_49(0));
            return this.container;
        }
        this.bottomSheet.addView(view, layoutParams);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, com.ss.android.ugc.aweme.R.id.v9__res_0x7f0a9185), new ACListenerS40S0100000_2(this, 1047));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, com.ss.android.ugc.aweme.R.id.v9__res_0x7f0a9185).setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: X.05Gx
            @Override // android.view.View.AccessibilityDelegate
            public void onPopulateAccessibilityEvent(View view2, AccessibilityEvent accessibilityEvent) {
                int i2;
                super.onPopulateAccessibilityEvent(view2, accessibilityEvent);
                int i3 = Build.VERSION.SDK_INT;
                if (i3 >= 24) {
                    if (this.LIZ.cancelable) {
                        i2 = 1;
                    } else {
                        i2 = 2;
                    }
                    view2.setImportantForAccessibility(i2);
                    if (i3 >= 28) {
                        view2.setScreenReaderFocusable(this.LIZ.cancelable);
                    }
                }
                view2.setContentDescription("关闭");
                ViewCompat.setAccessibilityDelegate(view2, new AccessibilityDelegateCompat() { // from class: X.1CW7
                    @Override // androidx.core.view.AccessibilityDelegateCompat
                    public final void onInitializeAccessibilityNodeInfo(View view3, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                        super.onInitializeAccessibilityNodeInfo(view3, accessibilityNodeInfoCompat);
                        accessibilityNodeInfoCompat.addAction(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(16, "关闭面板"));
                    }
                });
            }
        });
        ViewCompat.setAccessibilityDelegate(this.bottomSheet, new AccessibilityDelegateCompat() { // from class: X.05Gw
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View view2, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                super.onInitializeAccessibilityNodeInfo(view2, accessibilityNodeInfoCompat);
                if (this.a.cancelable) {
                    accessibilityNodeInfoCompat.addAction(1048576);
                    accessibilityNodeInfoCompat.setDismissable(true);
                } else {
                    accessibilityNodeInfoCompat.setDismissable(false);
                }
            }

            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final boolean performAccessibilityAction(View view2, int i2, Bundle bundle) {
                if (i2 == 1048576) {
                    BottomSheetDialog bottomSheetDialog = this.a;
                    if (bottomSheetDialog.cancelable) {
                        bottomSheetDialog.cancel();
                        return true;
                    }
                }
                return super.performAccessibilityAction(view2, i2, bundle);
            }
        });
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.bottomSheet, new ATListenerS257S0000000_49(0));
        return this.container;
    }
}
