package com.ss.android.ugc.aweme.teen.fallback.feed.ui;

import O.O;
import X.C05HK;
import X.C1254790ieI;
import X.C1261570ipE;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C818860VxZ;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.dux.drawable.DoubleColorBallAnimationView;
import com.bytedance.dux.tools.ToolsExtKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.qmi.handler.base.QmiHandler;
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
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class FallbackFakeLoadingDialog extends Dialog implements WeakHandler.IHandler {
    public static final C05HK Companion = new Object() { // from class: X.05HK
    };
    public final int MSG_AUTO_CANCEL;
    public View cancelView;
    public DoubleColorBallAnimationView loadingView;
    public final WeakHandler weakHandler;

    public void com_ss_android_ugc_aweme_teen_fallback_feed_ui_FallbackFakeLoadingDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_teen_fallback_feed_ui_FallbackFakeLoadingDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_teen_fallback_feed_ui_FallbackFakeLoadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_teen_fallback_feed_ui_FallbackFakeLoadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_teen_fallback_feed_ui_FallbackFakeLoadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public void com_ss_android_ugc_aweme_teen_fallback_feed_ui_FallbackFakeLoadingDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_teen_fallback_feed_ui_FallbackFakeLoadingDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        this.weakHandler.sendEmptyMessageDelayed(this.MSG_AUTO_CANCEL, 5000L);
    }

    @Override // android.app.Dialog
    public void show() {
        DoubleColorBallAnimationView doubleColorBallAnimationView;
        INVOKESPECIAL_com_ss_android_ugc_aweme_teen_fallback_feed_ui_FallbackFakeLoadingDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        try {
            DoubleColorBallAnimationView doubleColorBallAnimationView2 = this.loadingView;
            if (doubleColorBallAnimationView2 != null && doubleColorBallAnimationView2.LIZJ() && (doubleColorBallAnimationView = this.loadingView) != null) {
                doubleColorBallAnimationView.startAnimate();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.fal.f.ui.fal2", "s", "java/lang/Exception", ProfileManager.VERSION);
            ToolsExtKt.LIZ(O.C("Try exception occur ", e.getMessage()));
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_teen_fallback_feed_ui_FallbackFakeLoadingDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_teen_fallback_feed_ui_FallbackFakeLoadingDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_teen_fallback_feed_ui_FallbackFakeLoadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(FallbackFakeLoadingDialog fallbackFakeLoadingDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(fallbackFakeLoadingDialog, false);
        }
        fallbackFakeLoadingDialog.com_ss_android_ugc_aweme_teen_fallback_feed_ui_FallbackFakeLoadingDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_teen_fallback_feed_ui_FallbackFakeLoadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(FallbackFakeLoadingDialog fallbackFakeLoadingDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(fallbackFakeLoadingDialog, true);
        }
        fallbackFakeLoadingDialog.com_ss_android_ugc_aweme_teen_fallback_feed_ui_FallbackFakeLoadingDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_teen_fallback_feed_ui_FallbackFakeLoadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(FallbackFakeLoadingDialog fallbackFakeLoadingDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(fallbackFakeLoadingDialog, false);
        }
        fallbackFakeLoadingDialog.com_ss_android_ugc_aweme_teen_fallback_feed_ui_FallbackFakeLoadingDialog__onStop$___twin___();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_teen_fallback_feed_ui_FallbackFakeLoadingDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_teen_fallback_feed_ui_FallbackFakeLoadingDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_teen_fallback_feed_ui_FallbackFakeLoadingDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_teen_fallback_feed_ui_FallbackFakeLoadingDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_teen_fallback_feed_ui_FallbackFakeLoadingDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public void handleMsg(Message message) {
        try {
            dismiss();
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.te.fal.f.ui.fal2", "hms", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_teen_fallback_feed_ui_FallbackFakeLoadingDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_teen_fallback_feed_ui_FallbackFakeLoadingDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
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

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d3682);
        setCanceledOnTouchOutside(true);
        this.loadingView = (DoubleColorBallAnimationView) findViewById(R.id.z7z);
        View viewFindViewById = findViewById(R.id.f2e);
        this.cancelView = viewFindViewById;
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 4144));
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_teen_fallback_feed_ui_FallbackFakeLoadingDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_teen_fallback_feed_ui_FallbackFakeLoadingDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FallbackFakeLoadingDialog(Context context, int i) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.MSG_AUTO_CANCEL = 1;
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "FallbackFakeLoadingDialog_<init>_weakHandler");
        this.weakHandler = weakHandler;
    }
}
