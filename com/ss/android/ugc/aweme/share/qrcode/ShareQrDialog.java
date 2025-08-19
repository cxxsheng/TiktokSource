package com.ss.android.ugc.aweme.share.qrcode;

import X.AbstractC1069060doj;
import X.C1069070dok;
import X.C1069130doq;
import X.C1088910eKk;
import X.C1090390eN8;
import X.C1254720ieB;
import X.C1254790ieI;
import X.C1261570ipE;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C818860VxZ;
import X.DialogInterfaceOnDismissListenerC826280WMt;
import X.InterfaceC1087000eHf;
import X.InterfaceC1094340eTV;
import Y.ADListenerS710S0100000_24;
import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.ViewGroup;
import android.view.Window;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.share.config.QrShowInfo;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.share.qrcode.ShareQrDialog;
import com.ss.android.ugc.aweme.sharer.panelmodel.PanelBuilder$buildPanel$1;
import com.ss.android.ugc.aweme.sharer.utils.AbsFragmentInfer;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ShareQrDialog extends Dialog implements InterfaceC1087000eHf, InterfaceC1094340eTV {
    public final AbstractC1069060doj commonModel;
    public AbsFragmentInfer diaFragment;
    public final Activity inContext;
    public QUIModule mRootUIModule;
    public C1069070dok panelModel;
    public ViewGroup rootView;
    public final QUIManager uiManager;

    public void com_ss_android_ugc_aweme_share_qrcode_ShareQrDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_share_qrcode_ShareQrDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_share_qrcode_ShareQrDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_share_qrcode_ShareQrDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_share_qrcode_ShareQrDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_share_qrcode_ShareQrDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_share_qrcode_ShareQrDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final AbstractC1069060doj getCommonModel() {
        return this.commonModel;
    }

    public AbsFragmentInfer getDiaFragment() {
        return this.diaFragment;
    }

    public final Activity getInContext() {
        return this.inContext;
    }

    public ViewGroup getRootView() {
        return this.rootView;
    }

    @Override // X.InterfaceC1087000eHf
    public AbsFragmentInfer getDialogFragment() {
        return getDiaFragment();
    }

    public final C1069070dok getPanelModel() {
        C1069070dok c1069070dok = this.panelModel;
        if (c1069070dok != null) {
            return c1069070dok;
        }
        Intrinsics.throwUninitializedPropertyAccessException("panelModel");
        return null;
    }

    @Override // android.app.Dialog
    public void show() {
        C1090390eN8 c1090390eN8LIZJ = C1088910eKk.LIZJ(this.commonModel);
        if (c1090390eN8LIZJ != null) {
            c1090390eN8LIZJ.LIZJ();
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_share_qrcode_ShareQrDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
    }

    public final void initWindowParams() {
        boolean canceledOnTouchOutside;
        QrShowInfo qrShowInfo;
        setWindowParams();
        ShareQrcodeConfig shareQrcodeConfigLIZIZ = C1088910eKk.LIZIZ(this.commonModel);
        if (shareQrcodeConfigLIZIZ != null && (qrShowInfo = shareQrcodeConfigLIZIZ.getQrShowInfo()) != null) {
            canceledOnTouchOutside = qrShowInfo.getCanceledOnTouchOutside();
        } else {
            canceledOnTouchOutside = true;
        }
        setCanceledOnTouchOutside(canceledOnTouchOutside);
    }

    @Override // android.app.Dialog, android.content.DialogInterface, X.InterfaceC1094340eTV
    public void dismiss() {
        QrShowInfo qrShowInfo;
        ShareQrcodeConfig shareQrcodeConfigLIZIZ = C1088910eKk.LIZIZ(this.commonModel);
        if (shareQrcodeConfigLIZIZ != null && (qrShowInfo = shareQrcodeConfigLIZIZ.getQrShowInfo()) != null) {
            qrShowInfo.setDismiss(true);
        }
        C1090390eN8 c1090390eN8LIZJ = C1088910eKk.LIZJ(this.commonModel);
        if (c1090390eN8LIZJ != null) {
            c1090390eN8LIZJ.LIZLLL();
        }
        super.dismiss();
    }

    public final void setWindowParams() {
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
            window.setGravity(80);
            window.setBackgroundDrawableResource(R.color.transparent);
            window.getAttributes().gravity = 80;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 67108864);
        }
    }

    @Override // X.InterfaceC1087000eHf
    public void setDiaFragment(AbsFragmentInfer absFragmentInfer) {
        this.diaFragment = absFragmentInfer;
    }

    public void setRootView(ViewGroup viewGroup) {
        this.rootView = viewGroup;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_share_qrcode_ShareQrDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public final void setPanelModel(C1069070dok c1069070dok) {
        Intrinsics.checkNotNullParameter(c1069070dok, "<set-?>");
        this.panelModel = c1069070dok;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_share_qrcode_ShareQrDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_share_qrcode_ShareQrDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(ShareQrDialog shareQrDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(shareQrDialog, false);
        }
        shareQrDialog.com_ss_android_ugc_aweme_share_qrcode_ShareQrDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_share_qrcode_ShareQrDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(ShareQrDialog shareQrDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(shareQrDialog, true);
        }
        shareQrDialog.com_ss_android_ugc_aweme_share_qrcode_ShareQrDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_share_qrcode_ShareQrDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(ShareQrDialog shareQrDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(shareQrDialog, false);
        }
        shareQrDialog.com_ss_android_ugc_aweme_share_qrcode_ShareQrDialog__onStop$___twin___();
    }

    public final void init(C1069070dok model) {
        Intrinsics.checkNotNullParameter(model, "model");
        setPanelModel(model);
    }

    @Override // X.InterfaceC1094340eTV
    public void setDismissListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        INVOKESPECIAL_com_ss_android_ugc_aweme_share_qrcode_ShareQrDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(this, new ADListenerS710S0100000_24(listener, 13));
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_share_qrcode_ShareQrDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_share_qrcode_ShareQrDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_share_qrcode_ShareQrDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_share_qrcode_ShareQrDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_share_qrcode_ShareQrDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_share_qrcode_ShareQrDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_share_qrcode_ShareQrDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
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

    @Override // X.InterfaceC1094340eTV
    public void anim(final boolean z) {
        QrShowInfo qrShowInfo;
        ShareQrcodeConfig shareQrcodeConfigLIZIZ = C1088910eKk.LIZIZ(this.commonModel);
        if (shareQrcodeConfigLIZIZ != null && (qrShowInfo = shareQrcodeConfigLIZIZ.getQrShowInfo()) != null) {
            qrShowInfo.setQrDataLoadFinish(z);
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ShareQrDialog_anim");
        transmitHandler.post(new Runnable() { // from class: X.0eKr
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AbsFragmentInfer diaFragment = this.a.getDiaFragment();
                if (diaFragment != null && diaFragment.isAdded()) {
                    ShareQrDialog shareQrDialog = this.a;
                    boolean z2 = z;
                    AbsFragmentInfer diaFragment2 = shareQrDialog.getDiaFragment();
                    Intrinsics.checkNotNull(diaFragment2);
                    ((C903920ZRj) ViewModelProviders.of(diaFragment2).get(C903920ZRj.class)).b.setValue(Boolean.valueOf(z2));
                }
            }
        });
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        PanelBuilder$buildPanel$1 panelBuilder$buildPanel$1LIZ = C1069130doq.LIZ(getPanelModel());
        this.uiManager.init((QUIModule) panelBuilder$buildPanel$1LIZ, (Context) this.inContext, true);
        setContentView(this.uiManager.rootView());
        getPanelModel().e = this;
        getPanelModel().g = this.uiManager.rootView();
        this.uiManager.bind(PanelBuilder$buildPanel$1.class, getPanelModel());
        this.mRootUIModule = panelBuilder$buildPanel$1LIZ;
        initWindowParams();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_share_qrcode_ShareQrDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_share_qrcode_ShareQrDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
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

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_share_qrcode_ShareQrDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(Dialog dialog, DialogInterface.OnDismissListener onDismissListener) {
        if (onDismissListener != null && C1254720ieB.LIZIZ) {
            onDismissListener = new DialogInterfaceOnDismissListenerC826280WMt(onDismissListener);
        }
        super.setOnDismissListener(onDismissListener);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ShareQrDialog(Activity inContext, AbstractC1069060doj commonModel) {
        int i;
        QrShowInfo qrShowInfo;
        Intrinsics.checkNotNullParameter(inContext, "inContext");
        Intrinsics.checkNotNullParameter(commonModel, "commonModel");
        ShareQrcodeConfig shareQrcodeConfigLIZIZ = C1088910eKk.LIZIZ(commonModel);
        if (shareQrcodeConfigLIZIZ != null && (qrShowInfo = shareQrcodeConfigLIZIZ.getQrShowInfo()) != null) {
            i = qrShowInfo.a;
        } else {
            i = com.ss.android.ugc.aweme.R.style.__res_0x7f120ae7;
        }
        super(inContext, i);
        this.inContext = inContext;
        this.commonModel = commonModel;
        this.uiManager = new QUIManager();
    }
}
