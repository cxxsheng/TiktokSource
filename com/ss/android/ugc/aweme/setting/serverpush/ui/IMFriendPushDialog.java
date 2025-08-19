package com.ss.android.ugc.aweme.setting.serverpush.ui;

import X.C13332053n;
import X.C13333053o;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.widget.setting.checkable.DmtSettingSwitch;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class IMFriendPushDialog extends BottomSheetDialogFragment {
    public static final C13333053o Companion = new Object() { // from class: X.053o
    };
    public final Function1<Integer, Unit> callback;
    public final boolean friendOnlySwitch;
    public BottomSheetBehavior<View> mBottomSheetBehavior;
    public boolean mCallCancel;
    public boolean mIsViewValid;
    public final boolean notiSwitch;

    public final Function1<Integer, Unit> getCallback() {
        return this.callback;
    }

    public final boolean getFriendOnlySwitch() {
        return this.friendOnlySwitch;
    }

    public final boolean getMIsViewValid() {
        return this.mIsViewValid;
    }

    public final boolean getNotiSwitch() {
        return this.notiSwitch;
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        BottomSheetBehavior<View> bottomSheetBehavior = getBottomSheetBehavior();
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setState(4);
        }
        try {
            super.dismiss();
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ser6.ui.imf5", "dis", "java/lang/IllegalStateException", ProfileManager.VERSION);
            super.dismissAllowingStateLoss();
        }
    }

    public final BottomSheetBehavior<View> getBottomSheetBehavior() {
        Object parent;
        ViewGroup.LayoutParams layoutParams;
        Object behavior;
        CoordinatorLayout.LayoutParams layoutParams2;
        View view;
        BottomSheetBehavior<View> bottomSheetBehavior = this.mBottomSheetBehavior;
        if (bottomSheetBehavior != null) {
            return bottomSheetBehavior;
        }
        View view2 = getView();
        BottomSheetBehavior<View> bottomSheetBehavior2 = null;
        if (view2 != null) {
            parent = view2.getParent();
        } else {
            parent = null;
        }
        if ((parent instanceof View) && (view = (View) parent) != null) {
            layoutParams = view.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof CoordinatorLayout.LayoutParams) && (layoutParams2 = (CoordinatorLayout.LayoutParams) layoutParams) != null) {
            behavior = layoutParams2.getBehavior();
        } else {
            behavior = null;
        }
        if (behavior instanceof BottomSheetBehavior) {
            bottomSheetBehavior2 = (BottomSheetBehavior) behavior;
        }
        this.mBottomSheetBehavior = bottomSheetBehavior2;
        return bottomSheetBehavior2;
    }

    public final void onDialogShow() {
        Object parent;
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view2;
        View view3 = getView();
        Object parent2 = null;
        if (view3 != null) {
            parent = view3.getParent();
        } else {
            parent = null;
        }
        if ((parent instanceof View) && (view2 = (View) parent) != null) {
            parent2 = view2.getParent();
        }
        if ((parent2 instanceof View) && (view = (View) parent2) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v9__res_0x7f0a9185)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 3760));
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        Window window;
        if (!this.mCallCancel) {
            try {
                Dialog dialog = getDialog();
                if (dialog != null && (window = dialog.getWindow()) != null) {
                    window.setWindowAnimations(0);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ser6.ui.imf5", "osto", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        super.onStop();
    }

    public final void setMIsViewValid(boolean z) {
        this.mIsViewValid = z;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        this.mCallCancel = true;
        super.onCancel(dialog);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120ab6);
    }

    private final void setTransparentStatusBar(Window window) {
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 201326592);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            window.setStatusBarColor(0);
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setCancelable(false);
        dialogOnCreateDialog.setCanceledOnTouchOutside(false);
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.053m
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.a.onDialogShow();
            }
        });
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.053l
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                if (keyEvent.getKeyCode() == 4) {
                    if (keyEvent.getAction() == 1) {
                        this.a.dismiss();
                    }
                    return true;
                }
                return false;
            }
        });
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setLayout(-1, -2);
            window.setGravity(80);
            window.setSoftInputMode(16);
        }
        setTransparentStatusBar(dialogOnCreateDialog.getWindow());
        return dialogOnCreateDialog;
    }

    private final void initView(View view) {
        String strLIZIZ;
        C13332053n c13332053nLJIIJJI = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getExperimentService().LJIIJJI();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.close), new ACListenerS40S0100000_2(this, 3758));
        DmtSettingSwitch switchRight = ((CommonItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yoe)).getSwitchRight();
        if (switchRight != null) {
            switchRight.setTrackTintList(view.getContext().getResources().getColorStateList(R.color.__res_0x7f0607ee));
        }
        ((CommonItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yoe)).setChecked(this.friendOnlySwitch);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yoe), new ACListenerS16S0200000_2(this, view, 1012));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mcq), new ACListenerS40S0100000_2(this, 3759));
        if (c13332053nLJIIJJI != null) {
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title)).setText(c13332053nLJIIJJI.LIZJ());
            ((CommonItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yoe)).setLeftText(c13332053nLJIIJJI.LIZ());
            CommonItemView commonItemView = (CommonItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mcq);
            if (!this.notiSwitch) {
                strLIZIZ = "开启推送通知";
            } else {
                strLIZIZ = c13332053nLJIIJJI.LIZIZ();
            }
            commonItemView.setLeftText(strLIZIZ);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public IMFriendPushDialog(boolean z, boolean z2, Function1<? super Integer, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.notiSwitch = z;
        this.friendOnlySwitch = z2;
        this.callback = callback;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d32a6, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        initView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
