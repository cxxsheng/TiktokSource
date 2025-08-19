package com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.dialog;

import X.AnonymousClass0504;
import X.C020P;
import X.C05IV;
import X.C1273204rn;
import X.C2256591DDy;
import X.InterfaceC2256481DDn;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.settings.TeenDialogNotShowExp;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.utils.TeenDialogController;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.utils.TeenModeSpHelper;
import com.ss.android.ugc.aweme.compliance_protection_common_api.common.WindowVisualStyleType;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public abstract class AbsNewUpdatedTeenGuideDialog extends BottomSheetDialog implements InterfaceC2256481DDn {
    public static final C05IV Companion = new Object() { // from class: X.05IV
    };
    public static final float SMALL_DEVICE_SIZE_GEAR_FIRST = 360.0f;
    public static final float SMALL_DEVICE_SIZE_GEAR_SECOND = 320.0f;
    public final long mStartedTime;

    public void adjustSmallDeviceSizeGearFirst() {
    }

    public void adjustSmallDeviceSizeGearSecond() {
    }

    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
    }

    public abstract int getContentLayout();

    public CountDownTimer getTimer() {
        return null;
    }

    public void onBottomSheetSlide(View bottomSheet, float f) {
        Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
    }

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return C1273204rn.LIZ();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onStart() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_compliance_protection_teenmode_ui_dialog_AbsNewUpdatedTeenGuideDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        adjustSmallSizeDevice();
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        safeDismiss("back", true);
        super.onBackPressed();
    }

    public final boolean isSmallDeviceSizeGearSecond() {
        if (ScreenUtils.getScreenWidth(getContext()) <= UIUtils.dip2Px(getContext(), 320.0f)) {
            return true;
        }
        return false;
    }

    public final void jumpToTeenMode() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        AnonymousClass0504.LIZ(context, this, "");
        safeDismiss("enter_teen_mode", true);
    }

    private final void mobAlertDuration() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.mStartedTime;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        TeenDialogController teenDialogController = TeenDialogController.LIZ;
        teenDialogController.getClass();
        eventMapBuilderNewBuilder.appendParam("UI_ID", TeenDialogController.LJIIIIZZ);
        teenDialogController.getClass();
        eventMapBuilderNewBuilder.appendParam("user_type", TeenDialogController.LIZJ);
        eventMapBuilderNewBuilder.appendParam("duration", jCurrentTimeMillis);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_mode_alert_duration", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.dialog.AbsNewUpdatedTeenGuideDialog", "com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.dialog.AbsNewUpdatedTeenGuideDialog", "mobAlertDuration", "()V", "0");
    }

    private final void adjustSmallSizeDevice() {
        int screenWidth = ScreenUtils.getScreenWidth(getContext());
        float fDip2Px = UIUtils.dip2Px(getContext(), 360.0f);
        float fDip2Px2 = UIUtils.dip2Px(getContext(), 320.0f);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AbsNewUpdatedTeenGuideDialog adjustSmallSizeDevice screenWidth=");
        sb.append(screenWidth);
        sb.append(" smallScreenWidthGearFirst=");
        sb.append(fDip2Px);
        sb.append(" smallScreenWidthGearSecond=");
        sb.append(fDip2Px2);
        C020P.LIZ(StringBuilderCache.release(sb));
        float f = screenWidth;
        if (f > fDip2Px2 && f <= fDip2Px) {
            adjustSmallDeviceSizeGearFirst();
        } else {
            if (f > fDip2Px2) {
                return;
            }
            adjustSmallDeviceSizeGearSecond();
        }
    }

    private final void fix() {
        float currentFontScale;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Window window = getWindow();
        View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = null;
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes != null) {
                attributes.width = -1;
                attributes.height = -1;
            }
            if (window != null) {
                window.setAttributes(attributes);
                viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.ehu);
            }
        }
        BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById);
        bottomSheetBehaviorFrom.setState(3);
        if (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.setBackground(new ColorDrawable(0));
        }
        if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, R.id.v9__res_0x7f0a9185)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 1754));
        }
        bottomSheetBehaviorFrom.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.05IT
            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public final void onSlide(View p0, float f) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                this.LIZ.onBottomSheetSlide(p0, f);
            }

            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public final void onStateChanged(View p0, int i) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                if (i == 5) {
                    this.LIZ.safeDismiss("drag", true);
                }
            }
        });
        TeenDialogController.LIZ.getClass();
        WindowVisualStyleType windowVisualStyleType = TeenDialogController.LJFF;
        if (windowVisualStyleType != null && windowVisualStyleType.getHasCover()) {
            if (window != null) {
                window.setDimAmount(0.5f);
            }
        } else if (window != null) {
            window.setDimAmount(0.0f);
        }
        if (LargeFontModeService.LIZ().isLargeFontMode() && !isSmallDeviceSizeGearSecond()) {
            currentFontScale = LargeFontModeService.LIZ().getCurrentFontScale();
        } else {
            currentFontScale = 1.0f;
        }
        adjustLargeFontStyle(currentFontScale);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_compliance_protection_teenmode_ui_dialog_AbsNewUpdatedTeenGuideDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(BottomSheetDialog bottomSheetDialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(bottomSheetDialog);
        }
        super.onStart();
    }

    public void adjustLargeFontStyle(float f) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AbsNewUpdatedTeenGuideDialog adjustLargeFontStyle fontScale=");
        sb.append(f);
        C020P.LIZ(StringBuilderCache.release(sb));
    }

    public void mobAlertClose(String cancelType) {
        Intrinsics.checkNotNullParameter(cancelType, "cancelType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        TeenDialogController teenDialogController = TeenDialogController.LIZ;
        teenDialogController.getClass();
        eventMapBuilderNewBuilder.appendParam("UI_ID", TeenDialogController.LJIIIIZZ);
        teenDialogController.getClass();
        eventMapBuilderNewBuilder.appendParam("user_type", TeenDialogController.LIZJ);
        eventMapBuilderNewBuilder.appendParam("cancel_type", cancelType);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_mode_alert_close", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.dialog.AbsNewUpdatedTeenGuideDialog", "com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.dialog.AbsNewUpdatedTeenGuideDialog", "mobAlertClose", "(Ljava/lang/String;)V", "0");
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(getContentLayout());
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AbsNewUpdatedTeenGuideDialog_onCreate");
        transmitHandler.postDelayed(new Runnable() { // from class: X.05IU
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                CountDownTimer timer = this.a.getTimer();
                if (timer != null) {
                    CallbackContextCarrier.captureAndSet(timer);
                    timer.start();
                }
            }
        }, 150L);
        fix();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsNewUpdatedTeenGuideDialog(Context context, int i) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mStartedTime = System.currentTimeMillis();
    }

    public final void safeDismiss(String cancelType, boolean z) {
        Intrinsics.checkNotNullParameter(cancelType, "cancelType");
        try {
            if (isShowing()) {
                if (z) {
                    mobAlertClose(cancelType);
                }
                if (((Number) TeenDialogNotShowExp.LIZ.getValue()).intValue() == 1 && (Intrinsics.areEqual("empty", cancelType) || Intrinsics.areEqual("drag", cancelType) || Intrinsics.areEqual("close", cancelType))) {
                    TeenModeSpHelper.LIZ().storeBoolean("teen_dialog_not_show", true);
                }
                mobAlertDuration();
                dismiss();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.tee.ui.di.abs65", "safdis", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = new StringBuilder("AbsNewUpdatedTeenGuideDialog safeDismiss errorMsg=");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            sb.append(Unit.INSTANCE);
            C020P.LIZ(sb.toString());
        }
    }
}
