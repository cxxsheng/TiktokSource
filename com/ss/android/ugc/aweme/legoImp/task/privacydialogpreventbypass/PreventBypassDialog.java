package com.ss.android.ugc.aweme.legoImp.task.privacydialogpreventbypass;

import X.C1261570ipE;
import X.C818860VxZ;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class PreventBypassDialog extends Dialog {
    public void com_ss_android_ugc_aweme_legoImp_task_privacydialogpreventbypass_PreventBypassDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_legoImp_task_privacydialogpreventbypass_PreventBypassDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_legoImp_task_privacydialogpreventbypass_PreventBypassDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_legoImp_task_privacydialogpreventbypass_PreventBypassDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_legoImp_task_privacydialogpreventbypass_PreventBypassDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_legoImp_task_privacydialogpreventbypass_PreventBypassDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_legoImp_task_privacydialogpreventbypass_PreventBypassDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreventBypassDialog(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_legoImp_task_privacydialogpreventbypass_PreventBypassDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_legoImp_task_privacydialogpreventbypass_PreventBypassDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(PreventBypassDialog preventBypassDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(preventBypassDialog, false);
        }
        preventBypassDialog.com_ss_android_ugc_aweme_legoImp_task_privacydialogpreventbypass_PreventBypassDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_legoImp_task_privacydialogpreventbypass_PreventBypassDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(PreventBypassDialog preventBypassDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(preventBypassDialog, true);
        }
        preventBypassDialog.com_ss_android_ugc_aweme_legoImp_task_privacydialogpreventbypass_PreventBypassDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_legoImp_task_privacydialogpreventbypass_PreventBypassDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(PreventBypassDialog preventBypassDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(preventBypassDialog, false);
        }
        preventBypassDialog.com_ss_android_ugc_aweme_legoImp_task_privacydialogpreventbypass_PreventBypassDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d2094);
        DmtToast.makeNeutralToast(getContext(), R.string.__res_0x7f116ba1).show();
        setCancelable(false);
        setCanceledOnTouchOutside(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.ewv), new ACListenerS40S0100000_2(this, 3014));
    }
}
