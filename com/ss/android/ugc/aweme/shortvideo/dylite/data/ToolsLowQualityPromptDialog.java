package com.ss.android.ugc.aweme.shortvideo.dylite.data;

import X.C1228204kX;
import X.C1261570ipE;
import X.C818860VxZ;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class ToolsLowQualityPromptDialog extends Dialog {
    public Function1<? super ToolsLowQualityPromptDialog, Unit> cancelAction;
    public C1228204kX config;
    public Function1<? super ToolsLowQualityPromptDialog, Unit> confirmAction;
    public boolean isCreated;

    public void com_ss_android_ugc_aweme_shortvideo_dylite_data_ToolsLowQualityPromptDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_shortvideo_dylite_data_ToolsLowQualityPromptDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_shortvideo_dylite_data_ToolsLowQualityPromptDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_shortvideo_dylite_data_ToolsLowQualityPromptDialog__onStop$___twin___() {
        super.onStop();
    }

    public final C1228204kX getConfig() {
        return null;
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_shortvideo_dylite_data_ToolsLowQualityPromptDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_shortvideo_dylite_data_ToolsLowQualityPromptDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_shortvideo_dylite_data_ToolsLowQualityPromptDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final Function1<ToolsLowQualityPromptDialog, Unit> getCancelAction() {
        return this.cancelAction;
    }

    public final Function1<ToolsLowQualityPromptDialog, Unit> getConfirmAction() {
        return this.confirmAction;
    }

    public final void setCancelAction(Function1<? super ToolsLowQualityPromptDialog, Unit> function1) {
        this.cancelAction = function1;
    }

    public final void setConfirmAction(Function1<? super ToolsLowQualityPromptDialog, Unit> function1) {
        this.confirmAction = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ToolsLowQualityPromptDialog(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_shortvideo_dylite_data_ToolsLowQualityPromptDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_shortvideo_dylite_data_ToolsLowQualityPromptDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(ToolsLowQualityPromptDialog toolsLowQualityPromptDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(toolsLowQualityPromptDialog, false);
        }
        toolsLowQualityPromptDialog.com_ss_android_ugc_aweme_shortvideo_dylite_data_ToolsLowQualityPromptDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_shortvideo_dylite_data_ToolsLowQualityPromptDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(ToolsLowQualityPromptDialog toolsLowQualityPromptDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(toolsLowQualityPromptDialog, true);
        }
        toolsLowQualityPromptDialog.com_ss_android_ugc_aweme_shortvideo_dylite_data_ToolsLowQualityPromptDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_shortvideo_dylite_data_ToolsLowQualityPromptDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(ToolsLowQualityPromptDialog toolsLowQualityPromptDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(toolsLowQualityPromptDialog, false);
        }
        toolsLowQualityPromptDialog.com_ss_android_ugc_aweme_shortvideo_dylite_data_ToolsLowQualityPromptDialog__onStop$___twin___();
    }

    public final void setUiWithConfig(C1228204kX config) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (!this.isCreated) {
            return;
        }
        Intrinsics.checkNotNullExpressionValue(findViewById(R.id._3gj_res_0x7f0abf5f), "findViewById(...)");
        Intrinsics.checkNotNullExpressionValue(findViewById(R.id._3gi_res_0x7f0abf5e), "findViewById(...)");
        Intrinsics.checkNotNullExpressionValue(findViewById(R.id.tv_confirm), "findViewById(...)");
        Intrinsics.checkNotNullExpressionValue(findViewById(R.id.tv_cancel), "findViewById(...)");
        throw null;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        Window window = getWindow();
        Intrinsics.checkNotNull(window);
        window.setBackgroundDrawable(new ColorDrawable(0));
        setContentView(R.layout.__res_0x7f0d0b9a);
        this.isCreated = true;
        View viewFindViewById = findViewById(R.id.tv_confirm);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        View viewFindViewById2 = findViewById(R.id.tv_cancel);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 3899));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS40S0100000_2(this, 3900));
        setCancelable(false);
        setCanceledOnTouchOutside(false);
    }
}
