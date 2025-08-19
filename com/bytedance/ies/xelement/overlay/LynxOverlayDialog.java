package com.bytedance.ies.xelement.overlay;

import X.C0WS0;
import X.C1254790ieI;
import X.C1261570ipE;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C818860VxZ;
import X.C827640WRz;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.lynx.tasm.behavior.TouchEventDispatcher;
import com.lynx.tasm.utils.ContextUtils;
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
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class LynxOverlayDialog extends Dialog {
    public final LynxOverlayView overlay;
    public final Lazy statusBarHeight$delegate;

    public void com_bytedance_ies_xelement_overlay_LynxOverlayDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_ies_xelement_overlay_LynxOverlayDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_ies_xelement_overlay_LynxOverlayDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_ies_xelement_overlay_LynxOverlayDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_ies_xelement_overlay_LynxOverlayDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_ies_xelement_overlay_LynxOverlayDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_ies_xelement_overlay_LynxOverlayDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    private final int getBelowContainerHeightOffset() {
        if (!this.overlay.isStatusBarTranslucent()) {
            return -getStatusBarHeight();
        }
        return 0;
    }

    private final int getStatusBarHeight() {
        return ((Number) this.statusBarHeight$delegate.getValue()).intValue();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        if (!isInvalidContext(context)) {
            super.dismiss();
        }
    }

    @Override // android.app.Dialog
    public void show() {
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        if (isInvalidContext(context)) {
            return;
        }
        Window window2 = getWindow();
        if (window2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window2, 131072);
        }
        Window window3 = getWindow();
        if (window3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window3, 8, 8);
        }
        INVOKESPECIAL_com_bytedance_ies_xelement_overlay_LynxOverlayDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        Activity ownerActivity = getOwnerActivity();
        if (ownerActivity != null && (window = ownerActivity.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            int iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
            Window window4 = getWindow();
            if (window4 != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window4)) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2, iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility);
            }
        }
        Window window5 = getWindow();
        if (window5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window5, 8);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_ies_xelement_overlay_LynxOverlayDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_ies_xelement_overlay_LynxOverlayDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_ies_xelement_overlay_LynxOverlayDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(LynxOverlayDialog lynxOverlayDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(lynxOverlayDialog, false);
        }
        lynxOverlayDialog.com_bytedance_ies_xelement_overlay_LynxOverlayDialog__hide$___twin___();
    }

    public static void com_bytedance_ies_xelement_overlay_LynxOverlayDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(LynxOverlayDialog lynxOverlayDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(lynxOverlayDialog, true);
        }
        lynxOverlayDialog.com_bytedance_ies_xelement_overlay_LynxOverlayDialog__onStart$___twin___();
    }

    public static void com_bytedance_ies_xelement_overlay_LynxOverlayDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(LynxOverlayDialog lynxOverlayDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(lynxOverlayDialog, false);
        }
        lynxOverlayDialog.com_bytedance_ies_xelement_overlay_LynxOverlayDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
        }
    }

    public final boolean superDispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        return super.dispatchTouchEvent(ev);
    }

    public static void INVOKESPECIAL_com_bytedance_ies_xelement_overlay_LynxOverlayDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_bytedance_ies_xelement_overlay_LynxOverlayDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_ies_xelement_overlay_LynxOverlayDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_ies_xelement_overlay_LynxOverlayDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_ies_xelement_overlay_LynxOverlayDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    private final boolean isInvalidContext(Context context) {
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            if (activity.isFinishing() || activity.isDestroyed()) {
                return true;
            }
        }
        return false;
    }

    public final int getStatusBarHeight(Context context) {
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(context.getResources(), "status_bar_height", "dimen", "android");
        if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier > 0) {
            return context.getResources().getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
        }
        return 0;
    }

    public static void INVOKESPECIAL_com_bytedance_ies_xelement_overlay_LynxOverlayDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_ies_xelement_overlay_LynxOverlayDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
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

    public final boolean dispatchTouchEventToBelowContainer(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Activity activity = ContextUtils.getActivity(this.overlay.getLynxContext());
        if (activity != null) {
            float belowContainerHeightOffset = getBelowContainerHeightOffset();
            event.offsetLocation(-0.0f, -belowContainerHeightOffset);
            boolean zDispatchTouchEvent = activity.dispatchTouchEvent(event);
            event.offsetLocation(0.0f, belowContainerHeightOffset);
            return zDispatchTouchEvent;
        }
        return false;
    }

    public final boolean innerDispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        boolean z = false;
        if (handleTouchEvent(ev.getX(), ev.getY())) {
            float transLeft = this.overlay.getTransLeft();
            float transTop = this.overlay.getTransTop();
            ev.offsetLocation(-transLeft, -transTop);
            TouchEventDispatcher touchEventDispatcher = this.overlay.getTouchEventDispatcher();
            if (touchEventDispatcher != null && touchEventDispatcher.onTouchEvent(ev, this.overlay)) {
                z = true;
            }
            ev.offsetLocation(transLeft, transTop);
        }
        return z;
    }

    public static void INVOKESPECIAL_com_bytedance_ies_xelement_overlay_LynxOverlayDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_bytedance_ies_xelement_overlay_LynxOverlayDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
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

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (innerDispatchTouchEvent(ev)) {
            return super.dispatchTouchEvent(ev);
        }
        Iterator it = ((ArrayList) C0WS0.LIZ).iterator();
        while (it.hasNext()) {
            C827640WRz c827640WRz = (C827640WRz) it.next();
            if (c827640WRz.LIZIZ.innerDispatchTouchEvent(ev) && !Intrinsics.areEqual(this, c827640WRz.LIZIZ)) {
                return c827640WRz.LIZIZ.superDispatchTouchEvent(ev);
            }
        }
        ArrayList arrayList = (ArrayList) C0WS0.LIZ;
        if ((!arrayList.isEmpty()) && arrayList != null) {
            return ((C827640WRz) arrayList.get(0)).LIZIZ.dispatchTouchEventToBelowContainer(ev);
        }
        return false;
    }

    private final boolean handleTouchEvent(float f, float f2) {
        return this.overlay.needHandleEvent(f, f2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LynxOverlayDialog(Context context, LynxOverlayView overlay) {
        super(context, R.style.__res_0x7f1204d5);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(overlay, "overlay");
        this.overlay = overlay;
        this.statusBarHeight$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 209));
    }
}
