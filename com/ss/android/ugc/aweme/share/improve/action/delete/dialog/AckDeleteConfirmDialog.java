package com.ss.android.ugc.aweme.share.improve.action.delete.dialog;

import X.C0LNP;
import X.C1254790ieI;
import X.C1261570ipE;
import X.C1865307Ce;
import X.C21629419e5;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C818860VxZ;
import X.InterfaceC2238708j8;
import Y.ACListenerS61S0100000_24;
import Y.ACListenerS7S1300000_24;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.util.ToastUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.DeleteItemParam;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public class AckDeleteConfirmDialog extends Dialog {
    public Aweme mAweme;
    public int mDeleteAwemeEditMaxMinuteElapsed;
    public String mEnterFrom;
    public String mRemindText;
    public InterfaceC2238708j8<C21629419e5> onInternalEventListener;
    public boolean showDeleteAndReedit;

    public void com_ss_android_ugc_aweme_share_improve_action_delete_dialog_AckDeleteConfirmDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_share_improve_action_delete_dialog_AckDeleteConfirmDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_share_improve_action_delete_dialog_AckDeleteConfirmDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_share_improve_action_delete_dialog_AckDeleteConfirmDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_share_improve_action_delete_dialog_AckDeleteConfirmDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_share_improve_action_delete_dialog_AckDeleteConfirmDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_share_improve_action_delete_dialog_AckDeleteConfirmDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    @Override // android.app.Dialog
    public void show() {
        mobDeletePanelShow();
        INVOKESPECIAL_com_ss_android_ugc_aweme_share_improve_action_delete_dialog_AckDeleteConfirmDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
    }

    private void init() {
        Window window = getWindow();
        window.requestFeature(1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).setPadding(0, 0, 0, 0);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -2;
        attributes.windowAnimations = R.style.__res_0x7f12073e;
        attributes.gravity = 80;
        window.setAttributes(attributes);
        window.setBackgroundDrawableResource(android.R.color.transparent);
    }

    private void mobCancelDeleteVideo() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.mEnterFrom);
        eventMapBuilderNewBuilder.appendParam("type", "video_redpacket");
        Aweme aweme = this.mAweme;
        if (aweme != null) {
            eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
            eventMapBuilderNewBuilder.appendParam("impr_id", this.mAweme.getRequestId());
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("cancel_delete_video", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.share.improve.action.delete.dialog.AckDeleteConfirmDialog", "com.ss.android.ugc.aweme.share.improve.action.delete.dialog.AckDeleteConfirmDialog", "mobCancelDeleteVideo", "()V", "0");
    }

    private void mobConfirmDeleteVideo() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.mEnterFrom);
        eventMapBuilderNewBuilder.appendParam("type", "video_redpacket");
        Aweme aweme = this.mAweme;
        if (aweme != null) {
            eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
            eventMapBuilderNewBuilder.appendParam("impr_id", this.mAweme.getRequestId());
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("confirm_delete_video", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.share.improve.action.delete.dialog.AckDeleteConfirmDialog", "com.ss.android.ugc.aweme.share.improve.action.delete.dialog.AckDeleteConfirmDialog", "mobConfirmDeleteVideo", "()V", "0");
    }

    private void mobDeleteAndReedit() {
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("tab_name", "re_edit");
        eventMapBuilder.appendParam("enter_from", this.mEnterFrom);
        eventMapBuilder.appendParam("group_id", this.mAweme.getAid());
        eventMapBuilder.appendParam("author_id", this.mAweme.getAuthorUid());
        eventMapBuilder.appendParam("aweme_type", this.mAweme.getAwemeType());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("confirm_video_setting", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.share.improve.action.delete.dialog.AckDeleteConfirmDialog", "com.ss.android.ugc.aweme.share.improve.action.delete.dialog.AckDeleteConfirmDialog", "mobDeleteAndReedit", "()V", "0");
    }

    private void mobDeletePanelShow() {
        boolean z = this.showDeleteAndReedit;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.mEnterFrom);
        eventMapBuilderNewBuilder.appendParam("group_id", this.mAweme.getAid());
        eventMapBuilderNewBuilder.appendParam("author_id", this.mAweme.getAuthorUid());
        eventMapBuilderNewBuilder.appendParam("aweme_type", this.mAweme.getAwemeType());
        eventMapBuilderNewBuilder.appendParam("is_re_edit", z ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("is_private", 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("delete_panel_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.share.improve.action.delete.dialog.AckDeleteConfirmDialog", "com.ss.android.ugc.aweme.share.improve.action.delete.dialog.AckDeleteConfirmDialog", "mobDeletePanelShow", "()V", "0");
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_share_improve_action_delete_dialog_AckDeleteConfirmDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    private C0LNP getReeditCallback(final Function1<Activity, Unit> function1) {
        return new C0LNP() { // from class: X.07lr
            @Override // X.C0LNP
            public final void LIZIZ() {
            }

            @Override // X.C0LNP
            public final boolean LIZ(Object obj) {
                if (obj instanceof Activity) {
                    Activity activity = (Activity) obj;
                    if (function1 != null && !activity.isFinishing() && !activity.isDestroyed()) {
                        function1.invoke(activity);
                        return true;
                    }
                    return false;
                }
                return false;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$1(View view) {
        mobCancelDeleteVideo();
        dismiss();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_share_improve_action_delete_dialog_AckDeleteConfirmDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_share_improve_action_delete_dialog_AckDeleteConfirmDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(AckDeleteConfirmDialog ackDeleteConfirmDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(ackDeleteConfirmDialog, false);
        }
        ackDeleteConfirmDialog.com_ss_android_ugc_aweme_share_improve_action_delete_dialog_AckDeleteConfirmDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_share_improve_action_delete_dialog_AckDeleteConfirmDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(AckDeleteConfirmDialog ackDeleteConfirmDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(ackDeleteConfirmDialog, true);
        }
        ackDeleteConfirmDialog.com_ss_android_ugc_aweme_share_improve_action_delete_dialog_AckDeleteConfirmDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_share_improve_action_delete_dialog_AckDeleteConfirmDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(AckDeleteConfirmDialog ackDeleteConfirmDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(ackDeleteConfirmDialog, false);
        }
        ackDeleteConfirmDialog.com_ss_android_ugc_aweme_share_improve_action_delete_dialog_AckDeleteConfirmDialog__onStop$___twin___();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_share_improve_action_delete_dialog_AckDeleteConfirmDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_share_improve_action_delete_dialog_AckDeleteConfirmDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_share_improve_action_delete_dialog_AckDeleteConfirmDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_share_improve_action_delete_dialog_AckDeleteConfirmDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_share_improve_action_delete_dialog_AckDeleteConfirmDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$2(View view) {
        mobConfirmDeleteVideo();
        InterfaceC2238708j8<C21629419e5> interfaceC2238708j8 = this.onInternalEventListener;
        if (interfaceC2238708j8 != null) {
            interfaceC2238708j8.onInternalEvent(new C21629419e5(2, this.mAweme));
        }
        dismiss();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_share_improve_action_delete_dialog_AckDeleteConfirmDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_share_improve_action_delete_dialog_AckDeleteConfirmDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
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

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_share_improve_action_delete_dialog_AckDeleteConfirmDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_share_improve_action_delete_dialog_AckDeleteConfirmDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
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
        setContentView(R.layout.__res_0x7f0d0b64);
        TextView textView = (TextView) findViewById(R.id._1lu_res_0x7f0ab39b);
        View viewFindViewById = findViewById(R.id._1ls_res_0x7f0ab399);
        View viewFindViewById2 = findViewById(R.id._1lr_res_0x7f0ab398);
        IExternalService orNull = IExternalService.Companion.getOrNull();
        String aid = this.mAweme.getAid();
        if (orNull != null && aid != null && orNull.publishService().getEditAction(aid, false, false) != null) {
            this.showDeleteAndReedit = true;
        }
        TextView textView2 = (TextView) findViewById(R.id._1lt_res_0x7f0ab39a);
        if (this.showDeleteAndReedit) {
            textView2.setText("删除并重新编辑");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS7S1300000_24(this, orNull, aid, textView2, 0));
        } else {
            textView2.setVisibility(8);
            findViewById(R.id.oti).setVisibility(8);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS61S0100000_24(this, 1));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS61S0100000_24(this, 2));
        textView.setText(this.mRemindText);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0(IExternalService iExternalService, String str, TextView textView, View view) {
        mobDeleteAndReedit();
        if (this.mDeleteAwemeEditMaxMinuteElapsed != -1) {
            Context context = getContext();
            ToastUtils.INSTANCE.showToast(context, context.getString(R.string.__res_0x7f1174f8, Integer.valueOf(this.mDeleteAwemeEditMaxMinuteElapsed)), 1);
            return;
        }
        Function1<Activity, Unit> editAction = iExternalService.publishService().getEditAction(str, true, true);
        if (editAction == null) {
            this.mDeleteAwemeEditMaxMinuteElapsed = iExternalService.publishService().publishedAwemeMaxReeditMinute();
            Context context2 = getContext();
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.TextReverse3));
            ToastUtils.INSTANCE.showToast(context2, context2.getString(R.string.__res_0x7f1174f8, Integer.valueOf(this.mDeleteAwemeEditMaxMinuteElapsed)), 1);
            return;
        }
        InterfaceC2238708j8<C21629419e5> interfaceC2238708j8 = this.onInternalEventListener;
        if (interfaceC2238708j8 != null) {
            interfaceC2238708j8.onInternalEvent(new C21629419e5(2, new DeleteItemParam(this.mAweme, getReeditCallback(editAction))));
        }
        dismiss();
    }

    public AckDeleteConfirmDialog(Context context, Aweme aweme, InterfaceC2238708j8<C21629419e5> interfaceC2238708j8, String str, String str2) {
        super(context);
        this.mDeleteAwemeEditMaxMinuteElapsed = -1;
        this.onInternalEventListener = interfaceC2238708j8;
        this.mAweme = aweme;
        this.mRemindText = str;
        this.mEnterFrom = str2;
        init();
    }
}
