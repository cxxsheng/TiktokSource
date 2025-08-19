package com.ss.android.ugc.aweme.im.sdk.widget;

import X.C1261570ipE;
import X.C818860VxZ;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class SendMsgProgressDialog extends Dialog {
    public void com_ss_android_ugc_aweme_im_sdk_widget_SendMsgProgressDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_im_sdk_widget_SendMsgProgressDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_im_sdk_widget_SendMsgProgressDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_im_sdk_widget_SendMsgProgressDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_im_sdk_widget_SendMsgProgressDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_im_sdk_widget_SendMsgProgressDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_im_sdk_widget_SendMsgProgressDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SendMsgProgressDialog(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_sdk_widget_SendMsgProgressDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_im_sdk_widget_SendMsgProgressDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(SendMsgProgressDialog sendMsgProgressDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(sendMsgProgressDialog, false);
        }
        sendMsgProgressDialog.com_ss_android_ugc_aweme_im_sdk_widget_SendMsgProgressDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_im_sdk_widget_SendMsgProgressDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(SendMsgProgressDialog sendMsgProgressDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(sendMsgProgressDialog, true);
        }
        sendMsgProgressDialog.com_ss_android_ugc_aweme_im_sdk_widget_SendMsgProgressDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_im_sdk_widget_SendMsgProgressDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(SendMsgProgressDialog sendMsgProgressDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(sendMsgProgressDialog, false);
        }
        sendMsgProgressDialog.com_ss_android_ugc_aweme_im_sdk_widget_SendMsgProgressDialog__onStop$___twin___();
    }

    public final void setProgress(float f) {
        ((CircleProgressView) findViewById(R.id.kf__res_0x7f0a4712)).setProgress(f);
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d17a9);
        setCancelable(false);
        setCanceledOnTouchOutside(false);
    }
}
