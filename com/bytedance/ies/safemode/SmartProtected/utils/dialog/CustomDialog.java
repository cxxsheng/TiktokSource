package com.bytedance.ies.safemode.SmartProtected.utils.dialog;

import X.C0XNL;
import X.C1261570ipE;
import X.C818860VxZ;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Display;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;

/* loaded from: classes23.dex */
public class CustomDialog extends Dialog implements View.OnClickListener {
    public View.OnClickListener cancelListener;
    public View.OnClickListener confirmListener;
    public TextView mCancel;
    public TextView mConfirm;
    public TextView mMessage;
    public TextView mTitle;
    public String sCancel;
    public String sConfirm;
    public String sMessage;
    public String sTitle;

    public void com_bytedance_ies_safemode_SmartProtected_utils_dialog_CustomDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_ies_safemode_SmartProtected_utils_dialog_CustomDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_ies_safemode_SmartProtected_utils_dialog_CustomDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_bytedance_ies_safemode_SmartProtected_utils_dialog_CustomDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_ies_safemode_SmartProtected_utils_dialog_CustomDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_ies_safemode_SmartProtected_utils_dialog_CustomDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public void com_bytedance_ies_safemode_SmartProtected_utils_dialog_CustomDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_ies_safemode_SmartProtected_utils_dialog_CustomDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        Window window = getWindow();
        if (window == null) {
            dismiss();
            return;
        }
        window.setBackgroundDrawableResource(R.color.transparent);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).setBackgroundResource(R.color.transparent);
        WindowManager windowManager = window.getWindowManager();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 2);
        Display defaultDisplay = windowManager.getDefaultDisplay();
        WindowManager.LayoutParams attributes = window.getAttributes();
        defaultDisplay.getSize(new Point());
        attributes.width = (int) (r0.x * 0.7d);
        window.setAttributes(attributes);
        this.mMessage = (TextView) findViewById(R.id.xpe);
        this.mCancel = (TextView) findViewById(R.id.tv_cancel);
        this.mConfirm = (TextView) findViewById(R.id.tv_confirm);
        this.mTitle = (TextView) findViewById(R.id.tv_title);
        if (!TextUtils.isEmpty(this.sMessage)) {
            this.mMessage.setText(this.sMessage);
        }
        if (!TextUtils.isEmpty(this.sCancel)) {
            this.mCancel.setText(this.sCancel);
        }
        if (!TextUtils.isEmpty(this.sConfirm)) {
            this.mConfirm.setText(this.sConfirm);
        }
        if (!TextUtils.isEmpty(this.sTitle)) {
            this.mTitle.setText(this.sTitle);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mConfirm, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mCancel, this);
    }

    public CustomDialog setsMessage(String str) {
        this.sMessage = str;
        return this;
    }

    public CustomDialog setsTitle(String str) {
        this.sTitle = str;
        return this;
    }

    public CustomDialog(Context context) {
        super(context);
    }

    public static void INVOKESPECIAL_com_bytedance_ies_safemode_SmartProtected_utils_dialog_CustomDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_ies_safemode_SmartProtected_utils_dialog_CustomDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(CustomDialog customDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(customDialog, false);
        }
        customDialog.com_bytedance_ies_safemode_SmartProtected_utils_dialog_CustomDialog__hide$___twin___();
    }

    public static void com_bytedance_ies_safemode_SmartProtected_utils_dialog_CustomDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(CustomDialog customDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(customDialog, true);
        }
        customDialog.com_bytedance_ies_safemode_SmartProtected_utils_dialog_CustomDialog__onStart$___twin___();
    }

    public static void com_bytedance_ies_safemode_SmartProtected_utils_dialog_CustomDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(CustomDialog customDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(customDialog, false);
        }
        customDialog.com_bytedance_ies_safemode_SmartProtected_utils_dialog_CustomDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d1f37);
    }

    public CustomDialog updateCancelMessage(String str) {
        this.sCancel = str;
        TextView textView = this.mCancel;
        if (textView != null) {
            textView.setText(str);
        }
        return this;
    }

    public CustomDialog updateMessage(String str) {
        this.sMessage = str;
        TextView textView = this.mMessage;
        if (textView != null) {
            textView.setText(str);
        }
        return this;
    }

    public CustomDialog updateTitle(String str) {
        this.sTitle = str;
        TextView textView = this.mTitle;
        if (textView != null) {
            textView.setText(str);
        }
        return this;
    }

    public void com_bytedance_ies_safemode_SmartProtected_utils_dialog_CustomDialog__onClick$___twin___(View view) {
        View.OnClickListener onClickListener;
        int id = view.getId();
        if (id == R.id.tv_confirm) {
            View.OnClickListener onClickListener2 = this.confirmListener;
            if (onClickListener2 != null) {
                onClickListener2.onClick(view);
                return;
            }
            return;
        }
        if (id != R.id.tv_cancel || (onClickListener = this.cancelListener) == null) {
            return;
        }
        onClickListener.onClick(view);
    }

    public CustomDialog(Context context, int i) {
        super(context, i);
    }

    public CustomDialog setsCancel(String str, View.OnClickListener onClickListener) {
        this.sCancel = str;
        this.cancelListener = onClickListener;
        return this;
    }

    public CustomDialog setsConfirm(String str, View.OnClickListener onClickListener) {
        this.sConfirm = str;
        this.confirmListener = onClickListener;
        return this;
    }

    public static void com_bytedance_ies_safemode_SmartProtected_utils_dialog_CustomDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(CustomDialog customDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_ies_safemode_SmartProtected_utils_dialog_CustomDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(customDialog, view);
        } else {
            OperateMonitor.onClick(view, customDialog.getClass().getName());
            com_bytedance_ies_safemode_SmartProtected_utils_dialog_CustomDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(customDialog, view);
        }
    }

    public static void com_bytedance_ies_safemode_SmartProtected_utils_dialog_CustomDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(CustomDialog customDialog, View view) {
        String simpleName;
        customDialog.com_bytedance_ies_safemode_SmartProtected_utils_dialog_CustomDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(customDialog.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.sa.sm.ut.di.CustomDialog", "com_bytedance_ies_safemode_SmartProtected_utils_dialog_CustomDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
