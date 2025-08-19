package com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.dialog;

import X.C0HHR;
import X.C0T9N;
import X.C1254790ieI;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.InterpolatorC699100RNp;
import Y.ACListenerS40S0100000_2;
import Y.ATListenerS613S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationSet;
import android.view.animation.TranslateAnimation;
import android.widget.Button;
import android.widget.TextView;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.lighten.core.ISmartImageView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.common.widget.RadiusLayout;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.utils.TeenDialogController;
import com.ss.android.ugc.aweme.compliance_protection_common_api.common.ImageInfoStruct;
import com.ss.android.ugc.aweme.compliance_protection_common_api.common.PopupWindowStruct;
import com.ss.android.ugc.aweme.compliance_protection_common_api.common.WindowVisualStyleType;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class NewTeenGuideForNormalDialog extends AbsLiteTeenDialog {
    public final String TAG;
    public long currentTime;
    public final int layoutResId;
    public final PopupWindowStruct windowConfig;

    public final long getCurrentTime() {
        return this.currentTime;
    }

    @Override // com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.dialog.AbsLiteTeenDialog
    public int getLayoutResId() {
        return this.layoutResId;
    }

    public final String getTAG() {
        return this.TAG;
    }

    public final PopupWindowStruct getWindowConfig() {
        return this.windowConfig;
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onStop() {
        super.onStop();
        EventBusWrapper.unregister(this);
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        super.onBackPressed();
        reportCloseTeenModeAlert("back");
    }

    private final void updateDialogText() {
        TextView textView = (TextView) findViewById(R.id.z8x);
        TeenDialogController teenDialogController = TeenDialogController.LIZ;
        teenDialogController.getClass();
        textView.setText(TeenDialogController.LJI);
        TextView textView2 = (TextView) findViewById(R.id.ccn);
        teenDialogController.getClass();
        textView2.setText(TeenDialogController.LJII);
    }

    public final void initView() {
        String imageUrl;
        ImageInfoStruct imageInfo = this.windowConfig.getImageInfo();
        if (imageInfo == null || (imageUrl = imageInfo.getImageUrl()) == null) {
            imageUrl = "";
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(imageUrl);
        lightenImageRequestBuilderLoad.LIZJ();
        lightenImageRequestBuilderLoad.autoPlayAnimations(true);
        lightenImageRequestBuilderLoad.LJJIZ = true;
        lightenImageRequestBuilderLoad.LJIJI = R.drawable.__res_0x7f081625;
        lightenImageRequestBuilderLoad.into((ISmartImageView) findViewById(R.id.z8w));
        lightenImageRequestBuilderLoad.display();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog
    public void show() {
        this.currentTime = System.currentTimeMillis();
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 400.0f, 0.0f, 400.0f);
        translateAnimation.setDuration(300L);
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.addAnimation(translateAnimation);
        animationSet.setInterpolator(new InterpolatorC699100RNp(0.0d, 0.4d, 0.2d, 1.0d));
        animationSet.start();
        INVOKESPECIAL_com_ss_android_ugc_aweme_compliance_protection_teenmode_ui_dialog_NewTeenGuideForNormalDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.currentTime;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        TeenDialogController teenDialogController = TeenDialogController.LIZ;
        teenDialogController.getClass();
        eventMapBuilderNewBuilder.appendParam("UI_ID", TeenDialogController.LJIIIIZZ);
        teenDialogController.getClass();
        eventMapBuilderNewBuilder.appendParam("user_type", TeenDialogController.LIZJ);
        eventMapBuilderNewBuilder.appendParam("duration", jCurrentTimeMillis);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_mode_alert_duration", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.dialog.NewTeenGuideForNormalDialog", "com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.dialog.NewTeenGuideForNormalDialog", "dismiss", "()V", "0");
        TranslateAnimation translateAnimation = new TranslateAnimation(400.0f, 0.0f, 400.0f, 0.0f);
        translateAnimation.setDuration(160L);
        translateAnimation.setInterpolator(new InterpolatorC699100RNp(0.4d, 0.0d, 0.9d, 0.6d));
        translateAnimation.start();
        super.dismiss();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008c A[Catch: Exception -> 0x012d, TryCatch #0 {Exception -> 0x012d, blocks: (B:18:0x004b, B:20:0x0051, B:21:0x0060, B:23:0x0066, B:24:0x0082, B:27:0x008e, B:29:0x00a8, B:31:0x00ae, B:37:0x00ba, B:39:0x00c0, B:40:0x00c6, B:44:0x00d2, B:45:0x00d6, B:47:0x00df, B:50:0x00e6, B:53:0x00fb, B:55:0x0113, B:56:0x011e, B:57:0x0121, B:59:0x0125, B:60:0x0129, B:26:0x008c, B:13:0x0040), top: B:72:0x0040 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void textLinkToSet() {
        /*
            Method dump skipped, instructions count: 417
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.dialog.NewTeenGuideForNormalDialog.textLinkToSet():void");
    }

    public final void setCurrentTime(long j) {
        this.currentTime = j;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_compliance_protection_teenmode_ui_dialog_NewTeenGuideForNormalDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(AbsLiteTeenDialog absLiteTeenDialog) {
        super.show();
        DialogLancet.injectIfEnable(absLiteTeenDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_compliance_protection_teenmode_ui_dialog_NewTeenGuideForNormalDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(AbsLiteTeenDialog absLiteTeenDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_compliance_protection_teenmode_ui_dialog_NewTeenGuideForNormalDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(absLiteTeenDialog);
        C1254790ieI.LIZ(absLiteTeenDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_compliance_protection_teenmode_ui_dialog_NewTeenGuideForNormalDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(AbsLiteTeenDialog absLiteTeenDialog) {
        Intrinsics.checkNotNull(absLiteTeenDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(absLiteTeenDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(absLiteTeenDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_compliance_protection_teenmode_ui_dialog_NewTeenGuideForNormalDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(absLiteTeenDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_compliance_protection_teenmode_ui_dialog_NewTeenGuideForNormalDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(AbsLiteTeenDialog absLiteTeenDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_compliance_protection_teenmode_ui_dialog_NewTeenGuideForNormalDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(absLiteTeenDialog);
        } else {
            ModalEventMonitor.record(3, absLiteTeenDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_compliance_protection_teenmode_ui_dialog_NewTeenGuideForNormalDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(absLiteTeenDialog);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_compliance_protection_teenmode_ui_dialog_NewTeenGuideForNormalDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(AbsLiteTeenDialog absLiteTeenDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_compliance_protection_teenmode_ui_dialog_NewTeenGuideForNormalDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(absLiteTeenDialog);
        if (absLiteTeenDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((absLiteTeenDialog instanceof BottomSheetDialog) || (absLiteTeenDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (absLiteTeenDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(absLiteTeenDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(absLiteTeenDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_compliance_protection_teenmode_ui_dialog_NewTeenGuideForNormalDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(AbsLiteTeenDialog absLiteTeenDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_compliance_protection_teenmode_ui_dialog_NewTeenGuideForNormalDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(absLiteTeenDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((absLiteTeenDialog instanceof Dialog) && absLiteTeenDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(absLiteTeenDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (absLiteTeenDialog instanceof Dialog) && absLiteTeenDialog != null) {
                c2252541CzJ.LJIIIIZZ(absLiteTeenDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (absLiteTeenDialog instanceof Dialog) && absLiteTeenDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(absLiteTeenDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (absLiteTeenDialog instanceof Dialog) && absLiteTeenDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(absLiteTeenDialog));
        }
    }

    @Override // com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.dialog.AbsLiteTeenDialog
    public void reportCloseTeenModeAlert(String method) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(method, "method");
        TeenDialogController teenDialogController = TeenDialogController.LIZ;
        teenDialogController.getClass();
        Integer num = TeenDialogController.LIZJ;
        if (num != null && num.intValue() == 4) {
            str = "teen_mode_alert_coercion_close";
            str2 = "close_method";
        } else {
            str = "teen_mode_alert_close";
            str2 = "cancel_type";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        teenDialogController.getClass();
        eventMapBuilderNewBuilder.appendParam("UI_ID", TeenDialogController.LJIIIIZZ);
        teenDialogController.getClass();
        eventMapBuilderNewBuilder.appendParam("user_type", TeenDialogController.LIZJ);
        eventMapBuilderNewBuilder.appendParam(str2, method);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.dialog.NewTeenGuideForNormalDialog", "com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.dialog.NewTeenGuideForNormalDialog", "reportCloseTeenModeAlert", "(Ljava/lang/String;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.dialog.AbsLiteTeenDialog, com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        Boolean boolValueOf;
        super.onCreate(bundle);
        TeenDialogController.LIZ.getClass();
        WindowVisualStyleType windowVisualStyleType = TeenDialogController.LJFF;
        if (windowVisualStyleType != null) {
            boolValueOf = Boolean.valueOf(windowVisualStyleType.isSpreadAll());
        } else {
            boolValueOf = null;
        }
        Intrinsics.checkNotNull(boolValueOf);
        if (!boolValueOf.booleanValue()) {
            ViewGroup.LayoutParams layoutParams = findViewById(R.id.z8h).getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            int iDip2Px = (int) UIUtils.dip2Px(getContext(), 12.0f);
            marginLayoutParams.setMargins(iDip2Px, iDip2Px, iDip2Px, iDip2Px);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(findViewById(R.id.z8h), marginLayoutParams);
            RadiusLayout radiusLayout = (RadiusLayout) findViewById(R.id.z8h);
            radiusLayout.a = iDip2Px;
            radiusLayout.b = iDip2Px;
            radiusLayout.c = iDip2Px;
            radiusLayout.d = iDip2Px;
        }
        initView();
        textLinkToSet();
        updateDialogText();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.cch), new ACListenerS40S0100000_2(this, 1758));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.oiy), new ACListenerS40S0100000_2(this, 1759));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.ccn), new ACListenerS40S0100000_2(this, 1760));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(findViewById(R.id.ccn), new ATListenerS613S0100000_2(this, 4));
        C0HHR.LJ(findViewById(R.id.oiy), new C0T9N() { // from class: X.0X61
            @Override // X.C0T9N
            public final void LIZ(View view, AccessibilityNodeInfoCompat info) {
                Intrinsics.checkNotNullParameter(info, "info");
                TeenDialogController.LIZ.getClass();
                info.setContentDescription(TeenDialogController.LJI);
                info.setClassName(Button.class.getName());
            }
        });
        C0HHR.LJ(findViewById(R.id.ccn), new C0T9N() { // from class: X.0X60
            @Override // X.C0T9N
            public final void LIZ(View view, AccessibilityNodeInfoCompat info) {
                Intrinsics.checkNotNullParameter(info, "info");
                info.setClassName(Button.class.getName());
            }
        });
        EventBusWrapper.register(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewTeenGuideForNormalDialog(Context context, PopupWindowStruct windowConfig) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(windowConfig, "windowConfig");
        this.windowConfig = windowConfig;
        this.TAG = "NewTeenGuideForNormalDialog";
        this.layoutResId = R.layout.__res_0x7f0d0a76;
    }
}
