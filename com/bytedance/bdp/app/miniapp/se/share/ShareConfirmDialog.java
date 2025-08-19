package com.bytedance.bdp.app.miniapp.se.share;

import X.C1261570ipE;
import X.C818860VxZ;
import X.InterfaceC1799000wo3;
import Y.ACListenerS72S0100000_35;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.Window;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.util.DensityUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class ShareConfirmDialog extends Dialog {
    public final InterfaceC1799000wo3 shareConfirmListener;

    public void com_bytedance_bdp_app_miniapp_se_share_ShareConfirmDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_bdp_app_miniapp_se_share_ShareConfirmDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_bdp_app_miniapp_se_share_ShareConfirmDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_bdp_app_miniapp_se_share_ShareConfirmDialog__onStop$___twin___() {
        super.onStop();
    }

    public final InterfaceC1799000wo3 getShareConfirmListener() {
        return null;
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_bdp_app_miniapp_se_share_ShareConfirmDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_bdp_app_miniapp_se_share_ShareConfirmDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_bdp_app_miniapp_se_share_ShareConfirmDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    private final void reSizeDialog() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        Window window = getWindow();
        if (window == null) {
            return;
        }
        window.setBackgroundDrawable(null);
        WindowManager.LayoutParams attributes = window.getAttributes();
        ResUtils.getResources().getConfiguration();
        attributes.width = DensityUtil.dip2px(context, 280.0f);
        attributes.height = -2;
        attributes.gravity = 17;
        window.setAttributes(attributes);
    }

    public static void INVOKESPECIAL_com_bytedance_bdp_app_miniapp_se_share_ShareConfirmDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_bdp_app_miniapp_se_share_ShareConfirmDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(ShareConfirmDialog shareConfirmDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(shareConfirmDialog, false);
        }
        shareConfirmDialog.com_bytedance_bdp_app_miniapp_se_share_ShareConfirmDialog__hide$___twin___();
    }

    public static void com_bytedance_bdp_app_miniapp_se_share_ShareConfirmDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(ShareConfirmDialog shareConfirmDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(shareConfirmDialog, true);
        }
        shareConfirmDialog.com_bytedance_bdp_app_miniapp_se_share_ShareConfirmDialog__onStart$___twin___();
    }

    public static void com_bytedance_bdp_app_miniapp_se_share_ShareConfirmDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(ShareConfirmDialog shareConfirmDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(shareConfirmDialog, false);
        }
        shareConfirmDialog.com_bytedance_bdp_app_miniapp_se_share_ShareConfirmDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d251a);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.nqb), new ACListenerS72S0100000_35(this, 10));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.nqa), new ACListenerS72S0100000_35(this, 11));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.nlh), new ACListenerS72S0100000_35(this, 12));
        reSizeDialog();
        setCancelable(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareConfirmDialog(Context context, InterfaceC1799000wo3 shareConfirmListener) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(shareConfirmListener, "shareConfirmListener");
    }
}
