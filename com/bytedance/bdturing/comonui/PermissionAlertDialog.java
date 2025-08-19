package com.bytedance.bdturing.comonui;

import X.C08NZ;
import X.C1254790ieI;
import X.C1261570ipE;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C296580Bd7;
import X.C296590Bd8;
import X.C818860VxZ;
import Y.ACListenerS42S0100000_4;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.WindowManager;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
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

/* loaded from: classes52.dex */
public class PermissionAlertDialog extends Dialog {
    public boolean mCancelable;
    public View mContentView;
    public Activity mContext;
    public C08NZ mDialogCallback;
    public View mHorizontalDivideLine;
    public TextView mLeftBtn;
    public C296590Bd8 mParam;
    public TextView mRightBtn;
    public C296580Bd7 mTheme;
    public TextView mTvContent;
    public TextView mTvTitle;
    public View mVerticalDivideLine;

    private void setTheme() {
    }

    public void com_bytedance_bdturing_comonui_PermissionAlertDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_bdturing_comonui_PermissionAlertDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_bdturing_comonui_PermissionAlertDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_bdturing_comonui_PermissionAlertDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_bdturing_comonui_PermissionAlertDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_bdturing_comonui_PermissionAlertDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_bdturing_comonui_PermissionAlertDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public Activity getHostActivity() {
        return this.mContext;
    }

    private void initWindow() {
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.width = -1;
        attributes.height = -1;
    }

    public boolean isViewValid() {
        return !this.mContext.isFinishing();
    }

    @Override // android.app.Dialog
    public void show() {
        if (!isViewValid()) {
            return;
        }
        INVOKESPECIAL_com_bytedance_bdturing_comonui_PermissionAlertDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        try {
            super.dismiss();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.comonui.PermissionAlertDialog", "dis", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    private void initAction() {
        GlobalProxyLancet.com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener(this, new DialogInterface.OnCancelListener() { // from class: X.08QS
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                C08NZ c08nz = this.a.mDialogCallback;
                if (c08nz != null) {
                    c08nz.onCancel();
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mLeftBtn, new ACListenerS42S0100000_4(this, 59));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mRightBtn, new ACListenerS42S0100000_4(this, 60));
    }

    private void bindData() {
        if (!TextUtils.isEmpty(this.mParam.LIZ)) {
            this.mTvTitle.setText(this.mParam.LIZ);
        }
        if (!TextUtils.isEmpty(this.mParam.LIZIZ)) {
            this.mTvContent.setText(this.mParam.LIZIZ);
        }
        if (!TextUtils.isEmpty(this.mParam.LIZJ)) {
            this.mLeftBtn.setText(this.mParam.LIZJ);
        }
        if (!TextUtils.isEmpty(this.mParam.LIZLLL)) {
            this.mRightBtn.setText(this.mParam.LIZLLL);
        }
    }

    private void initView() {
        this.mHorizontalDivideLine = findViewById(R.id._361_res_0x7f0ac38f);
        this.mVerticalDivideLine = findViewById(R.id._362_res_0x7f0ac390);
        this.mTvTitle = (TextView) findViewById(R.id._15__res_0x7f0ab6d1);
        this.mTvContent = (TextView) findViewById(R.id._159_res_0x7f0ab6d0);
        this.mLeftBtn = (TextView) findViewById(R.id._1ny_res_0x7f0ab3f1);
        this.mRightBtn = (TextView) findViewById(R.id._1nz_res_0x7f0ab3f2);
        this.mContentView = findViewById(R.id.root_view);
        setCancelable(this.mCancelable);
    }

    public static void INVOKESPECIAL_com_bytedance_bdturing_comonui_PermissionAlertDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_bdturing_comonui_PermissionAlertDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_bdturing_comonui_PermissionAlertDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(PermissionAlertDialog permissionAlertDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(permissionAlertDialog, false);
        }
        permissionAlertDialog.com_bytedance_bdturing_comonui_PermissionAlertDialog__hide$___twin___();
    }

    public static void com_bytedance_bdturing_comonui_PermissionAlertDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(PermissionAlertDialog permissionAlertDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(permissionAlertDialog, true);
        }
        permissionAlertDialog.com_bytedance_bdturing_comonui_PermissionAlertDialog__onStart$___twin___();
    }

    public static void com_bytedance_bdturing_comonui_PermissionAlertDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(PermissionAlertDialog permissionAlertDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(permissionAlertDialog, false);
        }
        permissionAlertDialog.com_bytedance_bdturing_comonui_PermissionAlertDialog__onStop$___twin___();
    }

    public static void INVOKESPECIAL_com_bytedance_bdturing_comonui_PermissionAlertDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_bytedance_bdturing_comonui_PermissionAlertDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_bdturing_comonui_PermissionAlertDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_bdturing_comonui_PermissionAlertDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_bdturing_comonui_PermissionAlertDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d05a6);
        initWindow();
        initView();
        setTheme();
        bindData();
        initAction();
    }

    public static void INVOKESPECIAL_com_bytedance_bdturing_comonui_PermissionAlertDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_bdturing_comonui_PermissionAlertDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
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

    public static void INVOKESPECIAL_com_bytedance_bdturing_comonui_PermissionAlertDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_bytedance_bdturing_comonui_PermissionAlertDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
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

    private int dpToPix(Context context, float f) {
        return (int) ((context.getResources().getDisplayMetrics().density * f) + 0.5f);
    }

    public PermissionAlertDialog(Activity activity, C296590Bd8 c296590Bd8, boolean z, C08NZ c08nz) {
        this(activity, c296590Bd8, null, z, c08nz);
    }

    public PermissionAlertDialog(Activity activity, C296590Bd8 c296590Bd8, C296580Bd7 c296580Bd7, boolean z, C08NZ c08nz) {
        super(activity, R.style.__res_0x7f1202de);
        this.mContext = activity;
        this.mDialogCallback = c08nz;
        this.mParam = c296590Bd8;
        this.mCancelable = z;
    }
}
