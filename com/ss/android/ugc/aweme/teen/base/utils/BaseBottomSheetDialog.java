package com.ss.android.ugc.aweme.teen.base.utils;

import X.C05PQ;
import X.C0B6B;
import X.C1254790ieI;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.InterfaceC296540Bd3;
import X.InterpolatorC699100RNp;
import Y.ACListenerS43S0100000_6;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.AnimationSet;
import android.view.animation.TranslateAnimation;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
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
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public abstract class BaseBottomSheetDialog extends BottomSheetDialog {
    public Function1<? super BaseBottomSheetDialog, Boolean> backPressBlock;
    public InterfaceC296540Bd3 backPressListener;
    public boolean canDrag;
    public boolean canTouchOutsideDismiss;
    public Function1<? super BaseBottomSheetDialog, Unit> onTouchOutSideBlock;
    public C0B6B onTouchOutSideListener;

    public final InterfaceC296540Bd3 getBackPressListener() {
        return null;
    }

    public abstract int getLayoutId();

    public final void setBackPressListener(InterfaceC296540Bd3 interfaceC296540Bd3) {
    }

    public final Function1<BaseBottomSheetDialog, Boolean> getBackPressBlock() {
        return this.backPressBlock;
    }

    public final boolean getCanDrag() {
        return this.canDrag;
    }

    public final boolean getCanTouchOutsideDismiss() {
        return this.canTouchOutsideDismiss;
    }

    public final Function1<BaseBottomSheetDialog, Unit> getOnTouchOutSideBlock() {
        return this.onTouchOutSideBlock;
    }

    public final C0B6B getOnTouchOutSideListener() {
        return this.onTouchOutSideListener;
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        Function1<? super BaseBottomSheetDialog, Boolean> function1 = this.backPressBlock;
        if (function1 != null && function1.invoke(this).booleanValue()) {
            return;
        }
        super.onBackPressed();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onStart() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_teen_base_utils_BaseBottomSheetDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(findViewById(R.id.ehu));
        if (bottomSheetBehaviorFrom != null) {
            bottomSheetBehaviorFrom.setState(3);
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        TranslateAnimation translateAnimation = new TranslateAnimation(400.0f, 0.0f, 400.0f, 0.0f);
        translateAnimation.setDuration(160L);
        translateAnimation.setInterpolator(new InterpolatorC699100RNp(0.4d, 0.0d, 0.9d, 0.6d));
        translateAnimation.start();
        super.dismiss();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog
    public void show() {
        C05PQ.LIZ(this);
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 400.0f, 0.0f, 400.0f);
        translateAnimation.setDuration(300L);
        AnimationSet animationSet = new AnimationSet(this.canTouchOutsideDismiss);
        animationSet.addAnimation(translateAnimation);
        animationSet.setInterpolator(new InterpolatorC699100RNp(0.0d, 0.4d, 0.2d, 1.0d));
        animationSet.start();
        INVOKESPECIAL_com_ss_android_ugc_aweme_teen_base_utils_BaseBottomSheetDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
    }

    public final void setBackPressBlock(Function1<? super BaseBottomSheetDialog, Boolean> function1) {
        this.backPressBlock = function1;
    }

    public final void setCanDrag(boolean z) {
        this.canDrag = z;
    }

    public final void setCanTouchOutsideDismiss(boolean z) {
        this.canTouchOutsideDismiss = z;
    }

    public final void setOnTouchOutSideBlock(Function1<? super BaseBottomSheetDialog, Unit> function1) {
        this.onTouchOutSideBlock = function1;
    }

    public final void setOnTouchOutSideListener(C0B6B c0b6b) {
        this.onTouchOutSideListener = c0b6b;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_teen_base_utils_BaseBottomSheetDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        super.show();
        DialogLancet.injectIfEnable(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_teen_base_utils_BaseBottomSheetDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(BottomSheetDialog bottomSheetDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_teen_base_utils_BaseBottomSheetDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(bottomSheetDialog);
        C1254790ieI.LIZ(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_teen_base_utils_BaseBottomSheetDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(BottomSheetDialog bottomSheetDialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(bottomSheetDialog);
        }
        super.onStart();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(getLayoutId());
        fix(this);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_teen_base_utils_BaseBottomSheetDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(BottomSheetDialog bottomSheetDialog) {
        Intrinsics.checkNotNull(bottomSheetDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(bottomSheetDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(bottomSheetDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_teen_base_utils_BaseBottomSheetDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_teen_base_utils_BaseBottomSheetDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(BottomSheetDialog bottomSheetDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_teen_base_utils_BaseBottomSheetDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomSheetDialog);
        } else {
            ModalEventMonitor.record(3, bottomSheetDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_teen_base_utils_BaseBottomSheetDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomSheetDialog);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_teen_base_utils_BaseBottomSheetDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_teen_base_utils_BaseBottomSheetDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(bottomSheetDialog);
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

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_teen_base_utils_BaseBottomSheetDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_teen_base_utils_BaseBottomSheetDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(bottomSheetDialog);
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

    public final void fix(BottomSheetDialog dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Context context = dialog.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Window window = dialog.getWindow();
        int screenHeight = UIUtils.getScreenHeight(context) - UIUtils.getStatusBarHeight(context);
        if (window != null) {
            if (screenHeight == 0) {
                screenHeight = -1;
            }
            setLayout(window, -1, screenHeight);
            window.setGravity(80);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.gravity = 80;
            window.setAttributes(attributes);
            View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.ehu);
            if (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.setBackground(new ColorDrawable(0));
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), R.id.v9__res_0x7f0a9185);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS43S0100000_6(this, 593));
            }
            if (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById != null) {
                BottomSheetBehavior.from(viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById).setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0Bd2
                    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                    public final void onSlide(View p0, float f) {
                        Intrinsics.checkNotNullParameter(p0, "p0");
                    }

                    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                    public final void onStateChanged(View p0, int i) {
                        Intrinsics.checkNotNullParameter(p0, "p0");
                        if (i == 5) {
                            this.LIZ.dismiss();
                        } else {
                            if (i != 1 || this.LIZ.getCanDrag()) {
                                return;
                            }
                            BottomSheetBehavior.from(this.LIZ.findViewById(R.id.ehu)).setState(3);
                        }
                    }
                });
            }
            dialog.setCanceledOnTouchOutside(this.canTouchOutsideDismiss);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, ViewCompat.MEASURED_STATE_MASK);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseBottomSheetDialog(Context context, int i) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.canTouchOutsideDismiss = true;
        this.canDrag = true;
    }

    private final void setLayout(Window window, int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(Build.MANUFACTURER);
        sb.append('-');
        sb.append(Build.MODEL);
        String strRelease = StringBuilderCache.release(sb);
        if (!TextUtils.equals("vivo-V1821A", strRelease) && !TextUtils.equals("vivo-V1821T", strRelease)) {
            window.setLayout(i, i2);
        } else {
            window.setLayout(i, -2);
        }
    }
}
