package com.ss.android.excitingvideo.interstitial;

import X.C1254790ieI;
import X.C1865307Ce;
import X.C21463218sN;
import X.C2252511CzG;
import X.C2252541CzJ;
import android.app.Dialog;
import android.content.Context;
import androidx.appcompat.app.AlertDialog;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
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

/* loaded from: classes13.dex */
public final class InterstitialAdDialog extends AlertDialog {
    public final C21463218sN adView;

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        C21463218sN c21463218sN = this.adView;
        c21463218sN.p = false;
        c21463218sN.LJFF("showOver", null);
        c21463218sN.LJFF("onAdShowOver", null);
        c21463218sN.LJI();
        super.dismiss();
    }

    @Override // android.app.Dialog
    public void show() {
        C21463218sN c21463218sN = this.adView;
        c21463218sN.p = true;
        c21463218sN.LJFF("show", null);
        c21463218sN.LJFF("onAdShow", null);
        c21463218sN.LIZ();
        INVOKESPECIAL_com_ss_android_excitingvideo_interstitial_InterstitialAdDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
    }

    public static void INVOKESPECIAL_com_ss_android_excitingvideo_interstitial_InterstitialAdDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(AlertDialog alertDialog) {
        super.show();
        DialogLancet.injectIfEnable(alertDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_excitingvideo_interstitial_InterstitialAdDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(AlertDialog alertDialog) {
        INVOKESPECIAL_com_ss_android_excitingvideo_interstitial_InterstitialAdDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(alertDialog);
        C1254790ieI.LIZ(alertDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_excitingvideo_interstitial_InterstitialAdDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(AlertDialog alertDialog) {
        Intrinsics.checkNotNull(alertDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(alertDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(alertDialog);
        }
        INVOKESPECIAL_com_ss_android_excitingvideo_interstitial_InterstitialAdDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(alertDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_excitingvideo_interstitial_InterstitialAdDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(AlertDialog alertDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_excitingvideo_interstitial_InterstitialAdDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(alertDialog);
        } else {
            ModalEventMonitor.record(3, alertDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_excitingvideo_interstitial_InterstitialAdDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(alertDialog);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_excitingvideo_interstitial_InterstitialAdDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(AlertDialog alertDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_excitingvideo_interstitial_InterstitialAdDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(alertDialog);
        if (alertDialog instanceof com.bytedance.ies.uikit.dialog.AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((alertDialog instanceof BottomSheetDialog) || (alertDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (alertDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(alertDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(alertDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_excitingvideo_interstitial_InterstitialAdDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(AlertDialog alertDialog) {
        INVOKESPECIAL_com_ss_android_excitingvideo_interstitial_InterstitialAdDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(alertDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((alertDialog instanceof Dialog) && alertDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(alertDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (alertDialog instanceof Dialog) && alertDialog != null) {
                c2252541CzJ.LJIIIIZZ(alertDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (alertDialog instanceof Dialog) && alertDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(alertDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (alertDialog instanceof Dialog) && alertDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(alertDialog));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InterstitialAdDialog(Context context, C21463218sN adView) {
        super(context, R.style.__res_0x7f12090d);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adView, "adView");
        this.adView = adView;
        setView(adView);
    }
}
