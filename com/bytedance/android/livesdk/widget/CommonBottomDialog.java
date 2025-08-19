package com.bytedance.android.livesdk.widget;

import X.C07F3;
import X.C1254790ieI;
import X.C1774606qT;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.InterfaceC1461790o2A;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.Window;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.service.IMiddleWareWindowDegradeManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public abstract class CommonBottomDialog extends LiveBottomSheetDialog {
    public boolean isViewValid;

    public String getDegradeTag() {
        return "";
    }

    public abstract int getLayoutId();

    public void onCreateBefore() {
    }

    public final boolean isViewValid() {
        return this.isViewValid;
    }

    public final void removeAccessOutSideForcuse() {
        this.outsideView.setImportantForAccessibility(2);
        this.outsideView.setFocusable(false);
    }

    @Override // com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        if (!LiveInfraSettingKeys.LIVE_FIX_DIALOG_MANAGER_DUPLICATE_ADD.getValue().booleanValue()) {
            C1774606qT.LIZIZ().LIZLLL();
            C07F3.LIZLLL().LJFF();
        }
    }

    @Override // com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, android.app.Dialog, X.C06QI
    public void show() {
        INVOKESPECIAL_com_bytedance_android_livesdk_widget_CommonBottomDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        if (!LiveInfraSettingKeys.LIVE_FIX_DIALOG_MANAGER_DUPLICATE_ADD.getValue().booleanValue()) {
            C1774606qT.LIZIZ().LIZ();
            C07F3.LIZLLL().LIZ();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        IMiddleWareWindowDegradeManager iMiddleWareWindowDegradeManager;
        super.onAttachedToWindow();
        this.isViewValid = true;
        String degradeTag = getDegradeTag();
        if (degradeTag != null && degradeTag.length() != 0 && (iMiddleWareWindowDegradeManager = (IMiddleWareWindowDegradeManager) ServiceManager.getService(IMiddleWareWindowDegradeManager.class)) != null) {
            iMiddleWareWindowDegradeManager.checkDegradeForNative(degradeTag);
        }
    }

    @Override // com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        IMiddleWareWindowDegradeManager iMiddleWareWindowDegradeManager;
        super.onDetachedFromWindow();
        this.isViewValid = false;
        String degradeTag = getDegradeTag();
        if (degradeTag != null && degradeTag.length() != 0 && (iMiddleWareWindowDegradeManager = (IMiddleWareWindowDegradeManager) ServiceManager.getService(IMiddleWareWindowDegradeManager.class)) != null) {
            iMiddleWareWindowDegradeManager.checkRecoverForNative(degradeTag, "");
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_widget_CommonBottomDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(LiveBottomSheetDialog liveBottomSheetDialog) {
        super.show();
        DialogLancet.injectIfEnable(liveBottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_widget_CommonBottomDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(LiveBottomSheetDialog liveBottomSheetDialog) {
        INVOKESPECIAL_com_bytedance_android_livesdk_widget_CommonBottomDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(liveBottomSheetDialog);
        C1254790ieI.LIZ(liveBottomSheetDialog);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonBottomDialog(Context context) {
        super(context, R.style.__res_0x7f120bb7);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_widget_CommonBottomDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(LiveBottomSheetDialog liveBottomSheetDialog) {
        Intrinsics.checkNotNull(liveBottomSheetDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(liveBottomSheetDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(liveBottomSheetDialog);
        }
        INVOKESPECIAL_com_bytedance_android_livesdk_widget_CommonBottomDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(liveBottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_widget_CommonBottomDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(LiveBottomSheetDialog liveBottomSheetDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_livesdk_widget_CommonBottomDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(liveBottomSheetDialog);
        } else {
            ModalEventMonitor.record(3, liveBottomSheetDialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_livesdk_widget_CommonBottomDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(liveBottomSheetDialog);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_widget_CommonBottomDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(LiveBottomSheetDialog liveBottomSheetDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_livesdk_widget_CommonBottomDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(liveBottomSheetDialog);
        if (liveBottomSheetDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((liveBottomSheetDialog instanceof BottomSheetDialog) || (liveBottomSheetDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (liveBottomSheetDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(liveBottomSheetDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(liveBottomSheetDialog);
    }

    @Override // com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        onCreateBefore();
        super.onCreate(bundle);
        setContentView(getLayoutId());
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setGravity(80);
        }
        setBottomSheetSlideProcessor(new InterfaceC1461790o2A() { // from class: X.07Yu
            @Override // X.InterfaceC1461790o2A
            public final /* synthetic */ boolean LIZ(int i) {
                return true;
            }

            @Override // X.InterfaceC1461790o2A
            public final boolean LIZIZ() {
                return false;
            }
        });
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_widget_CommonBottomDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(LiveBottomSheetDialog liveBottomSheetDialog) {
        INVOKESPECIAL_com_bytedance_android_livesdk_widget_CommonBottomDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(liveBottomSheetDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((liveBottomSheetDialog instanceof Dialog) && liveBottomSheetDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(liveBottomSheetDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (liveBottomSheetDialog instanceof Dialog) && liveBottomSheetDialog != null) {
                c2252541CzJ.LJIIIIZZ(liveBottomSheetDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (liveBottomSheetDialog instanceof Dialog) && liveBottomSheetDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(liveBottomSheetDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (liveBottomSheetDialog instanceof Dialog) && liveBottomSheetDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(liveBottomSheetDialog));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonBottomDialog(Context context, int i) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public CommonBottomDialog(Context context, boolean z, boolean z2) {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        if (z2) {
            i = R.style.__res_0x7f120c67;
        } else if (z) {
            i = R.style.__res_0x7f120c6a;
        } else {
            i = R.style.__res_0x7f120c65;
        }
        super(context, i);
    }
}
