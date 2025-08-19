package com.bytedance.android.xr.fusion;

import X.C1261570ipE;
import X.C818860VxZ;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class XrInteractExitConfirmDialog extends Dialog {
    public final String cancelText;
    public final String confirmText;
    public final String message;
    public final Function1<Dialog, Unit> onCancelClick;
    public final Function1<Dialog, Unit> onConfirmClick;
    public final String title;

    public void com_bytedance_android_xr_fusion_XrInteractExitConfirmDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_xr_fusion_XrInteractExitConfirmDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_xr_fusion_XrInteractExitConfirmDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_xr_fusion_XrInteractExitConfirmDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_xr_fusion_XrInteractExitConfirmDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_xr_fusion_XrInteractExitConfirmDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_xr_fusion_XrInteractExitConfirmDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public static void INVOKESPECIAL_com_bytedance_android_xr_fusion_XrInteractExitConfirmDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_xr_fusion_XrInteractExitConfirmDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(XrInteractExitConfirmDialog xrInteractExitConfirmDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(xrInteractExitConfirmDialog, false);
        }
        xrInteractExitConfirmDialog.com_bytedance_android_xr_fusion_XrInteractExitConfirmDialog__hide$___twin___();
    }

    public static void com_bytedance_android_xr_fusion_XrInteractExitConfirmDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(XrInteractExitConfirmDialog xrInteractExitConfirmDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(xrInteractExitConfirmDialog, true);
        }
        xrInteractExitConfirmDialog.com_bytedance_android_xr_fusion_XrInteractExitConfirmDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_xr_fusion_XrInteractExitConfirmDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(XrInteractExitConfirmDialog xrInteractExitConfirmDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(xrInteractExitConfirmDialog, false);
        }
        xrInteractExitConfirmDialog.com_bytedance_android_xr_fusion_XrInteractExitConfirmDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setCanceledOnTouchOutside(false);
        setContentView(R.layout.__res_0x7f0d4532);
        if (!TextUtils.isEmpty(this.title)) {
            ((TextView) findViewById(R.id.tv_title)).setText(this.title);
        } else {
            findViewById(R.id.tv_title).setVisibility(8);
        }
        if (!TextUtils.isEmpty(this.message)) {
            ((TextView) findViewById(R.id.xpe)).setText(this.message);
        } else {
            findViewById(R.id.xpe).setVisibility(8);
        }
        TextView textView = (TextView) findViewById(R.id.be9);
        textView.setText(this.confirmText);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(this, 996));
        TextView textView2 = (TextView) findViewById(R.id.btn_cancel);
        textView2.setText(this.cancelText);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS40S0100000_2(this, 997));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public XrInteractExitConfirmDialog(Context context, String str, String str2, String cancelText, String confirmText, Function1<? super Dialog, Unit> onConfirmClick, Function1<? super Dialog, Unit> onCancelClick) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cancelText, "cancelText");
        Intrinsics.checkNotNullParameter(confirmText, "confirmText");
        Intrinsics.checkNotNullParameter(onConfirmClick, "onConfirmClick");
        Intrinsics.checkNotNullParameter(onCancelClick, "onCancelClick");
        this.title = str;
        this.message = str2;
        this.cancelText = cancelText;
        this.confirmText = confirmText;
        this.onConfirmClick = onConfirmClick;
        this.onCancelClick = onCancelClick;
    }
}
