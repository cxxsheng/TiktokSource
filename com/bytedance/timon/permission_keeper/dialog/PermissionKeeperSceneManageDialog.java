package com.bytedance.timon.permission_keeper.dialog;

import X.C0WDT;
import X.C0WGF;
import X.C0WGI;
import X.C0WGJ;
import X.C1261570ipE;
import X.C818860VxZ;
import android.app.Dialog;
import android.widget.Switch;
import com.bytedance.timon.permission_keeper.activity.TimonPermissionManagerActivity;
import com.bytedance.timon.permission_keeper.fragment.PermissionManagerListFragment;
import com.bytedance.timon.permission_keeper.manager.PermissionKeeperManager;
import com.bytedance.timon.permission_keeper.timon_system.PermissionVerifySystem;
import com.bytedance.timon.permission_keeper.utils.PermissionEventReporter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes14.dex */
public final class PermissionKeeperSceneManageDialog extends Dialog {
    public final TimonPermissionManagerActivity activity;
    public final C0WDT adapter;
    public final PermissionManagerListFragment fragment;
    public final String[] permission;
    public final int position;
    public final String scene;
    public final String sceneId;
    public int status;

    public void com_bytedance_timon_permission_keeper_dialog_PermissionKeeperSceneManageDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_timon_permission_keeper_dialog_PermissionKeeperSceneManageDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_timon_permission_keeper_dialog_PermissionKeeperSceneManageDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_timon_permission_keeper_dialog_PermissionKeeperSceneManageDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_timon_permission_keeper_dialog_PermissionKeeperSceneManageDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_timon_permission_keeper_dialog_PermissionKeeperSceneManageDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_timon_permission_keeper_dialog_PermissionKeeperSceneManageDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public static void INVOKESPECIAL_com_bytedance_timon_permission_keeper_dialog_PermissionKeeperSceneManageDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_timon_permission_keeper_dialog_PermissionKeeperSceneManageDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(PermissionKeeperSceneManageDialog permissionKeeperSceneManageDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(permissionKeeperSceneManageDialog, false);
        }
        permissionKeeperSceneManageDialog.com_bytedance_timon_permission_keeper_dialog_PermissionKeeperSceneManageDialog__hide$___twin___();
    }

    public static void com_bytedance_timon_permission_keeper_dialog_PermissionKeeperSceneManageDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(PermissionKeeperSceneManageDialog permissionKeeperSceneManageDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(permissionKeeperSceneManageDialog, true);
        }
        permissionKeeperSceneManageDialog.com_bytedance_timon_permission_keeper_dialog_PermissionKeeperSceneManageDialog__onStart$___twin___();
    }

    public static void com_bytedance_timon_permission_keeper_dialog_PermissionKeeperSceneManageDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(PermissionKeeperSceneManageDialog permissionKeeperSceneManageDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(permissionKeeperSceneManageDialog, false);
        }
        permissionKeeperSceneManageDialog.com_bytedance_timon_permission_keeper_dialog_PermissionKeeperSceneManageDialog__onStop$___twin___();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01b2  */
    @Override // android.app.Dialog
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onCreate(android.os.Bundle r5) {
        /*
            Method dump skipped, instructions count: 520
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.timon.permission_keeper.dialog.PermissionKeeperSceneManageDialog.onCreate(android.os.Bundle):void");
    }

    public final void doToggleCheck(String str, String str2, boolean z) {
        int i;
        if (z) {
            i = 0;
        } else {
            i = -1;
        }
        PermissionKeeperManager.LJ(str, str2, z, true);
        this.fragment.refresh();
        PermissionKeeperManager.LIZLLL(i, "ScenePermissionManagerDialog", str, str2);
        this.status = i;
    }

    public final void checkChange(boolean z, String str, Switch r10) {
        PermissionEventReporter.LIZIZ("toggle", str, this.sceneId, z);
        if (z) {
            String str2 = C0WGJ.LIZ;
            if (this.activity.checkSelfPermission(str) != 0) {
                TimonPermissionManagerActivity timonPermissionManagerActivity = this.activity;
                C0WGF c0wgf = new C0WGF(this, str, r10);
                timonPermissionManagerActivity.getClass();
                PermissionVerifySystem.Companion.LIZ();
                String[] strArr = {str};
                Iterator<T> it = C0WGI.LJ.iterator();
                while (it.hasNext()) {
                    List list = (List) it.next();
                    if (list.contains(str)) {
                        Object[] array = list.toArray(new String[0]);
                        if (array != null) {
                            strArr = (String[]) array;
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                        }
                    }
                }
                C0WGJ.LIZIZ(timonPermissionManagerActivity, strArr, 2);
                timonPermissionManagerActivity.a = c0wgf;
                return;
            }
            doToggleCheck(this.sceneId, str, true);
            return;
        }
        doToggleCheck(this.sceneId, str, false);
    }

    public PermissionKeeperSceneManageDialog(TimonPermissionManagerActivity timonPermissionManagerActivity, int i, String str, String str2, String[] strArr, C0WDT c0wdt, int i2, PermissionManagerListFragment permissionManagerListFragment) {
        super(timonPermissionManagerActivity, R.style.__res_0x7f12058b);
        this.activity = timonPermissionManagerActivity;
        this.status = i;
        this.scene = str;
        this.sceneId = str2;
        this.permission = strArr;
        this.adapter = c0wdt;
        this.position = i2;
        this.fragment = permissionManagerListFragment;
    }
}
