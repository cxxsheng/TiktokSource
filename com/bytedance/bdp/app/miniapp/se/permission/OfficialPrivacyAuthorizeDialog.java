package com.bytedance.bdp.app.miniapp.se.permission;

import X.C1254790ieI;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.app.Dialog;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.auth.contextservice.UserPrivacyAgreementService;
import com.bytedance.bdp.appbase.auth.contextservice.callback.PrivacyAgreementAuthorizeCallback;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterDialog;
import com.bytedance.bdp.serviceapi.hostimpl.ui.util.WindowAdapterUtil;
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
import com.tt.miniapp.report.pagetimeline.PageTimeline;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class OfficialPrivacyAuthorizeDialog extends WindowAdapterDialog {
    public final BdpAppContext appContext;
    public final List<PrivacyAgreementAuthorizeCallback> callbacks;

    public final void callbackOnDenied() {
        Iterator<T> it = this.callbacks.iterator();
        while (it.hasNext()) {
            ((PrivacyAgreementAuthorizeCallback) it.next()).onDenied();
        }
    }

    public final void callbackOnGranted() {
        Iterator<T> it = this.callbacks.iterator();
        while (it.hasNext()) {
            ((PrivacyAgreementAuthorizeCallback) it.next()).onGranted();
        }
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterDialog, android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_bytedance_bdp_app_miniapp_se_permission_OfficialPrivacyAuthorizeDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        PageTimeline pageTimeline = (PageTimeline) this.appContext.getService(PageTimeline.class);
        pageTimeline.firstPopup("privacy", pageTimeline.getCurRouteId());
    }

    private final SpannableString createAuthTextSpan() {
        String appName = this.appContext.getAppInfo().getAppName();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) UIUtils.getString(getContext(), R.string.__res_0x7f115a42, appName));
        SpannableString spannableStringValueOf = SpannableString.valueOf(UIUtils.getString(getContext(), R.string.__res_0x7f115a41, appName));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableStringValueOf, new ClickableSpan() { // from class: X.05jQ
            @Override // android.text.style.ClickableSpan
            public final void onClick(View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                UserPrivacyAgreementService.openAgreementActivity$default((UserPrivacyAgreementService) this.a.appContext.getService(UserPrivacyAgreementService.class), this.a.getActivity(), null, 2, null);
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                super.updateDrawState(ds);
                ds.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.a.getContext().getResources(), R.color.__res_0x7f060439));
                ds.setUnderlineText(false);
            }
        }, 0, spannableStringValueOf.length(), 17);
        spannableStringBuilder.append((CharSequence) spannableStringValueOf);
        spannableStringBuilder.append((CharSequence) UIUtils.getString(getContext(), R.string.__res_0x7f115a43));
        return new SpannableString(spannableStringBuilder);
    }

    private final void initWindow() {
        Window window = getWindow();
        if (window != null) {
            window.setLayout(WindowAdapterUtil.getScreenAvailableWidth(getActivity()), -2);
            window.setGravity(80);
            window.setWindowAnimations(R.style.microapp_i_BottomDialogAnimation);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), 2304);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 134217728);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(window.getContext().getResources(), R.color.__res_0x7f0602cd));
        }
    }

    public static void INVOKESPECIAL_com_bytedance_bdp_app_miniapp_se_permission_OfficialPrivacyAuthorizeDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(WindowAdapterDialog windowAdapterDialog) {
        super.show();
        DialogLancet.injectIfEnable(windowAdapterDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_bdp_app_miniapp_se_permission_OfficialPrivacyAuthorizeDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(WindowAdapterDialog windowAdapterDialog) {
        INVOKESPECIAL_com_bytedance_bdp_app_miniapp_se_permission_OfficialPrivacyAuthorizeDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(windowAdapterDialog);
        C1254790ieI.LIZ(windowAdapterDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_bdp_app_miniapp_se_permission_OfficialPrivacyAuthorizeDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(WindowAdapterDialog windowAdapterDialog) {
        Intrinsics.checkNotNull(windowAdapterDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(windowAdapterDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(windowAdapterDialog);
        }
        INVOKESPECIAL_com_bytedance_bdp_app_miniapp_se_permission_OfficialPrivacyAuthorizeDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(windowAdapterDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_bdp_app_miniapp_se_permission_OfficialPrivacyAuthorizeDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(WindowAdapterDialog windowAdapterDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_bdp_app_miniapp_se_permission_OfficialPrivacyAuthorizeDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(windowAdapterDialog);
        } else {
            ModalEventMonitor.record(3, windowAdapterDialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_bdp_app_miniapp_se_permission_OfficialPrivacyAuthorizeDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(windowAdapterDialog);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_bdp_app_miniapp_se_permission_OfficialPrivacyAuthorizeDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(WindowAdapterDialog windowAdapterDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_bdp_app_miniapp_se_permission_OfficialPrivacyAuthorizeDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(windowAdapterDialog);
        if (windowAdapterDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((windowAdapterDialog instanceof BottomSheetDialog) || (windowAdapterDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (windowAdapterDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(windowAdapterDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(windowAdapterDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_bdp_app_miniapp_se_permission_OfficialPrivacyAuthorizeDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(WindowAdapterDialog windowAdapterDialog) {
        INVOKESPECIAL_com_bytedance_bdp_app_miniapp_se_permission_OfficialPrivacyAuthorizeDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(windowAdapterDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((windowAdapterDialog instanceof Dialog) && windowAdapterDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(windowAdapterDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (windowAdapterDialog instanceof Dialog) && windowAdapterDialog != null) {
                c2252541CzJ.LJIIIIZZ(windowAdapterDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (windowAdapterDialog instanceof Dialog) && windowAdapterDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(windowAdapterDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (windowAdapterDialog instanceof Dialog) && windowAdapterDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(windowAdapterDialog));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OfficialPrivacyAuthorizeDialog(BdpAppContext appContext, Activity activity, List<PrivacyAgreementAuthorizeCallback> callbacks) {
        super(activity, R.style.__res_0x7f1204d1);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(callbacks, "callbacks");
        this.appContext = appContext;
        this.callbacks = callbacks;
        View viewInflate = activity.getLayoutInflater().inflate(R.layout.__res_0x7f0d24d3, (ViewGroup) null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.shf), new ACListenerS40S0100000_2(this, 1033));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.shg), new ACListenerS40S0100000_2(this, 1034));
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.shh);
        textView.setText(createAuthTextSpan());
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setHighlightColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView.getContext().getResources(), R.color.__res_0x7f060455));
        setContentView(viewInflate);
        setCanceledOnTouchOutside(false);
        setCancelable(false);
        initWindow();
    }
}
