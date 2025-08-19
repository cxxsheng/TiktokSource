package com.ss.android.ugc.aweme.luckycat.ui;

import X.C0WJ2;
import X.C1254790ieI;
import X.C1261570ipE;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C818860VxZ;
import Y.ACListenerS50S0100000_13;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.goldbooster_api.GoldBoosterDialogDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterDialog;
import com.ss.android.ugc.aweme.goldbooster_api.model.PopKey;
import com.ss.android.ugc.aweme.goldbooster_api.model.PopType;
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
import com.ss.android.ugc.aweme.utils.FactoryPermissionUtils;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class RequestPermissionDialog extends Dialog {
    public View cancelView;
    public TextView contentView;
    public View goSettingView;
    public final C0WJ2 mDialogInfo;
    public final IGoldBoosterDialog mIGoldBoosterDialog;
    public String permissionName;

    public void com_ss_android_ugc_aweme_luckycat_ui_RequestPermissionDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_luckycat_ui_RequestPermissionDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_luckycat_ui_RequestPermissionDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_luckycat_ui_RequestPermissionDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_luckycat_ui_RequestPermissionDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_luckycat_ui_RequestPermissionDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_luckycat_ui_RequestPermissionDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final View getCancelView() {
        View view = this.cancelView;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("cancelView");
        return null;
    }

    public final TextView getContentView() {
        TextView textView = this.contentView;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("contentView");
        return null;
    }

    public final View getGoSettingView() {
        View view = this.goSettingView;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("goSettingView");
        return null;
    }

    public final void goSetting() {
        FactoryPermissionUtils.openSettingActivity(getContext());
        dismiss();
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_luckycat_ui_RequestPermissionDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        this.mIGoldBoosterDialog.mobShowSuccessEvent(this.mDialogInfo, 0, false);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_luckycat_ui_RequestPermissionDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public final void setCancelView(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.cancelView = view;
    }

    public final void setContentView(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.contentView = textView;
    }

    public final void setGoSettingView(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.goSettingView = view;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_luckycat_ui_RequestPermissionDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_luckycat_ui_RequestPermissionDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(RequestPermissionDialog requestPermissionDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(requestPermissionDialog, false);
        }
        requestPermissionDialog.com_ss_android_ugc_aweme_luckycat_ui_RequestPermissionDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_luckycat_ui_RequestPermissionDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(RequestPermissionDialog requestPermissionDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(requestPermissionDialog, true);
        }
        requestPermissionDialog.com_ss_android_ugc_aweme_luckycat_ui_RequestPermissionDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_luckycat_ui_RequestPermissionDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(RequestPermissionDialog requestPermissionDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(requestPermissionDialog, false);
        }
        requestPermissionDialog.com_ss_android_ugc_aweme_luckycat_ui_RequestPermissionDialog__onStop$___twin___();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_luckycat_ui_RequestPermissionDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_luckycat_ui_RequestPermissionDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_luckycat_ui_RequestPermissionDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_luckycat_ui_RequestPermissionDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_luckycat_ui_RequestPermissionDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_luckycat_ui_RequestPermissionDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_luckycat_ui_RequestPermissionDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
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

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_luckycat_ui_RequestPermissionDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_luckycat_ui_RequestPermissionDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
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
        setContentView(R.layout.__res_0x7f0d14c5);
        this.mIGoldBoosterDialog.mobTriggerEvent(null, this.mDialogInfo, false);
        View viewFindViewById = findViewById(R.id.vu6);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        setCancelView(viewFindViewById);
        View viewFindViewById2 = findViewById(R.id.vu8);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        setGoSettingView(viewFindViewById2);
        View viewFindViewById3 = findViewById(R.id.vu7);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        setContentView((TextView) viewFindViewById3);
        String string = getContext().getString(R.string.__res_0x7f1136d6);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{this.permissionName}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        getContentView().setText(str);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getCancelView(), new ACListenerS50S0100000_13(this, 209));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getGoSettingView(), new ACListenerS50S0100000_13(this, 210));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RequestPermissionDialog(Context context, String name) {
        super(context, android.R.style.Theme.Translucent.NoTitleBar);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(name, "name");
        this.permissionName = "";
        this.mIGoldBoosterDialog = GoldBoosterDialogDowngradeImpl.LIZ();
        this.mDialogInfo = new C0WJ2(PopType.POP_TYPE_NATIVE, PopKey.REQUEST_PERMISSION.getValue(), -1);
        this.permissionName = name;
    }
}
