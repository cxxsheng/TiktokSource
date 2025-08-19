package com.ss.android.ugc.aweme.recall;

import X.C0VO9;
import X.C1254790ieI;
import X.C15LJ;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.InterfaceC2206011BFk;
import X.InterfaceC2209291BSa;
import X.RunnableC541601x5;
import Y.AConsumerS118S0100000_31;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public class BaseRecallPersonalRecommendDialog extends BottomSheetDialog {
    public final String enterFrom;
    public final RecallPersonalRecommendScene scene;

    public final void onClosed() {
        dismiss();
        C15LJ.LIZ(this.enterFrom, "close");
    }

    public final void onDeny() {
        dismiss();
        Lazy lazy = RecallPersonalRecommendStrategy.LIZ;
        RecallPersonalRecommendStrategy.LIZ(this.scene);
        C15LJ.LIZ(this.enterFrom, "hold_on");
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_recall_BaseRecallPersonalRecommendDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        Lazy lazy = RecallPersonalRecommendStrategy.LIZ;
        RecallPersonalRecommendStrategy.LIZLLL(this.scene);
        String enterFrom = this.enterFrom;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        C0VO9.LIZ(new RunnableC541601x5(enterFrom));
    }

    public final void openPersonalRecommend() {
        ComplianceServiceProvider.businessService().changePersonalRecommendStatusObservable(true, new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.recall.BaseRecallPersonalRecommendDialog$openPersonalRecommend$ignoreDisposable$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 1;
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS118S0100000_31((Function1) new ALambdaS915S0100000_31(this, 197), 29), new AConsumerS118S0100000_31((Function1) AFLambdaS356S0000000_4.get$arr$(543), 29));
        dismiss();
        C15LJ.LIZ(this.enterFrom, "open");
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_recall_BaseRecallPersonalRecommendDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        super.show();
        DialogLancet.injectIfEnable(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_recall_BaseRecallPersonalRecommendDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(BottomSheetDialog bottomSheetDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_recall_BaseRecallPersonalRecommendDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(bottomSheetDialog);
        C1254790ieI.LIZ(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_recall_BaseRecallPersonalRecommendDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(BottomSheetDialog bottomSheetDialog) {
        Intrinsics.checkNotNull(bottomSheetDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(bottomSheetDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(bottomSheetDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_recall_BaseRecallPersonalRecommendDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_recall_BaseRecallPersonalRecommendDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(BottomSheetDialog bottomSheetDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_recall_BaseRecallPersonalRecommendDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomSheetDialog);
        } else {
            ModalEventMonitor.record(3, bottomSheetDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_recall_BaseRecallPersonalRecommendDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomSheetDialog);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void tryRefresh(Activity activity) {
        IMainActivity iMainActivity;
        InterfaceC2206011BFk iMFSwipeRefreshAbility;
        if ((activity instanceof IMainActivity) && (iMainActivity = (IMainActivity) activity) != null && (iMainActivity.getCurFragment() instanceof InterfaceC2209291BSa) && (iMFSwipeRefreshAbility = EzHomePage.getIMFSwipeRefreshAbility()) != null) {
            iMFSwipeRefreshAbility.lp(3, "");
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_recall_BaseRecallPersonalRecommendDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_recall_BaseRecallPersonalRecommendDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(bottomSheetDialog);
        if (bottomSheetDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((bottomSheetDialog instanceof BottomSheetDialog) || (bottomSheetDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (bottomSheetDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(bottomSheetDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_recall_BaseRecallPersonalRecommendDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_recall_BaseRecallPersonalRecommendDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(bottomSheetDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((bottomSheetDialog instanceof Dialog) && bottomSheetDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(bottomSheetDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (bottomSheetDialog instanceof Dialog) && bottomSheetDialog != null) {
                c2252541CzJ.LJIIIIZZ(bottomSheetDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (bottomSheetDialog instanceof Dialog) && bottomSheetDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(bottomSheetDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (bottomSheetDialog instanceof Dialog) && bottomSheetDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(bottomSheetDialog));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseRecallPersonalRecommendDialog(Context context, String enterFrom, RecallPersonalRecommendScene scene) {
        super(context, R.style.__res_0x7f120ccc);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.enterFrom = enterFrom;
        this.scene = scene;
    }
}
