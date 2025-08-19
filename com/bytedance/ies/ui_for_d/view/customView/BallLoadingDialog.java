package com.bytedance.ies.ui_for_d.view.customView;

import X.C1254790ieI;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.ImageView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class BallLoadingDialog extends ProgressDialog implements DialogInterface.OnKeyListener {
    public ImageView ivCancel;
    public DmtStatusView loadingStatusView;

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        return false;
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_bytedance_ies_ui_for_d_view_customView_BallLoadingDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        DmtStatusView dmtStatusView = this.loadingStatusView;
        if (dmtStatusView != null) {
            dmtStatusView.showLoading();
        }
    }

    private final void initView() {
        this.loadingStatusView = (DmtStatusView) findViewById(R.id.uje);
        this.ivCancel = (ImageView) findViewById(R.id.mou);
        DmtStatusView dmtStatusView = this.loadingStatusView;
        if (dmtStatusView != null) {
            dmtStatusView.setBuilder(null);
        }
        ImageView imageView = this.ivCancel;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_ies_ui_for_d_view_customView_BallLoadingDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(ProgressDialog progressDialog) {
        super.show();
        DialogLancet.injectIfEnable(progressDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_ies_ui_for_d_view_customView_BallLoadingDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(ProgressDialog progressDialog) {
        INVOKESPECIAL_com_bytedance_ies_ui_for_d_view_customView_BallLoadingDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(progressDialog);
        C1254790ieI.LIZ(progressDialog);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BallLoadingDialog(Context context) {
        this(context, R.style.__res_0x7f120999);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static void INVOKESPECIAL_com_bytedance_ies_ui_for_d_view_customView_BallLoadingDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(ProgressDialog progressDialog) {
        Intrinsics.checkNotNull(progressDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(progressDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(progressDialog);
        }
        INVOKESPECIAL_com_bytedance_ies_ui_for_d_view_customView_BallLoadingDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(progressDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_ies_ui_for_d_view_customView_BallLoadingDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(ProgressDialog progressDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_ies_ui_for_d_view_customView_BallLoadingDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(progressDialog);
        } else {
            ModalEventMonitor.record(3, progressDialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_ies_ui_for_d_view_customView_BallLoadingDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(progressDialog);
        }
    }

    @Override // android.app.ProgressDialog, android.app.AlertDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setCanceledOnTouchOutside(false);
        setCancelable(false);
        setContentView(R.layout.__res_0x7f0d2b6f);
        initView();
        DmtStatusView dmtStatusView = this.loadingStatusView;
        if (dmtStatusView != null) {
            dmtStatusView.showLoading();
        }
    }

    public static void INVOKESPECIAL_com_bytedance_ies_ui_for_d_view_customView_BallLoadingDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(ProgressDialog progressDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_ies_ui_for_d_view_customView_BallLoadingDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(progressDialog);
        if (progressDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((progressDialog instanceof BottomSheetDialog) || (progressDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (progressDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(progressDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(progressDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_ies_ui_for_d_view_customView_BallLoadingDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(ProgressDialog progressDialog) {
        INVOKESPECIAL_com_bytedance_ies_ui_for_d_view_customView_BallLoadingDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(progressDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((progressDialog instanceof Dialog) && progressDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(progressDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (progressDialog instanceof Dialog) && progressDialog != null) {
                c2252541CzJ.LJIIIIZZ(progressDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (progressDialog instanceof Dialog) && progressDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(progressDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (progressDialog instanceof Dialog) && progressDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(progressDialog));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BallLoadingDialog(Context context, int i) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
