package com.bytedance.kmp.touch_infra.commonsubscibe.platform.landscape.base;

import Y.ACListenerS57S0100000_20;
import Y.ATListenerS252S0000000_20;
import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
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
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public class SideSheetDialog extends AppCompatDialog {
    public static final int $stable = 8;
    public boolean canceledOnTouchOutside;
    public boolean canceledOnTouchOutsideSet;
    public FrameLayout container;
    public CoordinatorLayout coordinator;
    public boolean mCancelable;
    public FrameLayout sideSheet;

    public static final boolean wrapInSideSheet$lambda$1(View view, MotionEvent motionEvent) {
        return true;
    }

    public final FrameLayout getContainer() {
        return this.container;
    }

    public final boolean getMCancelable() {
        return this.mCancelable;
    }

    public final FrameLayout getSideSheet() {
        if (this.sideSheet == null) {
            ensureContainerAndBehavior();
        }
        return this.sideSheet;
    }

    public final boolean shouldWindowCloseOnTouchOutside() {
        if (!this.canceledOnTouchOutsideSet) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(new int[]{R.attr.windowCloseOnTouchOutside});
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            this.canceledOnTouchOutside = typedArrayObtainStyledAttributes.getBoolean(0, true);
            typedArrayObtainStyledAttributes.recycle();
            this.canceledOnTouchOutsideSet = true;
        }
        return this.canceledOnTouchOutside;
    }

    private final FrameLayout ensureContainerAndBehavior() {
        FrameLayout frameLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        CoordinatorLayout coordinatorLayout;
        KeyEvent.Callback callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (this.container == null) {
            FrameLayout frameLayout2 = null;
            View viewInflate = View.inflate(getContext(), com.ss.android.ugc.aweme.R.layout.__res_0x7f0d3500, null);
            if (viewInflate instanceof FrameLayout) {
                frameLayout = (FrameLayout) viewInflate;
            } else {
                frameLayout = null;
            }
            this.container = frameLayout;
            if (frameLayout != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, com.ss.android.ugc.aweme.R.id.d2u);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof CoordinatorLayout) {
                coordinatorLayout = (CoordinatorLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            } else {
                coordinatorLayout = null;
            }
            this.coordinator = coordinatorLayout;
            FrameLayout frameLayout3 = this.container;
            if (frameLayout3 != null) {
                callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout3, com.ss.android.ugc.aweme.R.id.yay);
            } else {
                callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            if (callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof FrameLayout) {
                frameLayout2 = (FrameLayout) callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            }
            this.sideSheet = frameLayout2;
            if (Build.VERSION.SDK_INT >= 28 && frameLayout2 != null) {
                frameLayout2.setAccessibilityPaneTitle("");
            }
        }
        return this.container;
    }

    public final void setContainer(FrameLayout frameLayout) {
        this.container = frameLayout;
    }

    public final void setMCancelable(boolean z) {
        this.mCancelable = z;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SideSheetDialog(Context context) {
        this(context, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.app.Dialog
    public void setCancelable(boolean z) {
        super.setCancelable(z);
        if (this.mCancelable != z) {
            this.mCancelable = z;
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void setContentView(int i) throws Throwable {
        View viewWrapInSideSheet = wrapInSideSheet(i, null, null);
        Intrinsics.checkNotNull(viewWrapInSideSheet);
        super.setContentView(viewWrapInSideSheet);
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
        if (z && !this.mCancelable) {
            this.mCancelable = true;
        }
        this.canceledOnTouchOutside = z;
        this.canceledOnTouchOutsideSet = true;
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void setContentView(View view) throws Throwable {
        Intrinsics.checkNotNullParameter(view, "view");
        View viewWrapInSideSheet = wrapInSideSheet(0, view, null);
        Intrinsics.checkNotNull(viewWrapInSideSheet);
        super.setContentView(viewWrapInSideSheet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SideSheetDialog(Context context, int i) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mCancelable = true;
        this.canceledOnTouchOutside = true;
        supportRequestWindowFeature(1);
    }

    public static final void wrapInSideSheet$lambda$0(SideSheetDialog sideSheetDialog, View view) {
        if (sideSheetDialog.mCancelable && sideSheetDialog.isShowing() && sideSheetDialog.shouldWindowCloseOnTouchOutside()) {
            sideSheetDialog.cancel();
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) throws Throwable {
        Intrinsics.checkNotNullParameter(view, "view");
        View viewWrapInSideSheet = wrapInSideSheet(0, view, layoutParams);
        Intrinsics.checkNotNull(viewWrapInSideSheet);
        super.setContentView(viewWrapInSideSheet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SideSheetDialog(Context context, boolean z, DialogInterface.OnCancelListener onCancelListener) {
        super(context, z, onCancelListener);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mCancelable = true;
        this.canceledOnTouchOutside = true;
        supportRequestWindowFeature(1);
        this.mCancelable = z;
    }

    private final View wrapInSideSheet(int i, View view, ViewGroup.LayoutParams layoutParams) throws Throwable {
        KeyEvent.Callback callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ensureContainerAndBehavior();
        FrameLayout frameLayout = this.container;
        ViewGroup viewGroup = null;
        if (frameLayout != null) {
            callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, com.ss.android.ugc.aweme.R.id.d2u);
        } else {
            callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        if (callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof CoordinatorLayout) {
            viewGroup = (ViewGroup) callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        }
        if (i != 0 && view == null) {
            view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(getLayoutInflater(), i, viewGroup, false);
        }
        FrameLayout frameLayout2 = this.sideSheet;
        if (frameLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout2);
        }
        if (layoutParams == null) {
            FrameLayout frameLayout3 = this.sideSheet;
            if (frameLayout3 != null) {
                frameLayout3.addView(view);
            }
        } else {
            FrameLayout frameLayout4 = this.sideSheet;
            if (frameLayout4 != null) {
                frameLayout4.addView(view, layoutParams);
            }
        }
        if (viewGroup != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, com.ss.android.ugc.aweme.R.id.v9__res_0x7f0a9185);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS57S0100000_20(this, 204));
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, com.ss.android.ugc.aweme.R.id.v9__res_0x7f0a9185);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: X.0WaC
                    @Override // android.view.View.AccessibilityDelegate
                    public void onPopulateAccessibilityEvent(View host, AccessibilityEvent event) {
                        int i2;
                        Intrinsics.checkNotNullParameter(host, "host");
                        Intrinsics.checkNotNullParameter(event, "event");
                        super.onPopulateAccessibilityEvent(host, event);
                        int i3 = Build.VERSION.SDK_INT;
                        if (i3 >= 24) {
                            if (this.LIZ.getMCancelable()) {
                                i2 = 1;
                            } else {
                                i2 = 2;
                            }
                            host.setImportantForAccessibility(i2);
                            if (i3 >= 28) {
                                host.setScreenReaderFocusable(this.LIZ.getMCancelable());
                            }
                        }
                        host.setContentDescription("关闭");
                        ViewCompat.setAccessibilityDelegate(host, new AccessibilityDelegateCompat() { // from class: X.1CW5
                            @Override // androidx.core.view.AccessibilityDelegateCompat
                            public final void onInitializeAccessibilityNodeInfo(View host2, AccessibilityNodeInfoCompat info) {
                                Intrinsics.checkNotNullParameter(host2, "host");
                                Intrinsics.checkNotNullParameter(info, "info");
                                super.onInitializeAccessibilityNodeInfo(host2, info);
                                info.addAction(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(16, "关闭面板"));
                            }
                        });
                    }
                });
            }
        }
        FrameLayout frameLayout5 = this.sideSheet;
        Intrinsics.checkNotNull(frameLayout5);
        ViewCompat.setAccessibilityDelegate(frameLayout5, new AccessibilityDelegateCompat() { // from class: X.0Wdl
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                if (this.a.getMCancelable()) {
                    info.addAction(1048576);
                    info.setDismissable(true);
                } else {
                    info.setDismissable(false);
                }
            }

            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final boolean performAccessibilityAction(View host, int i2, Bundle bundle) {
                Intrinsics.checkNotNullParameter(host, "host");
                if (i2 == 1048576 && this.a.getMCancelable()) {
                    this.a.cancel();
                    return true;
                }
                return super.performAccessibilityAction(host, i2, bundle);
            }
        });
        FrameLayout frameLayout6 = this.sideSheet;
        Intrinsics.checkNotNull(frameLayout6);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(frameLayout6, new ATListenerS252S0000000_20(6));
        return this.container;
    }
}
