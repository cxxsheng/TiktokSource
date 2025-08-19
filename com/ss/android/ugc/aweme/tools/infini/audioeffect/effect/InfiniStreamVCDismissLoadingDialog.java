package com.ss.android.ugc.aweme.tools.infini.audioeffect.effect;

import X.C1254790ieI;
import X.C1261570ipE;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C818860VxZ;
import Y.ACListenerS40S0100000_2;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.content.Context;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ProgressBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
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
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public final class InfiniStreamVCDismissLoadingDialog extends Dialog {
    public View.OnClickListener closeListener;
    public DuxTextView content;
    public ConstraintLayout mainLayout;
    public final String msg;
    public ProgressBar progressbar;

    public void com_ss_android_ugc_aweme_tools_infini_audioeffect_effect_InfiniStreamVCDismissLoadingDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_tools_infini_audioeffect_effect_InfiniStreamVCDismissLoadingDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_tools_infini_audioeffect_effect_InfiniStreamVCDismissLoadingDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_tools_infini_audioeffect_effect_InfiniStreamVCDismissLoadingDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_tools_infini_audioeffect_effect_InfiniStreamVCDismissLoadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_tools_infini_audioeffect_effect_InfiniStreamVCDismissLoadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_tools_infini_audioeffect_effect_InfiniStreamVCDismissLoadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final DuxTextView getContent() {
        return this.content;
    }

    public final ConstraintLayout getMainLayout() {
        return this.mainLayout;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final ProgressBar getProgressbar() {
        return this.progressbar;
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        View.OnClickListener onClickListener;
        super.onBackPressed();
        ConstraintLayout constraintLayout = this.mainLayout;
        if (constraintLayout != null && (onClickListener = this.closeListener) != null) {
            onClickListener.onClick(constraintLayout);
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        ConstraintLayout constraintLayout = this.mainLayout;
        if (constraintLayout != null) {
            ObjectAnimator duration = ObjectAnimator.ofFloat(constraintLayout, "alpha", constraintLayout.getAlpha(), 0.0f).setDuration(300L);
            Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
            TimonTransmit.android_animation_Animator_addListener(duration, new AnimatorListenerAdapter() { // from class: X.07E3
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }
            });
        }
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_tools_infini_audioeffect_effect_InfiniStreamVCDismissLoadingDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        ConstraintLayout constraintLayout = this.mainLayout;
        if (constraintLayout != null) {
            ObjectAnimator.ofFloat(constraintLayout, "alpha", 0.0f, 1.0f).setDuration(300L).start();
        }
    }

    public final void setContent(DuxTextView duxTextView) {
        this.content = duxTextView;
    }

    public final void setMainLayout(ConstraintLayout constraintLayout) {
        this.mainLayout = constraintLayout;
    }

    public final void setProgressbar(ProgressBar progressBar) {
        this.progressbar = progressBar;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_tools_infini_audioeffect_effect_InfiniStreamVCDismissLoadingDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public final void setOnCloseListener(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.closeListener = listener;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_tools_infini_audioeffect_effect_InfiniStreamVCDismissLoadingDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_tools_infini_audioeffect_effect_InfiniStreamVCDismissLoadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(InfiniStreamVCDismissLoadingDialog infiniStreamVCDismissLoadingDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(infiniStreamVCDismissLoadingDialog, false);
        }
        infiniStreamVCDismissLoadingDialog.com_ss_android_ugc_aweme_tools_infini_audioeffect_effect_InfiniStreamVCDismissLoadingDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_tools_infini_audioeffect_effect_InfiniStreamVCDismissLoadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(InfiniStreamVCDismissLoadingDialog infiniStreamVCDismissLoadingDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(infiniStreamVCDismissLoadingDialog, true);
        }
        infiniStreamVCDismissLoadingDialog.com_ss_android_ugc_aweme_tools_infini_audioeffect_effect_InfiniStreamVCDismissLoadingDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_tools_infini_audioeffect_effect_InfiniStreamVCDismissLoadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(InfiniStreamVCDismissLoadingDialog infiniStreamVCDismissLoadingDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(infiniStreamVCDismissLoadingDialog, false);
        }
        infiniStreamVCDismissLoadingDialog.com_ss_android_ugc_aweme_tools_infini_audioeffect_effect_InfiniStreamVCDismissLoadingDialog__onStop$___twin___();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_tools_infini_audioeffect_effect_InfiniStreamVCDismissLoadingDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_tools_infini_audioeffect_effect_InfiniStreamVCDismissLoadingDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_tools_infini_audioeffect_effect_InfiniStreamVCDismissLoadingDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_tools_infini_audioeffect_effect_InfiniStreamVCDismissLoadingDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_tools_infini_audioeffect_effect_InfiniStreamVCDismissLoadingDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_tools_infini_audioeffect_effect_InfiniStreamVCDismissLoadingDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_tools_infini_audioeffect_effect_InfiniStreamVCDismissLoadingDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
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

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_tools_infini_audioeffect_effect_InfiniStreamVCDismissLoadingDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_tools_infini_audioeffect_effect_InfiniStreamVCDismissLoadingDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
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
        setContentView(R.layout.__res_0x7f0d0bc0);
        this.mainLayout = (ConstraintLayout) findViewById(R.id.qem);
        this.progressbar = (ProgressBar) findViewById(R.id.progress_bar);
        this.content = (DuxTextView) findViewById(R.id.phn);
        ProgressBar progressBar = this.progressbar;
        Intrinsics.checkNotNull(progressBar);
        progressBar.getIndeterminateDrawable().setColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f06145f), PorterDuff.Mode.MULTIPLY);
        setCanceledOnTouchOutside(false);
        if (!TextUtils.isEmpty(this.msg)) {
            UIUtils.setText(this.content, this.msg);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.close), new ACListenerS40S0100000_2(this, 4232));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniStreamVCDismissLoadingDialog(Context context, String str, int i) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.msg = str;
    }
}
