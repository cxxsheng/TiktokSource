package com.ss.android.ugc.aweme.bottomsheet.dialogfragment;

import X.AbstractC2281471EBq;
import X.C1ED0;
import X.C2272711Dqk;
import Y.ATListenerS257S0000000_49;
import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.app.AppCompatDialog;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.bottomsheet.behavior.AdBottomSheetBehavior;
import com.ss.android.ugc.aweme.bottomsheet.dialogfragment.AdBottomSheetDialog;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;

/* loaded from: classes46.dex */
public class AdBottomSheetDialog extends AppCompatDialog {
    public C1ED0 mBehavior;
    public AbstractC2281471EBq mBottomSheetCallback;
    public boolean mCancelable;
    public boolean mCanceledOnTouchOutside;
    public boolean mCanceledOnTouchOutsideSet;

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onStart() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_bottomsheet_dialogfragment_AdBottomSheetDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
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

    public AdBottomSheetDialog(Context context) {
        this(context, 0);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_bottomsheet_dialogfragment_AdBottomSheetDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(AppCompatDialog appCompatDialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(appCompatDialog);
        }
        super.onStart();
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
            C1ED0 c1ed0 = this.mBehavior;
            if (c1ed0 != null) {
                c1ed0.setHideable(z);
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
    public void setContentView(View view) {
        super.setContentView(wrapInBottomSheet(0, view, null));
    }

    public AdBottomSheetDialog(Context context, int i) {
        super(context, getThemeResId(context, i));
        this.mCancelable = true;
        this.mCanceledOnTouchOutside = true;
        this.mBottomSheetCallback = new AbstractC2281471EBq() { // from class: X.1ECP
            @Override // X.AbstractC2281471EBq
            public final void LIZ(View view, float f) {
            }

            @Override // X.AbstractC2281471EBq
            public final void LIZIZ(View view, int i2) {
                if (i2 == 5) {
                    this.LIZ.cancel();
                }
            }
        };
        supportRequestWindowFeature(1);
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

    /* JADX WARN: Multi-variable type inference failed */
    public void changeBehavior(C1ED0 c1ed0, View view) {
        if (!(c1ed0 instanceof CoordinatorLayout.Behavior) || !(view.getLayoutParams() instanceof CoordinatorLayout.LayoutParams)) {
            return;
        }
        ((CoordinatorLayout.LayoutParams) view.getLayoutParams()).setBehavior((CoordinatorLayout.Behavior) c1ed0);
        C1ED0.L3.getClass();
        C1ED0 c1ed0LIZ = C2272711Dqk.LIZ(view);
        this.mBehavior = c1ed0LIZ;
        c1ed0LIZ.LIZ(this.mBottomSheetCallback);
        this.mBehavior.setHideable(this.mCancelable);
        this.mBehavior.setState(5);
    }

    public AdBottomSheetDialog(Context context, boolean z, DialogInterface.OnCancelListener onCancelListener) {
        super(context, z, onCancelListener);
        this.mCancelable = true;
        this.mCanceledOnTouchOutside = true;
        this.mBottomSheetCallback = new AbstractC2281471EBq() { // from class: X.1ECP
            @Override // X.AbstractC2281471EBq
            public final void LIZ(View view, float f) {
            }

            @Override // X.AbstractC2281471EBq
            public final void LIZIZ(View view, int i2) {
                if (i2 == 5) {
                    this.LIZ.cancel();
                }
            }
        };
        supportRequestWindowFeature(1);
        this.mCancelable = z;
    }

    private View wrapInBottomSheet(int i, View view, ViewGroup.LayoutParams layoutParams) throws Throwable {
        View viewInflate = View.inflate(getContext(), com.ss.android.ugc.aweme.R.layout.__res_0x7f0d01aa, null);
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, com.ss.android.ugc.aweme.R.id.d2u);
        if (i != 0 && view == null) {
            view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(getLayoutInflater(), i, viewGroup, false);
        }
        ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, com.ss.android.ugc.aweme.R.id.ehu);
        changeBehavior(new AdBottomSheetBehavior(), viewGroup2);
        if (layoutParams == null) {
            viewGroup2.addView(view);
        } else {
            viewGroup2.addView(view, layoutParams);
        }
        ViewCompat.setAccessibilityDelegate(viewGroup2, new AccessibilityDelegateCompat() { // from class: X.184i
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
                    AdBottomSheetDialog adBottomSheetDialog = this.a;
                    if (adBottomSheetDialog.mCancelable) {
                        adBottomSheetDialog.cancel();
                        return true;
                    }
                }
                return super.performAccessibilityAction(view2, i2, bundle);
            }
        });
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewGroup2, new ATListenerS257S0000000_49(1));
        return viewInflate;
    }
}
