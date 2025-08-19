package com.ss.android.videoshop.layer.gesture.widget;

import X.C1254790ieI;
import X.C1261570ipE;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C818860VxZ;
import android.app.Activity;
import android.app.Dialog;
import android.media.AudioManager;
import android.os.Bundle;
import android.os.Message;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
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
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public class VolumeToastDialog extends Dialog implements WeakHandler.IHandler {
    public int mCurrentVolume;
    public ImageView mDialogIcon;
    public WeakHandler mHandler;
    public Activity mHostActivity;
    public boolean mIsLandScapeScreen;
    public int mMaxVolume;
    public ProgressBar mProgressBar;
    public int mVolumeLevel;

    public void com_ss_android_videoshop_layer_gesture_widget_VolumeToastDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_videoshop_layer_gesture_widget_VolumeToastDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_videoshop_layer_gesture_widget_VolumeToastDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_videoshop_layer_gesture_widget_VolumeToastDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_videoshop_layer_gesture_widget_VolumeToastDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_videoshop_layer_gesture_widget_VolumeToastDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_videoshop_layer_gesture_widget_VolumeToastDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public int getCurrentVolumeValue() {
        return this.mCurrentVolume;
    }

    public boolean isViewValid() {
        Activity activity = this.mHostActivity;
        if (activity != null && activity.isFinishing()) {
            return false;
        }
        return true;
    }

    private boolean isLandScapeScreen() {
        if (UIUtils.getScreenHeight(this.mHostActivity) < UIUtils.getScreenWidth(this.mHostActivity)) {
            return true;
        }
        return false;
    }

    public void dismissVolumeToastDialog() {
        QmiHandler.removeMessages2(this.mHandler, 1000);
        if (isShowing()) {
            dismiss();
        }
    }

    @Override // android.app.Dialog
    public void show() {
        if (!isViewValid()) {
            return;
        }
        try {
            INVOKESPECIAL_com_ss_android_videoshop_layer_gesture_widget_VolumeToastDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.videoshop.lay1.ges.w.VolumeToastDialog", "s", "java/lang/Throwable", ProfileManager.VERSION);
            if (Logger.debug()) {
                throw th;
            }
        }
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
            this.mProgressBar = (ProgressBar) findViewById(R.id.etp);
            setVolumeDialogIcon();
        }
    }

    private boolean checkVolumeLevel() {
        int i = (this.mCurrentVolume * 100) / this.mMaxVolume;
        if (i >= 66) {
            if (this.mVolumeLevel != 3) {
                this.mVolumeLevel = 3;
                return true;
            }
            return false;
        }
        if (i >= 33) {
            if (this.mVolumeLevel != 2) {
                this.mVolumeLevel = 2;
                return true;
            }
            return false;
        }
        if (i > 0) {
            if (this.mVolumeLevel != 1) {
                this.mVolumeLevel = 1;
                return true;
            }
            return false;
        }
        if (this.mVolumeLevel != 0) {
            this.mVolumeLevel = 0;
            return true;
        }
        return false;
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
                iDip2Px = (int) UIUtils.dip2Px(this.mHostActivity, 28.0f);
            }
            attributes.y = iDip2Px;
            window.setAttributes(attributes);
        }
    }

    private void setVolumeDialogIcon() {
        int i;
        int i2 = this.mVolumeLevel;
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    i = R.drawable.__res_0x7f083216;
                } else {
                    i = R.drawable.__res_0x7f083215;
                }
            } else {
                i = R.drawable.__res_0x7f083214;
            }
        } else {
            i = R.drawable.__res_0x7f083213;
        }
        ImageView imageView = this.mDialogIcon;
        if (imageView != null) {
            imageView.setImageDrawable(ContextCompat.getDrawable(this.mHostActivity, i));
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        try {
            QmiHandler.removeMessages2(this.mHandler, 1000);
            super.dismiss();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.videoshop.lay1.ges.w.VolumeToastDialog", "dis", "java/lang/Throwable", ProfileManager.VERSION);
            if (Logger.debug()) {
                Logger.throwException(th);
            }
        }
    }

    public static void INVOKESPECIAL_com_ss_android_videoshop_layer_gesture_widget_VolumeToastDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public static void INVOKESPECIAL_com_ss_android_videoshop_layer_gesture_widget_VolumeToastDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_videoshop_layer_gesture_widget_VolumeToastDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(VolumeToastDialog volumeToastDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(volumeToastDialog, false);
        }
        volumeToastDialog.com_ss_android_videoshop_layer_gesture_widget_VolumeToastDialog__hide$___twin___();
    }

    public static void com_ss_android_videoshop_layer_gesture_widget_VolumeToastDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(VolumeToastDialog volumeToastDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(volumeToastDialog, true);
        }
        volumeToastDialog.com_ss_android_videoshop_layer_gesture_widget_VolumeToastDialog__onStart$___twin___();
    }

    public static void com_ss_android_videoshop_layer_gesture_widget_VolumeToastDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(VolumeToastDialog volumeToastDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(volumeToastDialog, false);
        }
        volumeToastDialog.com_ss_android_videoshop_layer_gesture_widget_VolumeToastDialog__onStop$___twin___();
    }

    public static void INVOKESPECIAL_com_ss_android_videoshop_layer_gesture_widget_VolumeToastDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_ss_android_videoshop_layer_gesture_widget_VolumeToastDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_ss_android_videoshop_layer_gesture_widget_VolumeToastDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_videoshop_layer_gesture_widget_VolumeToastDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_videoshop_layer_gesture_widget_VolumeToastDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public void handleMsg(Message message) {
        if (message != null && isViewValid() && message.what == 1000) {
            dismissVolumeToastDialog();
        }
    }

    public void showCurrentVolumeByKeyDown(int i) {
        if (!isViewValid()) {
            return;
        }
        showCurrentVolumeByTouchEvent(i);
        QmiHandler.removeMessages2(this.mHandler, 1000);
        this.mHandler.sendEmptyMessageDelayed(1000, 800L);
    }

    public static void INVOKESPECIAL_com_ss_android_videoshop_layer_gesture_widget_VolumeToastDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_videoshop_layer_gesture_widget_VolumeToastDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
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

    public void showCurrentVolumeByTouchEvent(int i) {
        if (!isViewValid()) {
            return;
        }
        this.mCurrentVolume = i;
        checkScreenOritention();
        ProgressBar progressBar = this.mProgressBar;
        if (progressBar != null) {
            progressBar.setMax(this.mMaxVolume);
            this.mProgressBar.setProgress(this.mCurrentVolume);
        }
        if (checkVolumeLevel()) {
            setVolumeDialogIcon();
        }
        if (!isShowing()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_videoshop_layer_gesture_widget_VolumeToastDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_ss_android_videoshop_layer_gesture_widget_VolumeToastDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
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
        boolean zIsLandScapeScreen = isLandScapeScreen();
        this.mIsLandScapeScreen = zIsLandScapeScreen;
        if (zIsLandScapeScreen) {
            setContentView(R.layout.__res_0x7f0d1efe);
        } else {
            setContentView(R.layout.__res_0x7f0d1efd);
        }
        initWindowParams();
        this.mDialogIcon = (ImageView) findViewById(R.id.etq);
        this.mProgressBar = (ProgressBar) findViewById(R.id.etp);
        AudioManager audioManager = (AudioManager) this.mHostActivity.getSystemService("audio");
        if (this.mMaxVolume == 0 && audioManager != null) {
            this.mMaxVolume = GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume(audioManager, 3);
        }
        if (this.mCurrentVolume == 0 && audioManager != null) {
            this.mCurrentVolume = GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume(audioManager, 3);
        }
        this.mProgressBar.setMax(this.mMaxVolume);
        this.mProgressBar.setProgress(this.mCurrentVolume);
        checkVolumeLevel();
        setVolumeDialogIcon();
    }

    public VolumeToastDialog(Activity activity, int i) {
        super(activity, i);
        this.mHostActivity = activity;
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "VolumeToastDialog_<init>_mHandler");
        this.mHandler = weakHandler;
    }

    public static VolumeToastDialog buildVolumeToasDialog(Activity activity, int i, int i2) {
        VolumeToastDialog volumeToastDialog = new VolumeToastDialog(activity, R.style.__res_0x7f120ce0);
        volumeToastDialog.mCurrentVolume = i;
        volumeToastDialog.mMaxVolume = i2;
        return volumeToastDialog;
    }
}
