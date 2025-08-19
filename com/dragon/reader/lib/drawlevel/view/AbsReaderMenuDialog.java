package com.dragon.reader.lib.drawlevel.view;

import X.C1254720ieB;
import X.C1254790ieI;
import X.C1261570ipE;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C818860VxZ;
import X.DialogInterfaceOnDismissListenerC826280WMt;
import Y.ADListenerS440S0200000_47;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Color;
import android.view.Window;
import android.view.WindowManager;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.dragon.reader.lib.ReaderClient;
import com.dragon.reader.lib.datalevel.model.ChapterItem;
import com.dragon.reader.lib.dispatcher.config.SimpleConfigChangeListener;
import com.dragon.reader.lib.util.ReaderLog;
import com.dragon.reader.lib.util.ReaderUtils;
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

/* loaded from: classes43.dex */
public abstract class AbsReaderMenuDialog extends Dialog {
    public final SimpleConfigChangeListener configChangedListener;
    public DialogInterface.OnDismissListener dismissListenerDelegate;
    public ReaderClient readerClient;

    public void com_dragon_reader_lib_drawlevel_view_AbsReaderMenuDialog__hide$___twin___() {
        super.hide();
    }

    public void com_dragon_reader_lib_drawlevel_view_AbsReaderMenuDialog__onStart$___twin___() {
        INVOKESPECIAL_com_dragon_reader_lib_drawlevel_view_AbsReaderMenuDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_dragon_reader_lib_drawlevel_view_AbsReaderMenuDialog__onStop$___twin___() {
        super.onStop();
    }

    public abstract int getLayoutId();

    @Override // android.app.Dialog
    public void hide() {
        com_dragon_reader_lib_drawlevel_view_AbsReaderMenuDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    public void onFontStyleChanged(String str) {
    }

    public abstract void onPageModeChanged();

    @Override // android.app.Dialog
    public void onStart() {
        com_dragon_reader_lib_drawlevel_view_AbsReaderMenuDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_dragon_reader_lib_drawlevel_view_AbsReaderMenuDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public abstract void onThemeChanged();

    public int getBackgroundColor() {
        return this.readerClient.getReaderConfig().getBackgroundColor();
    }

    public int getBaseTextColor() {
        return this.readerClient.getReaderConfig().getBaseTextColor();
    }

    public CharSequence getBookName() {
        return this.readerClient.getBookProviderProxy().getBook().getBookName();
    }

    public int getCatalogSize() {
        return this.readerClient.getCatalogProvider().getSize();
    }

    public int getDayTheme() {
        return this.readerClient.getReaderConfig().getDayTheme();
    }

    public int getPageTurnMode() {
        return this.readerClient.getReaderConfig().getPageTurnMode();
    }

    public int getTheme() {
        return this.readerClient.getReaderConfig().getTheme();
    }

    public boolean isEyeProtectionOpen() {
        return this.readerClient.getReaderConfig().isEyeProtectOpen();
    }

    @Override // android.app.Dialog
    public void show() {
        try {
            INVOKESPECIAL_com_dragon_reader_lib_drawlevel_view_AbsReaderMenuDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        try {
            super.dismiss();
            ReaderLog.op("菜单栏消失.", new Object[0]);
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public void fullscreenDialog() {
        Window window = getWindow();
        if (window == null) {
            return;
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
    }

    public int getCurrentCatalogIndex() {
        return this.readerClient.getCatalogProvider().getIndex(this.readerClient.getBookProviderProxy().getBook().getProgressData().getId());
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        Activity ownerActivity;
        super.onBackPressed();
        if (getOwnerActivity() == null) {
            ownerActivity = ReaderUtils.getActivity(getContext());
        } else {
            ownerActivity = getOwnerActivity();
        }
        if (ownerActivity != null) {
            ReaderUtils.safeDismiss(this);
            ownerActivity.finish();
        }
    }

    public void updateStatusBarColor() {
        Activity ownerActivity;
        boolean z;
        Window window = getWindow();
        if (window == null || (ownerActivity = getOwnerActivity()) == null || ownerActivity.isFinishing() || ownerActivity.isDestroyed()) {
            return;
        }
        ReaderUtils.setNavigationBar(getWindow(), ViewCompat.MEASURED_STATE_MASK, 255);
        if (getTheme() != 5) {
            z = true;
        } else {
            z = false;
        }
        ReaderUtils.LIZIZ(window, z);
        int backgroundColor = getBackgroundColor();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 67108864);
        window.setStatusBarColor(Color.argb(255, Color.red(backgroundColor), Color.green(backgroundColor), Color.blue(backgroundColor)));
    }

    @Override // android.app.Dialog
    public void setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        this.dismissListenerDelegate = onDismissListener;
    }

    public static void INVOKESPECIAL_com_dragon_reader_lib_drawlevel_view_AbsReaderMenuDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public static void INVOKESPECIAL_com_dragon_reader_lib_drawlevel_view_AbsReaderMenuDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_dragon_reader_lib_drawlevel_view_AbsReaderMenuDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(AbsReaderMenuDialog absReaderMenuDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(absReaderMenuDialog, false);
        }
        absReaderMenuDialog.com_dragon_reader_lib_drawlevel_view_AbsReaderMenuDialog__hide$___twin___();
    }

    public static void com_dragon_reader_lib_drawlevel_view_AbsReaderMenuDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(AbsReaderMenuDialog absReaderMenuDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(absReaderMenuDialog, true);
        }
        absReaderMenuDialog.com_dragon_reader_lib_drawlevel_view_AbsReaderMenuDialog__onStart$___twin___();
    }

    public static void com_dragon_reader_lib_drawlevel_view_AbsReaderMenuDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(AbsReaderMenuDialog absReaderMenuDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(absReaderMenuDialog, false);
        }
        absReaderMenuDialog.com_dragon_reader_lib_drawlevel_view_AbsReaderMenuDialog__onStop$___twin___();
    }

    public void setEyeProtectionOpen(boolean z) {
        this.readerClient.getReaderConfig().setEyeProtectOpen(z);
    }

    public void setPageTurnMode(int i) {
        this.readerClient.getReaderConfig().setPageTurnMode(i);
    }

    public static void INVOKESPECIAL_com_dragon_reader_lib_drawlevel_view_AbsReaderMenuDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_dragon_reader_lib_drawlevel_view_AbsReaderMenuDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_dragon_reader_lib_drawlevel_view_AbsReaderMenuDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_dragon_reader_lib_drawlevel_view_AbsReaderMenuDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_dragon_reader_lib_drawlevel_view_AbsReaderMenuDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    public String getChapterName(int i) {
        ChapterItem chapterItem = this.readerClient.getCatalogProvider().getChapterItemList().get(i);
        if (chapterItem == null) {
            return "";
        }
        return chapterItem.getChapterName();
    }

    public boolean setTheme(int i) {
        if (getTheme() != i) {
            this.readerClient.getReaderConfig().setTheme(i);
            onThemeChanged();
            return true;
        }
        return false;
    }

    public static void INVOKESPECIAL_com_dragon_reader_lib_drawlevel_view_AbsReaderMenuDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_dragon_reader_lib_drawlevel_view_AbsReaderMenuDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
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

    public static void INVOKESPECIAL_com_dragon_reader_lib_drawlevel_view_AbsReaderMenuDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_dragon_reader_lib_drawlevel_view_AbsReaderMenuDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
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

    public static void INVOKESPECIAL_com_dragon_reader_lib_drawlevel_view_AbsReaderMenuDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(Dialog dialog, DialogInterface.OnDismissListener onDismissListener) {
        if (onDismissListener != null && C1254720ieB.LIZIZ) {
            onDismissListener = new DialogInterfaceOnDismissListenerC826280WMt(onDismissListener);
        }
        super.setOnDismissListener(onDismissListener);
    }

    public AbsReaderMenuDialog(Activity activity, ReaderClient readerClient) {
        super(activity, R.style.__res_0x7f1204f1);
        setOwnerActivity(activity);
        this.readerClient = readerClient;
        setContentView(getLayoutId());
        SimpleConfigChangeListener simpleConfigChangeListener = new SimpleConfigChangeListener() { // from class: X.1BjS
            @Override // com.dragon.reader.lib.dispatcher.config.SimpleConfigChangeListener, com.dragon.reader.lib.dispatcher.config.IConfigChangedListener
            public final void onFontStyleChanged(String str) {
                this.a.onFontStyleChanged(str);
            }

            @Override // com.dragon.reader.lib.dispatcher.config.SimpleConfigChangeListener, com.dragon.reader.lib.dispatcher.config.IConfigChangedListener
            public final void onThemeChanged(int i) {
                ReaderLog.i("[AbsReaderMenuDialog]onThemeChanged", new Object[0]);
                this.a.onThemeChanged();
            }

            @Override // com.dragon.reader.lib.dispatcher.config.SimpleConfigChangeListener, com.dragon.reader.lib.dispatcher.config.IConfigChangedListener
            public final void onPageTurnModeChanged(int i, int i2) {
                ReaderLog.i("[AbsReaderMenuDialog]onThemeChanged", new Object[0]);
                this.a.onPageModeChanged();
            }
        };
        this.configChangedListener = simpleConfigChangeListener;
        readerClient.getConfigObservable().register(simpleConfigChangeListener);
        fullscreenDialog();
        INVOKESPECIAL_com_dragon_reader_lib_drawlevel_view_AbsReaderMenuDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(this, new ADListenerS440S0200000_47(readerClient, this, 1));
    }
}
