package com.bytedance.android.livesdk.widget;

import X.C1254790ieI;
import X.C1261570ipE;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C818860VxZ;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.ui.LiveDoubleColorBallAnimationView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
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
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public class LiveLoadingDialog extends Dialog {
    public LinearLayout bgView;
    public ImageView ivLoading;
    public LiveDoubleColorBallAnimationView mDmtStatusView;
    public String mLoadingText;
    public TextView mLoadingTv;

    public void com_bytedance_android_livesdk_widget_LiveLoadingDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_livesdk_widget_LiveLoadingDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_livesdk_widget_LiveLoadingDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_livesdk_widget_LiveLoadingDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_livesdk_widget_LiveLoadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_livesdk_widget_LiveLoadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_livesdk_widget_LiveLoadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public void showLoadingText() {
        TextView textView = this.mLoadingTv;
        if (textView != null) {
            textView.setVisibility(0);
            this.mLoadingTv.setText(this.mLoadingText);
        }
    }

    public void rotate() {
        ImageView imageView = this.ivLoading;
        if (imageView != null) {
            imageView.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.ttlive_loading_dialog_animation));
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        ImageView imageView = this.ivLoading;
        if (imageView != null) {
            imageView.clearAnimation();
        }
        if (getOwnerActivity() != null && !getOwnerActivity().isFinishing()) {
            try {
                super.dismiss();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.w.liv404", "dis", "java/lang/Exception", ProfileManager.VERSION);
            }
            LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView = this.mDmtStatusView;
            if (liveDoubleColorBallAnimationView != null) {
                liveDoubleColorBallAnimationView.setVisibility(8);
            }
        }
    }

    @Override // android.app.Dialog
    public void show() {
        if (getOwnerActivity() != null && !getOwnerActivity().isFinishing()) {
            INVOKESPECIAL_com_bytedance_android_livesdk_widget_LiveLoadingDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
            LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView = this.mDmtStatusView;
            if (liveDoubleColorBallAnimationView != null) {
                liveDoubleColorBallAnimationView.setVisibility(0);
            }
            rotate();
            showLoadingText();
        }
    }

    public void setLoadingText(String str) {
        this.mLoadingText = str;
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_widget_LiveLoadingDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public LiveLoadingDialog(Activity activity) {
        super(activity, R.style.__res_0x7f120b91);
        setOwnerActivity(activity);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_widget_LiveLoadingDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_livesdk_widget_LiveLoadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(LiveLoadingDialog liveLoadingDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(liveLoadingDialog, false);
        }
        liveLoadingDialog.com_bytedance_android_livesdk_widget_LiveLoadingDialog__hide$___twin___();
    }

    public static void com_bytedance_android_livesdk_widget_LiveLoadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(LiveLoadingDialog liveLoadingDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(liveLoadingDialog, true);
        }
        liveLoadingDialog.com_bytedance_android_livesdk_widget_LiveLoadingDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_livesdk_widget_LiveLoadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(LiveLoadingDialog liveLoadingDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(liveLoadingDialog, false);
        }
        liveLoadingDialog.com_bytedance_android_livesdk_widget_LiveLoadingDialog__onStop$___twin___();
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_widget_LiveLoadingDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_bytedance_android_livesdk_widget_LiveLoadingDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_widget_LiveLoadingDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_livesdk_widget_LiveLoadingDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_livesdk_widget_LiveLoadingDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_widget_LiveLoadingDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_livesdk_widget_LiveLoadingDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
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
        setContentView(R.layout.__res_0x7f0d3e2a);
        this.bgView = (LinearLayout) findViewById(R.id.byu);
        this.mDmtStatusView = (LiveDoubleColorBallAnimationView) findViewById(R.id.ek7);
        this.mLoadingTv = (TextView) findViewById(R.id.gb4);
        this.ivLoading = (ImageView) findViewById(R.id.kf__res_0x7f0a4712);
    }

    public void setEnableClickOutSideDismiss(Boolean bool) {
        if (this.bgView == null) {
            return;
        }
        if (bool.booleanValue()) {
            this.bgView.setClickable(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.bgView, new ACListenerS40S0100000_2(this, 842));
        } else {
            this.bgView.setClickable(false);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_widget_LiveLoadingDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_bytedance_android_livesdk_widget_LiveLoadingDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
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
