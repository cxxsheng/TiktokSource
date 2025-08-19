package com.ss.android.ugc.aweme.common.ui.dialog;

import X.C1254790ieI;
import X.C1261570ipE;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C818860VxZ;
import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.drawable.DoubleColorBallAnimationView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.exp.ToolFixDoubleBallCrash;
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
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class DoubleBallLoadingDialog extends Dialog {
    public final DoubleColorBallAnimationView loadingView;

    public void com_ss_android_ugc_aweme_common_ui_dialog_DoubleBallLoadingDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_common_ui_dialog_DoubleBallLoadingDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_common_ui_dialog_DoubleBallLoadingDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_common_ui_dialog_DoubleBallLoadingDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_common_ui_dialog_DoubleBallLoadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_common_ui_dialog_DoubleBallLoadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_common_ui_dialog_DoubleBallLoadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_common_ui_dialog_DoubleBallLoadingDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        try {
            DoubleColorBallAnimationView doubleColorBallAnimationView = this.loadingView;
            if (doubleColorBallAnimationView != null && doubleColorBallAnimationView.LIZJ()) {
                this.loadingView.startAnimate();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com.ui.di.DoubleBallLoadingDialog", "s", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (((Boolean) ToolFixDoubleBallCrash.LIZ.getValue()).booleanValue()) {
            try {
                super.dismiss();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com.ui.di.DoubleBallLoadingDialog", "dis", "java/lang/Exception", ProfileManager.VERSION);
            }
        } else {
            super.dismiss();
        }
        try {
            DoubleColorBallAnimationView doubleColorBallAnimationView = this.loadingView;
            if (doubleColorBallAnimationView != null) {
                doubleColorBallAnimationView.stopAnimate();
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com.ui.di.DoubleBallLoadingDialog", "dis", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_common_ui_dialog_DoubleBallLoadingDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_common_ui_dialog_DoubleBallLoadingDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_common_ui_dialog_DoubleBallLoadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(DoubleBallLoadingDialog doubleBallLoadingDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(doubleBallLoadingDialog, false);
        }
        doubleBallLoadingDialog.com_ss_android_ugc_aweme_common_ui_dialog_DoubleBallLoadingDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_common_ui_dialog_DoubleBallLoadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(DoubleBallLoadingDialog doubleBallLoadingDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(doubleBallLoadingDialog, true);
        }
        doubleBallLoadingDialog.com_ss_android_ugc_aweme_common_ui_dialog_DoubleBallLoadingDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_common_ui_dialog_DoubleBallLoadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(DoubleBallLoadingDialog doubleBallLoadingDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(doubleBallLoadingDialog, false);
        }
        doubleBallLoadingDialog.com_ss_android_ugc_aweme_common_ui_dialog_DoubleBallLoadingDialog__onStop$___twin___();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_common_ui_dialog_DoubleBallLoadingDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_common_ui_dialog_DoubleBallLoadingDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_common_ui_dialog_DoubleBallLoadingDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_common_ui_dialog_DoubleBallLoadingDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_common_ui_dialog_DoubleBallLoadingDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_common_ui_dialog_DoubleBallLoadingDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_common_ui_dialog_DoubleBallLoadingDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DoubleBallLoadingDialog(Context context) {
        super(context, R.style.__res_0x7f120b15);
        Intrinsics.checkNotNullParameter(context, "context");
        WindowManager.LayoutParams attributes = null;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d355a, (ViewGroup) null);
        this.loadingView = (DoubleColorBallAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.yn_);
        setContentView(viewInflate);
        setCanceledOnTouchOutside(false);
        Window window = getWindow();
        if (window != null && (attributes = window.getAttributes()) != null) {
            attributes.height = (int) UIUtils.dip2Px(context, 57.0f);
            attributes.width = (int) UIUtils.dip2Px(context, 57.0f);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setAttributes(attributes);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_common_ui_dialog_DoubleBallLoadingDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_common_ui_dialog_DoubleBallLoadingDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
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
}
