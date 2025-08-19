package com.example.ug.explore.api.widget.guide;

import X.C1119690f8O;
import X.C1254790ieI;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.InterfaceC298280Bfr;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.example.ug.explore.api.widget.guide.VideoGuideDialog;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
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
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class VideoGuideDialog extends UGBaseBottomShareDialog {
    public final C1119690f8O config;
    public boolean manualDismissed;
    public InterfaceC298280Bfr originListener;
    public int peekHeight;
    public VideoGuideLayout videoGuideLayout;

    public static void com_example_ug_explore_api_widget_guide_VideoGuideLayout_fork_by_sceneContext_setId(VideoGuideLayout videoGuideLayout, int i) {
        videoGuideLayout.setId(i);
        SceneContextHookUtil.setViewInvokePoint(videoGuideLayout, "com.example.ug.explore.api.widget.guide.VideoGuideDialog.getContentView()");
    }

    @Override // com.example.ug.explore.api.widget.guide.UGBaseBottomShareDialog, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final C1119690f8O getConfig() {
        return this.config;
    }

    private final InterfaceC298280Bfr getVideoGuideListener() {
        return new InterfaceC298280Bfr() { // from class: X.0Bfq
            @Override // X.InterfaceC298280Bfr
            public final void LIZJ(Bundle bundle) {
            }

            @Override // X.InterfaceC298280Bfr
            public final void onCancel(int i) {
            }

            @Override // X.InterfaceC298280Bfr
            public final void LIZ(int i) {
                InterfaceC298280Bfr interfaceC298280Bfr = this.LIZ.originListener;
                if (interfaceC298280Bfr != null) {
                    interfaceC298280Bfr.LIZ(i);
                }
            }

            @Override // X.InterfaceC298280Bfr
            public final void LJFF(int i) {
                InterfaceC298280Bfr interfaceC298280Bfr = this.LIZ.originListener;
                if (interfaceC298280Bfr != null) {
                    interfaceC298280Bfr.LJFF(i);
                }
            }

            @Override // X.InterfaceC298280Bfr
            public final void onPlayCompleted(int i) {
                InterfaceC298280Bfr interfaceC298280Bfr = this.LIZ.originListener;
                if (interfaceC298280Bfr != null) {
                    interfaceC298280Bfr.onPlayCompleted(i);
                }
            }

            @Override // X.InterfaceC298280Bfr
            public final void LJ(int i) {
                VideoGuideDialog videoGuideDialog = this.LIZ;
                videoGuideDialog.manualDismissed = true;
                InterfaceC298280Bfr interfaceC298280Bfr = videoGuideDialog.originListener;
                if (interfaceC298280Bfr != null) {
                    interfaceC298280Bfr.LJ(i);
                }
                this.LIZ.dismiss();
            }

            @Override // X.InterfaceC298280Bfr
            public final void LIZIZ(int i, Bundle bundle) {
                VideoGuideDialog videoGuideDialog = this.LIZ;
                videoGuideDialog.manualDismissed = true;
                videoGuideDialog.dismiss();
                InterfaceC298280Bfr interfaceC298280Bfr = this.LIZ.originListener;
                if (interfaceC298280Bfr != null) {
                    interfaceC298280Bfr.LIZIZ(i, null);
                }
            }

            @Override // X.InterfaceC298280Bfr
            public final void LIZLLL(int i, int i2, Bundle bundle) {
                InterfaceC298280Bfr interfaceC298280Bfr = this.LIZ.originListener;
                if (interfaceC298280Bfr != null) {
                    interfaceC298280Bfr.LIZLLL(i, i2, null);
                }
            }
        };
    }

    @Override // com.example.ug.explore.api.widget.guide.UGBaseBottomShareDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onStop() {
        ISimPlayer iSimPlayer;
        super.onStop();
        VideoGuideLayout videoGuideLayout = this.videoGuideLayout;
        if (videoGuideLayout != null && (iSimPlayer = videoGuideLayout.n) != null) {
            iSimPlayer.release();
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        InterfaceC298280Bfr interfaceC298280Bfr;
        int currentStep$ug_explore_api_release;
        super.dismiss();
        if (!this.manualDismissed && (interfaceC298280Bfr = this.originListener) != null) {
            VideoGuideLayout videoGuideLayout = this.videoGuideLayout;
            if (videoGuideLayout != null) {
                currentStep$ug_explore_api_release = videoGuideLayout.getCurrentStep$ug_explore_api_release();
            } else {
                currentStep$ug_explore_api_release = -1;
            }
            interfaceC298280Bfr.onCancel(currentStep$ug_explore_api_release);
        }
    }

    @Override // com.example.ug.explore.api.widget.guide.UGBaseBottomShareDialog
    public void initView() {
        super.initView();
        VideoGuideLayout videoGuideLayout = (VideoGuideLayout) findViewById(R.id._3qp_res_0x7f0ac0ff);
        this.videoGuideLayout = videoGuideLayout;
        if (videoGuideLayout != null) {
            videoGuideLayout.setStep(this.config.LIZIZ);
        }
    }

    @Override // com.example.ug.explore.api.widget.guide.UGBaseBottomShareDialog
    public View getContentView() {
        C1119690f8O c1119690f8O = this.config;
        this.originListener = c1119690f8O.LJ;
        c1119690f8O.LJ = getVideoGuideListener();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        VideoGuideLayout videoGuideLayout = new VideoGuideLayout(context, this.config);
        com_example_ug_explore_api_widget_guide_VideoGuideLayout_fork_by_sceneContext_setId(videoGuideLayout, R.id._3qp_res_0x7f0ac0ff);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(videoGuideLayout, new FrameLayout.LayoutParams(-1, -1));
        videoGuideLayout.onFinishInflate();
        return videoGuideLayout;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_example_ug_explore_api_widget_guide_VideoGuideDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        if (this.peekHeight == 0) {
            VideoGuideLayout videoGuideLayout = this.videoGuideLayout;
            int measuredHeight = 0;
            if (videoGuideLayout != null) {
                videoGuideLayout.measure(0, 0);
            }
            VideoGuideLayout videoGuideLayout2 = this.videoGuideLayout;
            if (videoGuideLayout2 != null) {
                measuredHeight = videoGuideLayout2.getMeasuredHeight();
            }
            this.peekHeight = measuredHeight;
            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(findViewById(R.id.ehu));
            int peekHeight = this.peekHeight;
            if (peekHeight == 0) {
                peekHeight = bottomSheetBehaviorFrom.getPeekHeight();
            }
            bottomSheetBehaviorFrom.setPeekHeight(peekHeight);
        }
        InterfaceC298280Bfr interfaceC298280Bfr = this.originListener;
        if (interfaceC298280Bfr != null) {
            interfaceC298280Bfr.LIZJ(null);
        }
    }

    public static void INVOKESPECIAL_com_example_ug_explore_api_widget_guide_VideoGuideDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(UGBaseBottomShareDialog uGBaseBottomShareDialog) {
        super.show();
        DialogLancet.injectIfEnable(uGBaseBottomShareDialog);
    }

    public static void INVOKESPECIAL_com_example_ug_explore_api_widget_guide_VideoGuideDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(UGBaseBottomShareDialog uGBaseBottomShareDialog) {
        INVOKESPECIAL_com_example_ug_explore_api_widget_guide_VideoGuideDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(uGBaseBottomShareDialog);
        C1254790ieI.LIZ(uGBaseBottomShareDialog);
    }

    public static void INVOKESPECIAL_com_example_ug_explore_api_widget_guide_VideoGuideDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(UGBaseBottomShareDialog uGBaseBottomShareDialog) {
        Intrinsics.checkNotNull(uGBaseBottomShareDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(uGBaseBottomShareDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(uGBaseBottomShareDialog);
        }
        INVOKESPECIAL_com_example_ug_explore_api_widget_guide_VideoGuideDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(uGBaseBottomShareDialog);
    }

    public static void INVOKESPECIAL_com_example_ug_explore_api_widget_guide_VideoGuideDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(UGBaseBottomShareDialog uGBaseBottomShareDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_example_ug_explore_api_widget_guide_VideoGuideDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(uGBaseBottomShareDialog);
        } else {
            ModalEventMonitor.record(3, uGBaseBottomShareDialog.getClass().getName());
            INVOKESPECIAL_com_example_ug_explore_api_widget_guide_VideoGuideDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(uGBaseBottomShareDialog);
        }
    }

    public static void INVOKESPECIAL_com_example_ug_explore_api_widget_guide_VideoGuideDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(UGBaseBottomShareDialog uGBaseBottomShareDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_example_ug_explore_api_widget_guide_VideoGuideDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(uGBaseBottomShareDialog);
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

    public static void INVOKESPECIAL_com_example_ug_explore_api_widget_guide_VideoGuideDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(UGBaseBottomShareDialog uGBaseBottomShareDialog) {
        INVOKESPECIAL_com_example_ug_explore_api_widget_guide_VideoGuideDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(uGBaseBottomShareDialog);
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
    public VideoGuideDialog(Context context, C1119690f8O config) {
        super(context, false, config.LIZLLL);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        this.config = config;
    }
}
