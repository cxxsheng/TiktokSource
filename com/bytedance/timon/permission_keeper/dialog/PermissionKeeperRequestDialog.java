package com.bytedance.timon.permission_keeper.dialog;

import X.C06R4;
import X.C1261570ipE;
import X.C818860VxZ;
import android.app.Dialog;
import android.content.Context;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;

/* loaded from: classes14.dex */
public final class PermissionKeeperRequestDialog extends Dialog {
    public final String hint;
    public final C06R4 listener;
    public final String[] permission;
    public final String scene;

    public void com_bytedance_timon_permission_keeper_dialog_PermissionKeeperRequestDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_timon_permission_keeper_dialog_PermissionKeeperRequestDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_timon_permission_keeper_dialog_PermissionKeeperRequestDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_timon_permission_keeper_dialog_PermissionKeeperRequestDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_timon_permission_keeper_dialog_PermissionKeeperRequestDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_timon_permission_keeper_dialog_PermissionKeeperRequestDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_timon_permission_keeper_dialog_PermissionKeeperRequestDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        super.onBackPressed();
        this.listener.onDenied();
        dismiss();
    }

    public static void INVOKESPECIAL_com_bytedance_timon_permission_keeper_dialog_PermissionKeeperRequestDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_timon_permission_keeper_dialog_PermissionKeeperRequestDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(PermissionKeeperRequestDialog permissionKeeperRequestDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(permissionKeeperRequestDialog, false);
        }
        permissionKeeperRequestDialog.com_bytedance_timon_permission_keeper_dialog_PermissionKeeperRequestDialog__hide$___twin___();
    }

    public static void com_bytedance_timon_permission_keeper_dialog_PermissionKeeperRequestDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(PermissionKeeperRequestDialog permissionKeeperRequestDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(permissionKeeperRequestDialog, true);
        }
        permissionKeeperRequestDialog.com_bytedance_timon_permission_keeper_dialog_PermissionKeeperRequestDialog__onStart$___twin___();
    }

    public static void com_bytedance_timon_permission_keeper_dialog_PermissionKeeperRequestDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(PermissionKeeperRequestDialog permissionKeeperRequestDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(permissionKeeperRequestDialog, false);
        }
        permissionKeeperRequestDialog.com_bytedance_timon_permission_keeper_dialog_PermissionKeeperRequestDialog__onStop$___twin___();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0199  */
    @Override // android.app.Dialog
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onCreate(android.os.Bundle r5) {
        /*
            Method dump skipped, instructions count: 494
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.timon.permission_keeper.dialog.PermissionKeeperRequestDialog.onCreate(android.os.Bundle):void");
    }

    public PermissionKeeperRequestDialog(Context context, String str, String[] strArr, String str2, C06R4 c06r4) {
        super(context, R.style.__res_0x7f12058b);
        this.scene = str;
        this.permission = strArr;
        this.hint = str2;
        this.listener = c06r4;
    }
}
