package com.bytedance.bdp.bdpplatform.service.ui.picker.framework.popup;

import X.C1261570ipE;
import X.C818860VxZ;
import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;

/* loaded from: classes23.dex */
public class PopupDialog extends Dialog {
    public final View mContent;
    public int mGravity;
    public int mHeight;
    public int mWidth;

    public void com_bytedance_bdp_bdpplatform_service_ui_picker_framework_popup_PopupDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_bdp_bdpplatform_service_ui_picker_framework_popup_PopupDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_bdp_bdpplatform_service_ui_picker_framework_popup_PopupDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_bdp_bdpplatform_service_ui_picker_framework_popup_PopupDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_bdp_bdpplatform_service_ui_picker_framework_popup_PopupDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_bdp_bdpplatform_service_ui_picker_framework_popup_PopupDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_bdp_bdpplatform_service_ui_picker_framework_popup_PopupDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    private void configDialog() {
        Window window = getWindow();
        if (window != null) {
            window.setContentView(this.mContent);
            window.setGravity(this.mGravity);
            window.setBackgroundDrawableResource(R.color.transparent);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window, 131072, 131072);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.x = 0;
            attributes.y = 0;
            attributes.width = this.mWidth;
            attributes.height = this.mHeight;
            window.setAttributes(attributes);
        }
    }

    public void setGravity(int i) {
        this.mGravity = i;
    }

    public void setHeight(int i) {
        this.mHeight = i;
    }

    public void setWidth(int i) {
        this.mWidth = i;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        configDialog();
    }

    public static void INVOKESPECIAL_com_bytedance_bdp_bdpplatform_service_ui_picker_framework_popup_PopupDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_bdp_bdpplatform_service_ui_picker_framework_popup_PopupDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(PopupDialog popupDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(popupDialog, false);
        }
        popupDialog.com_bytedance_bdp_bdpplatform_service_ui_picker_framework_popup_PopupDialog__hide$___twin___();
    }

    public static void com_bytedance_bdp_bdpplatform_service_ui_picker_framework_popup_PopupDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(PopupDialog popupDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(popupDialog, true);
        }
        popupDialog.com_bytedance_bdp_bdpplatform_service_ui_picker_framework_popup_PopupDialog__onStart$___twin___();
    }

    public static void com_bytedance_bdp_bdpplatform_service_ui_picker_framework_popup_PopupDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(PopupDialog popupDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(popupDialog, false);
        }
        popupDialog.com_bytedance_bdp_bdpplatform_service_ui_picker_framework_popup_PopupDialog__onStop$___twin___();
    }

    public PopupDialog(Activity activity, int i, int i2, View view) {
        super(activity, com.ss.android.ugc.aweme.R.style.__res_0x7f12096a);
        this.mGravity = 80;
        this.mWidth = i;
        this.mHeight = i2;
        this.mContent = view;
    }
}
