package com.rocket.android.rtc.ui.view;

import X.C1254790ieI;
import X.C1261570ipE;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C818860VxZ;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.xferrari.context.XQContext;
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
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class XrNetworkQualityRemindDialog extends Dialog {
    public final TextView contentText;
    public final View contentView;
    public final Runnable dismissCheckRunnable;
    public long lastShowTimeStamp;

    public void com_rocket_android_rtc_ui_view_XrNetworkQualityRemindDialog__hide$___twin___() {
        super.hide();
    }

    public void com_rocket_android_rtc_ui_view_XrNetworkQualityRemindDialog__onStart$___twin___() {
        INVOKESPECIAL_com_rocket_android_rtc_ui_view_XrNetworkQualityRemindDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_rocket_android_rtc_ui_view_XrNetworkQualityRemindDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_rocket_android_rtc_ui_view_XrNetworkQualityRemindDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_rocket_android_rtc_ui_view_XrNetworkQualityRemindDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_rocket_android_rtc_ui_view_XrNetworkQualityRemindDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        QmiHandler.removeCallbacks2(XQContext.INSTANCE.getMainHandler(), this.dismissCheckRunnable);
        super.dismiss();
    }

    private final void showInternal() {
        INVOKESPECIAL_com_rocket_android_rtc_ui_view_XrNetworkQualityRemindDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        XQContext xQContext = XQContext.INSTANCE;
        QmiHandler.removeCallbacks2(xQContext.getMainHandler(), this.dismissCheckRunnable);
        xQContext.getMainHandler().postDelayed(this.dismissCheckRunnable, 5000L);
    }

    @Override // android.app.Dialog
    public void show() {
        if (System.currentTimeMillis() - this.lastShowTimeStamp > 5000) {
            showInternal();
            this.lastShowTimeStamp = System.currentTimeMillis();
        }
    }

    private final Drawable buildContainerBgDrawable() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(TypedValue.applyDimension(1, 56, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E6393B44"));
        return gradientDrawable;
    }

    public static void INVOKESPECIAL_com_rocket_android_rtc_ui_view_XrNetworkQualityRemindDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public final void setContentText(int i) {
        this.contentText.setText(i);
    }

    public static void INVOKESPECIAL_com_rocket_android_rtc_ui_view_XrNetworkQualityRemindDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_rocket_android_rtc_ui_view_XrNetworkQualityRemindDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(XrNetworkQualityRemindDialog xrNetworkQualityRemindDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(xrNetworkQualityRemindDialog, false);
        }
        xrNetworkQualityRemindDialog.com_rocket_android_rtc_ui_view_XrNetworkQualityRemindDialog__hide$___twin___();
    }

    public static void com_rocket_android_rtc_ui_view_XrNetworkQualityRemindDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(XrNetworkQualityRemindDialog xrNetworkQualityRemindDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(xrNetworkQualityRemindDialog, true);
        }
        xrNetworkQualityRemindDialog.com_rocket_android_rtc_ui_view_XrNetworkQualityRemindDialog__onStart$___twin___();
    }

    public static void com_rocket_android_rtc_ui_view_XrNetworkQualityRemindDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(XrNetworkQualityRemindDialog xrNetworkQualityRemindDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(xrNetworkQualityRemindDialog, false);
        }
        xrNetworkQualityRemindDialog.com_rocket_android_rtc_ui_view_XrNetworkQualityRemindDialog__onStop$___twin___();
    }

    public static void INVOKESPECIAL_com_rocket_android_rtc_ui_view_XrNetworkQualityRemindDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_rocket_android_rtc_ui_view_XrNetworkQualityRemindDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_rocket_android_rtc_ui_view_XrNetworkQualityRemindDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_rocket_android_rtc_ui_view_XrNetworkQualityRemindDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_rocket_android_rtc_ui_view_XrNetworkQualityRemindDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XrNetworkQualityRemindDialog(Context context) {
        super(context, R.style.__res_0x7f120cf1);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d455d, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.contentView = viewInflate;
        this.contentText = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._2rq_res_0x7f0abad6);
        this.dismissCheckRunnable = new Runnable() { // from class: X.07Eo
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.isShowing()) {
                    this.a.dismiss();
                }
            }
        };
    }

    public static void INVOKESPECIAL_com_rocket_android_rtc_ui_view_XrNetworkQualityRemindDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_rocket_android_rtc_ui_view_XrNetworkQualityRemindDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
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

    public static void INVOKESPECIAL_com_rocket_android_rtc_ui_view_XrNetworkQualityRemindDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_rocket_android_rtc_ui_view_XrNetworkQualityRemindDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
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
        this.contentView.setBackground(buildContainerBgDrawable());
        setContentView(this.contentView);
        Window window = getWindow();
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 8);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window2, 32);
        }
        Window window3 = getWindow();
        if (window3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window3, 16);
        }
        Window window4 = getWindow();
        if (window4 != null) {
            window4.setLayout(-2, -2);
        }
        Window window5 = getWindow();
        if (window5 != null) {
            window5.setGravity(17);
        }
    }
}
