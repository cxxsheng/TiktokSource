package com.ss.android.ugc.aweme.im.sdk.chat.gameinvite;

import X.C1254790ieI;
import X.C1261570ipE;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C558860LpB;
import X.C818860VxZ;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.qmi.handler.base.QmiHandler;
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
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.subjects.PublishSubject;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LoadingStatusCanCloseDialog extends Dialog {
    public ImageView closeBtn;
    public final Handler handler;
    public String loadingText;
    public DmtTextView loadingTextView;
    public final PublishSubject<Boolean> notify;

    public void com_ss_android_ugc_aweme_im_sdk_chat_gameinvite_LoadingStatusCanCloseDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_im_sdk_chat_gameinvite_LoadingStatusCanCloseDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_im_sdk_chat_gameinvite_LoadingStatusCanCloseDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_im_sdk_chat_gameinvite_LoadingStatusCanCloseDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_im_sdk_chat_gameinvite_LoadingStatusCanCloseDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_im_sdk_chat_gameinvite_LoadingStatusCanCloseDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_im_sdk_chat_gameinvite_LoadingStatusCanCloseDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    @Override // android.app.Dialog
    public boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return true;
    }

    public final PublishSubject<Boolean> getNotify() {
        return this.notify;
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        super.onBackPressed();
        this.notify.onNext(Boolean.TRUE);
    }

    private final void init() {
        setContentView(R.layout.__res_0x7f0d1795);
        ((DmtStatusView) findViewById(R.id.uje)).setBuilder(DmtStatusView.Builder.createDefaultBuilder(getContext()));
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (getOwnerActivity() != null) {
            Activity ownerActivity = getOwnerActivity();
            Intrinsics.checkNotNull(ownerActivity);
            if (!ownerActivity.isFinishing()) {
                QmiHandler.removeCallbacksAndMessages2(this.handler, null);
                super.dismiss();
                DmtStatusView dmtStatusView = (DmtStatusView) findViewById(R.id.uje);
                if (dmtStatusView != null) {
                    dmtStatusView.reset();
                }
                View viewFindViewById = findViewById(R.id.uje);
                if (viewFindViewById != null) {
                    viewFindViewById.setVisibility(8);
                }
            }
        }
    }

    @Override // android.app.Dialog
    public void show() {
        if (getOwnerActivity() != null) {
            Activity ownerActivity = getOwnerActivity();
            Intrinsics.checkNotNull(ownerActivity);
            if (!ownerActivity.isFinishing()) {
                INVOKESPECIAL_com_ss_android_ugc_aweme_im_sdk_chat_gameinvite_LoadingStatusCanCloseDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
                ((DmtStatusView) findViewById(R.id.uje)).showLoading();
            }
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_sdk_chat_gameinvite_LoadingStatusCanCloseDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public final void setLoadingText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.loadingText = text;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_sdk_chat_gameinvite_LoadingStatusCanCloseDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_im_sdk_chat_gameinvite_LoadingStatusCanCloseDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(LoadingStatusCanCloseDialog loadingStatusCanCloseDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(loadingStatusCanCloseDialog, false);
        }
        loadingStatusCanCloseDialog.com_ss_android_ugc_aweme_im_sdk_chat_gameinvite_LoadingStatusCanCloseDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_im_sdk_chat_gameinvite_LoadingStatusCanCloseDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(LoadingStatusCanCloseDialog loadingStatusCanCloseDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(loadingStatusCanCloseDialog, true);
        }
        loadingStatusCanCloseDialog.com_ss_android_ugc_aweme_im_sdk_chat_gameinvite_LoadingStatusCanCloseDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_im_sdk_chat_gameinvite_LoadingStatusCanCloseDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(LoadingStatusCanCloseDialog loadingStatusCanCloseDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(loadingStatusCanCloseDialog, false);
        }
        loadingStatusCanCloseDialog.com_ss_android_ugc_aweme_im_sdk_chat_gameinvite_LoadingStatusCanCloseDialog__onStop$___twin___();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_sdk_chat_gameinvite_LoadingStatusCanCloseDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_im_sdk_chat_gameinvite_LoadingStatusCanCloseDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_sdk_chat_gameinvite_LoadingStatusCanCloseDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_im_sdk_chat_gameinvite_LoadingStatusCanCloseDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_im_sdk_chat_gameinvite_LoadingStatusCanCloseDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_sdk_chat_gameinvite_LoadingStatusCanCloseDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_im_sdk_chat_gameinvite_LoadingStatusCanCloseDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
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
        init();
        DmtTextView dmtTextView = (DmtTextView) findViewById(R.id.y1g);
        this.loadingTextView = dmtTextView;
        String str = this.loadingText;
        if (str != null && dmtTextView != null) {
            dmtTextView.setText(str);
        }
        ImageView imageView = (ImageView) findViewById(R.id.nn);
        this.closeBtn = imageView;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 2652));
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_sdk_chat_gameinvite_LoadingStatusCanCloseDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_im_sdk_chat_gameinvite_LoadingStatusCanCloseDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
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

    public final void showDelay(String tips, long j) {
        Intrinsics.checkNotNullParameter(tips, "tips");
        this.loadingText = tips;
        this.handler.postDelayed(new Runnable() { // from class: X.058T
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.getOwnerActivity() != null) {
                    Activity ownerActivity = this.a.getOwnerActivity();
                    Intrinsics.checkNotNull(ownerActivity);
                    if (!ownerActivity.isDestroyed()) {
                        Activity ownerActivity2 = this.a.getOwnerActivity();
                        Intrinsics.checkNotNull(ownerActivity2);
                        if (!ownerActivity2.isFinishing()) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this.a);
                        }
                    }
                }
            }
        }, j);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadingStatusCanCloseDialog(Activity context, PublishSubject<Boolean> notify) {
        super(context, R.style.__res_0x7f1208e3);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(notify, "notify");
        this.notify = notify;
        TransmitHandler transmitHandler = new TransmitHandler(C558860LpB.LIZ());
        QmiHandler.setName2(transmitHandler, "LoadingStatusCanCloseDialog_<init>_handler");
        this.handler = transmitHandler;
        setOwnerActivity(context);
    }
}
