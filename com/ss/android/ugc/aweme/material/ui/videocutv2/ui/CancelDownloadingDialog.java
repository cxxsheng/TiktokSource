package com.ss.android.ugc.aweme.material.ui.videocutv2.ui;

import X.C1254790ieI;
import X.C1261570ipE;
import X.C1865307Ce;
import X.C1871307Em;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C818860VxZ;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes34.dex */
public final class CancelDownloadingDialog extends Dialog {
    public static final C1871307Em Companion = new Object() { // from class: X.07Em
    };
    public static CancelDownloadingDialog cancelDownloadingDialog;
    public final Function0<Unit> onCancelDownload;
    public final Function0<Unit> onContinueDownload;
    public View tvCancelDownloadButton;
    public View tvContinueDownloadButton;

    public void com_ss_android_ugc_aweme_material_ui_videocutv2_ui_CancelDownloadingDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_material_ui_videocutv2_ui_CancelDownloadingDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_material_ui_videocutv2_ui_CancelDownloadingDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_material_ui_videocutv2_ui_CancelDownloadingDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_material_ui_videocutv2_ui_CancelDownloadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_material_ui_videocutv2_ui_CancelDownloadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_material_ui_videocutv2_ui_CancelDownloadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final Function0<Unit> getOnCancelDownload() {
        return this.onCancelDownload;
    }

    public final Function0<Unit> getOnContinueDownload() {
        return this.onContinueDownload;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        cancelDownloadingDialog = null;
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_material_ui_videocutv2_ui_CancelDownloadingDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        mobEvent("show");
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_material_ui_videocutv2_ui_CancelDownloadingDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_material_ui_videocutv2_ui_CancelDownloadingDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_material_ui_videocutv2_ui_CancelDownloadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(CancelDownloadingDialog cancelDownloadingDialog2) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(cancelDownloadingDialog2, false);
        }
        cancelDownloadingDialog2.com_ss_android_ugc_aweme_material_ui_videocutv2_ui_CancelDownloadingDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_material_ui_videocutv2_ui_CancelDownloadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(CancelDownloadingDialog cancelDownloadingDialog2) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(cancelDownloadingDialog2, true);
        }
        cancelDownloadingDialog2.com_ss_android_ugc_aweme_material_ui_videocutv2_ui_CancelDownloadingDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_material_ui_videocutv2_ui_CancelDownloadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(CancelDownloadingDialog cancelDownloadingDialog2) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(cancelDownloadingDialog2, false);
        }
        cancelDownloadingDialog2.com_ss_android_ugc_aweme_material_ui_videocutv2_ui_CancelDownloadingDialog__onStop$___twin___();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_material_ui_videocutv2_ui_CancelDownloadingDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_material_ui_videocutv2_ui_CancelDownloadingDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_material_ui_videocutv2_ui_CancelDownloadingDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_material_ui_videocutv2_ui_CancelDownloadingDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_material_ui_videocutv2_ui_CancelDownloadingDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    public final void mobEvent(String action) {
        Intrinsics.checkNotNullParameter(action, "action");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("action", action);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("install_pop", jSONObject, "com.ss.android.ugc.aweme.material.ui.videocutv2.ui.CancelDownloadingDialog", "com.ss.android.ugc.aweme.material.ui.videocutv2.ui.CancelDownloadingDialog", "mobEvent", "(Ljava/lang/String;)V", "0");
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_material_ui_videocutv2_ui_CancelDownloadingDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_material_ui_videocutv2_ui_CancelDownloadingDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
        if (dialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((dialog instanceof BottomSheetDialog) || (dialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (dialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        DialogLancet.addEyeProtectionMaskView(dialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(dialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_material_ui_videocutv2_ui_CancelDownloadingDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_material_ui_videocutv2_ui_CancelDownloadingDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((dialog instanceof Dialog) && dialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(dialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (dialog instanceof Dialog) && dialog != null) {
                c2252541CzJ.LJIIIIZZ(dialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (dialog instanceof Dialog) && dialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(dialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (dialog instanceof Dialog) && dialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(dialog));
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d102e);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        setCanceledOnTouchOutside(false);
        this.tvCancelDownloadButton = findViewById(R.id._1ug_res_0x7f0ab4fb);
        this.tvContinueDownloadButton = findViewById(R.id._105_res_0x7f0ab604);
        View view = this.tvCancelDownloadButton;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 3113));
        }
        View view2 = this.tvContinueDownloadButton;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS40S0100000_2(this, 3114));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CancelDownloadingDialog(Context context, Function0<Unit> onCancelDownload, Function0<Unit> onContinueDownload) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onCancelDownload, "onCancelDownload");
        Intrinsics.checkNotNullParameter(onContinueDownload, "onContinueDownload");
        this.onCancelDownload = onCancelDownload;
        this.onContinueDownload = onContinueDownload;
    }
}
