package com.bytedance.feelgood.wrapper;

import X.C1261570ipE;
import X.C818860VxZ;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;

/* loaded from: classes23.dex */
public abstract class DialogWrapper extends Dialog {
    public void com_bytedance_feelgood_wrapper_DialogWrapper__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_feelgood_wrapper_DialogWrapper__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_feelgood_wrapper_DialogWrapper_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_feelgood_wrapper_DialogWrapper__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_feelgood_wrapper_DialogWrapper_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_feelgood_wrapper_DialogWrapper_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_feelgood_wrapper_DialogWrapper_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public abstract void resetCurrentSurveyResult(boolean z);

    public DialogWrapper(Context context) {
        super(context);
    }

    public static void INVOKESPECIAL_com_bytedance_feelgood_wrapper_DialogWrapper_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_feelgood_wrapper_DialogWrapper_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(DialogWrapper dialogWrapper) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(dialogWrapper, false);
        }
        dialogWrapper.com_bytedance_feelgood_wrapper_DialogWrapper__hide$___twin___();
    }

    public static void com_bytedance_feelgood_wrapper_DialogWrapper_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(DialogWrapper dialogWrapper) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(dialogWrapper, true);
        }
        dialogWrapper.com_bytedance_feelgood_wrapper_DialogWrapper__onStart$___twin___();
    }

    public static void com_bytedance_feelgood_wrapper_DialogWrapper_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(DialogWrapper dialogWrapper) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(dialogWrapper, false);
        }
        dialogWrapper.com_bytedance_feelgood_wrapper_DialogWrapper__onStop$___twin___();
    }

    public DialogWrapper(Context context, int i) {
        super(context, i);
    }

    public DialogWrapper(Context context, boolean z, DialogInterface.OnCancelListener onCancelListener) {
        super(context, z, onCancelListener);
    }
}
