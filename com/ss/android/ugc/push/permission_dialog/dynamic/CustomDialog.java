package com.ss.android.ugc.push.permission_dialog.dynamic;

import X.C050C;
import X.C1261570ipE;
import X.C818860VxZ;
import android.app.Dialog;
import android.content.Context;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class CustomDialog extends Dialog {
    public final C050C cancelDialogListener;

    public void com_ss_android_ugc_push_permission_dialog_dynamic_CustomDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_push_permission_dialog_dynamic_CustomDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_push_permission_dialog_dynamic_CustomDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_push_permission_dialog_dynamic_CustomDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_push_permission_dialog_dynamic_CustomDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_push_permission_dialog_dynamic_CustomDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_push_permission_dialog_dynamic_CustomDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final C050C getCancelDialogListener() {
        return this.cancelDialogListener;
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        super.onBackPressed();
        this.cancelDialogListener.onBackPressed();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_push_permission_dialog_dynamic_CustomDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_push_permission_dialog_dynamic_CustomDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(CustomDialog customDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(customDialog, false);
        }
        customDialog.com_ss_android_ugc_push_permission_dialog_dynamic_CustomDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_push_permission_dialog_dynamic_CustomDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(CustomDialog customDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(customDialog, true);
        }
        customDialog.com_ss_android_ugc_push_permission_dialog_dynamic_CustomDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_push_permission_dialog_dynamic_CustomDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(CustomDialog customDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(customDialog, false);
        }
        customDialog.com_ss_android_ugc_push_permission_dialog_dynamic_CustomDialog__onStop$___twin___();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomDialog(C050C cancelDialogListener, Context context, int i) {
        super(context, i);
        Intrinsics.checkNotNullParameter(cancelDialogListener, "cancelDialogListener");
        Intrinsics.checkNotNullParameter(context, "context");
        this.cancelDialogListener = cancelDialogListener;
    }
}
