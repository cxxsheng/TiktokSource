package com.example.ug.explore.api.widget.guide.picture;

import X.C1116040f2V;
import X.C1117040f47;
import X.C1254790ieI;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.InterfaceC288470BCg;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.example.ug.explore.api.widget.guide.UGBaseBottomShareDialog;
import com.example.ug.explore.api.widget.guide.picture.UGWidgetGuideDialog;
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

/* loaded from: classes52.dex */
public final class UGWidgetGuideDialog extends UGBaseBottomShareDialog {
    public boolean autoDismissed;
    public UGWidgetGuideLayout guideLayout;
    public final InterfaceC288470BCg listener;
    public C1117040f47 monitorModel;
    public final C1116040f2V multiPicGuideDialogConfig;
    public int peekHeight;

    public static void com_example_ug_explore_api_widget_guide_picture_UGWidgetGuideLayout_fork_by_sceneContext_setId(UGWidgetGuideLayout uGWidgetGuideLayout, int i) {
        uGWidgetGuideLayout.setId(i);
        SceneContextHookUtil.setViewInvokePoint(uGWidgetGuideLayout, "com.example.ug.explore.api.widget.guide.picture.UGWidgetGuideDialog.getContentView()");
    }

    @Override // com.example.ug.explore.api.widget.guide.UGBaseBottomShareDialog, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final C1116040f2V getMultiPicGuideDialogConfig() {
        return this.multiPicGuideDialogConfig;
    }

    private final InterfaceC288470BCg getMultiPicGuideDialogListener() {
        return new InterfaceC288470BCg() { // from class: X.0BRR
            @Override // X.InterfaceC288470BCg
            public final void LIZJ(Bundle bundle) {
            }

            @Override // X.InterfaceC288470BCg
            public final void LJFF(int i, Bundle bundle) {
            }

            @Override // X.InterfaceC288470BCg
            public final void LIZ(int i) {
                InterfaceC288470BCg interfaceC288470BCg = this.LIZ.listener;
                if (interfaceC288470BCg != null) {
                    interfaceC288470BCg.LIZ(i);
                }
            }

            @Override // X.InterfaceC288470BCg
            public final void LIZLLL(int i, int i2) {
                InterfaceC288470BCg interfaceC288470BCg = this.LIZ.listener;
                if (interfaceC288470BCg != null) {
                    interfaceC288470BCg.LIZLLL(i, i2);
                }
            }

            @Override // X.InterfaceC288470BCg
            public final void LIZIZ(int i, Bundle bundle) {
                UGWidgetGuideDialog uGWidgetGuideDialog = this.LIZ;
                uGWidgetGuideDialog.autoDismissed = true;
                InterfaceC288470BCg interfaceC288470BCg = uGWidgetGuideDialog.listener;
                if (interfaceC288470BCg != null) {
                    interfaceC288470BCg.LIZIZ(i, null);
                }
                C1117040f47 c1117040f47 = this.LIZ.monitorModel;
                if (c1117040f47 != null) {
                    c1117040f47.LIZJ();
                }
                this.LIZ.dismiss();
            }

            @Override // X.InterfaceC288470BCg
            public final void LJ(int i, Bundle bundle) {
                UGWidgetGuideDialog uGWidgetGuideDialog = this.LIZ;
                uGWidgetGuideDialog.autoDismissed = true;
                InterfaceC288470BCg interfaceC288470BCg = uGWidgetGuideDialog.listener;
                if (interfaceC288470BCg != null) {
                    interfaceC288470BCg.LJ(i, null);
                }
                this.LIZ.dismiss();
            }
        };
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        InterfaceC288470BCg interfaceC288470BCg;
        int currentStep;
        super.dismiss();
        if (!this.autoDismissed && (interfaceC288470BCg = this.listener) != null) {
            UGWidgetGuideLayout uGWidgetGuideLayout = this.guideLayout;
            if (uGWidgetGuideLayout != null) {
                currentStep = uGWidgetGuideLayout.getCurrentStep();
            } else {
                currentStep = -1;
            }
            interfaceC288470BCg.LJFF(currentStep, null);
        }
    }

    @Override // com.example.ug.explore.api.widget.guide.UGBaseBottomShareDialog
    public void initView() {
        super.initView();
        UGWidgetGuideLayout uGWidgetGuideLayout = (UGWidgetGuideLayout) findViewById(R.id._3qk_res_0x7f0ac0fa);
        this.guideLayout = uGWidgetGuideLayout;
        if (uGWidgetGuideLayout != null) {
            uGWidgetGuideLayout.setStep(1);
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_example_ug_explore_api_widget_guide_picture_UGWidgetGuideDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        if (this.peekHeight == 0) {
            UGWidgetGuideLayout uGWidgetGuideLayout = this.guideLayout;
            int measuredHeight = 0;
            if (uGWidgetGuideLayout != null) {
                uGWidgetGuideLayout.measure(0, 0);
            }
            UGWidgetGuideLayout uGWidgetGuideLayout2 = this.guideLayout;
            if (uGWidgetGuideLayout2 != null) {
                measuredHeight = uGWidgetGuideLayout2.getMeasuredHeight();
            }
            this.peekHeight = measuredHeight;
        }
        InterfaceC288470BCg interfaceC288470BCg = this.listener;
        if (interfaceC288470BCg != null) {
            interfaceC288470BCg.LIZJ(null);
        }
    }

    @Override // com.example.ug.explore.api.widget.guide.UGBaseBottomShareDialog
    public View getContentView() throws Resources.NotFoundException {
        C1117040f47 c1117040f47 = new C1117040f47(this.multiPicGuideDialogConfig.LIZ, "widget_multi_pic_guide");
        this.monitorModel = c1117040f47;
        c1117040f47.LIZJ = SystemClock.elapsedRealtime();
        this.multiPicGuideDialogConfig.LJ = getMultiPicGuideDialogListener();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        UGWidgetGuideLayout uGWidgetGuideLayout = new UGWidgetGuideLayout(context, this.multiPicGuideDialogConfig, this.monitorModel);
        com_example_ug_explore_api_widget_guide_picture_UGWidgetGuideLayout_fork_by_sceneContext_setId(uGWidgetGuideLayout, R.id._3qk_res_0x7f0ac0fa);
        if (uGWidgetGuideLayout.getMultiPicGuideDialogConfig().LIZIZ) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(uGWidgetGuideLayout, new FrameLayout.LayoutParams((UIUtils.getScreenHeight(uGWidgetGuideLayout.getContext()) * 390) / 375, -1, 8388613));
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(uGWidgetGuideLayout, new FrameLayout.LayoutParams(-1, (int) UIUtils.dip2Px(uGWidgetGuideLayout.getContext(), 470.0f)));
        }
        uGWidgetGuideLayout.onFinishInflate();
        return uGWidgetGuideLayout;
    }

    public static void INVOKESPECIAL_com_example_ug_explore_api_widget_guide_picture_UGWidgetGuideDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(UGBaseBottomShareDialog uGBaseBottomShareDialog) {
        super.show();
        DialogLancet.injectIfEnable(uGBaseBottomShareDialog);
    }

    public static void INVOKESPECIAL_com_example_ug_explore_api_widget_guide_picture_UGWidgetGuideDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(UGBaseBottomShareDialog uGBaseBottomShareDialog) {
        INVOKESPECIAL_com_example_ug_explore_api_widget_guide_picture_UGWidgetGuideDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(uGBaseBottomShareDialog);
        C1254790ieI.LIZ(uGBaseBottomShareDialog);
    }

    public static void INVOKESPECIAL_com_example_ug_explore_api_widget_guide_picture_UGWidgetGuideDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(UGBaseBottomShareDialog uGBaseBottomShareDialog) {
        Intrinsics.checkNotNull(uGBaseBottomShareDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(uGBaseBottomShareDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(uGBaseBottomShareDialog);
        }
        INVOKESPECIAL_com_example_ug_explore_api_widget_guide_picture_UGWidgetGuideDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(uGBaseBottomShareDialog);
    }

    public static void INVOKESPECIAL_com_example_ug_explore_api_widget_guide_picture_UGWidgetGuideDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(UGBaseBottomShareDialog uGBaseBottomShareDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_example_ug_explore_api_widget_guide_picture_UGWidgetGuideDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(uGBaseBottomShareDialog);
        } else {
            ModalEventMonitor.record(3, uGBaseBottomShareDialog.getClass().getName());
            INVOKESPECIAL_com_example_ug_explore_api_widget_guide_picture_UGWidgetGuideDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(uGBaseBottomShareDialog);
        }
    }

    public static void INVOKESPECIAL_com_example_ug_explore_api_widget_guide_picture_UGWidgetGuideDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(UGBaseBottomShareDialog uGBaseBottomShareDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_example_ug_explore_api_widget_guide_picture_UGWidgetGuideDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(uGBaseBottomShareDialog);
        if (uGBaseBottomShareDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((uGBaseBottomShareDialog instanceof BottomSheetDialog) || (uGBaseBottomShareDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (uGBaseBottomShareDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(uGBaseBottomShareDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(uGBaseBottomShareDialog);
    }

    public static void INVOKESPECIAL_com_example_ug_explore_api_widget_guide_picture_UGWidgetGuideDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(UGBaseBottomShareDialog uGBaseBottomShareDialog) {
        INVOKESPECIAL_com_example_ug_explore_api_widget_guide_picture_UGWidgetGuideDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(uGBaseBottomShareDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((uGBaseBottomShareDialog instanceof Dialog) && uGBaseBottomShareDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(uGBaseBottomShareDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (uGBaseBottomShareDialog instanceof Dialog) && uGBaseBottomShareDialog != null) {
                c2252541CzJ.LJIIIIZZ(uGBaseBottomShareDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (uGBaseBottomShareDialog instanceof Dialog) && uGBaseBottomShareDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(uGBaseBottomShareDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (uGBaseBottomShareDialog instanceof Dialog) && uGBaseBottomShareDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(uGBaseBottomShareDialog));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UGWidgetGuideDialog(Context context, C1116040f2V multiPicGuideDialogConfig) {
        super(context, multiPicGuideDialogConfig.LIZIZ, multiPicGuideDialogConfig.LIZLLL);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(multiPicGuideDialogConfig, "multiPicGuideDialogConfig");
        this.multiPicGuideDialogConfig = multiPicGuideDialogConfig;
        this.listener = multiPicGuideDialogConfig.LJ;
    }
}
