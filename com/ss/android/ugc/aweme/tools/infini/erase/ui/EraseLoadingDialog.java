package com.ss.android.ugc.aweme.tools.infini.erase.ui;

import X.C0RZT;
import X.C1261570ipE;
import X.C818860VxZ;
import X.InterfaceC296520Bd1;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.Window;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class EraseLoadingDialog extends Dialog {
    public EraseLoadingView eraseLoadingView;
    public InterfaceC296520Bd1 onCancelListener;

    public void com_ss_android_ugc_aweme_tools_infini_erase_ui_EraseLoadingDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_tools_infini_erase_ui_EraseLoadingDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_tools_infini_erase_ui_EraseLoadingDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_tools_infini_erase_ui_EraseLoadingDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_tools_infini_erase_ui_EraseLoadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_tools_infini_erase_ui_EraseLoadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_tools_infini_erase_ui_EraseLoadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final void finishLoading() {
        EraseLoadingView eraseLoadingView = this.eraseLoadingView;
        if (eraseLoadingView != null) {
            eraseLoadingView.c.animate().cancel();
        }
        dismiss();
    }

    public final void setToastText(int i) {
        EraseLoadingView eraseLoadingView = this.eraseLoadingView;
        if (eraseLoadingView != null) {
            eraseLoadingView.setProgress(i);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EraseLoadingDialog(Context context) {
        this(context, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_tools_infini_erase_ui_EraseLoadingDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_tools_infini_erase_ui_EraseLoadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(EraseLoadingDialog eraseLoadingDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(eraseLoadingDialog, false);
        }
        eraseLoadingDialog.com_ss_android_ugc_aweme_tools_infini_erase_ui_EraseLoadingDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_tools_infini_erase_ui_EraseLoadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(EraseLoadingDialog eraseLoadingDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(eraseLoadingDialog, true);
        }
        eraseLoadingDialog.com_ss_android_ugc_aweme_tools_infini_erase_ui_EraseLoadingDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_tools_infini_erase_ui_EraseLoadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(EraseLoadingDialog eraseLoadingDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(eraseLoadingDialog, false);
        }
        eraseLoadingDialog.com_ss_android_ugc_aweme_tools_infini_erase_ui_EraseLoadingDialog__onStop$___twin___();
    }

    public final void setTopMargin(int i) {
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.gravity = 48;
            attributes.y = i - C0RZT.LIZ(getContext());
            window.setAttributes(attributes);
        }
    }

    public final void startLoading(InterfaceC296520Bd1 interfaceC296520Bd1) {
        this.onCancelListener = interfaceC296520Bd1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this);
        EraseLoadingView eraseLoadingView = this.eraseLoadingView;
        if (eraseLoadingView != null) {
            eraseLoadingView.D1();
        }
        EraseLoadingView eraseLoadingView2 = this.eraseLoadingView;
        if (eraseLoadingView2 != null) {
            eraseLoadingView2.setProgress(0);
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawableResource(R.color.transparent);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setDimAmount(0.0f);
        }
        setContentView(R.layout.__res_0x7f0d0b7b);
        this.eraseLoadingView = (EraseLoadingView) findViewById(R.id.hu3);
        setCancelable(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EraseLoadingDialog(Context context, int i) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
