package com.ss.android.ugc.aweme.luckycat.ui;

import X.C0WJ2;
import X.C1254790ieI;
import X.C1261570ipE;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C818860VxZ;
import X.C835760Wjj;
import X.InterfaceC549280LZj;
import Y.ACListenerS50S0100000_13;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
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
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class RetainDialog extends Dialog {
    public TextView acceptView;
    public TextView cancelView;
    public TextView contentTextView;
    public Context mContext;
    public final C0WJ2 mDialogInfo;
    public final IGoldBoosterDialog mIGoldBoosterDialog;
    public InterfaceC549280LZj mRetainDialogListener;
    public C835760Wjj mRetainDialogModel;
    public TextView retainTitleView;

    public void com_ss_android_ugc_aweme_luckycat_ui_RetainDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_luckycat_ui_RetainDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_luckycat_ui_RetainDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_luckycat_ui_RetainDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_luckycat_ui_RetainDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_luckycat_ui_RetainDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_luckycat_ui_RetainDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        InterfaceC549280LZj interfaceC549280LZj = this.mRetainDialogListener;
        if (interfaceC549280LZj != null) {
            interfaceC549280LZj.LIZ(this);
        }
    }

    public final TextView getAcceptView() {
        TextView textView = this.acceptView;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("acceptView");
        return null;
    }

    public final TextView getCancelView() {
        TextView textView = this.cancelView;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("cancelView");
        return null;
    }

    public final TextView getContentTextView() {
        TextView textView = this.contentTextView;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("contentTextView");
        return null;
    }

    public final TextView getRetainTitleView() {
        TextView textView = this.retainTitleView;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("retainTitleView");
        return null;
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_luckycat_ui_RetainDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        InterfaceC549280LZj interfaceC549280LZj = this.mRetainDialogListener;
        if (interfaceC549280LZj != null) {
            interfaceC549280LZj.LIZJ(this);
        }
        this.mIGoldBoosterDialog.mobShowSuccessEvent(this.mDialogInfo, 0, false);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_luckycat_ui_RetainDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public final void setAcceptView(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.acceptView = textView;
    }

    public final void setCancelView(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.cancelView = textView;
    }

    public final void setContentTextView(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.contentTextView = textView;
    }

    public final void setRetainTitleView(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.retainTitleView = textView;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_luckycat_ui_RetainDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_luckycat_ui_RetainDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(RetainDialog retainDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(retainDialog, false);
        }
        retainDialog.com_ss_android_ugc_aweme_luckycat_ui_RetainDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_luckycat_ui_RetainDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(RetainDialog retainDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(retainDialog, true);
        }
        retainDialog.com_ss_android_ugc_aweme_luckycat_ui_RetainDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_luckycat_ui_RetainDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(RetainDialog retainDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(retainDialog, false);
        }
        retainDialog.com_ss_android_ugc_aweme_luckycat_ui_RetainDialog__onStop$___twin___();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_luckycat_ui_RetainDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_luckycat_ui_RetainDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_luckycat_ui_RetainDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_luckycat_ui_RetainDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_luckycat_ui_RetainDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RetainDialog(Context mContext) {
        super(mContext, R.style.__res_0x7f120839);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.mContext = mContext;
        this.mIGoldBoosterDialog = GoldBoosterDialogDowngradeImpl.LIZ();
        this.mDialogInfo = new C0WJ2(PopType.POP_TYPE_NATIVE, PopKey.RETAIN.getValue(), -1);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_luckycat_ui_RetainDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_luckycat_ui_RetainDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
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

    public final void bindData(C835760Wjj c835760Wjj) {
        if (c835760Wjj != null) {
            getRetainTitleView().setText(c835760Wjj.LJFF());
            getContentTextView().setText(c835760Wjj.LJ());
            getCancelView().setText(c835760Wjj.LIZLLL());
            getAcceptView().setText(c835760Wjj.LIZ());
        }
    }

    public final void setBackgroundWindowDim(float f) {
        WindowManager.LayoutParams attributes;
        Window window = getWindow();
        if (window != null) {
            attributes = window.getAttributes();
            if (attributes != null) {
                attributes.dimAmount = f;
            }
        } else {
            attributes = null;
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setAttributes(attributes);
        }
        Window window3 = getWindow();
        if (window3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window3, 2);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_luckycat_ui_RetainDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_luckycat_ui_RetainDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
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
        setContentView(R.layout.__res_0x7f0d1487);
        this.mIGoldBoosterDialog.mobTriggerEvent(null, this.mDialogInfo, false);
        setCanceledOnTouchOutside(true);
        setCancelable(true);
        setBackgroundWindowDim(0.5f);
        View viewFindViewById = findViewById(R.id.v6e);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        setRetainTitleView((TextView) viewFindViewById);
        View viewFindViewById2 = findViewById(R.id.v6d);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        setContentTextView((TextView) viewFindViewById2);
        View viewFindViewById3 = findViewById(R.id.v6c);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        setCancelView((TextView) viewFindViewById3);
        View viewFindViewById4 = findViewById(R.id.v6b);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        setAcceptView((TextView) viewFindViewById4);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getCancelView(), new ACListenerS50S0100000_13(this, 211));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getAcceptView(), new ACListenerS50S0100000_13(this, 212));
        bindData(this.mRetainDialogModel);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RetainDialog(Context context, C835760Wjj c835760Wjj) {
        this(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mContext = context;
        this.mRetainDialogModel = c835760Wjj;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RetainDialog(Context context, C835760Wjj c835760Wjj, InterfaceC549280LZj retainDialogListener) {
        this(context, c835760Wjj);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(retainDialogListener, "retainDialogListener");
        this.mContext = context;
        this.mRetainDialogModel = c835760Wjj;
        this.mRetainDialogListener = retainDialogListener;
    }
}
