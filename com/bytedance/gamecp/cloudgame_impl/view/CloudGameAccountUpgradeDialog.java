package com.bytedance.gamecp.cloudgame_impl.view;

import X.C1261570ipE;
import X.C818860VxZ;
import X.InterfaceC1370205Ht;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class CloudGameAccountUpgradeDialog extends Dialog {
    public InterfaceC1370205Ht action;

    public void com_bytedance_gamecp_cloudgame_impl_view_CloudGameAccountUpgradeDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_gamecp_cloudgame_impl_view_CloudGameAccountUpgradeDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_gamecp_cloudgame_impl_view_CloudGameAccountUpgradeDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_gamecp_cloudgame_impl_view_CloudGameAccountUpgradeDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_gamecp_cloudgame_impl_view_CloudGameAccountUpgradeDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_gamecp_cloudgame_impl_view_CloudGameAccountUpgradeDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_gamecp_cloudgame_impl_view_CloudGameAccountUpgradeDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final InterfaceC1370205Ht getAction() {
        return this.action;
    }

    public final void setAction(InterfaceC1370205Ht interfaceC1370205Ht) {
        this.action = interfaceC1370205Ht;
    }

    public static void INVOKESPECIAL_com_bytedance_gamecp_cloudgame_impl_view_CloudGameAccountUpgradeDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_gamecp_cloudgame_impl_view_CloudGameAccountUpgradeDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(CloudGameAccountUpgradeDialog cloudGameAccountUpgradeDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(cloudGameAccountUpgradeDialog, false);
        }
        cloudGameAccountUpgradeDialog.com_bytedance_gamecp_cloudgame_impl_view_CloudGameAccountUpgradeDialog__hide$___twin___();
    }

    public static void com_bytedance_gamecp_cloudgame_impl_view_CloudGameAccountUpgradeDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(CloudGameAccountUpgradeDialog cloudGameAccountUpgradeDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(cloudGameAccountUpgradeDialog, true);
        }
        cloudGameAccountUpgradeDialog.com_bytedance_gamecp_cloudgame_impl_view_CloudGameAccountUpgradeDialog__onStart$___twin___();
    }

    public static void com_bytedance_gamecp_cloudgame_impl_view_CloudGameAccountUpgradeDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(CloudGameAccountUpgradeDialog cloudGameAccountUpgradeDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(cloudGameAccountUpgradeDialog, false);
        }
        cloudGameAccountUpgradeDialog.com_bytedance_gamecp_cloudgame_impl_view_CloudGameAccountUpgradeDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d136a);
        setCancelable(false);
        setCanceledOnTouchOutside(false);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        View viewFindViewById = findViewById(R.id._1lk_res_0x7f0ab391);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 1071));
        }
        View viewFindViewById2 = findViewById(R.id._1ll_res_0x7f0ab392);
        if (viewFindViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS40S0100000_2(this, 1072));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloudGameAccountUpgradeDialog(Context context, InterfaceC1370205Ht interfaceC1370205Ht) {
        super(context, R.style.__res_0x7f120808);
        Intrinsics.checkNotNullParameter(context, "context");
        this.action = interfaceC1370205Ht;
    }
}
