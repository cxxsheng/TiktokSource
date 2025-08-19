package com.ss.android.ugc.aweme.compliance.protection.teenmode.utils;

import X.C020P;
import X.C1315250kDo;
import X.C1315910kEs;
import X.InterfaceC1313670kBG;
import android.app.Activity;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.common.ComplianceManager;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageEERefactorExp;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.presenter.TeenagerModePresenter;
import com.ss.android.ugc.aweme.compliance.protection.timelock.ui.SetTimeLockActivity;
import com.ss.android.ugc.aweme.compliance.protection.widgets.DmtStatusViewDialog;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS553S0200000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenModeQuickEntranceSwitchHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(Activity activity, final C1315910kEs token) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(token, "token");
        TeenagerModePresenter teenagerModePresenter = new TeenagerModePresenter();
        final DmtStatusViewDialog dmtStatusViewDialog = new DmtStatusViewDialog(activity);
        teenagerModePresenter.LIZJ = new InterfaceC1313670kBG() { // from class: com.ss.android.ugc.aweme.compliance.protection.teenmode.utils.TeenModeQuickEntranceSwitchHelper$enterTeenModeWithQuickSwitch$1
            @Override // X.InterfaceC1313670kBG
            public final void onFailed() {
                dmtStatusViewDialog.dismiss();
            }

            @Override // X.InterfaceC1313670kBG
            public final void onSuccess() {
                dmtStatusViewDialog.dismiss();
                C020P.LIZ("TeenModeQuickEntranceSwitchHelper enterTeenModeWithQuickSwitch onSuccess");
                Lazy lazy = TeenageEERefactorExp.LIZ;
                TeenageEERefactorExp.LIZ(new ALambdaS859S0100000_28(token, 183), new ALambdaS859S0100000_28(token, 184));
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(dmtStatusViewDialog);
        Lazy lazy = TeenageEERefactorExp.LIZ;
        TeenageEERefactorExp.LIZ(AFLambdaS326S0000000_28.get$arr$(223), AFLambdaS326S0000000_28.get$arr$(224));
        teenagerModePresenter.LIZIZ(null, 1, 1, new ALambdaS553S0200000_28(dmtStatusViewDialog, activity, 34));
    }

    public static void LIZJ(Activity settingActivity, String enterFrom) {
        Intrinsics.checkNotNullParameter(settingActivity, "settingActivity");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        ALog.i("TeenModeQuickEntranceSwitchHelper", "open teen mode by quick entrance");
        ComplianceManager complianceManager = ComplianceManager.LIZ;
        if (ComplianceManager.LJIILIIL()) {
            C1315250kDo.LJIIJ(settingActivity);
            return;
        }
        Intent intent = new Intent(settingActivity, (Class<?>) SetTimeLockActivity.class);
        intent.putExtra("SetTimeLockActivityKeyType", 1);
        intent.putExtra("SetTimeLockActivityKeyFromParent", false);
        intent.putExtra("SetTimeLockActivityKeyFromQuickEntrance", true);
        intent.putExtra("enter_from", enterFrom);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(settingActivity, intent);
    }

    public static void LIZ(Activity activity, String enterFrom, Function0 function0) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        TeenagerModePresenter teenagerModePresenter = new TeenagerModePresenter();
        final DmtStatusViewDialog dmtStatusViewDialog = new DmtStatusViewDialog(activity);
        teenagerModePresenter.LIZJ = new InterfaceC1313670kBG() { // from class: com.ss.android.ugc.aweme.compliance.protection.teenmode.utils.TeenModeQuickEntranceSwitchHelper$enterTeenModeFromIntroPage$1
            @Override // X.InterfaceC1313670kBG
            public final void onFailed() {
                dmtStatusViewDialog.dismiss();
            }

            @Override // X.InterfaceC1313670kBG
            public final void onSuccess() {
                dmtStatusViewDialog.dismiss();
                Lazy lazy = TeenageEERefactorExp.LIZ;
                TeenageEERefactorExp.LIZ(AFLambdaS326S0000000_28.get$arr$(221), AFLambdaS326S0000000_28.get$arr$(222));
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(dmtStatusViewDialog);
        C1315250kDo.LJIILJJIL(enterFrom);
        teenagerModePresenter.LIZIZ(null, 1, 1, new ALambdaS553S0200000_28(dmtStatusViewDialog, (DmtStatusViewDialog) function0, (Function0<Unit>) 33));
    }
}
