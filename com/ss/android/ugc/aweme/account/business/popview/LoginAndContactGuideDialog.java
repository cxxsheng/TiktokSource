package com.ss.android.ugc.aweme.account.business.popview;

import X.C0VW1;
import X.C0VWO;
import X.C1254790ieI;
import X.C1261570ipE;
import X.C1865307Ce;
import X.C19343610fH;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C793650Uy0;
import X.C818860VxZ;
import X.C856560XcB;
import X.C856600XcF;
import Y.ACListenerS16S0200000_2;
import Y.ADListenerS707S0100000_19;
import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.experiment.AccountLoginPanelAccessPanelManagerExperiment;
import com.ss.android.ugc.aweme.account.service.AwemeAccountStrategyService;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.LoginAndContactGuideSettings;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.popview.pizza.PopViewClickType;
import com.ss.android.ugc.aweme.popview.pizza.PopViewCloseType;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class LoginAndContactGuideDialog extends Dialog {
    public final Activity activity;
    public PopViewCloseType popViewCloseType;
    public final Lazy rootView$delegate;
    public final C856600XcF stateWrapper;

    public void com_ss_android_ugc_aweme_account_business_popview_LoginAndContactGuideDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_account_business_popview_LoginAndContactGuideDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_account_business_popview_LoginAndContactGuideDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_account_business_popview_LoginAndContactGuideDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_account_business_popview_LoginAndContactGuideDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_account_business_popview_LoginAndContactGuideDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_account_business_popview_LoginAndContactGuideDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final Activity getActivity() {
        return this.activity;
    }

    public final C856600XcF getStateWrapper() {
        return this.stateWrapper;
    }

    private final View getRootView() {
        return (View) this.rootView$delegate.getValue();
    }

    public final void onCancelClick() {
        if (AccountLoginPanelAccessPanelManagerExperiment.LIZ()) {
            C856560XcB c856560XcB = C856560XcB.LIZIZ;
            String str = this.stateWrapper.LIZIZ;
            if (str == null) {
                str = "LoginAndContactGuideRegistry";
            }
            c856560XcB.LIZIZ(str, PopViewClickType.HOLD);
            this.popViewCloseType = PopViewCloseType.CLOSE_AFTER_CLICK_BTN;
        }
        mobLoginNotifyPop("reject");
        AwemeAccountStrategyService.LIZ.getClass();
        AwemeAccountStrategyService awemeAccountStrategyServiceLIZ = C0VW1.LIZ();
        C0VWO c0vwo = LoginAndContactGuideAsyncTask.e;
        awemeAccountStrategyServiceLIZ.LIZIZ(c0vwo, "no_operation_condition");
        C0VW1.LIZ().LIZLLL(c0vwo, "no_operation_condition");
        dismiss();
    }

    public final void onConfirmClick() {
        if (AccountLoginPanelAccessPanelManagerExperiment.LIZ()) {
            C856560XcB c856560XcB = C856560XcB.LIZIZ;
            String str = this.stateWrapper.LIZIZ;
            if (str == null) {
                str = "LoginAndContactGuideRegistry";
            }
            c856560XcB.LIZIZ(str, PopViewClickType.ACCEPT);
            this.popViewCloseType = PopViewCloseType.CLOSE_AFTER_CLICK_BTN;
        }
        if (AccountProxyService.userService().isLogin()) {
            dismiss();
            return;
        }
        showLoginView(this.activity);
        mobLoginNotifyPop("click");
        dismiss();
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_account_business_popview_LoginAndContactGuideDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        mobLoginNotifyPop("show");
        if (AccountLoginPanelAccessPanelManagerExperiment.LIZ()) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(this, new ADListenerS707S0100000_19(this, 7));
        }
        AwemeAccountStrategyService.LIZ.getClass();
        C0VW1.LIZ().LJ(LoginAndContactGuideAsyncTask.e);
    }

    private final void initView() {
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.dimAmount = DmtDialog.dimAmount;
            window.setAttributes(attributes);
        }
        View rootView = getRootView();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.root);
        RemoteImageView remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.eyh);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.tv_title);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.xpe);
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView.getRootView(), R.id.tv_cancel);
        TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView.getRootView(), R.id.tv_confirm);
        if (textView != null) {
            String alertTitle = LoginAndContactGuideSettings.LIZ().getAlertTitle();
            if (alertTitle == null) {
                alertTitle = "发现抖音朋友";
            }
            textView.setText(alertTitle);
        }
        if (textView2 != null) {
            String alertDesc = LoginAndContactGuideSettings.LIZ().getAlertDesc();
            if (alertDesc == null) {
                alertDesc = "登录后才能找到朋友，查看朋友发布的作品，收到朋友分享的视频。";
            }
            textView2.setText(alertDesc);
        }
        if (textView3 != null) {
            String alertCancel = LoginAndContactGuideSettings.LIZ().getAlertCancel();
            if (alertCancel == null) {
                alertCancel = "拒绝";
            }
            textView3.setText(alertCancel);
        }
        if (textView4 != null) {
            String alertConfirm = LoginAndContactGuideSettings.LIZ().getAlertConfirm();
            if (alertConfirm == null) {
                alertConfirm = "继续";
            }
            textView4.setText(alertConfirm);
        }
        String strLIZIZ = C19343610fH.LIZIZ.LIZ().LIZIZ();
        if (strLIZIZ.length() > 0 && remoteImageView != null) {
            FrescoHelper.bindImage(remoteImageView, strLIZIZ);
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setClipToOutline(true);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(R.drawable.__res_0x7f080768);
        }
        if (remoteImageView != null) {
            remoteImageView.getLayoutParams().height = (int) UIUtils.dip2Px(rootView.getContext(), 140.0f);
        }
        if (textView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS16S0200000_2(rootView, this, 271));
        }
        if (textView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView4, new ACListenerS16S0200000_2(rootView, this, 272));
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_account_business_popview_LoginAndContactGuideDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_account_business_popview_LoginAndContactGuideDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_account_business_popview_LoginAndContactGuideDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(LoginAndContactGuideDialog loginAndContactGuideDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(loginAndContactGuideDialog, false);
        }
        loginAndContactGuideDialog.com_ss_android_ugc_aweme_account_business_popview_LoginAndContactGuideDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_account_business_popview_LoginAndContactGuideDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(LoginAndContactGuideDialog loginAndContactGuideDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(loginAndContactGuideDialog, true);
        }
        loginAndContactGuideDialog.com_ss_android_ugc_aweme_account_business_popview_LoginAndContactGuideDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_account_business_popview_LoginAndContactGuideDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(LoginAndContactGuideDialog loginAndContactGuideDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(loginAndContactGuideDialog, false);
        }
        loginAndContactGuideDialog.com_ss_android_ugc_aweme_account_business_popview_LoginAndContactGuideDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(getRootView());
        initView();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_account_business_popview_LoginAndContactGuideDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_account_business_popview_LoginAndContactGuideDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_account_business_popview_LoginAndContactGuideDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_account_business_popview_LoginAndContactGuideDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_account_business_popview_LoginAndContactGuideDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    private final void mobLoginNotifyPop(String str) {
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("event_type", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("login_notify_popup", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.popview.LoginAndContactGuideDialog", "com.ss.android.ugc.aweme.account.business.popview.LoginAndContactGuideDialog", "mobLoginNotifyPop", "(Ljava/lang/String;)V", "0");
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_account_business_popview_LoginAndContactGuideDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_account_business_popview_LoginAndContactGuideDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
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

    private final void showLoginView(Activity activity) {
        Bundle bundle = new Bundle();
        String loginGuideTitle = LoginAndContactGuideSettings.LIZ().getLoginGuideTitle();
        if (loginGuideTitle == null) {
            loginGuideTitle = "登录，发现更多抖音中的朋友";
        }
        bundle.putString("login_title", loginGuideTitle);
        bundle.putBoolean("login_notify_popup", true);
        bundle.putBoolean("is_login_guide", true);
        bundle.putString("login_guide_scene", "find_friend");
        AccountProxyService.showLogin(activity, "", "login_notify_popup", bundle);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_account_business_popview_LoginAndContactGuideDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_account_business_popview_LoginAndContactGuideDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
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
    public LoginAndContactGuideDialog(C856600XcF stateWrapper, Activity activity) {
        super(activity, R.style.__res_0x7f120630);
        Intrinsics.checkNotNullParameter(stateWrapper, "stateWrapper");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.stateWrapper = stateWrapper;
        this.activity = activity;
        this.rootView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 300));
        this.popViewCloseType = PopViewCloseType.CLOSE_BY_SYSTEM_BACK;
    }
}
