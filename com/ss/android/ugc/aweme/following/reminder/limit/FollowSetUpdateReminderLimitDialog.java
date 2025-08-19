package com.ss.android.ugc.aweme.following.reminder.limit;

import X.C1254790ieI;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import Y.ACListenerS41S0100000_3;
import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.app.AlertDialog;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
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

/* loaded from: classes34.dex */
public final class FollowSetUpdateReminderLimitDialog extends AlertDialog {
    public final String enterFrom;
    public final String uid;

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getUid() {
        return this.uid;
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_following_reminder_limit_FollowSetUpdateReminderLimitDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawableResource(R.color.transparent);
        }
        String enterFrom = this.enterFrom;
        String uid = this.uid;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(uid, "uid");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("action_type", "show");
        eventMapBuilderNewBuilder.appendParam("author_id", uid);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("notification_limit_card", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.reminder.panel.FollowUpdateReminderMobHelper", "com.ss.android.ugc.aweme.following.reminder.panel.FollowUpdateReminderMobHelper", "mobLimitDialogShow", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_following_reminder_limit_FollowSetUpdateReminderLimitDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(AlertDialog alertDialog) {
        super.show();
        DialogLancet.injectIfEnable(alertDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_following_reminder_limit_FollowSetUpdateReminderLimitDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(AlertDialog alertDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_following_reminder_limit_FollowSetUpdateReminderLimitDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(alertDialog);
        C1254790ieI.LIZ(alertDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_following_reminder_limit_FollowSetUpdateReminderLimitDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(AlertDialog alertDialog) {
        Intrinsics.checkNotNull(alertDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(alertDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(alertDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_following_reminder_limit_FollowSetUpdateReminderLimitDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(alertDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_following_reminder_limit_FollowSetUpdateReminderLimitDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(AlertDialog alertDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_following_reminder_limit_FollowSetUpdateReminderLimitDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(alertDialog);
        } else {
            ModalEventMonitor.record(3, alertDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_following_reminder_limit_FollowSetUpdateReminderLimitDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(alertDialog);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_following_reminder_limit_FollowSetUpdateReminderLimitDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(AlertDialog alertDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_following_reminder_limit_FollowSetUpdateReminderLimitDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(alertDialog);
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

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_following_reminder_limit_FollowSetUpdateReminderLimitDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(AlertDialog alertDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_following_reminder_limit_FollowSetUpdateReminderLimitDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(alertDialog);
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
    public FollowSetUpdateReminderLimitDialog(Context context, String enterFrom, String uid) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(uid, "uid");
        this.enterFrom = enterFrom;
        this.uid = uid;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d11ec, (ViewGroup) null);
        setView(viewInflate);
        if (viewInflate != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.f4s);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS41S0100000_3(this, 336));
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.f4v);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS41S0100000_3(this, 337));
            }
        }
    }
}
