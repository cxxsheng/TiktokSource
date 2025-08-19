package com.ss.android.ugc.aweme.base.widget.dialog.abs;

import X.AbstractDialogInterfaceC826640WOd;
import X.C1261570ipE;
import X.C818860VxZ;
import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;

/* loaded from: classes14.dex */
public abstract class BaseDialog extends AbstractDialogInterfaceC826640WOd {
    public CustomBackPressedDialog d;
    public View e;
    public FrameLayout f;

    @Override // X.AbstractDialogInterfaceC826640WOd
    public void LIZ() {
    }

    public class CustomBackPressedDialog extends Dialog {
        public void com_ss_android_ugc_aweme_base_widget_dialog_abs_BaseDialog$CustomBackPressedDialog__hide$___twin___() {
            super.hide();
        }

        public void com_ss_android_ugc_aweme_base_widget_dialog_abs_BaseDialog$CustomBackPressedDialog__onStart$___twin___() {
            INVOKESPECIAL_com_ss_android_ugc_aweme_base_widget_dialog_abs_BaseDialog$CustomBackPressedDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        }

        public void com_ss_android_ugc_aweme_base_widget_dialog_abs_BaseDialog$CustomBackPressedDialog__onStop$___twin___() {
            super.onStop();
        }

        @Override // android.app.Dialog
        public void hide() {
            com_ss_android_ugc_aweme_base_widget_dialog_abs_BaseDialog$CustomBackPressedDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
        }

        @Override // android.app.Dialog
        public void onStart() {
            com_ss_android_ugc_aweme_base_widget_dialog_abs_BaseDialog$CustomBackPressedDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
        }

        @Override // android.app.Dialog
        public void onStop() {
            com_ss_android_ugc_aweme_base_widget_dialog_abs_BaseDialog$CustomBackPressedDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
        }

        public void dismissManually() {
            super.dismiss();
        }

        @Override // android.app.Dialog, android.content.DialogInterface
        public void dismiss() {
            BaseDialog.this.dismiss();
        }

        @Override // android.app.Dialog
        public void onBackPressed() {
            BaseDialog baseDialog = BaseDialog.this;
            if (baseDialog.b) {
                baseDialog.dismiss();
            }
        }

        public static void INVOKESPECIAL_com_ss_android_ugc_aweme_base_widget_dialog_abs_BaseDialog$CustomBackPressedDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
            if (EnableUIActionAddFeMsgSetting.enable) {
                UIActionUtil.INSTANCE.callStartDialog(dialog);
            }
            super.onStart();
        }

        public static void com_ss_android_ugc_aweme_base_widget_dialog_abs_BaseDialog$CustomBackPressedDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(CustomBackPressedDialog customBackPressedDialog) {
            if (C1261570ipE.LIZIZ()) {
                C818860VxZ.LIZ.LIZ(customBackPressedDialog, false);
            }
            customBackPressedDialog.com_ss_android_ugc_aweme_base_widget_dialog_abs_BaseDialog$CustomBackPressedDialog__hide$___twin___();
        }

        public static void com_ss_android_ugc_aweme_base_widget_dialog_abs_BaseDialog$CustomBackPressedDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(CustomBackPressedDialog customBackPressedDialog) {
            if (C1261570ipE.LIZIZ()) {
                C818860VxZ.LIZ.LIZ(customBackPressedDialog, true);
            }
            customBackPressedDialog.com_ss_android_ugc_aweme_base_widget_dialog_abs_BaseDialog$CustomBackPressedDialog__onStart$___twin___();
        }

        public static void com_ss_android_ugc_aweme_base_widget_dialog_abs_BaseDialog$CustomBackPressedDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(CustomBackPressedDialog customBackPressedDialog) {
            if (C1261570ipE.LIZIZ()) {
                C818860VxZ.LIZ.LIZ(customBackPressedDialog, false);
            }
            customBackPressedDialog.com_ss_android_ugc_aweme_base_widget_dialog_abs_BaseDialog$CustomBackPressedDialog__onStop$___twin___();
        }

        public CustomBackPressedDialog(Context context) {
            super(context);
        }

        public CustomBackPressedDialog(Context context, int i) {
            super(context, i);
        }

        public CustomBackPressedDialog(Context context, boolean z, DialogInterface.OnCancelListener onCancelListener) {
            super(context, z, onCancelListener);
        }
    }

    public final FrameLayout LJFF() {
        CustomBackPressedDialog customBackPressedDialog = this.d;
        if (this.f == null && customBackPressedDialog != null) {
            this.f = (FrameLayout) customBackPressedDialog.findViewById(R.id.content);
        }
        return this.f;
    }

    public BaseDialog(Activity activity) {
        super(activity);
        LJII(Integer.valueOf(com.ss.android.ugc.aweme.R.style.__res_0x7f120149).intValue(), activity);
    }

    public void LJI(Activity activity, FrameLayout frameLayout) {
        View viewLIZJ = LIZJ(activity, frameLayout);
        this.e = viewLIZJ;
        frameLayout.addView(viewLIZJ);
    }

    public void LJII(int i, Activity activity) {
        CustomBackPressedDialog customBackPressedDialog = new CustomBackPressedDialog(activity, i);
        this.d = customBackPressedDialog;
        LJI(activity, (FrameLayout) customBackPressedDialog.findViewById(R.id.content));
        Window window = this.d.getWindow();
        LIZLLL();
        window.setGravity(17);
        this.b = false;
        CustomBackPressedDialog customBackPressedDialog2 = this.d;
        if (customBackPressedDialog2 != null) {
            customBackPressedDialog2.setCancelable(false);
        }
        CustomBackPressedDialog customBackPressedDialog3 = this.d;
        if (customBackPressedDialog3 != null) {
            customBackPressedDialog3.setCanceledOnTouchOutside(false);
            this.c = false;
        }
    }
}
