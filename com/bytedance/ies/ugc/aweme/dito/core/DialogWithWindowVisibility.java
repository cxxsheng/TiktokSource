package com.bytedance.ies.ugc.aweme.dito.core;

import X.C1261570ipE;
import X.C818860VxZ;
import X.InterfaceC824590WGg;
import android.app.Dialog;
import android.content.Context;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class DialogWithWindowVisibility extends Dialog {
    public boolean isFocus;
    public InterfaceC824590WGg listener;

    public void com_bytedance_ies_ugc_aweme_dito_core_DialogWithWindowVisibility__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_ies_ugc_aweme_dito_core_DialogWithWindowVisibility__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_ies_ugc_aweme_dito_core_DialogWithWindowVisibility_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_ies_ugc_aweme_dito_core_DialogWithWindowVisibility__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_ies_ugc_aweme_dito_core_DialogWithWindowVisibility_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_ies_ugc_aweme_dito_core_DialogWithWindowVisibility_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_ies_ugc_aweme_dito_core_DialogWithWindowVisibility_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final InterfaceC824590WGg getListener() {
        return this.listener;
    }

    public final boolean isFocus() {
        return this.isFocus;
    }

    public final void setFocus(boolean z) {
        this.isFocus = z;
    }

    public final void setListener(InterfaceC824590WGg interfaceC824590WGg) {
        this.listener = interfaceC824590WGg;
    }

    public static void INVOKESPECIAL_com_bytedance_ies_ugc_aweme_dito_core_DialogWithWindowVisibility_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_ies_ugc_aweme_dito_core_DialogWithWindowVisibility_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(DialogWithWindowVisibility dialogWithWindowVisibility) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(dialogWithWindowVisibility, false);
        }
        dialogWithWindowVisibility.com_bytedance_ies_ugc_aweme_dito_core_DialogWithWindowVisibility__hide$___twin___();
    }

    public static void com_bytedance_ies_ugc_aweme_dito_core_DialogWithWindowVisibility_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(DialogWithWindowVisibility dialogWithWindowVisibility) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(dialogWithWindowVisibility, true);
        }
        dialogWithWindowVisibility.com_bytedance_ies_ugc_aweme_dito_core_DialogWithWindowVisibility__onStart$___twin___();
    }

    public static void com_bytedance_ies_ugc_aweme_dito_core_DialogWithWindowVisibility_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(DialogWithWindowVisibility dialogWithWindowVisibility) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(dialogWithWindowVisibility, false);
        }
        dialogWithWindowVisibility.com_bytedance_ies_ugc_aweme_dito_core_DialogWithWindowVisibility__onStop$___twin___();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        this.isFocus = z;
        InterfaceC824590WGg interfaceC824590WGg = this.listener;
        if (interfaceC824590WGg != null) {
            interfaceC824590WGg.LIZ(z);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialogWithWindowVisibility(Context context, int i) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.isFocus = true;
    }
}
