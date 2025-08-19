package com.ss.android.ugc.aweme.account.ui.dialog;

import X.C1226504kG;
import X.C1261570ipE;
import X.C818860VxZ;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;

/* loaded from: classes23.dex */
public class AwemeCommonDialog extends Dialog {
    public C1226504kG builder;
    public LinearLayout contentLayout;
    public View.OnClickListener dismissOnClickListener;
    public ImageView imgContent;
    public TextView txtCaution;
    public TextView txtDesc;
    public TextView txtNo;
    public TextView txtSubTitle;
    public TextView txtTitle;
    public TextView txtYes;

    public void com_ss_android_ugc_aweme_account_ui_dialog_AwemeCommonDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_account_ui_dialog_AwemeCommonDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_account_ui_dialog_AwemeCommonDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_account_ui_dialog_AwemeCommonDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_account_ui_dialog_AwemeCommonDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_account_ui_dialog_AwemeCommonDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_account_ui_dialog_AwemeCommonDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public void setBuilder(C1226504kG c1226504kG) {
    }

    public void setLeftButtonListener(View.OnClickListener onClickListener) {
        throw new IllegalStateException("You must init Builder first !");
    }

    public void setRightButtonListener(View.OnClickListener onClickListener) {
        throw new IllegalStateException("You must init Builder first !");
    }

    public AwemeCommonDialog(Context context) {
        super(context, R.style.__res_0x7f120632);
        this.dismissOnClickListener = new ACListenerS40S0100000_2(this, 1352);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_account_ui_dialog_AwemeCommonDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_account_ui_dialog_AwemeCommonDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(AwemeCommonDialog awemeCommonDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(awemeCommonDialog, false);
        }
        awemeCommonDialog.com_ss_android_ugc_aweme_account_ui_dialog_AwemeCommonDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_account_ui_dialog_AwemeCommonDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(AwemeCommonDialog awemeCommonDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(awemeCommonDialog, true);
        }
        awemeCommonDialog.com_ss_android_ugc_aweme_account_ui_dialog_AwemeCommonDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_account_ui_dialog_AwemeCommonDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(AwemeCommonDialog awemeCommonDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(awemeCommonDialog, false);
        }
        awemeCommonDialog.com_ss_android_ugc_aweme_account_ui_dialog_AwemeCommonDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d03fd);
        this.txtDesc = (TextView) findViewById(R.id.txt_desc);
        this.txtCaution = (TextView) findViewById(R.id.caution);
        this.txtTitle = (TextView) findViewById(R.id.txt_title);
        this.txtSubTitle = (TextView) findViewById(R.id.txt_subtitle);
        this.txtNo = (TextView) findViewById(R.id.txt_no);
        this.txtYes = (TextView) findViewById(R.id.txt_yes);
        this.imgContent = (ImageView) findViewById(R.id.img_content);
        this.contentLayout = (LinearLayout) findViewById(R.id.content);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.txtNo, this.dismissOnClickListener);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.txtYes, this.dismissOnClickListener);
        throw null;
    }
}
