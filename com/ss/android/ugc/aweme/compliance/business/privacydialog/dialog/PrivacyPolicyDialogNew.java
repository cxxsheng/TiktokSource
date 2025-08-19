package com.ss.android.ugc.aweme.compliance.business.privacydialog.dialog;

import X.C1254720ieB;
import X.C1254790ieI;
import X.C1261570ipE;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C818860VxZ;
import X.C824620WGj;
import X.DialogInterfaceOnDismissListenerC826280WMt;
import X.InterfaceC833600WgF;
import Y.ADListenerS293S0000000_20;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.business.privacydialog.component.DouyinPrivacyDialogUIComponent;
import com.ss.android.ugc.aweme.compliance.business.privacydialog.manager.PrivacyDialogManager;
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
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class PrivacyPolicyDialogNew extends Dialog {
    public static final C824620WGj Companion = new Object() { // from class: X.0WGj
    };
    public Set<InterfaceC833600WgF> businessComponentSet;
    public Activity mContext;
    public DialogInterface.OnDismissListener mDismissListener;

    public void com_ss_android_ugc_aweme_compliance_business_privacydialog_dialog_PrivacyPolicyDialogNew__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_compliance_business_privacydialog_dialog_PrivacyPolicyDialogNew__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_compliance_business_privacydialog_dialog_PrivacyPolicyDialogNew_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_compliance_business_privacydialog_dialog_PrivacyPolicyDialogNew__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_compliance_business_privacydialog_dialog_PrivacyPolicyDialogNew_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_compliance_business_privacydialog_dialog_PrivacyPolicyDialogNew_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_compliance_business_privacydialog_dialog_PrivacyPolicyDialogNew_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final Activity getMContext() {
        return this.mContext;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        PrivacyDialogManager.LIZ.LJIIJ(this);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        PrivacyDialogManager.LIZ.LJIIJJI(this);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        PrivacyDialogManager.LIZ.LJIILIIL(this);
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_compliance_business_privacydialog_dialog_PrivacyPolicyDialogNew_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        PrivacyDialogManager.LIZ.LJIILL(this);
    }

    public final void setMContext(Activity activity) {
        this.mContext = activity;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_compliance_business_privacydialog_dialog_PrivacyPolicyDialogNew_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_compliance_business_privacydialog_dialog_PrivacyPolicyDialogNew_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_compliance_business_privacydialog_dialog_PrivacyPolicyDialogNew_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(PrivacyPolicyDialogNew privacyPolicyDialogNew) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(privacyPolicyDialogNew, false);
        }
        privacyPolicyDialogNew.com_ss_android_ugc_aweme_compliance_business_privacydialog_dialog_PrivacyPolicyDialogNew__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_compliance_business_privacydialog_dialog_PrivacyPolicyDialogNew_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(PrivacyPolicyDialogNew privacyPolicyDialogNew) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(privacyPolicyDialogNew, true);
        }
        privacyPolicyDialogNew.com_ss_android_ugc_aweme_compliance_business_privacydialog_dialog_PrivacyPolicyDialogNew__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_compliance_business_privacydialog_dialog_PrivacyPolicyDialogNew_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(PrivacyPolicyDialogNew privacyPolicyDialogNew) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(privacyPolicyDialogNew, false);
        }
        privacyPolicyDialogNew.com_ss_android_ugc_aweme_compliance_business_privacydialog_dialog_PrivacyPolicyDialogNew__onStop$___twin___();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        PrivacyDialogManager.LIZ.LJIILJJIL(z, this);
    }

    public final synchronized void registerBusinessComponent(InterfaceC833600WgF interfaceC833600WgF) {
        if (interfaceC833600WgF != null) {
            this.businessComponentSet.add(interfaceC833600WgF);
        }
    }

    @Override // android.app.Dialog
    public void setOnDismissListener(final DialogInterface.OnDismissListener onDismissListener) {
        if (onDismissListener != null) {
            PrivacyDialogManager privacyDialogManager = PrivacyDialogManager.LIZ;
            PrivacyDialogManager.LJIJI(new InterfaceC833600WgF() { // from class: X.0WGi
                @Override // X.InterfaceC833600WgF
                public final void LIZ() {
                }

                @Override // X.InterfaceC833600WgF
                public final void LIZIZ(Activity activity) {
                }

                @Override // X.InterfaceC833600WgF
                public final void LIZJ() {
                }

                @Override // X.InterfaceC833600WgF
                public final void LIZLLL(boolean z, Activity activity) {
                }

                @Override // X.InterfaceC833600WgF
                public final void LJ() {
                }

                @Override // X.InterfaceC833600WgF
                public final void LJFF(Activity activity) {
                }

                @Override // X.InterfaceC833600WgF
                public final void LJI(Activity activity) {
                }

                @Override // X.InterfaceC833600WgF
                public final void LJII() {
                }

                @Override // X.InterfaceC833600WgF
                public final void LJIIIZ(Activity activity, int i) {
                }

                @Override // X.InterfaceC833600WgF
                public final void onReject() {
                }

                @Override // X.InterfaceC833600WgF
                public final void LJIIIIZZ(String type) {
                    Intrinsics.checkNotNullParameter(type, "type");
                }

                @Override // X.InterfaceC833600WgF
                public final void onDismiss(DialogInterface dialogInterface) {
                    onDismissListener.onDismiss(dialogInterface);
                }
            }, this);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_compliance_business_privacydialog_dialog_PrivacyPolicyDialogNew_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_compliance_business_privacydialog_dialog_PrivacyPolicyDialogNew_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_compliance_business_privacydialog_dialog_PrivacyPolicyDialogNew_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_compliance_business_privacydialog_dialog_PrivacyPolicyDialogNew_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_compliance_business_privacydialog_dialog_PrivacyPolicyDialogNew_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        PrivacyDialogManager privacyDialogManager = PrivacyDialogManager.LIZ;
        DouyinPrivacyDialogUIComponent.LIZIZ().LIZ().getClass();
        setContentView(R.layout.__res_0x7f0d0ba2);
        privacyDialogManager.LJIIIIZZ(this);
        privacyDialogManager.LJIIL(this, bundle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrivacyPolicyDialogNew(Activity context) {
        super(context, R.style.__res_0x7f120706);
        Intrinsics.checkNotNullParameter(context, "context");
        PrivacyDialogManager privacyDialogManager = PrivacyDialogManager.LIZ;
        DouyinPrivacyDialogUIComponent.LIZIZ().LIZ().getClass();
        this.mDismissListener = new ADListenerS293S0000000_20(0);
        Set<InterfaceC833600WgF> setSynchronizedSet = Collections.synchronizedSet(new LinkedHashSet());
        Intrinsics.checkNotNullExpressionValue(setSynchronizedSet, "synchronizedSet(...)");
        this.businessComponentSet = setSynchronizedSet;
        this.mContext = context;
        INVOKESPECIAL_com_ss_android_ugc_aweme_compliance_business_privacydialog_dialog_PrivacyPolicyDialogNew_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(this, this.mDismissListener);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_compliance_business_privacydialog_dialog_PrivacyPolicyDialogNew_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_compliance_business_privacydialog_dialog_PrivacyPolicyDialogNew_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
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

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_compliance_business_privacydialog_dialog_PrivacyPolicyDialogNew_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_compliance_business_privacydialog_dialog_PrivacyPolicyDialogNew_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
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

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_compliance_business_privacydialog_dialog_PrivacyPolicyDialogNew_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(Dialog dialog, DialogInterface.OnDismissListener onDismissListener) {
        if (onDismissListener != null && C1254720ieB.LIZIZ) {
            onDismissListener = new DialogInterfaceOnDismissListenerC826280WMt(onDismissListener);
        }
        super.setOnDismissListener(onDismissListener);
    }
}
