package com.ss.android.ugc.aweme.account.ui.dialog;

import X.C1254790ieI;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C564520LyJ;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewStub;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialog;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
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
public abstract class BaseAccountVerticalAlertDialog extends AppCompatDialog {
    public View.OnClickListener negativeListener;
    public String negativeText;
    public View.OnClickListener positiveListener;
    public String positiveText;
    public String title;

    public abstract int getContentLayout();

    public int getLayout() {
        return R.layout.__res_0x7f0d035c;
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_account_ui_dialog_BaseAccountVerticalAlertDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        initView();
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawableResource(android.R.color.transparent);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 2);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.dimAmount = 0.5f;
            attributes.gravity = 1;
            window.setAttributes(attributes);
        }
    }

    private final void initView() {
        boolean z;
        if (this.title.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            findViewById(R.id._0mf_res_0x7f0aad5b).setVisibility(8);
        } else {
            ((TextView) findViewById(R.id._0mf_res_0x7f0aad5b)).setText(this.title);
        }
        ((DuxAccountActionButton) findViewById(R.id.qhs)).LJ(this.positiveText, null, null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.qhs), this.positiveListener);
        ((TextView) findViewById(R.id.ogl)).setText(this.negativeText);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.ogl), this.negativeListener);
        C564520LyJ.LIZ(findViewById(R.id.ogl));
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_account_ui_dialog_BaseAccountVerticalAlertDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(AppCompatDialog appCompatDialog) {
        super.show();
        DialogLancet.injectIfEnable(appCompatDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_account_ui_dialog_BaseAccountVerticalAlertDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(AppCompatDialog appCompatDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_account_ui_dialog_BaseAccountVerticalAlertDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(appCompatDialog);
        C1254790ieI.LIZ(appCompatDialog);
    }

    public final void setNegativeListener(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.negativeListener = listener;
    }

    public final void setNegativeText(String txt) {
        Intrinsics.checkNotNullParameter(txt, "txt");
        this.negativeText = txt;
    }

    public final void setPositiveListener(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.positiveListener = listener;
    }

    public final void setPositiveText(String txt) {
        Intrinsics.checkNotNullParameter(txt, "txt");
        this.positiveText = txt;
    }

    public final void setTitle(String txt) {
        Intrinsics.checkNotNullParameter(txt, "txt");
        this.title = txt;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseAccountVerticalAlertDialog(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.title = "";
        this.positiveText = "";
        this.negativeText = "";
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_account_ui_dialog_BaseAccountVerticalAlertDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(AppCompatDialog appCompatDialog) {
        Intrinsics.checkNotNull(appCompatDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(appCompatDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(appCompatDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_account_ui_dialog_BaseAccountVerticalAlertDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(appCompatDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_account_ui_dialog_BaseAccountVerticalAlertDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(AppCompatDialog appCompatDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_account_ui_dialog_BaseAccountVerticalAlertDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(appCompatDialog);
        } else {
            ModalEventMonitor.record(3, appCompatDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_account_ui_dialog_BaseAccountVerticalAlertDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(appCompatDialog);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_account_ui_dialog_BaseAccountVerticalAlertDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(AppCompatDialog appCompatDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_account_ui_dialog_BaseAccountVerticalAlertDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(appCompatDialog);
        if (appCompatDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((appCompatDialog instanceof BottomSheetDialog) || (appCompatDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (appCompatDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(appCompatDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(appCompatDialog);
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(getLayout());
        ((ViewStub) findViewById(R.id.e3b)).setLayoutResource(getContentLayout());
        ((ViewStub) findViewById(R.id.e3b)).inflate();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_account_ui_dialog_BaseAccountVerticalAlertDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(AppCompatDialog appCompatDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_account_ui_dialog_BaseAccountVerticalAlertDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(appCompatDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((appCompatDialog instanceof Dialog) && appCompatDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(appCompatDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (appCompatDialog instanceof Dialog) && appCompatDialog != null) {
                c2252541CzJ.LJIIIIZZ(appCompatDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (appCompatDialog instanceof Dialog) && appCompatDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(appCompatDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (appCompatDialog instanceof Dialog) && appCompatDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(appCompatDialog));
        }
    }
}
