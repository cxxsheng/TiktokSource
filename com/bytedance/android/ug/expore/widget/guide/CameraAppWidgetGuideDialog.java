package com.bytedance.android.ug.expore.widget.guide;

import X.C0I3S;
import X.C1115980f2P;
import X.C1254790ieI;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C298380Bg1;
import X.InterfaceC298390Bg2;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.Window;
import android.view.WindowManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.expore.widget.guide.CameraAppWidgetGuideDialog;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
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
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes52.dex */
public final class CameraAppWidgetGuideDialog extends BottomSheetDialog implements ByteXGenericLifecycleObserver {
    public static final C298380Bg1 Companion = new Object() { // from class: X.0Bg1
    };
    public final Context activity;
    public CameraAppWidgetGuideLayout guideLayout;
    public boolean hasRequestPermission;
    public boolean isClickNextOrClose;
    public final String mEnterFrom;
    public boolean mHostIsPaused;
    public final LifecycleOwner mLifecycleOwner;
    public int peekHeight;

    private final int getContentResId() {
        return R.layout.__res_0x7f0d0619;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_PAUSE) {
            onHostPause();
        } else if (event == Lifecycle.Event.ON_RESUME) {
            onHostResume();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onHostDestroy();
        }
    }

    public final Context getActivity() {
        return this.activity;
    }

    public final String getMEnterFrom() {
        return this.mEnterFrom;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        if (!this.isClickNextOrClose) {
            C1115980f2P.LIZIZ(this.mEnterFrom, "click_main");
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onHostDestroy() {
        this.mLifecycleOwner.getLifecycle().removeObserver(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onHostPause() {
        this.mHostIsPaused = true;
        Window window = getWindow();
        if (window != null) {
            window.setWindowAnimations(0);
        }
    }

    private final void initView() {
        CameraAppWidgetGuideLayout cameraAppWidgetGuideLayout = (CameraAppWidgetGuideLayout) findViewById(R.id.c1g);
        this.guideLayout = cameraAppWidgetGuideLayout;
        if (cameraAppWidgetGuideLayout != null) {
            cameraAppWidgetGuideLayout.setWidgetGuideLayoutListener(new InterfaceC298390Bg2() { // from class: X.0Bg0
                @Override // X.InterfaceC298390Bg2
                public final void onClose() {
                    CameraAppWidgetGuideDialog cameraAppWidgetGuideDialog = this.LIZ;
                    cameraAppWidgetGuideDialog.isClickNextOrClose = true;
                    cameraAppWidgetGuideDialog.dismiss();
                }

                @Override // X.InterfaceC298390Bg2
                public final void onFinish() {
                    CameraAppWidgetGuideDialog cameraAppWidgetGuideDialog = this.LIZ;
                    cameraAppWidgetGuideDialog.isClickNextOrClose = true;
                    cameraAppWidgetGuideDialog.dismiss();
                }
            });
        }
        CameraAppWidgetGuideLayout cameraAppWidgetGuideLayout2 = this.guideLayout;
        if (cameraAppWidgetGuideLayout2 != null) {
            cameraAppWidgetGuideLayout2.setMEnterFrom(this.mEnterFrom);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onHostResume() {
        final Window window;
        if (this.mHostIsPaused && (window = getWindow()) != null) {
            TimonTransmit.android_view_View_postDelayed(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), new Runnable() { // from class: X.0Bfz
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    window.setWindowAnimations(R.style.__res_0x7f120011);
                }
            }, 500L);
        }
        this.mHostIsPaused = false;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_bytedance_android_ug_expore_widget_guide_CameraAppWidgetGuideDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        if (this.peekHeight == 0) {
            CameraAppWidgetGuideLayout cameraAppWidgetGuideLayout = this.guideLayout;
            int measuredHeight = 0;
            if (cameraAppWidgetGuideLayout != null) {
                cameraAppWidgetGuideLayout.measure(0, 0);
            }
            CameraAppWidgetGuideLayout cameraAppWidgetGuideLayout2 = this.guideLayout;
            if (cameraAppWidgetGuideLayout2 != null) {
                measuredHeight = cameraAppWidgetGuideLayout2.getMeasuredHeight();
            }
            this.peekHeight = measuredHeight;
            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(findViewById(R.id.ehu));
            int peekHeight = this.peekHeight;
            if (peekHeight == 0) {
                peekHeight = bottomSheetBehaviorFrom.getPeekHeight();
            }
            bottomSheetBehaviorFrom.setPeekHeight(peekHeight);
        }
        C0I3S.LJIIJJI(AppWidgetKey.CAMERA_APP_WIDGET, "guide_pop", new Bundle());
    }

    public static void INVOKESPECIAL_com_bytedance_android_ug_expore_widget_guide_CameraAppWidgetGuideDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        super.show();
        DialogLancet.injectIfEnable(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_ug_expore_widget_guide_CameraAppWidgetGuideDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(BottomSheetDialog bottomSheetDialog) {
        INVOKESPECIAL_com_bytedance_android_ug_expore_widget_guide_CameraAppWidgetGuideDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(bottomSheetDialog);
        C1254790ieI.LIZ(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_ug_expore_widget_guide_CameraAppWidgetGuideDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(BottomSheetDialog bottomSheetDialog) {
        Intrinsics.checkNotNull(bottomSheetDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(bottomSheetDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(bottomSheetDialog);
        }
        INVOKESPECIAL_com_bytedance_android_ug_expore_widget_guide_CameraAppWidgetGuideDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_ug_expore_widget_guide_CameraAppWidgetGuideDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(BottomSheetDialog bottomSheetDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_ug_expore_widget_guide_CameraAppWidgetGuideDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomSheetDialog);
        } else {
            ModalEventMonitor.record(3, bottomSheetDialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_ug_expore_widget_guide_CameraAppWidgetGuideDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomSheetDialog);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_ug_expore_widget_guide_CameraAppWidgetGuideDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_ug_expore_widget_guide_CameraAppWidgetGuideDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(bottomSheetDialog);
        if (bottomSheetDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((bottomSheetDialog instanceof BottomSheetDialog) || (bottomSheetDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (bottomSheetDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(bottomSheetDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_ug_expore_widget_guide_CameraAppWidgetGuideDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        INVOKESPECIAL_com_bytedance_android_ug_expore_widget_guide_CameraAppWidgetGuideDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(bottomSheetDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((bottomSheetDialog instanceof Dialog) && bottomSheetDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(bottomSheetDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (bottomSheetDialog instanceof Dialog) && bottomSheetDialog != null) {
                c2252541CzJ.LJIIIIZZ(bottomSheetDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (bottomSheetDialog instanceof Dialog) && bottomSheetDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(bottomSheetDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (bottomSheetDialog instanceof Dialog) && bottomSheetDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(bottomSheetDialog));
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(getContentResId());
        Window window = getWindow();
        if (window != null) {
            int screenHeight = UIUtils.getScreenHeight(window.getContext()) - UIUtils.getStatusBarHeight(window.getContext());
            if (screenHeight == 0) {
                screenHeight = -1;
            }
            window.setLayout(-1, screenHeight);
            window.setGravity(80);
            WindowManager.LayoutParams attributes = window.getAttributes();
            window.getAttributes().gravity = 80;
            window.setAttributes(attributes);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.ehu).setBackgroundDrawable(new ColorDrawable(0));
            setCanceledOnTouchOutside(true);
        }
        this.mLifecycleOwner.getLifecycle().addObserver(this);
        initView();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CameraAppWidgetGuideDialog(Context activity, String mEnterFrom) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(mEnterFrom, "mEnterFrom");
        this.activity = activity;
        this.mEnterFrom = mEnterFrom;
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        this.mLifecycleOwner = (LifecycleOwner) activity;
    }
}
