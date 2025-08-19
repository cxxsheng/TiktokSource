package com.bytedance.bdp.serviceapi.hostimpl.ui.base;

import X.C1254790ieI;
import X.C1261570ipE;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C818860VxZ;
import android.app.Activity;
import android.app.Dialog;
import android.view.Window;
import android.view.WindowManager;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpWindowSizeUpdateService;
import com.bytedance.bdp.serviceapi.hostimpl.ui.listener.OnWindowSizeChangeListener;
import com.bytedance.bdp.serviceapi.hostimpl.ui.modal.BdpViewSize;
import com.bytedance.bdp.serviceapi.hostimpl.ui.modal.BdpWindowSizeUpdate;
import com.bytedance.bdp.serviceapi.hostimpl.ui.util.WindowAdapterUtil;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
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
import t.TimonTransmit;

/* loaded from: classes14.dex */
public abstract class WindowAdapterDialog extends Dialog {
    public static final Companion Companion = new Companion();
    public final Activity activity;
    public Observer<BdpWindowSizeUpdate> observer;
    public final int themeResId;

    public static final class Companion {
    }

    public void com_bytedance_bdp_serviceapi_hostimpl_ui_base_WindowAdapterDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_bdp_serviceapi_hostimpl_ui_base_WindowAdapterDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_bdp_serviceapi_hostimpl_ui_base_WindowAdapterDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_bdp_serviceapi_hostimpl_ui_base_WindowAdapterDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_bdp_serviceapi_hostimpl_ui_base_WindowAdapterDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    public boolean immediateCallback() {
        return false;
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_bdp_serviceapi_hostimpl_ui_base_WindowAdapterDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_bdp_serviceapi_hostimpl_ui_base_WindowAdapterDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final Activity getActivity() {
        return this.activity;
    }

    public final int getThemeResId() {
        return this.themeResId;
    }

    public boolean isAutoSizeChangeAdapter() {
        return WindowAdapterUtil.isAdaptLargeScreen(getContext());
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        if (isAutoSizeChangeAdapter()) {
            ((BdpWindowSizeUpdateService) BdpManager.getInst().getService(BdpWindowSizeUpdateService.class)).removeWindowSizeChangeListener(this.observer);
            this.observer = null;
        }
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_bytedance_bdp_serviceapi_hostimpl_ui_base_WindowAdapterDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        if (isAutoSizeChangeAdapter()) {
            IBdpService service = BdpManager.getInst().getService(BdpWindowSizeUpdateService.class);
            Intrinsics.checkNotNullExpressionValue(service, "getInst().getService(Bdp…pdateService::class.java)");
            this.observer = BdpWindowSizeUpdateService.DefaultImpls.addWindowSizeChangeListener$default((BdpWindowSizeUpdateService) service, null, this.activity, 0, immediateCallback(), new OnWindowSizeChangeListener() { // from class: com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterDialog.show.1
                @Override // com.bytedance.bdp.serviceapi.hostimpl.ui.listener.OnWindowSizeChangeListener
                public void onChange(BdpWindowSizeUpdate windowSizeUpdate) {
                    Intrinsics.checkNotNullParameter(windowSizeUpdate, "windowSizeUpdate");
                    WindowAdapterDialog.this.adaptSizeChange(windowSizeUpdate);
                }
            }, 5, null);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_bdp_serviceapi_hostimpl_ui_base_WindowAdapterDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_bdp_serviceapi_hostimpl_ui_base_WindowAdapterDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_bdp_serviceapi_hostimpl_ui_base_WindowAdapterDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(WindowAdapterDialog windowAdapterDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(windowAdapterDialog, false);
        }
        windowAdapterDialog.com_bytedance_bdp_serviceapi_hostimpl_ui_base_WindowAdapterDialog__hide$___twin___();
    }

    public static void com_bytedance_bdp_serviceapi_hostimpl_ui_base_WindowAdapterDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(WindowAdapterDialog windowAdapterDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(windowAdapterDialog, true);
        }
        windowAdapterDialog.com_bytedance_bdp_serviceapi_hostimpl_ui_base_WindowAdapterDialog__onStart$___twin___();
    }

    public static void com_bytedance_bdp_serviceapi_hostimpl_ui_base_WindowAdapterDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(WindowAdapterDialog windowAdapterDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(windowAdapterDialog, false);
        }
        windowAdapterDialog.com_bytedance_bdp_serviceapi_hostimpl_ui_base_WindowAdapterDialog__onStop$___twin___();
    }

    public static void INVOKESPECIAL_com_bytedance_bdp_serviceapi_hostimpl_ui_base_WindowAdapterDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_bytedance_bdp_serviceapi_hostimpl_ui_base_WindowAdapterDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_bdp_serviceapi_hostimpl_ui_base_WindowAdapterDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_bdp_serviceapi_hostimpl_ui_base_WindowAdapterDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_bdp_serviceapi_hostimpl_ui_base_WindowAdapterDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_bdp_serviceapi_hostimpl_ui_base_WindowAdapterDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_bdp_serviceapi_hostimpl_ui_base_WindowAdapterDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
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

    public final void adaptSizeChange(BdpWindowSizeUpdate windowSizeUpdate) {
        final BdpViewSize adaptSize;
        Intrinsics.checkNotNullParameter(windowSizeUpdate, "windowSizeUpdate");
        final Window window = getWindow();
        if (window != null && (adaptSize = getAdaptSize(windowSizeUpdate, WindowAdapterUtil.getScreenAvailableWidth(this.activity))) != null) {
            TimonTransmit.android_app_Activity_runOnUiThread(this.activity, new Runnable() { // from class: com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterDialog$adaptSizeChange$1$1$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    window.setLayout(adaptSize.getWidth(), adaptSize.getHeight());
                }
            });
        }
    }

    public static void INVOKESPECIAL_com_bytedance_bdp_serviceapi_hostimpl_ui_base_WindowAdapterDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_bytedance_bdp_serviceapi_hostimpl_ui_base_WindowAdapterDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WindowAdapterDialog(Activity activity, int i) {
        super(activity, i);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
        this.themeResId = i;
    }

    public BdpViewSize getAdaptSize(BdpWindowSizeUpdate windowSizeUpdate, int i) {
        int i2;
        WindowManager.LayoutParams attributes;
        Intrinsics.checkNotNullParameter(windowSizeUpdate, "windowSizeUpdate");
        Window window = getWindow();
        if (window != null && (attributes = window.getAttributes()) != null) {
            i2 = attributes.height;
        } else {
            i2 = -1;
        }
        return new BdpViewSize(i, i2);
    }
}
