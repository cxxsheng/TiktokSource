package com.ss.android.ugc.aweme.goldbooster.retain_dialog;

import O.O;
import X.C1254790ieI;
import X.C1261570ipE;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C296750BdO;
import X.C296760BdP;
import X.C818860VxZ;
import X.InterfaceC13417056u;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.goldbooster_api.taskpage.core_event.IIncentiveCoreEventService;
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
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class RpBackPressInterceptDialog extends Dialog {
    public static final C296750BdO Companion = new Object() { // from class: X.0BdO
    };
    public final Lazy incentiveCoreEventService$delegate;
    public InterfaceC13417056u mInterceptListener;

    public void com_ss_android_ugc_aweme_goldbooster_retain_dialog_RpBackPressInterceptDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_goldbooster_retain_dialog_RpBackPressInterceptDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_goldbooster_retain_dialog_RpBackPressInterceptDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_goldbooster_retain_dialog_RpBackPressInterceptDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_goldbooster_retain_dialog_RpBackPressInterceptDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_goldbooster_retain_dialog_RpBackPressInterceptDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_goldbooster_retain_dialog_RpBackPressInterceptDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final void setInterceptListener(InterfaceC13417056u interfaceC13417056u) {
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_goldbooster_retain_dialog_RpBackPressInterceptDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        notifyInterceptDialogStatus(true);
    }

    private final IIncentiveCoreEventService getIncentiveCoreEventService() {
        Object value = this.incentiveCoreEventService$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (IIncentiveCoreEventService) value;
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        getIncentiveCoreEventService().notifyBehaviorChange("incentive_system_return");
        super.onBackPressed();
    }

    private final void initEvent() {
        View viewFindViewById = findViewById(R.id.wki);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 2291));
        }
        View viewFindViewById2 = findViewById(R.id.wkj);
        if (viewFindViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS40S0100000_2(this, 2292));
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        try {
            super.dismiss();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.go.ret5.rpb", "dis", "java/lang/Throwable", ProfileManager.VERSION);
            ALog.e("RpBackPressInterceptDialog", O.C("dismiss is called, error msg = ", th.getMessage()));
        }
        notifyInterceptDialogStatus(false);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_goldbooster_retain_dialog_RpBackPressInterceptDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_goldbooster_retain_dialog_RpBackPressInterceptDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_goldbooster_retain_dialog_RpBackPressInterceptDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(RpBackPressInterceptDialog rpBackPressInterceptDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(rpBackPressInterceptDialog, false);
        }
        rpBackPressInterceptDialog.com_ss_android_ugc_aweme_goldbooster_retain_dialog_RpBackPressInterceptDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_goldbooster_retain_dialog_RpBackPressInterceptDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(RpBackPressInterceptDialog rpBackPressInterceptDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(rpBackPressInterceptDialog, true);
        }
        rpBackPressInterceptDialog.com_ss_android_ugc_aweme_goldbooster_retain_dialog_RpBackPressInterceptDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_goldbooster_retain_dialog_RpBackPressInterceptDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(RpBackPressInterceptDialog rpBackPressInterceptDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(rpBackPressInterceptDialog, false);
        }
        rpBackPressInterceptDialog.com_ss_android_ugc_aweme_goldbooster_retain_dialog_RpBackPressInterceptDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d03ec);
        initEvent();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RpBackPressInterceptDialog(Context ctx) {
        super(ctx, R.style.__res_0x7f12062e);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.incentiveCoreEventService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(130));
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_goldbooster_retain_dialog_RpBackPressInterceptDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_goldbooster_retain_dialog_RpBackPressInterceptDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_goldbooster_retain_dialog_RpBackPressInterceptDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_goldbooster_retain_dialog_RpBackPressInterceptDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_goldbooster_retain_dialog_RpBackPressInterceptDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_goldbooster_retain_dialog_RpBackPressInterceptDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_goldbooster_retain_dialog_RpBackPressInterceptDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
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

    private final void notifyInterceptDialogStatus(boolean z) {
        getIncentiveCoreEventService().notifyEventChange(new C296760BdP(new Pair("login_page", Boolean.TRUE), new Pair("login_tostay_big_redpacket", Boolean.valueOf(z))));
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_goldbooster_retain_dialog_RpBackPressInterceptDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_goldbooster_retain_dialog_RpBackPressInterceptDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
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
}
