package com.ss.android.ugc.aweme.familiar.widget;

import X.C1254790ieI;
import X.C1261570ipE;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C818860VxZ;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DoubleColorBallAnimationView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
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
public final class SimpleDoubleBallDialog extends Dialog {
    public final DoubleColorBallAnimationView animationView;

    public void com_ss_android_ugc_aweme_familiar_widget_SimpleDoubleBallDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_familiar_widget_SimpleDoubleBallDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_familiar_widget_SimpleDoubleBallDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_familiar_widget_SimpleDoubleBallDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_familiar_widget_SimpleDoubleBallDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_familiar_widget_SimpleDoubleBallDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_familiar_widget_SimpleDoubleBallDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        this.animationView.LIZJ();
        super.dismiss();
    }

    @Override // android.app.Dialog
    public void show() {
        this.animationView.LIZIZ();
        INVOKESPECIAL_com_ss_android_ugc_aweme_familiar_widget_SimpleDoubleBallDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_familiar_widget_SimpleDoubleBallDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_familiar_widget_SimpleDoubleBallDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_familiar_widget_SimpleDoubleBallDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(SimpleDoubleBallDialog simpleDoubleBallDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(simpleDoubleBallDialog, false);
        }
        simpleDoubleBallDialog.com_ss_android_ugc_aweme_familiar_widget_SimpleDoubleBallDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_familiar_widget_SimpleDoubleBallDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(SimpleDoubleBallDialog simpleDoubleBallDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(simpleDoubleBallDialog, true);
        }
        simpleDoubleBallDialog.com_ss_android_ugc_aweme_familiar_widget_SimpleDoubleBallDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_familiar_widget_SimpleDoubleBallDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(SimpleDoubleBallDialog simpleDoubleBallDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(simpleDoubleBallDialog, false);
        }
        simpleDoubleBallDialog.com_ss_android_ugc_aweme_familiar_widget_SimpleDoubleBallDialog__onStop$___twin___();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimpleDoubleBallDialog(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.animationView = new DoubleColorBallAnimationView(context, null, 0, "social_common_SimpleDoubleBallDialog");
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_familiar_widget_SimpleDoubleBallDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_familiar_widget_SimpleDoubleBallDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_familiar_widget_SimpleDoubleBallDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_familiar_widget_SimpleDoubleBallDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_familiar_widget_SimpleDoubleBallDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_familiar_widget_SimpleDoubleBallDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_familiar_widget_SimpleDoubleBallDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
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

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_familiar_widget_SimpleDoubleBallDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_familiar_widget_SimpleDoubleBallDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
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
        WindowManager.LayoutParams attributes;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        super.onCreate(bundle);
        double d = 40;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.animationView, new FrameLayout.LayoutParams(UnitUtils.dp2px(d), UnitUtils.dp2px(d)));
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.addView(this.animationView);
        setContentView(frameLayout);
        setCancelable(true);
        setCanceledOnTouchOutside(false);
        Window window = getWindow();
        if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setPadding(0, 0, 0, 0);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            attributes = window2.getAttributes();
            if (attributes != null) {
                attributes.dimAmount = 0.1f;
            }
        } else {
            attributes = null;
        }
        Window window3 = getWindow();
        if (window3 != null) {
            window3.setAttributes(attributes);
        }
        Window window4 = getWindow();
        if (window4 != null) {
            window4.setBackgroundDrawable(ContextCompat.getDrawable(getContext(), R.color.transparent));
        }
        Window window5 = getWindow();
        if (window5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window5, 2);
        }
    }
}
