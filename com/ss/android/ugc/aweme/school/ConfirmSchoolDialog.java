package com.ss.android.ugc.aweme.school;

import X.C108Q;
import X.C1254790ieI;
import X.C1865307Ce;
import X.C19512111Fk;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C296270Bcc;
import X.C296280Bcd;
import X.C817760Vvn;
import X.C819590Vyk;
import X.InterfaceC296260Bcb;
import Y.ACListenerS43S0100000_6;
import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.presenter.IUserPresenter;
import com.ss.android.ugc.aweme.school.model.SchoolUserInfo;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class ConfirmSchoolDialog extends BottomSheetDialog implements C108Q {
    public final Activity activity;
    public final InterfaceC296260Bcb callback;
    public TextView confirmSchool;
    public final String enterFrom;
    public String schoolName;
    public SchoolUserInfo schoolUserInfo;
    public IUserPresenter userPresenter;

    @Override // X.C108Q
    public void onAllUpdateFinish(boolean z) {
    }

    public final Activity getActivity() {
        return this.activity;
    }

    public final InterfaceC296260Bcb getCallback() {
        return this.callback;
    }

    public final TextView getConfirmSchool() {
        return this.confirmSchool;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getSchoolName() {
        return this.schoolName;
    }

    public final SchoolUserInfo getSchoolUserInfo() {
        return this.schoolUserInfo;
    }

    public final IUserPresenter getUserPresenter() {
        IUserPresenter iUserPresenter = this.userPresenter;
        if (iUserPresenter == null) {
            IUserPresenter iUserPresenterNewUserPresenter = C19512111Fk.LIZIZ.newUserPresenter();
            this.userPresenter = iUserPresenterNewUserPresenter;
            iUserPresenterNewUserPresenter.bindView(this);
            return iUserPresenterNewUserPresenter;
        }
        return iUserPresenter;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog
    public void show() {
        setContentView(R.layout.__res_0x7f0d4581);
        INVOKESPECIAL_com_ss_android_ugc_aweme_school_ConfirmSchoolDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
    }

    public final void safeDismiss() {
        try {
            if (isShowing()) {
                dismiss();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sch.con76", "safdis", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    private final void initView() {
        String strLJJLIIIJLJLI;
        this.confirmSchool = (TextView) findViewById(R.id.ew5);
        SchoolUserInfo schoolUserInfo = this.schoolUserInfo;
        if (schoolUserInfo == null || (strLJJLIIIJLJLI = schoolUserInfo.LJJLIIIJLJLI()) == null) {
            strLJJLIIIJLJLI = "";
        }
        this.schoolName = strLJJLIIIJLJLI;
        TextView textView = this.confirmSchool;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS43S0100000_6(this, 569));
        }
        View viewFindViewById = findViewById(R.id.y6l);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS43S0100000_6(this, 570));
        }
        View viewFindViewById2 = findViewById(R.id.v9__res_0x7f0a9185);
        if (viewFindViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS43S0100000_6(this, 571));
        }
    }

    public final void setConfirmSchool(TextView textView) {
        this.confirmSchool = textView;
    }

    public final void setSchoolUserInfo(SchoolUserInfo schoolUserInfo) {
        this.schoolUserInfo = schoolUserInfo;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_school_ConfirmSchoolDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        super.show();
        DialogLancet.injectIfEnable(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_school_ConfirmSchoolDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(BottomSheetDialog bottomSheetDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_school_ConfirmSchoolDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(bottomSheetDialog);
        C1254790ieI.LIZ(bottomSheetDialog);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
    }

    public final void setSchoolName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.schoolName = str;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_school_ConfirmSchoolDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(BottomSheetDialog bottomSheetDialog) {
        Intrinsics.checkNotNull(bottomSheetDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(bottomSheetDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(bottomSheetDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_school_ConfirmSchoolDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_school_ConfirmSchoolDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(BottomSheetDialog bottomSheetDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_school_ConfirmSchoolDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomSheetDialog);
        } else {
            ModalEventMonitor.record(3, bottomSheetDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_school_ConfirmSchoolDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomSheetDialog);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_school_ConfirmSchoolDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_school_ConfirmSchoolDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(bottomSheetDialog);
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

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_school_ConfirmSchoolDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_school_ConfirmSchoolDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(bottomSheetDialog);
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

    @Override // X.C108Q
    public void onHitIllegalMsg(String str, boolean z) {
        DmtToast.makeNegativeToast(getContext(), str).show();
    }

    @Override // X.C108Q
    public void onUserUpdateFailed(Exception exc, int i) {
        Activity activity = this.activity;
        if (activity == null) {
            return;
        }
        C819590Vyk.LJFF(activity, exc, R.string.__res_0x7f11bc2f);
        InterfaceC296260Bcb interfaceC296260Bcb = this.callback;
        if (interfaceC296260Bcb != null) {
            interfaceC296260Bcb.LIZIZ();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConfirmSchoolDialog(Activity activity, SchoolUserInfo schoolUserInfo, InterfaceC296260Bcb interfaceC296260Bcb, String enterFrom) {
        super(activity, R.style.__res_0x7f120d07);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.activity = activity;
        this.schoolUserInfo = schoolUserInfo;
        this.callback = interfaceC296260Bcb;
        this.enterFrom = enterFrom;
        this.schoolName = "";
    }

    @Override // X.C108Q
    public void onUserInfoReviewResult(int i, User user, String toast, boolean z, int i2) {
        String schoolId;
        String str;
        Intrinsics.checkNotNullParameter(toast, "toast");
        if (i == 2) {
            onHitIllegalMsg(toast, z);
            return;
        }
        if (i == 1) {
            onHitIllegalMsg(toast, z);
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.enterFrom);
        eventMapBuilderNewBuilder.appendParam("event_type", "double_confirm");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("school_daily_window", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.school.ConfirmSchoolDialog", "com.ss.android.ugc.aweme.school.ConfirmSchoolDialog", "onUserInfoReviewResult", "(ILcom/ss/android/ugc/aweme/profile/model/User;Ljava/lang/String;ZI)V", "0");
        if (this.activity == null) {
            return;
        }
        AccountProxyService.userService().queryUser("CollegeSelectGuideBottomSheetDialogFragment_onUserUpdateSuccess");
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser != null) {
            schoolId = curUser.getSchoolId();
        } else {
            schoolId = null;
        }
        EventBusWrapper.post(new C296280Bcd());
        if (schoolId != null && schoolId.length() != 0) {
            InterfaceC296260Bcb interfaceC296260Bcb = this.callback;
            if (interfaceC296260Bcb != null) {
                User curUser2 = AccountProxyService.userService().getCurUser();
                if (curUser2 == null || (str = curUser2.schoolName) == null) {
                    str = "";
                }
                interfaceC296260Bcb.LIZ(str, schoolId);
            }
            if (i == 0) {
                DmtToast.makeNeutralToast(this.activity, C817760Vvn.LJFF(R.string.__res_0x7f11bc1f)).show();
            }
        } else {
            EventBusWrapper.post(new C296270Bcc(false));
            if (i == 0) {
                DmtToast.makeNegativeToast(getContext(), BrandService.INSTANCE.getString(R.string.__res_0x7f11bc16)).show();
            }
            if (Intrinsics.areEqual(this.enterFrom, "school_daily")) {
                this.activity.finish();
            }
        }
        InterfaceC296260Bcb interfaceC296260Bcb2 = this.callback;
        if (interfaceC296260Bcb2 != null) {
            interfaceC296260Bcb2.LIZIZ();
        }
    }
}
