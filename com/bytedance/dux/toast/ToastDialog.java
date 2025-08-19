package com.bytedance.dux.toast;

import X.C1261570ipE;
import X.C818860VxZ;
import X.InterfaceC824770WGy;
import android.app.Dialog;
import android.content.Context;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class ToastDialog extends Dialog {
    public boolean attachedToWindow;
    public InterfaceC824770WGy windowListener;

    public void com_bytedance_dux_toast_ToastDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_dux_toast_ToastDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_dux_toast_ToastDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_dux_toast_ToastDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_dux_toast_ToastDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_dux_toast_ToastDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_dux_toast_ToastDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final boolean getAttachedToWindow() {
        return this.attachedToWindow;
    }

    public final InterfaceC824770WGy getWindowListener() {
        return this.windowListener;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.attachedToWindow = true;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.attachedToWindow = false;
        InterfaceC824770WGy interfaceC824770WGy = this.windowListener;
        if (interfaceC824770WGy != null) {
            PopupToast popupToast = (PopupToast) interfaceC824770WGy;
            QmiHandler.removeCallbacks2(popupToast.LJIIJJI, popupToast.LJIIL);
        }
    }

    public final void setAttachedToWindow(boolean z) {
        this.attachedToWindow = z;
    }

    public final void setWindowListener(InterfaceC824770WGy interfaceC824770WGy) {
        this.windowListener = interfaceC824770WGy;
    }

    public static void INVOKESPECIAL_com_bytedance_dux_toast_ToastDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_dux_toast_ToastDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(ToastDialog toastDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(toastDialog, false);
        }
        toastDialog.com_bytedance_dux_toast_ToastDialog__hide$___twin___();
    }

    public static void com_bytedance_dux_toast_ToastDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(ToastDialog toastDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(toastDialog, true);
        }
        toastDialog.com_bytedance_dux_toast_ToastDialog__onStart$___twin___();
    }

    public static void com_bytedance_dux_toast_ToastDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(ToastDialog toastDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(toastDialog, false);
        }
        toastDialog.com_bytedance_dux_toast_ToastDialog__onStop$___twin___();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ToastDialog(Context context, int i) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
