package com.ss.android.ugc.aweme.im.sdk.chat.widget.dialog;

import X.C1261570ipE;
import X.C818860VxZ;
import android.app.Dialog;
import android.content.Context;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;

/* loaded from: classes23.dex */
public final class ImBottomPhoneClickDialog extends Dialog {
    public void com_ss_android_ugc_aweme_im_sdk_chat_widget_dialog_ImBottomPhoneClickDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_im_sdk_chat_widget_dialog_ImBottomPhoneClickDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_im_sdk_chat_widget_dialog_ImBottomPhoneClickDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_im_sdk_chat_widget_dialog_ImBottomPhoneClickDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_im_sdk_chat_widget_dialog_ImBottomPhoneClickDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_im_sdk_chat_widget_dialog_ImBottomPhoneClickDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_im_sdk_chat_widget_dialog_ImBottomPhoneClickDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_sdk_chat_widget_dialog_ImBottomPhoneClickDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_im_sdk_chat_widget_dialog_ImBottomPhoneClickDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(ImBottomPhoneClickDialog imBottomPhoneClickDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(imBottomPhoneClickDialog, false);
        }
        imBottomPhoneClickDialog.com_ss_android_ugc_aweme_im_sdk_chat_widget_dialog_ImBottomPhoneClickDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_im_sdk_chat_widget_dialog_ImBottomPhoneClickDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(ImBottomPhoneClickDialog imBottomPhoneClickDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(imBottomPhoneClickDialog, true);
        }
        imBottomPhoneClickDialog.com_ss_android_ugc_aweme_im_sdk_chat_widget_dialog_ImBottomPhoneClickDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_im_sdk_chat_widget_dialog_ImBottomPhoneClickDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(ImBottomPhoneClickDialog imBottomPhoneClickDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(imBottomPhoneClickDialog, false);
        }
        imBottomPhoneClickDialog.com_ss_android_ugc_aweme_im_sdk_chat_widget_dialog_ImBottomPhoneClickDialog__onStop$___twin___();
    }

    public ImBottomPhoneClickDialog(Context context, int i) {
        super(context, i);
    }
}
