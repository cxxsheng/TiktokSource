package com.ss.android.videoshop.layer.gesture.widget;

import X.C1254790ieI;
import X.C1261570ipE;
import X.C1865307Ce;
import X.C1866407Cp;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C818860VxZ;
import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.qmi.handler.base.QmiHandler;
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
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public class BrightnessToastDialog extends Dialog {
    public int mBrightnessLevel;
    public Activity mContext;
    public int mCurrentBrightness;
    public ImageView mDialogIcon;
    public boolean mIsLandScapeScreen;
    public int mMaxBrightness;
    public ProgressBar mProgressBar;

    public void com_ss_android_videoshop_layer_gesture_widget_BrightnessToastDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_videoshop_layer_gesture_widget_BrightnessToastDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_videoshop_layer_gesture_widget_BrightnessToastDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_videoshop_layer_gesture_widget_BrightnessToastDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_videoshop_layer_gesture_widget_BrightnessToastDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_videoshop_layer_gesture_widget_BrightnessToastDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_videoshop_layer_gesture_widget_BrightnessToastDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public boolean isViewValid() {
        Activity activity = this.mContext;
        if (activity != null && activity.isFinishing()) {
            return false;
        }
        return true;
    }

    private boolean isLandScapeScreen() {
        if (UIUtils.getScreenHeight(getContext()) < UIUtils.getScreenWidth(getContext())) {
            return true;
        }
        return false;
    }

    private void setBrightnessDialogIcon() {
        int i;
        int i2 = this.mBrightnessLevel;
        if (i2 != 1) {
            if (i2 != 2) {
                i = R.drawable.__res_0x7f080e56;
            } else {
                i = R.drawable.__res_0x7f080e55;
            }
        } else {
            i = R.drawable.__res_0x7f080e54;
        }
        this.mDialogIcon.setImageDrawable(ContextCompat.getDrawable(this.mContext, i));
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        try {
            super.dismiss();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.videoshop.lay1.ges.w.BrightnessToastDialog", "dis", "java/lang/Throwable", ProfileManager.VERSION);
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
            INVOKESPECIAL_com_ss_android_videoshop_layer_gesture_widget_BrightnessToastDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.videoshop.lay1.ges.w.BrightnessToastDialog", "s", "java/lang/Throwable", ProfileManager.VERSION);
            if (Logger.debug()) {
                throw th;
            }
        }
    }

    private boolean checkBrightnessLevel() {
        int i = (this.mCurrentBrightness * 100) / this.mMaxBrightness;
        if (i >= 66) {
            if (this.mBrightnessLevel != 3) {
                this.mBrightnessLevel = 3;
                return true;
            }
            return false;
        }
        if (i >= 33) {
            if (this.mBrightnessLevel != 2) {
                this.mBrightnessLevel = 2;
                return true;
            }
            return false;
        }
        if (this.mBrightnessLevel != 1) {
            this.mBrightnessLevel = 1;
            return true;
        }
        return false;
    }

    private void checkScreenOritention() {
        if (this.mIsLandScapeScreen != isLandScapeScreen()) {
            boolean zIsLandScapeScreen = isLandScapeScreen();
            this.mIsLandScapeScreen = zIsLandScapeScreen;
            if (zIsLandScapeScreen) {
                setContentView(R.layout.__res_0x7f0d1efe);
            } else {
                setContentView(R.layout.__res_0x7f0d1efd);
            }
            initWindowParams();
            this.mDialogIcon = (ImageView) findViewById(R.id.etq);
            ProgressBar progressBar = (ProgressBar) findViewById(R.id.etp);
            this.mProgressBar = progressBar;
            progressBar.setMax(this.mMaxBrightness);
        }
    }

    private void initWindowParams() {
        int i;
        int iDip2Px;
        Window window = getWindow();
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 8);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 32);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 16);
            if (this.mIsLandScapeScreen) {
                i = -1;
            } else {
                i = -2;
            }
            window.setLayout(i, -2);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.gravity = 48;
            if (this.mIsLandScapeScreen) {
                iDip2Px = 0;
            } else {
                iDip2Px = (int) UIUtils.dip2Px(this.mContext, 28.0f);
            }
            attributes.y = iDip2Px;
            window.setAttributes(attributes);
        }
    }

    public void dismissBrightnessToastDialog() {
        if (C1866407Cp.LIZ == null) {
            synchronized (C1866407Cp.class) {
                if (C1866407Cp.LIZ == null) {
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "GlobalHandler_getMainHandler_sMainHandler");
                    C1866407Cp.LIZ = transmitHandler;
                }
            }
        }
        C1866407Cp.LIZ.post(new Runnable() { // from class: X.07Co
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    if (this.a.isShowing()) {
                        this.a.dismiss();
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.videoshop.lay1.ges.w.BrightnessToastDialog$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    public static void INVOKESPECIAL_com_ss_android_videoshop_layer_gesture_widget_BrightnessToastDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public static void INVOKESPECIAL_com_ss_android_videoshop_layer_gesture_widget_BrightnessToastDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_videoshop_layer_gesture_widget_BrightnessToastDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(BrightnessToastDialog brightnessToastDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(brightnessToastDialog, false);
        }
        brightnessToastDialog.com_ss_android_videoshop_layer_gesture_widget_BrightnessToastDialog__hide$___twin___();
    }

    public static void com_ss_android_videoshop_layer_gesture_widget_BrightnessToastDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(BrightnessToastDialog brightnessToastDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(brightnessToastDialog, true);
        }
        brightnessToastDialog.com_ss_android_videoshop_layer_gesture_widget_BrightnessToastDialog__onStart$___twin___();
    }

    public static void com_ss_android_videoshop_layer_gesture_widget_BrightnessToastDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(BrightnessToastDialog brightnessToastDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(brightnessToastDialog, false);
        }
        brightnessToastDialog.com_ss_android_videoshop_layer_gesture_widget_BrightnessToastDialog__onStop$___twin___();
    }

    public static void INVOKESPECIAL_com_ss_android_videoshop_layer_gesture_widget_BrightnessToastDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_ss_android_videoshop_layer_gesture_widget_BrightnessToastDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_ss_android_videoshop_layer_gesture_widget_BrightnessToastDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_videoshop_layer_gesture_widget_BrightnessToastDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_videoshop_layer_gesture_widget_BrightnessToastDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    public void setCurrentBrightness(int i) {
        ProgressBar progressBar = this.mProgressBar;
        if (progressBar != null) {
            this.mCurrentBrightness = i;
            progressBar.setProgress(i);
            checkScreenOritention();
            if (checkBrightnessLevel()) {
                setBrightnessDialogIcon();
            }
            if (!isShowing()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this);
            }
        }
    }

    public static void INVOKESPECIAL_com_ss_android_videoshop_layer_gesture_widget_BrightnessToastDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_videoshop_layer_gesture_widget_BrightnessToastDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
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

    public static void INVOKESPECIAL_com_ss_android_videoshop_layer_gesture_widget_BrightnessToastDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_ss_android_videoshop_layer_gesture_widget_BrightnessToastDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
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
        int i;
        int iDip2Px;
        super.onCreate(bundle);
        boolean zIsLandScapeScreen = isLandScapeScreen();
        this.mIsLandScapeScreen = zIsLandScapeScreen;
        if (zIsLandScapeScreen) {
            setContentView(R.layout.__res_0x7f0d1efe);
        } else {
            setContentView(R.layout.__res_0x7f0d1efd);
        }
        Window window = getWindow();
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 8);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 32);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 16);
            if (this.mIsLandScapeScreen) {
                i = -1;
            } else {
                i = -2;
            }
            window.setLayout(i, -2);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.gravity = 48;
            if (this.mIsLandScapeScreen) {
                iDip2Px = 0;
            } else {
                iDip2Px = (int) UIUtils.dip2Px(this.mContext, 28.0f);
            }
            attributes.y = iDip2Px;
            window.setAttributes(attributes);
        }
        this.mDialogIcon = (ImageView) findViewById(R.id.etq);
        ProgressBar progressBar = (ProgressBar) findViewById(R.id.etp);
        this.mProgressBar = progressBar;
        if (this.mMaxBrightness == 0) {
            this.mMaxBrightness = 255;
        }
        progressBar.setMax(this.mMaxBrightness);
        this.mProgressBar.setProgress(this.mCurrentBrightness);
        checkBrightnessLevel();
        setBrightnessDialogIcon();
    }

    public BrightnessToastDialog(Activity activity, int i) {
        super(activity, i);
        this.mContext = activity;
    }

    public static BrightnessToastDialog buildBrightnessToasDialog(Activity activity, int i, int i2) {
        BrightnessToastDialog brightnessToastDialog = new BrightnessToastDialog(activity, R.style.__res_0x7f120ce0);
        brightnessToastDialog.mCurrentBrightness = i;
        brightnessToastDialog.mMaxBrightness = i2;
        return brightnessToastDialog;
    }
}
