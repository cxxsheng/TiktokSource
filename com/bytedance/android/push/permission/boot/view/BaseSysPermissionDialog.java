package com.bytedance.android.push.permission.boot.view;

import X.C0WH5;
import X.C1261570ipE;
import X.C818860VxZ;
import android.app.Dialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;

/* loaded from: classes14.dex */
public class BaseSysPermissionDialog extends Dialog {
    public final String TAG;
    public boolean activeDismissed;
    public final C0WH5 config;

    public void com_bytedance_android_push_permission_boot_view_BaseSysPermissionDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_push_permission_boot_view_BaseSysPermissionDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_push_permission_boot_view_BaseSysPermissionDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_push_permission_boot_view_BaseSysPermissionDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_push_permission_boot_view_BaseSysPermissionDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_push_permission_boot_view_BaseSysPermissionDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_push_permission_boot_view_BaseSysPermissionDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final boolean getActiveDismissed() {
        return this.activeDismissed;
    }

    public final C0WH5 getConfig() {
        return this.config;
    }

    public final String getTAG() {
        return this.TAG;
    }

    public final void setActiveDismissed(boolean z) {
        this.activeDismissed = z;
    }

    public BaseSysPermissionDialog(C0WH5 c0wh5) {
        super(c0wh5.LIZ, R.style.__res_0x7f120b2a);
        this.config = c0wh5;
        this.TAG = "BaseSysPermissionDialog";
    }

    public static void INVOKESPECIAL_com_bytedance_android_push_permission_boot_view_BaseSysPermissionDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_push_permission_boot_view_BaseSysPermissionDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(BaseSysPermissionDialog baseSysPermissionDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(baseSysPermissionDialog, false);
        }
        baseSysPermissionDialog.com_bytedance_android_push_permission_boot_view_BaseSysPermissionDialog__hide$___twin___();
    }

    public static void com_bytedance_android_push_permission_boot_view_BaseSysPermissionDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(BaseSysPermissionDialog baseSysPermissionDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(baseSysPermissionDialog, true);
        }
        baseSysPermissionDialog.com_bytedance_android_push_permission_boot_view_BaseSysPermissionDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_push_permission_boot_view_BaseSysPermissionDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(BaseSysPermissionDialog baseSysPermissionDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(baseSysPermissionDialog, false);
        }
        baseSysPermissionDialog.com_bytedance_android_push_permission_boot_view_BaseSysPermissionDialog__onStop$___twin___();
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x018f  */
    @Override // android.app.Dialog
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onCreate(android.os.Bundle r12) {
        /*
            Method dump skipped, instructions count: 479
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.push.permission.boot.view.BaseSysPermissionDialog.onCreate(android.os.Bundle):void");
    }
}
