package com.ss.android.ugc.aweme.miniapp.views.anchor;

import X.C1254790ieI;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import android.view.Display;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterDialog;
import com.bytedance.bdp.serviceapi.hostimpl.ui.util.WindowAdapterUtil;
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

/* loaded from: classes52.dex */
public class CenterLoadingDialog extends WindowAdapterDialog {
    public ProgressBar mProgressBar;
    public TextView mTextView;
    public String text;

    @Override // com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterDialog, android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_miniapp_views_anchor_CenterLoadingDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        Window window = getWindow();
        if (window != null) {
            Display defaultDisplay = getWindow().getWindowManager().getDefaultDisplay();
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.gravity = 17;
            attributes.width = WindowAdapterUtil.getScreenAvailableWidth(getActivity());
            attributes.height = defaultDisplay.getHeight();
            window.setAttributes(attributes);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_miniapp_views_anchor_CenterLoadingDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(WindowAdapterDialog windowAdapterDialog) {
        super.show();
        DialogLancet.injectIfEnable(windowAdapterDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_miniapp_views_anchor_CenterLoadingDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(WindowAdapterDialog windowAdapterDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_miniapp_views_anchor_CenterLoadingDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(windowAdapterDialog);
        C1254790ieI.LIZ(windowAdapterDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_miniapp_views_anchor_CenterLoadingDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(WindowAdapterDialog windowAdapterDialog) {
        Intrinsics.checkNotNull(windowAdapterDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(windowAdapterDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(windowAdapterDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_miniapp_views_anchor_CenterLoadingDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(windowAdapterDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_miniapp_views_anchor_CenterLoadingDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(WindowAdapterDialog windowAdapterDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_miniapp_views_anchor_CenterLoadingDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(windowAdapterDialog);
        } else {
            ModalEventMonitor.record(3, windowAdapterDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_miniapp_views_anchor_CenterLoadingDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(windowAdapterDialog);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_miniapp_views_anchor_CenterLoadingDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(WindowAdapterDialog windowAdapterDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_miniapp_views_anchor_CenterLoadingDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(windowAdapterDialog);
        if (windowAdapterDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((windowAdapterDialog instanceof BottomSheetDialog) || (windowAdapterDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (windowAdapterDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(windowAdapterDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(windowAdapterDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_miniapp_views_anchor_CenterLoadingDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(WindowAdapterDialog windowAdapterDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_miniapp_views_anchor_CenterLoadingDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(windowAdapterDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((windowAdapterDialog instanceof Dialog) && windowAdapterDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(windowAdapterDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (windowAdapterDialog instanceof Dialog) && windowAdapterDialog != null) {
                c2252541CzJ.LJIIIIZZ(windowAdapterDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (windowAdapterDialog instanceof Dialog) && windowAdapterDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(windowAdapterDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (windowAdapterDialog instanceof Dialog) && windowAdapterDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(windowAdapterDialog));
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).setPadding(0, 0, 0, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).setBackground(null);
        setContentView(R.layout.__res_0x7f0d0579);
        this.mProgressBar = (ProgressBar) findViewById(R.id.btc);
        this.mTextView = (TextView) findViewById(R.id.btr);
        this.mProgressBar.setVisibility(0);
        this.mTextView.setText(this.text);
    }

    public CenterLoadingDialog(Activity activity, String str) {
        super(activity, 0);
        this.text = str;
    }
}
