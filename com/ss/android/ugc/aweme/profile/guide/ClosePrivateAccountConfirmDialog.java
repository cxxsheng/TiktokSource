package com.ss.android.ugc.aweme.profile.guide;

import X.C0XNL;
import X.C108Q;
import X.C1254790ieI;
import X.C1865307Ce;
import X.C1DE0;
import X.C2227308hI;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C2256591DDy;
import X.C297960BfL;
import X.InterfaceC2256481DDn;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.lighten.core.ISmartImageView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.PadCustomViewServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.presenter.UserPresenter;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class ClosePrivateAccountConfirmDialog extends BottomSheetDialog implements View.OnClickListener, C108Q, InterfaceC2256481DDn {
    public static final C297960BfL Companion = new Object() { // from class: X.0BfL
    };
    public final Activity activity;
    public final Function1<Integer, Unit> callBack;
    public boolean isSecretUpdating;
    public User mUser;
    public final UserPresenter mUserPresenter;

    @Override // X.C108Q
    public void onAllUpdateFinish(boolean z) {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_ss_android_ugc_aweme_profile_guide_ClosePrivateAccountConfirmDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    @Override // X.C108Q
    public void onHitIllegalMsg(String str, boolean z) {
    }

    public final Activity getActivity() {
        return this.activity;
    }

    public final Function1<Integer, Unit> getCallBack() {
        return this.callBack;
    }

    public final User getMUser() {
        User user = this.mUser;
        if (user != null) {
            return user;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mUser");
        return null;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog
    public void show() {
        setContentView(R.layout.__res_0x7f0d2a56);
        INVOKESPECIAL_com_ss_android_ugc_aweme_profile_guide_ClosePrivateAccountConfirmDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
    }

    private final void initData() {
        User curUser = AccountProxyService.userService().getCurUser();
        Intrinsics.checkNotNullExpressionValue(curUser, "getCurUser(...)");
        setMUser(curUser);
        this.mUserPresenter.bindView(this);
    }

    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
        ImageView imageView = (ImageView) findViewById(R.id.uow);
        if (imageView != null) {
            imageView.setVisibility(8);
        }
    }

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return new C2256591DDy(0, false, new C1DE0(6.0f, 4.0f, 6.0f, 8.0f), null, false, false, false, false, false, false, 4091);
    }

    private final void initListener() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.uow), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.uox), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.uot), this);
        setCanceledOnTouchOutside(false);
        View viewFindViewById = findViewById(R.id.v9__res_0x7f0a9185);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 3472));
        }
    }

    private final void initView() {
        if (getMUser() != null && getMUser().getUid() != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(getMUser().getAvatarLarger()));
            lightenImageRequestBuilderLoad.into((ISmartImageView) findViewById(R.id.uop));
            lightenImageRequestBuilderLoad.display();
        }
        ((TextView) findViewById(R.id.uov)).setText(getContext().getString(R.string.__res_0x7f116daa));
        ((TextView) findViewById(R.id.uou)).setText(getContext().getString(R.string.__res_0x7f116da9));
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_profile_guide_ClosePrivateAccountConfirmDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        super.show();
        DialogLancet.injectIfEnable(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_profile_guide_ClosePrivateAccountConfirmDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(BottomSheetDialog bottomSheetDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_profile_guide_ClosePrivateAccountConfirmDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(bottomSheetDialog);
        C1254790ieI.LIZ(bottomSheetDialog);
    }

    public final void setMUser(User user) {
        Intrinsics.checkNotNullParameter(user, "<set-?>");
        this.mUser = user;
    }

    private final void enablePrivateAccount(boolean z) {
        if (!this.isSecretUpdating) {
            this.mUserPresenter.updateUserSecret(z);
            this.isSecretUpdating = true;
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_profile_guide_ClosePrivateAccountConfirmDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(BottomSheetDialog bottomSheetDialog) {
        Intrinsics.checkNotNull(bottomSheetDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(bottomSheetDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(bottomSheetDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_profile_guide_ClosePrivateAccountConfirmDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_profile_guide_ClosePrivateAccountConfirmDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(BottomSheetDialog bottomSheetDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_profile_guide_ClosePrivateAccountConfirmDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomSheetDialog);
        } else {
            ModalEventMonitor.record(3, bottomSheetDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_profile_guide_ClosePrivateAccountConfirmDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomSheetDialog);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_profile_guide_ClosePrivateAccountConfirmDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_profile_guide_ClosePrivateAccountConfirmDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(bottomSheetDialog);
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

    private final void mobCheck(boolean z) {
        if (!z) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_method", "modal_view");
            eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
            eventMapBuilderNewBuilder.appendParam("final_status", "off");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_private_account_button", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.guide.ClosePrivateAccountConfirmDialog", "com.ss.android.ugc.aweme.profile.guide.ClosePrivateAccountConfirmDialog", "mobCheck", "(Z)V", "0");
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        Window window;
        super.onCreate(bundle);
        initData();
        initView();
        initListener();
        if (!PadCustomViewServiceImpl.LIZIZ().LJI() && (window = getWindow()) != null) {
            window.setWindowAnimations(R.style.__res_0x7f120a40);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_profile_guide_ClosePrivateAccountConfirmDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_profile_guide_ClosePrivateAccountConfirmDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(bottomSheetDialog);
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

    public void com_ss_android_ugc_aweme_profile_guide_ClosePrivateAccountConfirmDialog__onClick$___twin___(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        if (NoDoubleClickUtils.LIZ(v, 500L)) {
            return;
        }
        int id = v.getId();
        if (id == R.id.uow) {
            this.callBack.invoke(0);
            dismiss();
        } else if (id == R.id.uox) {
            this.callBack.invoke(2);
            dismiss();
        } else {
            if (id != R.id.uot) {
                return;
            }
            this.callBack.invoke(1);
            enablePrivateAccount(false);
            dismiss();
        }
    }

    @Override // X.C108Q
    public void onUserUpdateFailed(Exception exc, int i) {
        DmtToast.makeNeutralToast(this.activity, R.string.network_unavailable).show();
        this.isSecretUpdating = false;
    }

    public static void com_ss_android_ugc_aweme_profile_guide_ClosePrivateAccountConfirmDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(ClosePrivateAccountConfirmDialog closePrivateAccountConfirmDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_ss_android_ugc_aweme_profile_guide_ClosePrivateAccountConfirmDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(closePrivateAccountConfirmDialog, view);
        } else {
            OperateMonitor.onClick(view, closePrivateAccountConfirmDialog.getClass().getName());
            com_ss_android_ugc_aweme_profile_guide_ClosePrivateAccountConfirmDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(closePrivateAccountConfirmDialog, view);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ClosePrivateAccountConfirmDialog(Activity activity, Function1<? super Integer, Unit> callBack) {
        super(activity, PadCustomViewServiceImpl.LIZIZ().LJIIIIZZ(R.style.__res_0x7f120a3f, true));
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        this.activity = activity;
        this.callBack = callBack;
        this.mUserPresenter = new UserPresenter();
    }

    public static void com_ss_android_ugc_aweme_profile_guide_ClosePrivateAccountConfirmDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(ClosePrivateAccountConfirmDialog closePrivateAccountConfirmDialog, View view) {
        String simpleName;
        closePrivateAccountConfirmDialog.com_ss_android_ugc_aweme_profile_guide_ClosePrivateAccountConfirmDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(closePrivateAccountConfirmDialog.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.gu.ClosePrivateAccountConfirmDialog", "com_ss_android_ugc_aweme_profile_guide_ClosePrivateAccountConfirmDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.C108Q
    public void onUserInfoReviewResult(int i, User data, String toast, boolean z, int i2) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(toast, "toast");
        DmtToast.makeNeutralToast(this.activity, R.string.__res_0x7f116dab).show();
        mobCheck(data.isSecret());
        this.isSecretUpdating = false;
    }
}
