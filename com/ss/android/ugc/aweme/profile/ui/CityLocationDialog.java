package com.ss.android.ugc.aweme.profile.ui;

import X.C1261570ipE;
import X.C818860VxZ;
import X.InterfaceC1232004l9;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;

/* loaded from: classes23.dex */
public class CityLocationDialog extends Dialog {
    public Activity mActivity;
    public InterfaceC1232004l9 mOnButtonClickListener;
    public View.OnClickListener mOnClickListener;

    public void com_ss_android_ugc_aweme_profile_ui_CityLocationDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_profile_ui_CityLocationDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_profile_ui_CityLocationDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_profile_ui_CityLocationDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_profile_ui_CityLocationDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_profile_ui_CityLocationDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_profile_ui_CityLocationDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public void setOnButtonClickListener(InterfaceC1232004l9 interfaceC1232004l9) {
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_profile_ui_CityLocationDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_profile_ui_CityLocationDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(CityLocationDialog cityLocationDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(cityLocationDialog, false);
        }
        cityLocationDialog.com_ss_android_ugc_aweme_profile_ui_CityLocationDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_profile_ui_CityLocationDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(CityLocationDialog cityLocationDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(cityLocationDialog, true);
        }
        cityLocationDialog.com_ss_android_ugc_aweme_profile_ui_CityLocationDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_profile_ui_CityLocationDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(CityLocationDialog cityLocationDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(cityLocationDialog, false);
        }
        cityLocationDialog.com_ss_android_ugc_aweme_profile_ui_CityLocationDialog__onStop$___twin___();
    }

    public CityLocationDialog(Activity activity) {
        super(activity, R.style.__res_0x7f120946);
        this.mOnClickListener = new ACListenerS40S0100000_2(this, 3537);
        this.mActivity = activity;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d2a54);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.cjz), this.mOnClickListener);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.cnd), this.mOnClickListener);
    }
}
