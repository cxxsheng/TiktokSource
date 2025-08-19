package com.ss.android.ugc.vcd.guide;

import X.C01YK;
import X.C0L3F;
import X.C0VJQ;
import X.C0VMG;
import X.C0X1W;
import X.C0XNL;
import X.C1254790ieI;
import X.C1261570ipE;
import X.C1362860lSb;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C802940VUz;
import X.C808260VgT;
import X.C808270VgU;
import X.C808390Vgg;
import X.C808400Vgh;
import X.C808420Vgj;
import X.C808490Vgq;
import X.C808550Vgw;
import X.C818860VxZ;
import X.InterfaceC808540Vgv;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.Spannable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.common.base.Function;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.IBindService;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.base.ui.MaxHeightScrollView;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.vcd.DmtLoadingDialog;
import com.ss.android.ugc.vcd.IVcdApi;
import com.ss.android.ugc.vcd.VcdCallbackManager;
import com.ss.android.ugc.vcd.guide.VcdAccountDialog;
import com.ss.android.ugc.vcd.migration.MigrationFlowActivity;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS144S1100000_19;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class VcdAccountDialog extends Dialog implements DialogInterface.OnShowListener, DialogInterface.OnDismissListener, View.OnClickListener {
    public static final C808550Vgw Companion = new Object() { // from class: X.0Vgw
    };
    public static boolean SHOWING;
    public final Activity activity;
    public final C808420Vgj customData;
    public final C808400Vgh customResponse;
    public final Lazy defaultData$delegate;
    public final Lazy defaultSettings$delegate;
    public final Lazy enterFrom$delegate;
    public C01YK[] finalAgreementText;
    public String finalDialogText;
    public String finalDialogTitle;
    public final Lazy loadingDialog$delegate;
    public boolean shouldLinkPhone;
    public final Lazy vcdApi$delegate;
    public final Lazy vcdDialogAgreement$delegate;
    public final Lazy vcdDialogConfirmBtn$delegate;
    public final Lazy vcdDialogLaterBtn$delegate;
    public final Lazy vcdDialogScrollCover$delegate;
    public final Lazy vcdDialogScrollView$delegate;
    public final Lazy vcdDialogText$delegate;
    public final Lazy vcdDialogTitle$delegate;
    public final Lazy vcdUser$delegate;

    public void com_ss_android_ugc_vcd_guide_VcdAccountDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_vcd_guide_VcdAccountDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_vcd_guide_VcdAccountDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_vcd_guide_VcdAccountDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_vcd_guide_VcdAccountDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_ss_android_ugc_vcd_guide_VcdAccountDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_vcd_guide_VcdAccountDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_vcd_guide_VcdAccountDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final Activity getActivity() {
        return this.activity;
    }

    private final C808420Vgj getDefaultData() {
        return (C808420Vgj) this.defaultData$delegate.getValue();
    }

    private final IVcdApi getVcdApi() {
        return (IVcdApi) this.vcdApi$delegate.getValue();
    }

    private final TextView getVcdDialogAgreement() {
        return (TextView) this.vcdDialogAgreement$delegate.getValue();
    }

    private final View getVcdDialogLaterBtn() {
        return (View) this.vcdDialogLaterBtn$delegate.getValue();
    }

    private final TextView getVcdDialogText() {
        return (TextView) this.vcdDialogText$delegate.getValue();
    }

    private final TextView getVcdDialogTitle() {
        return (TextView) this.vcdDialogTitle$delegate.getValue();
    }

    private final C808270VgU getVcdUser() {
        return (C808270VgU) this.vcdUser$delegate.getValue();
    }

    private final void setupScrollCover() {
        ViewUtils.LIZ(getVcdDialogScrollView(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0Vgx
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                if (this.a.getVcdDialogScrollView().LIZ()) {
                    ViewTreeObserver viewTreeObserver = this.a.getVcdDialogScrollView().getViewTreeObserver();
                    final VcdAccountDialog vcdAccountDialog = this.a;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnScrollChangedListener(viewTreeObserver, new ViewTreeObserver.OnScrollChangedListener() { // from class: X.0Vgz
                        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
                        public final void onScrollChanged() {
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                            MaxHeightScrollView vcdDialogScrollView = vcdAccountDialog.getVcdDialogScrollView();
                            if (vcdDialogScrollView != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(vcdDialogScrollView, 0)) != null) {
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getBottom() == vcdAccountDialog.getVcdDialogScrollView().getHeight() + GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(vcdAccountDialog.getVcdDialogScrollView())) {
                                    if (vcdAccountDialog.getVcdDialogScrollCover().getVisibility() != 8) {
                                        vcdAccountDialog.getVcdDialogScrollCover().setVisibility(8);
                                    }
                                } else {
                                    if (vcdAccountDialog.getVcdDialogScrollCover().getVisibility() == 0) {
                                        return;
                                    }
                                    vcdAccountDialog.getVcdDialogScrollCover().setVisibility(0);
                                }
                            }
                        }
                    });
                    return;
                }
                this.a.getVcdDialogScrollCover().setVisibility(8);
            }
        });
    }

    public final C808390Vgg getDefaultSettings() {
        return (C808390Vgg) this.defaultSettings$delegate.getValue();
    }

    public final String getEnterFrom() {
        return (String) this.enterFrom$delegate.getValue();
    }

    public final DmtLoadingDialog getLoadingDialog() {
        return (DmtLoadingDialog) this.loadingDialog$delegate.getValue();
    }

    public final TextView getVcdDialogConfirmBtn() {
        return (TextView) this.vcdDialogConfirmBtn$delegate.getValue();
    }

    public final View getVcdDialogScrollCover() {
        return (View) this.vcdDialogScrollCover$delegate.getValue();
    }

    public final MaxHeightScrollView getVcdDialogScrollView() {
        return (MaxHeightScrollView) this.vcdDialogScrollView$delegate.getValue();
    }

    public final int getAccountStatus() {
        Integer popupType = getPopupType();
        if (popupType != null && popupType.intValue() == 2) {
            return 3;
        }
        if (this.shouldLinkPhone) {
            return 2;
        }
        return 1;
    }

    public final void onResume() {
        IAccountService iAccountServiceLIZLLL = AccountService.LIZLLL();
        Intrinsics.checkNotNullExpressionValue(iAccountServiceLIZLLL, "getService(...)");
        IBindService iBindServiceBindService = iAccountServiceLIZLLL.bindService();
        Intrinsics.checkNotNullExpressionValue(iBindServiceBindService, "bindService(...)");
        ((C0VMG) iBindServiceBindService).LIZLLL(new Function() { // from class: X.0Vgf
            @Override // com.google.common.base.Function
            public final Object apply(Object obj) {
                boolean zBooleanValue;
                String string;
                Boolean bool = (Boolean) obj;
                VcdAccountDialog vcdAccountDialog = this.a;
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                vcdAccountDialog.shouldLinkPhone = zBooleanValue;
                TextView vcdDialogConfirmBtn = this.a.getVcdDialogConfirmBtn();
                VcdAccountDialog vcdAccountDialog2 = this.a;
                if (vcdAccountDialog2.shouldLinkPhone) {
                    string = vcdAccountDialog2.getContext().getString(R.string.__res_0x7f111e67);
                } else {
                    string = vcdAccountDialog2.getContext().getString(R.string.__res_0x7f111e66);
                }
                vcdDialogConfirmBtn.setText(string);
                return null;
            }
        });
    }

    @Override // android.app.Dialog
    public void show() {
        if (!validateData()) {
            VcdCallbackManager.LIZIZ(-2, "Can't show account popup, it must have both title and text");
        } else {
            setOnShowListener(this);
            INVOKESPECIAL_com_ss_android_ugc_vcd_guide_VcdAccountDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        }
    }

    private final Integer getPopupType() {
        C808400Vgh c808400Vgh = this.customResponse;
        if (c808400Vgh != null && Integer.valueOf(c808400Vgh.LJFF()) != null) {
            return Integer.valueOf(this.customResponse.LJFF());
        }
        C808390Vgg defaultSettings = getDefaultSettings();
        if (defaultSettings == null) {
            return null;
        }
        return Integer.valueOf(defaultSettings.LJFF());
    }

    private final void setContentView() {
        if (TextUtils.isEmpty(this.finalDialogText)) {
            TextView vcdDialogText = getVcdDialogText();
            Intrinsics.checkNotNullExpressionValue(vcdDialogText, "<get-vcdDialogText>(...)");
            showAgreement(vcdDialogText);
            getVcdDialogAgreement().setVisibility(8);
            return;
        }
        getVcdDialogText().setText(this.finalDialogText);
        TextView vcdDialogAgreement = getVcdDialogAgreement();
        Intrinsics.checkNotNullExpressionValue(vcdDialogAgreement, "<get-vcdDialogAgreement>(...)");
        showAgreement(vcdDialogAgreement);
    }

    public final void setupViews() {
        String string;
        TextView vcdDialogConfirmBtn = getVcdDialogConfirmBtn();
        if (this.shouldLinkPhone) {
            string = getContext().getString(R.string.__res_0x7f111e67);
        } else {
            string = getContext().getString(R.string.__res_0x7f111e66);
        }
        vcdDialogConfirmBtn.setText(string);
        setContentView();
        C1362860lSb.LIZJ(getVcdDialogConfirmBtn());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getVcdDialogConfirmBtn(), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getVcdDialogLaterBtn(), this);
    }

    private final void authorizeAccount() {
        String strLJ;
        Integer popupType = getPopupType();
        if (popupType != null && popupType.intValue() == 2) {
            Activity activity = this.activity;
            String enterFrom = getEnterFrom();
            C808400Vgh c808400Vgh = this.customResponse;
            if (activity != null) {
                C0L3F.LIZ = c808400Vgh;
                Intent intent = new Intent(activity, (Class<?>) MigrationFlowActivity.class);
                intent.putExtra("enter_from", enterFrom);
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
            }
            C0X1W.LIZ(this);
            return;
        }
        C0X1W.LIZJ(getLoadingDialog());
        IVcdApi vcdApi = getVcdApi();
        IVcdApi.LIZ.getClass();
        List<String> list = C808490Vgq.LIZIZ;
        C808270VgU vcdUser = getVcdUser();
        if (vcdUser != null) {
            strLJ = vcdUser.LJ();
        } else {
            strLJ = null;
        }
        vcdApi.LJFF(new InterfaceC808540Vgv() { // from class: X.0Vgd
            @Override // X.InterfaceC808540Vgv
            public final void onSuccess() {
                this.LIZ.logEvent("vcd_account_auth_success");
                C0X1W.LIZ(this.LIZ.getLoadingDialog());
                DmtToast.makeNeutralToast(this.LIZ.getActivity(), R.string.__res_0x7f1150d1).show();
                C0X1W.LIZ(this.LIZ);
                VcdAccountDialog vcdAccountDialog = this.LIZ;
                String enterFrom2 = vcdAccountDialog.getEnterFrom();
                if (enterFrom2 == null) {
                    enterFrom2 = "";
                }
                vcdAccountDialog.monitorVCDAccountAuth(enterFrom2, this.LIZ.getAccountStatus(), 0, 0, "");
            }

            @Override // X.InterfaceC808540Vgv
            public final void onFailed(int i, String str) {
                String str2 = str;
                C0X1W.LIZ(this.LIZ.getLoadingDialog());
                DmtToast.makeNeutralToast(this.LIZ.getActivity(), R.string.__res_0x7f115f24).show();
                VcdAccountDialog vcdAccountDialog = this.LIZ;
                String enterFrom2 = vcdAccountDialog.getEnterFrom();
                if (enterFrom2 == null) {
                    enterFrom2 = "";
                }
                int accountStatus = this.LIZ.getAccountStatus();
                if (str2 == null) {
                    str2 = "errorMsg is null";
                }
                vcdAccountDialog.monitorVCDAccountAuth(enterFrom2, accountStatus, 1, i, str2);
            }
        }, strLJ, list, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean validateData() {
        /*
            r3 = this;
            X.0Vgj r0 = r3.customData
            r2 = 0
            if (r0 == 0) goto L7a
            java.lang.String r0 = r0.LJFF()
        L9:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L6d
            X.0Vgj r0 = r3.customData
            if (r0 == 0) goto L78
            java.lang.String r0 = r0.LJFF()
        L17:
            r3.finalDialogTitle = r0
            X.0Vgj r0 = r3.customData
            if (r0 == 0) goto L6b
            java.lang.String r0 = r0.LJ()
        L21:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L5e
            X.0Vgj r0 = r3.customData
            if (r0 == 0) goto L69
            java.lang.String r0 = r0.LJ()
        L2f:
            r3.finalDialogText = r0
            X.0Vgj r0 = r3.customData
            r1 = 0
            if (r0 == 0) goto L53
            X.01YK[] r0 = r0.LIZ()
            if (r0 == 0) goto L53
            int r0 = r0.length
            if (r0 == 0) goto L53
            X.0Vgj r0 = r3.customData
            X.01YK[] r2 = r0.LIZ()
        L45:
            r3.finalAgreementText = r2
            java.lang.String r0 = r3.finalDialogTitle
            if (r0 == 0) goto L52
            int r0 = r0.length()
            if (r0 <= 0) goto L52
            r1 = 1
        L52:
            return r1
        L53:
            X.0Vgj r0 = r3.getDefaultData()
            if (r0 == 0) goto L45
            X.01YK[] r2 = r0.LIZ()
            goto L45
        L5e:
            X.0Vgj r0 = r3.getDefaultData()
            if (r0 == 0) goto L69
            java.lang.String r0 = r0.LJ()
            goto L2f
        L69:
            r0 = r2
            goto L2f
        L6b:
            r0 = r2
            goto L21
        L6d:
            X.0Vgj r0 = r3.getDefaultData()
            if (r0 == 0) goto L78
            java.lang.String r0 = r0.LJFF()
            goto L17
        L78:
            r0 = r2
            goto L17
        L7a:
            r0 = r2
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.vcd.guide.VcdAccountDialog.validateData():boolean");
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_vcd_guide_VcdAccountDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        EventBusWrapper.unregister(this);
        SHOWING = false;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_vcd_guide_VcdAccountDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_vcd_guide_VcdAccountDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(VcdAccountDialog vcdAccountDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(vcdAccountDialog, false);
        }
        vcdAccountDialog.com_ss_android_ugc_vcd_guide_VcdAccountDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_vcd_guide_VcdAccountDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(VcdAccountDialog vcdAccountDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(vcdAccountDialog, true);
        }
        vcdAccountDialog.com_ss_android_ugc_vcd_guide_VcdAccountDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_vcd_guide_VcdAccountDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(VcdAccountDialog vcdAccountDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(vcdAccountDialog, false);
        }
        vcdAccountDialog.com_ss_android_ugc_vcd_guide_VcdAccountDialog__onStop$___twin___();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onBindEvent(IBindService.BindEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.isSuccessful) {
            authorizeAccount();
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_vcd_guide_VcdAccountDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_vcd_guide_VcdAccountDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_vcd_guide_VcdAccountDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_vcd_guide_VcdAccountDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_vcd_guide_VcdAccountDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_vcd_guide_VcdAccountDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_vcd_guide_VcdAccountDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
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

    public final void logEvent(String str) {
        if (getEnterFrom() == null) {
            return;
        }
        Integer popupType = getPopupType();
        int i = 2;
        if (popupType != null && popupType.intValue() == 2) {
            i = 3;
        } else if (!this.shouldLinkPhone) {
            i = 1;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", getEnterFrom());
        eventMapBuilderNewBuilder.appendParam("account_status", i);
        TrackerAttributionWrapper.LIZJ(str, "com.ss.android.ugc.vcd.guide.VcdAccountDialog", "com.ss.android.ugc.vcd.guide.VcdAccountDialog", "logEvent", "(Ljava/lang/String;)V", "0", eventMapBuilderNewBuilder.builder());
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d4427);
        EventBusWrapper.register(this);
        getVcdDialogTitle().setText(this.finalDialogTitle);
        setupScrollCover();
        IAccountService iAccountServiceLIZLLL = AccountService.LIZLLL();
        Intrinsics.checkNotNullExpressionValue(iAccountServiceLIZLLL, "getService(...)");
        IBindService iBindServiceBindService = iAccountServiceLIZLLL.bindService();
        Intrinsics.checkNotNullExpressionValue(iBindServiceBindService, "bindService(...)");
        ((C0VMG) iBindServiceBindService).LIZLLL(new Function() { // from class: X.0Vge
            @Override // com.google.common.base.Function
            public final Object apply(Object obj) {
                boolean zBooleanValue;
                Boolean bool = (Boolean) obj;
                VcdAccountDialog vcdAccountDialog = this.a;
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                vcdAccountDialog.shouldLinkPhone = zBooleanValue;
                VcdAccountDialog vcdAccountDialog2 = this.a;
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(vcdAccountDialog2, vcdAccountDialog2);
                this.a.setCancelable(false);
                this.a.setupViews();
                this.a.logEvent("vcd_account_auth_show");
                return Unit.INSTANCE;
            }
        });
    }

    @Override // android.content.DialogInterface.OnShowListener
    public void onShow(DialogInterface dialogInterface) {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VcdAccountDialog is shown, from: ");
        C808420Vgj c808420Vgj = this.customData;
        if (c808420Vgj != null) {
            str = c808420Vgj.LJII;
        } else {
            str = null;
        }
        sb.append(str);
        StringBuilderCache.release(sb);
        Integer reportValue = getReportValue(4);
        if (reportValue != null) {
            getVcdApi().reportGuide(reportValue.intValue());
        }
        SHOWING = true;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_vcd_guide_VcdAccountDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_ss_android_ugc_vcd_guide_VcdAccountDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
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

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Integer getReportValue(int r4) {
        /*
            r3 = this;
            X.0Vgj r0 = r3.customData
            r2 = 0
            if (r0 == 0) goto L10
            java.lang.String r1 = r0.LJII
            if (r1 == 0) goto L10
            int r0 = r1.hashCode()
            switch(r0) {
                case -1271119582: goto L47;
                case -1006804125: goto L38;
                case -562830579: goto L29;
                case -309425751: goto L11;
                case 1691937916: goto L20;
                default: goto L10;
            }
        L10:
            return r2
        L11:
            java.lang.String r0 = "profile"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L10
            r0 = 1000(0x3e8, float:1.401E-42)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L55
        L20:
            java.lang.String r0 = "homepage_hot"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L41
            return r2
        L29:
            java.lang.String r0 = "personal_homepage"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L10
            r0 = 3000(0xbb8, float:4.204E-42)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L55
        L38:
            java.lang.String r0 = "others"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L41
            return r2
        L41:
            r0 = 0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L55
        L47:
            java.lang.String r0 = "homepage_follow"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L10
            r0 = 2000(0x7d0, float:2.803E-42)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L55:
            if (r0 == 0) goto L10
            int r0 = r0.intValue()
            int r4 = r4 + r0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.vcd.guide.VcdAccountDialog.getReportValue(int):java.lang.Integer");
    }

    private final void showAgreement(TextView textView) {
        boolean z;
        if (!C808260VgT.LIZLLL(this.finalAgreementText)) {
            textView.setVisibility(8);
            return;
        }
        C802940VUz c802940VUz = new C802940VUz();
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.activity, R.color.__res_0x7f06093c);
        C01YK[] c01ykArr = this.finalAgreementText;
        if (c01ykArr != null) {
            int length = c01ykArr.length;
            int i = 0;
            int i2 = 0;
            while (i2 < length) {
                C01YK c01yk = c01ykArr[i2];
                int i3 = i + 1;
                String strLIZIZ = c01yk.LIZIZ();
                if (strLIZIZ != null && strLIZIZ.length() != 0) {
                    if (i > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (c01yk.LIZ() != null) {
                        String strLIZJ = C808260VgT.LIZJ(c01yk.LIZ());
                        c802940VUz.LIZ(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, c01yk.LIZIZ(), strLIZJ, new ALambdaS144S1100000_19(this, strLIZJ, 29), z);
                    } else {
                        c802940VUz.LIZIZ(c01yk.LIZIZ(), null, z);
                    }
                }
                i2++;
                i = i3;
            }
        }
        Spannable spannableLIZJ = c802940VUz.LIZJ();
        textView.setVisibility(0);
        C0VJQ.LIZ(spannableLIZJ, textView);
    }

    public void com_ss_android_ugc_vcd_guide_VcdAccountDialog__onClick$___twin___(View view) {
        Integer numValueOf;
        if (view != null) {
            numValueOf = Integer.valueOf(view.getId());
        } else {
            numValueOf = null;
        }
        String str = "";
        if (numValueOf != null) {
            if (numValueOf.intValue() == R.id._3_k_res_0x7f0ac470) {
                if (NoDoubleClickUtils.isDoubleClick(view)) {
                    return;
                }
                logEvent("vcd_account_auth_confirm");
                if (this.shouldLinkPhone) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("bind_conflict_opt", false);
                    IAccountService iAccountServiceLIZLLL = AccountService.LIZLLL();
                    Intrinsics.checkNotNullExpressionValue(iAccountServiceLIZLLL, "getService(...)");
                    IBindService iBindServiceBindService = iAccountServiceLIZLLL.bindService();
                    Intrinsics.checkNotNullExpressionValue(iBindServiceBindService, "bindService(...)");
                    ((C0VMG) iBindServiceBindService).LIZIZ(this.activity, "", bundle, null);
                    return;
                }
                authorizeAccount();
                return;
            }
            if (numValueOf.intValue() == R.id._3_l_res_0x7f0ac471) {
                C0X1W.LIZ(this);
                Integer reportValue = getReportValue(6);
                if (reportValue != null) {
                    getVcdApi().reportGuide(reportValue.intValue());
                }
                VcdCallbackManager.LIZ();
                String enterFrom = getEnterFrom();
                if (enterFrom != null) {
                    str = enterFrom;
                }
                monitorVCDAccountAuth(str, getAccountStatus(), 2, 3, "cancel");
            }
        }
    }

    public static void com_ss_android_ugc_vcd_guide_VcdAccountDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(VcdAccountDialog vcdAccountDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_ss_android_ugc_vcd_guide_VcdAccountDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(vcdAccountDialog, view);
        } else {
            OperateMonitor.onClick(view, vcdAccountDialog.getClass().getName());
            com_ss_android_ugc_vcd_guide_VcdAccountDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(vcdAccountDialog, view);
        }
    }

    public static void com_ss_android_ugc_vcd_guide_VcdAccountDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(VcdAccountDialog vcdAccountDialog, View view) {
        String simpleName;
        vcdAccountDialog.com_ss_android_ugc_vcd_guide_VcdAccountDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(vcdAccountDialog.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.vc.gu.VcdAccountDialog", "com_ss_android_ugc_vcd_guide_VcdAccountDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VcdAccountDialog(Activity activity, C808420Vgj c808420Vgj, C808400Vgh c808400Vgh) {
        super(activity, R.style.__res_0x7f120cd3);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
        this.customData = c808420Vgj;
        this.customResponse = c808400Vgh;
        this.loadingDialog$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 597));
        this.defaultSettings$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(983));
        this.defaultData$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 595));
        this.finalDialogTitle = "";
        this.finalDialogText = "";
        this.vcdDialogTitle$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 604));
        this.vcdDialogConfirmBtn$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 599));
        this.vcdDialogLaterBtn$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 600));
        this.vcdDialogScrollView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 602));
        this.vcdDialogScrollCover$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 601));
        this.vcdDialogText$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 603));
        this.vcdDialogAgreement$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 598));
        this.vcdApi$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(367));
        this.vcdUser$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 605));
        this.enterFrom$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 596));
    }

    public static final JSONObject monitorVCDAccountAuth$createJsonData(String str, int i, int i2, String str2) {
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("enter_from", str);
        eventJsonBuilderNewBuilder.addValuePair("account_status", Integer.valueOf(i));
        eventJsonBuilderNewBuilder.addValuePair("error_code", Integer.valueOf(i2));
        eventJsonBuilderNewBuilder.addValuePair("error_desc", str2);
        JSONObject jSONObjectBuild = eventJsonBuilderNewBuilder.build();
        Intrinsics.checkNotNullExpressionValue(jSONObjectBuild, "build(...)");
        return jSONObjectBuild;
    }

    public final void monitorVCDAccountAuth(String enterFrom, int i, int i2, int i3, String errorDesc) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(errorDesc, "errorDesc");
        TerminalMonitor.monitorStatusRate("monitor_vcd_account_auth", i2, monitorVCDAccountAuth$createJsonData(enterFrom, i, i3, errorDesc));
    }
}
