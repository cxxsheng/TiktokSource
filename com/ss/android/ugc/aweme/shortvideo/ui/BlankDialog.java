package com.ss.android.ugc.aweme.shortvideo.ui;

import X.C1261570ipE;
import X.C818860VxZ;
import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.view.Window;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;

/* loaded from: classes23.dex */
public class BlankDialog extends Dialog {
    public void com_ss_android_ugc_aweme_shortvideo_ui_BlankDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_shortvideo_ui_BlankDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_shortvideo_ui_BlankDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_shortvideo_ui_BlankDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_shortvideo_ui_BlankDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_shortvideo_ui_BlankDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_shortvideo_ui_BlankDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_shortvideo_ui_BlankDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_shortvideo_ui_BlankDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(BlankDialog blankDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(blankDialog, false);
        }
        blankDialog.com_ss_android_ugc_aweme_shortvideo_ui_BlankDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_shortvideo_ui_BlankDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(BlankDialog blankDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(blankDialog, true);
        }
        blankDialog.com_ss_android_ugc_aweme_shortvideo_ui_BlankDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_shortvideo_ui_BlankDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(BlankDialog blankDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(blankDialog, false);
        }
        blankDialog.com_ss_android_ugc_aweme_shortvideo_ui_BlankDialog__onStop$___twin___();
    }

    public static BlankDialog show(Context context) {
        if (context != null && (context instanceof Activity) && !((Activity) context).isFinishing()) {
            BlankDialog blankDialog = new BlankDialog(context);
            blankDialog.setCancelable(false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(blankDialog);
            return blankDialog;
        }
        return null;
    }

    public BlankDialog(Context context) {
        super(context, R.style.Theme);
        Window window = getWindow();
        requestWindowFeature(1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 1024);
        window.setBackgroundDrawableResource(R.color.transparent);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.alpha = 0.0f;
        attributes.dimAmount = 0.0f;
        window.setAttributes(attributes);
        setCancelable(false);
    }
}
