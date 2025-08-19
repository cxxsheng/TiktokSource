package com.ss.android.ugc.incentive_publish.shortvideo.view;

import X.C0WJ2;
import X.C1254790ieI;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import Y.ACListenerS50S0100000_13;
import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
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
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public class NewStylePublishSuccessDialog extends PublishCommonDialog {
    public final String bodyText;
    public final int bodyTips;
    public final String buttonText;
    public final int countDownSecond;
    public final String dialogTitle;
    public C0WJ2 mDialogInfo;
    public final IGoldBoosterDialog mIGoldBoosterDialog;
    public final boolean showClose;
    public Disposable timer;

    @Override // com.ss.android.ugc.incentive_publish.shortvideo.view.PublishCommonDialog
    public void doAction() {
        super.doAction();
    }

    public final IGoldBoosterDialog getMIGoldBoosterDialog() {
        return this.mIGoldBoosterDialog;
    }

    @Override // com.ss.android.ugc.incentive_publish.shortvideo.view.PublishCommonDialog, android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_ss_android_ugc_incentive_publish_shortvideo_view_NewStylePublishSuccessDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        this.mIGoldBoosterDialog.mobShowSuccessEvent(this.mDialogInfo, 0, false);
    }

    @Override // com.ss.android.ugc.incentive_publish.shortvideo.view.PublishCommonDialog
    public void setDialogContentView() {
        setContentView(R.layout.__res_0x7f0d1485);
        ((TextView) findViewById(R.id.eny)).setText(this.dialogTitle);
        ((TextView) findViewById(R.id._340_res_0x7f0ac33d)).setText(this.bodyText);
        int i = 0;
        ((TextView) findViewById(R.id._34z_res_0x7f0ac33c)).setText(getActivity().getString(this.bodyTips, Integer.valueOf(this.countDownSecond)));
        ((TextView) findViewById(R.id._336_res_0x7f0ac31b)).setText(this.buttonText);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id._336_res_0x7f0ac31b), new ACListenerS50S0100000_13(this, 263));
        ImageView imageView = (ImageView) findViewById(R.id._34d_res_0x7f0ac326);
        if (!this.showClose) {
            i = 8;
        }
        imageView.setVisibility(i);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id._34d_res_0x7f0ac326), new ACListenerS50S0100000_13(this, 264));
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_incentive_publish_shortvideo_view_NewStylePublishSuccessDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(PublishCommonDialog publishCommonDialog) {
        super.show();
        DialogLancet.injectIfEnable(publishCommonDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_incentive_publish_shortvideo_view_NewStylePublishSuccessDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(PublishCommonDialog publishCommonDialog) {
        INVOKESPECIAL_com_ss_android_ugc_incentive_publish_shortvideo_view_NewStylePublishSuccessDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(publishCommonDialog);
        C1254790ieI.LIZ(publishCommonDialog);
    }

    @Override // com.ss.android.ugc.incentive_publish.shortvideo.view.PublishCommonDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mIGoldBoosterDialog.mobTriggerEvent(null, this.mDialogInfo, false);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_incentive_publish_shortvideo_view_NewStylePublishSuccessDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(PublishCommonDialog publishCommonDialog) {
        Intrinsics.checkNotNull(publishCommonDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(publishCommonDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(publishCommonDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_incentive_publish_shortvideo_view_NewStylePublishSuccessDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(publishCommonDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_incentive_publish_shortvideo_view_NewStylePublishSuccessDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(PublishCommonDialog publishCommonDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_incentive_publish_shortvideo_view_NewStylePublishSuccessDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(publishCommonDialog);
        } else {
            ModalEventMonitor.record(3, publishCommonDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_incentive_publish_shortvideo_view_NewStylePublishSuccessDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(publishCommonDialog);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_incentive_publish_shortvideo_view_NewStylePublishSuccessDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(PublishCommonDialog publishCommonDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_incentive_publish_shortvideo_view_NewStylePublishSuccessDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(publishCommonDialog);
        if (publishCommonDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((publishCommonDialog instanceof BottomSheetDialog) || (publishCommonDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (publishCommonDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(publishCommonDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(publishCommonDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_incentive_publish_shortvideo_view_NewStylePublishSuccessDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(PublishCommonDialog publishCommonDialog) {
        INVOKESPECIAL_com_ss_android_ugc_incentive_publish_shortvideo_view_NewStylePublishSuccessDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(publishCommonDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((publishCommonDialog instanceof Dialog) && publishCommonDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(publishCommonDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (publishCommonDialog instanceof Dialog) && publishCommonDialog != null) {
                c2252541CzJ.LJIIIIZZ(publishCommonDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (publishCommonDialog instanceof Dialog) && publishCommonDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(publishCommonDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (publishCommonDialog instanceof Dialog) && publishCommonDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(publishCommonDialog));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewStylePublishSuccessDialog(int i, Activity activity, String dialogTitle, String bodyText, int i2, String buttonText, boolean z) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(dialogTitle, "dialogTitle");
        Intrinsics.checkNotNullParameter(bodyText, "bodyText");
        Intrinsics.checkNotNullParameter(buttonText, "buttonText");
        this.countDownSecond = i;
        this.dialogTitle = dialogTitle;
        this.bodyText = bodyText;
        this.bodyTips = i2;
        this.buttonText = buttonText;
        this.showClose = z;
        IGoldBoosterDialog iGoldBoosterDialogLIZ = GoldBoosterDialogDowngradeImpl.LIZ();
        Intrinsics.checkNotNullExpressionValue(iGoldBoosterDialogLIZ, "getService(...)");
        this.mIGoldBoosterDialog = iGoldBoosterDialogLIZ;
        this.mDialogInfo = new C0WJ2(PopType.POP_TYPE_NATIVE, PopKey.NEW_STYLE_PUBLISH.getValue(), -1);
    }
}
