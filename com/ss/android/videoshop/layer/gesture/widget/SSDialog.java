package com.ss.android.videoshop.layer.gesture.widget;

import X.C0JYY;
import X.C0WGP;
import X.C0WGQ;
import X.C0WGR;
import X.C0WOP;
import X.C1254720ieB;
import X.C1254790ieI;
import X.C1261570ipE;
import X.C1865307Ce;
import X.C21600619Yr;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C503300Jhl;
import X.C818860VxZ;
import X.DialogInterfaceOnDismissListenerC826280WMt;
import X.DialogInterfaceOnKeyListenerC1565005xl;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetDialog;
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
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public class SSDialog extends Dialog {
    public Activity mActivity;
    public C503300Jhl mSimpleStrongRefContainer;

    public void com_ss_android_videoshop_layer_gesture_widget_SSDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_videoshop_layer_gesture_widget_SSDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_videoshop_layer_gesture_widget_SSDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_videoshop_layer_gesture_widget_SSDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_videoshop_layer_gesture_widget_SSDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_videoshop_layer_gesture_widget_SSDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_videoshop_layer_gesture_widget_SSDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public C0JYY getStrongRefContainer() {
        return this.mSimpleStrongRefContainer;
    }

    public boolean isViewValid() {
        Activity activity = this.mActivity;
        if (activity != null && activity.isFinishing()) {
            return false;
        }
        return true;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        try {
            super.dismiss();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.videoshop.lay1.ges.w.SSDialog", "dis", "java/lang/Throwable", ProfileManager.VERSION);
            if (Logger.debug()) {
                Logger.throwException(th);
            }
        }
    }

    @Override // android.app.Dialog
    public void show() {
        if (!isViewValid()) {
            return;
        }
        try {
            INVOKESPECIAL_com_ss_android_videoshop_layer_gesture_widget_SSDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.videoshop.lay1.ges.w.SSDialog", "s", "java/lang/Throwable", ProfileManager.VERSION);
            if (Logger.debug()) {
                throw th;
            }
        }
    }

    public void setUnwrapOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        INVOKESPECIAL_com_ss_android_videoshop_layer_gesture_widget_SSDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(this, onDismissListener);
    }

    public void setUnwrapOnShowListener(DialogInterface.OnShowListener onShowListener) {
        super.setOnShowListener(onShowListener);
    }

    public static void INVOKESPECIAL_com_ss_android_videoshop_layer_gesture_widget_SSDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public static void INVOKESPECIAL_com_ss_android_videoshop_layer_gesture_widget_SSDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_videoshop_layer_gesture_widget_SSDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(SSDialog sSDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(sSDialog, false);
        }
        sSDialog.com_ss_android_videoshop_layer_gesture_widget_SSDialog__hide$___twin___();
    }

    public static void com_ss_android_videoshop_layer_gesture_widget_SSDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(SSDialog sSDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(sSDialog, true);
        }
        sSDialog.com_ss_android_videoshop_layer_gesture_widget_SSDialog__onStart$___twin___();
    }

    public static void com_ss_android_videoshop_layer_gesture_widget_SSDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(SSDialog sSDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(sSDialog, false);
        }
        sSDialog.com_ss_android_videoshop_layer_gesture_widget_SSDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        new C0WOP(getWindow(), this.mActivity);
    }

    public SSDialog(Context context) {
        super(context);
        this.mSimpleStrongRefContainer = new C503300Jhl();
        this.mActivity = C21600619Yr.LIZ(context);
    }

    public static void INVOKESPECIAL_com_ss_android_videoshop_layer_gesture_widget_SSDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_ss_android_videoshop_layer_gesture_widget_SSDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_ss_android_videoshop_layer_gesture_widget_SSDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_videoshop_layer_gesture_widget_SSDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_videoshop_layer_gesture_widget_SSDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_videoshop_layer_gesture_widget_SSDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_videoshop_layer_gesture_widget_SSDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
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
    public void setOnCancelListener(DialogInterface.OnCancelListener onCancelListener) {
        C503300Jhl c503300Jhl = this.mSimpleStrongRefContainer;
        if (!(onCancelListener instanceof C0WGP)) {
            if (c503300Jhl instanceof C0JYY) {
                c503300Jhl.putToStrongRefContainer(onCancelListener);
                final DialogInterface.OnCancelListener onCancelListener2 = onCancelListener;
                onCancelListener = new DialogInterface.OnCancelListener(onCancelListener2) { // from class: X.0WGP
                    public final WeakReference<DialogInterface.OnCancelListener> a;

                    {
                        this.a = new WeakReference<>(onCancelListener2);
                    }

                    @Override // android.content.DialogInterface.OnCancelListener
                    public final void onCancel(DialogInterface dialogInterface) {
                        DialogInterface.OnCancelListener onCancelListener3 = this.a.get();
                        if (onCancelListener3 != null) {
                            onCancelListener3.onCancel(dialogInterface);
                        }
                    }
                };
            } else if (Logger.debug()) {
                Logger.throwException(new IllegalArgumentException("Please use IStrongRefContainer to wrap Dialog Listener."));
            }
        }
        super.setOnCancelListener(onCancelListener);
    }

    @Override // android.app.Dialog
    public void setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        C503300Jhl c503300Jhl = this.mSimpleStrongRefContainer;
        if (!(onDismissListener instanceof C0WGQ)) {
            if (c503300Jhl instanceof C0JYY) {
                c503300Jhl.putToStrongRefContainer(onDismissListener);
                final DialogInterface.OnDismissListener onDismissListener2 = onDismissListener;
                onDismissListener = new DialogInterface.OnDismissListener(onDismissListener2) { // from class: X.0WGQ
                    public final WeakReference<DialogInterface.OnDismissListener> a;

                    {
                        this.a = new WeakReference<>(onDismissListener2);
                    }

                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        DialogInterface.OnDismissListener onDismissListener3 = this.a.get();
                        if (onDismissListener3 != null) {
                            onDismissListener3.onDismiss(dialogInterface);
                        }
                    }
                };
            } else if (Logger.debug()) {
                Logger.throwException(new IllegalArgumentException("Please use IStrongRefContainer to wrap Dialog Listener."));
            }
        }
        INVOKESPECIAL_com_ss_android_videoshop_layer_gesture_widget_SSDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(this, onDismissListener);
    }

    @Override // android.app.Dialog
    public void setOnKeyListener(DialogInterface.OnKeyListener onKeyListener) {
        C503300Jhl c503300Jhl = this.mSimpleStrongRefContainer;
        if (!(onKeyListener instanceof DialogInterfaceOnKeyListenerC1565005xl)) {
            if (c503300Jhl instanceof C0JYY) {
                c503300Jhl.putToStrongRefContainer(onKeyListener);
                final DialogInterface.OnKeyListener onKeyListener2 = onKeyListener;
                onKeyListener = new DialogInterface.OnKeyListener(onKeyListener2) { // from class: X.05xl
                    public final WeakReference<DialogInterface.OnKeyListener> a;

                    {
                        this.a = new WeakReference<>(onKeyListener2);
                    }

                    @Override // android.content.DialogInterface.OnKeyListener
                    public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                        DialogInterface.OnKeyListener onKeyListener3 = this.a.get();
                        if (onKeyListener3 != null) {
                            return onKeyListener3.onKey(dialogInterface, i, keyEvent);
                        }
                        return false;
                    }
                };
            } else if (Logger.debug()) {
                Logger.throwException(new IllegalArgumentException("Please use IStrongRefContainer to wrap Dialog Listener."));
            }
        }
        super.setOnKeyListener(onKeyListener);
    }

    @Override // android.app.Dialog
    public void setOnShowListener(DialogInterface.OnShowListener onShowListener) {
        C503300Jhl c503300Jhl = this.mSimpleStrongRefContainer;
        if (!(onShowListener instanceof C0WGR)) {
            if (c503300Jhl instanceof C0JYY) {
                c503300Jhl.putToStrongRefContainer(onShowListener);
                final DialogInterface.OnShowListener onShowListener2 = onShowListener;
                onShowListener = new DialogInterface.OnShowListener(onShowListener2) { // from class: X.0WGR
                    public final WeakReference<DialogInterface.OnShowListener> a;

                    {
                        this.a = new WeakReference<>(onShowListener2);
                    }

                    @Override // android.content.DialogInterface.OnShowListener
                    public final void onShow(DialogInterface dialogInterface) {
                        DialogInterface.OnShowListener onShowListener3 = this.a.get();
                        if (onShowListener3 != null) {
                            onShowListener3.onShow(dialogInterface);
                        }
                    }
                };
            } else if (Logger.debug()) {
                Logger.throwException(new IllegalArgumentException("Please use IStrongRefContainer to wrap Dialog Listener."));
            }
        }
        super.setOnShowListener(onShowListener);
    }

    public static void INVOKESPECIAL_com_ss_android_videoshop_layer_gesture_widget_SSDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_ss_android_videoshop_layer_gesture_widget_SSDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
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

    public static void INVOKESPECIAL_com_ss_android_videoshop_layer_gesture_widget_SSDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(Dialog dialog, DialogInterface.OnDismissListener onDismissListener) {
        if (onDismissListener != null && C1254720ieB.LIZIZ) {
            onDismissListener = new DialogInterfaceOnDismissListenerC826280WMt(onDismissListener);
        }
        super.setOnDismissListener(onDismissListener);
    }

    public SSDialog(Context context, int i) {
        super(context, i);
        this.mSimpleStrongRefContainer = new C503300Jhl();
        this.mActivity = C21600619Yr.LIZ(context);
    }

    public SSDialog(Context context, boolean z, DialogInterface.OnCancelListener onCancelListener) {
        super(context, z, onCancelListener);
        this.mSimpleStrongRefContainer = new C503300Jhl();
        this.mActivity = C21600619Yr.LIZ(context);
    }
}
