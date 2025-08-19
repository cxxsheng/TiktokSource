package com.ss.android.ugc.aweme.account.ui.dialog;

import X.C1261570ipE;
import X.C818860VxZ;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;

/* loaded from: classes13.dex */
public class NonMainlandDialog extends Dialog {
    public View.OnClickListener closeListener;
    public String content;
    public ImageView ivClose;
    public View.OnClickListener leftListener;
    public String leftText;
    public View.OnClickListener rightListener;
    public String rightText;
    public String title;
    public TextView tvContent;
    public TextView tvLeft;
    public TextView tvRight;
    public TextView tvTitle;

    public void com_ss_android_ugc_aweme_account_ui_dialog_NonMainlandDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_account_ui_dialog_NonMainlandDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_account_ui_dialog_NonMainlandDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_account_ui_dialog_NonMainlandDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_account_ui_dialog_NonMainlandDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_account_ui_dialog_NonMainlandDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_account_ui_dialog_NonMainlandDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    private void initView() {
        this.ivClose = (ImageView) findViewById(R.id.iv_close);
        this.tvTitle = (TextView) findViewById(R.id.tv_title);
        this.tvContent = (TextView) findViewById(R.id.tv_content);
        this.tvLeft = (TextView) findViewById(R.id.tv_left);
        this.tvRight = (TextView) findViewById(R.id.tv_right);
        View.OnClickListener onClickListener = this.closeListener;
        if (onClickListener == null) {
            this.ivClose.setVisibility(8);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.ivClose, onClickListener);
        }
        if (TextUtils.isEmpty(this.title)) {
            this.tvTitle.setVisibility(8);
        } else {
            this.tvTitle.setText(this.title);
        }
        this.tvContent.setText(this.content);
        this.tvLeft.setText(this.leftText);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.tvLeft, this.leftListener);
        this.tvRight.setText(this.rightText);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.tvRight, this.rightListener);
    }

    public void setContentText(String str) {
        this.content = str;
    }

    public void setOnCloseListener(View.OnClickListener onClickListener) {
        this.closeListener = onClickListener;
    }

    public void setTitleText(String str) {
        this.title = str;
    }

    public NonMainlandDialog(Context context) {
        super(context, R.style.__res_0x7f120638);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_account_ui_dialog_NonMainlandDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_account_ui_dialog_NonMainlandDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(NonMainlandDialog nonMainlandDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(nonMainlandDialog, false);
        }
        nonMainlandDialog.com_ss_android_ugc_aweme_account_ui_dialog_NonMainlandDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_account_ui_dialog_NonMainlandDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(NonMainlandDialog nonMainlandDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(nonMainlandDialog, true);
        }
        nonMainlandDialog.com_ss_android_ugc_aweme_account_ui_dialog_NonMainlandDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_account_ui_dialog_NonMainlandDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(NonMainlandDialog nonMainlandDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(nonMainlandDialog, false);
        }
        nonMainlandDialog.com_ss_android_ugc_aweme_account_ui_dialog_NonMainlandDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d03e2);
        setCancelable(false);
        setCanceledOnTouchOutside(false);
        initView();
    }

    public void setLeftButton(String str, View.OnClickListener onClickListener) {
        this.leftText = str;
        this.leftListener = onClickListener;
    }

    public void setRightButton(String str, View.OnClickListener onClickListener) {
        this.rightText = str;
        this.rightListener = onClickListener;
    }
}
