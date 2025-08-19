package com.ss.android.ugc.aweme.base.opensourcemodified.android.support.design.widget;

import X.AbstractC1228950hyc;
import Y.ACListenerS40S0100000_2;
import Y.ATListenerS247S0000000_2;
import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatDialog;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.design.widget.ViewPagerBottomSheetDialog;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import java.util.ArrayList;

/* loaded from: classes23.dex */
public class ViewPagerBottomSheetDialog extends AppCompatDialog {
    public ViewPagerBottomSheetBehavior<FrameLayout> mBehavior;
    public AbstractC1228950hyc mBottomSheetCallback;
    public boolean mCancelable;
    public boolean mCanceledOnTouchOutside;
    public boolean mCanceledOnTouchOutsideSet;

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onStart() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_base_opensourcemodified_android_support_design_widget_ViewPagerBottomSheetDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        ViewPagerBottomSheetBehavior<FrameLayout> viewPagerBottomSheetBehavior = this.mBehavior;
        if (viewPagerBottomSheetBehavior != null) {
            viewPagerBottomSheetBehavior.setState(4);
        }
    }

    public boolean shouldWindowCloseOnTouchOutside() {
        if (!this.mCanceledOnTouchOutsideSet) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(new int[]{R.attr.windowCloseOnTouchOutside});
            this.mCanceledOnTouchOutside = typedArrayObtainStyledAttributes.getBoolean(0, true);
            typedArrayObtainStyledAttributes.recycle();
            this.mCanceledOnTouchOutsideSet = true;
        }
        return this.mCanceledOnTouchOutside;
    }

    public ViewPagerBottomSheetDialog(Context context) {
        this(context, 0);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_base_opensourcemodified_android_support_design_widget_ViewPagerBottomSheetDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(AppCompatDialog appCompatDialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(appCompatDialog);
        }
        super.onStart();
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void setContentView(View view) {
        super.setContentView(wrapInBottomSheet(0, view, null));
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 67108864);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            window.setLayout(-1, -1);
        }
    }

    @Override // android.app.Dialog
    public void setCancelable(boolean z) {
        super.setCancelable(z);
        if (this.mCancelable != z) {
            this.mCancelable = z;
            ViewPagerBottomSheetBehavior<FrameLayout> viewPagerBottomSheetBehavior = this.mBehavior;
            if (viewPagerBottomSheetBehavior != null) {
                viewPagerBottomSheetBehavior.setHideable(z);
            }
        }
    }

    @Override // android.app.Dialog
    public void setCanceledOnTouchOutside(boolean z) {
        super.setCanceledOnTouchOutside(z);
        if (z && !this.mCancelable) {
            this.mCancelable = true;
        }
        this.mCanceledOnTouchOutside = z;
        this.mCanceledOnTouchOutsideSet = true;
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void setContentView(int i) {
        super.setContentView(wrapInBottomSheet(i, null, null));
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

    public ViewPagerBottomSheetDialog(Context context, int i) {
        super(context, getThemeResId(context, i));
        this.mCancelable = true;
        this.mCanceledOnTouchOutside = true;
        this.mBottomSheetCallback = new AbstractC1228950hyc() { // from class: X.05AH
            @Override // X.AbstractC1228950hyc
            public final void LIZ(View view, float f) {
            }

            @Override // X.AbstractC1228950hyc
            public final void LIZIZ(View view, int i2) {
                if (i2 == 5) {
                    this.a.cancel();
                }
            }
        };
        supportRequestWindowFeature(1);
    }

    public ViewPagerBottomSheetDialog(Context context, boolean z, DialogInterface.OnCancelListener onCancelListener) {
        super(context, z, onCancelListener);
        this.mCancelable = true;
        this.mCanceledOnTouchOutside = true;
        this.mBottomSheetCallback = new AbstractC1228950hyc() { // from class: X.05AH
            @Override // X.AbstractC1228950hyc
            public final void LIZ(View view, float f) {
            }

            @Override // X.AbstractC1228950hyc
            public final void LIZIZ(View view, int i2) {
                if (i2 == 5) {
                    this.a.cancel();
                }
            }
        };
        supportRequestWindowFeature(1);
        this.mCancelable = z;
    }

    private View wrapInBottomSheet(int i, View view, ViewGroup.LayoutParams layoutParams) throws Throwable {
        View viewInflate = View.inflate(getContext(), com.ss.android.ugc.aweme.R.layout.__res_0x7f0d44f9, null);
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, com.ss.android.ugc.aweme.R.id.d2u);
        if (i != 0 && view == null) {
            view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(getLayoutInflater(), i, viewGroup, false);
        }
        ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, com.ss.android.ugc.aweme.R.id.ehu);
        ViewPagerBottomSheetBehavior<FrameLayout> viewPagerBottomSheetBehaviorFrom = ViewPagerBottomSheetBehavior.from(viewGroup2);
        this.mBehavior = viewPagerBottomSheetBehaviorFrom;
        AbstractC1228950hyc abstractC1228950hyc = this.mBottomSheetCallback;
        ((ArrayList) viewPagerBottomSheetBehaviorFrom.q).clear();
        viewPagerBottomSheetBehaviorFrom.LJFF(abstractC1228950hyc);
        this.mBehavior.setHideable(this.mCancelable);
        if (layoutParams == null) {
            viewGroup2.addView(view);
        } else {
            viewGroup2.addView(view, layoutParams);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, com.ss.android.ugc.aweme.R.id.v9__res_0x7f0a9185), new ACListenerS40S0100000_2(this, 1478));
        ViewCompat.setAccessibilityDelegate(viewGroup2, new AccessibilityDelegateCompat() { // from class: X.059s
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View view2, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                super.onInitializeAccessibilityNodeInfo(view2, accessibilityNodeInfoCompat);
                if (this.a.mCancelable) {
                    accessibilityNodeInfoCompat.addAction(1048576);
                    accessibilityNodeInfoCompat.setDismissable(true);
                } else {
                    accessibilityNodeInfoCompat.setDismissable(false);
                }
            }

            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final boolean performAccessibilityAction(View view2, int i2, Bundle bundle) {
                if (i2 == 1048576) {
                    ViewPagerBottomSheetDialog viewPagerBottomSheetDialog = this.a;
                    if (viewPagerBottomSheetDialog.mCancelable) {
                        viewPagerBottomSheetDialog.cancel();
                        return true;
                    }
                }
                return super.performAccessibilityAction(view2, i2, bundle);
            }
        });
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewGroup2, new ATListenerS247S0000000_2(2));
        return viewInflate;
    }
}
