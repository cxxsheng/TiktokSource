package com.ss.android.ugc.aweme.school;

import X.C108Q;
import X.C1254790ieI;
import X.C1865307Ce;
import X.C19512111Fk;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C296280Bcd;
import X.C296430Bcs;
import X.C817760Vvn;
import X.C819590Vyk;
import X.InterfaceC296260Bcb;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS43S0100000_6;
import Y.ACListenerS7S0300000_6;
import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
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
public final class ChooseSchoolDialog extends BottomSheetDialog implements C108Q {
    public static final C296430Bcs Companion = new C296430Bcs();
    public static String enterFrom = "";
    public final Activity activity;
    public final InterfaceC296260Bcb callback;
    public boolean isSavingUserInfo;
    public final boolean isSchoolFeedExpOn;
    public String schoolName;
    public SchoolUserInfo schoolUserInfo;
    public TextView tvwConfirm;
    public User user;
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

    public final String getSchoolName() {
        return this.schoolName;
    }

    public final SchoolUserInfo getSchoolUserInfo() {
        return this.schoolUserInfo;
    }

    public final TextView getTvwConfirm() {
        return this.tvwConfirm;
    }

    public final User getUser() {
        return this.user;
    }

    public final boolean isSavingUserInfo() {
        return this.isSavingUserInfo;
    }

    public final boolean isSchoolFeedExpOn() {
        return this.isSchoolFeedExpOn;
    }

    private final IUserPresenter getUserPresenter() {
        IUserPresenter iUserPresenter = this.userPresenter;
        if (iUserPresenter == null) {
            IUserPresenter iUserPresenterNewUserPresenter = C19512111Fk.LIZIZ.newUserPresenter();
            this.userPresenter = iUserPresenterNewUserPresenter;
            iUserPresenterNewUserPresenter.bindView(this);
            return iUserPresenterNewUserPresenter;
        }
        return iUserPresenter;
    }

    public final boolean checkShouldUseNewStyle() {
        if (this.isSchoolFeedExpOn && !Intrinsics.areEqual(enterFrom, "message") && !Intrinsics.areEqual(enterFrom, "school_daily")) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog
    public void show() {
        setContentView(R.layout.__res_0x7f0d4584);
        INVOKESPECIAL_com_ss_android_ugc_aweme_school_ChooseSchoolDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        C296430Bcs c296430Bcs = Companion;
        long jCurrentTimeMillis = System.currentTimeMillis();
        c296430Bcs.getClass();
        C296430Bcs.LIZJ(jCurrentTimeMillis);
    }

    public final void safeDismiss() {
        try {
            if (isShowing()) {
                dismiss();
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
                eventMapBuilderNewBuilder.appendParam("event_type", "exit");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("school_daily_window", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.school.ChooseSchoolDialog", "com.ss.android.ugc.aweme.school.ChooseSchoolDialog", "safeDismiss", "()V", "0");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sch.cho7", "safdis", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    private final void updateDialogNewStyle() {
        RelativeLayout.LayoutParams layoutParams;
        RelativeLayout.LayoutParams layoutParams2;
        RelativeLayout.LayoutParams layoutParams3;
        View viewFindViewById = findViewById(R.id._3ma_res_0x7f0ac04d);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
        View viewFindViewById2 = findViewById(R.id.r_5);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(8);
        }
        View viewFindViewById3 = findViewById(R.id.pvj);
        RelativeLayout.LayoutParams layoutParams4 = null;
        if (viewFindViewById3 != null) {
            ViewGroup.LayoutParams layoutParams5 = viewFindViewById3.getLayoutParams();
            if (layoutParams5 instanceof RelativeLayout.LayoutParams) {
                layoutParams3 = (RelativeLayout.LayoutParams) layoutParams5;
                if (layoutParams3 != null) {
                    layoutParams3.bottomMargin = (int) UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 50.0f);
                }
            } else {
                layoutParams3 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewFindViewById3, layoutParams3);
        }
        View viewFindViewById4 = findViewById(R.id.nuq);
        if (viewFindViewById4 != null) {
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            int iDip2Px = (int) UIUtils.dip2Px(appContextManager.getApplicationContext(), 5.0f);
            viewFindViewById4.setPadding(iDip2Px, iDip2Px, iDip2Px, iDip2Px);
            ViewGroup.LayoutParams layoutParams6 = viewFindViewById4.getLayoutParams();
            if ((layoutParams6 instanceof RelativeLayout.LayoutParams) && (layoutParams2 = (RelativeLayout.LayoutParams) layoutParams6) != null) {
                layoutParams2.rightMargin = 0;
                layoutParams2.rightMargin = 0;
                int iDip2Px2 = (int) UIUtils.dip2Px(appContextManager.getApplicationContext(), 28.0f);
                layoutParams2.width = iDip2Px2;
                layoutParams2.height = iDip2Px2;
            } else {
                layoutParams2 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewFindViewById4, layoutParams2);
            viewFindViewById4.setBackgroundResource(R.drawable.__res_0x7f0875d6);
        }
        ImageView imageView = (ImageView) findViewById(R.id.nup);
        if (imageView != null) {
            ViewGroup.LayoutParams layoutParams7 = imageView.getLayoutParams();
            if (layoutParams7 instanceof RelativeLayout.LayoutParams) {
                layoutParams = (RelativeLayout.LayoutParams) layoutParams7;
            } else {
                layoutParams = null;
            }
            int iDip2Px3 = (int) UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 88.0f);
            if (layoutParams != null) {
                layoutParams.width = iDip2Px3;
                layoutParams.height = iDip2Px3;
                layoutParams4 = layoutParams;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams4);
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        }
    }

    private final void initView() {
        String strLJJLIIIJLJLI;
        String desc;
        TextView textView = (TextView) findViewById(R.id._3l__res_0x7f0ac04a);
        TextView textView2 = (TextView) findViewById(R.id._3l__res_0x7f0ac04b);
        this.tvwConfirm = (TextView) findViewById(R.id._3ma_res_0x7f0ac04d);
        SchoolUserInfo schoolUserInfo = this.schoolUserInfo;
        if (schoolUserInfo == null || (strLJJLIIIJLJLI = schoolUserInfo.LJJLIIIJLJLI()) == null) {
            strLJJLIIIJLJLI = "";
        }
        this.schoolName = strLJJLIIIJLJLI;
        if (textView != null) {
            textView.setText(strLJJLIIIJLJLI);
        }
        if (checkShouldUseNewStyle()) {
            updateDialogNewStyle();
        }
        TextView textView3 = (TextView) findViewById(R.id._3mj_res_0x7f0ac056);
        if (textView3 != null) {
            textView3.setText(C817760Vvn.LJFF(R.string.__res_0x7f11bbe4));
        }
        if (!Intrinsics.areEqual(this.schoolName, "")) {
            TextView textView4 = this.tvwConfirm;
            if (textView4 != null) {
                textView4.setEnabled(true);
            }
            SchoolUserInfo schoolUserInfo2 = this.schoolUserInfo;
            if (schoolUserInfo2 != null && (desc = schoolUserInfo2.getDesc()) != null && desc.length() > 0 && textView2 != null) {
                textView2.setText(desc);
                textView2.setVisibility(0);
            }
        } else {
            TextView textView5 = this.tvwConfirm;
            if (textView5 != null) {
                textView5.setEnabled(false);
            }
            if (textView2 != null) {
                textView2.setText(getContext().getText(R.string.__res_0x7f11bbe3));
                textView2.setVisibility(0);
            }
        }
        View viewFindViewById = findViewById(R.id.pvj);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS7S0300000_6(this, textView, textView2, 55));
        }
        View viewFindViewById2 = findViewById(R.id.nuq);
        if (viewFindViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS40S0100000_2(this, 3649));
        }
        TextView textView6 = this.tvwConfirm;
        if (textView6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView6, new ACListenerS43S0100000_6(this, 564));
        }
        View viewFindViewById3 = findViewById(R.id.r_5);
        if (viewFindViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById3, new ACListenerS43S0100000_6(this, 565));
        }
        TextView textView7 = (TextView) findViewById(R.id.r_5);
        if (textView7 != null) {
            textView7.setText(BrandService.INSTANCE.getString(R.string.__res_0x7f11bc45));
        }
        TextView textView8 = (TextView) findViewById(R.id._3l__res_0x7f0ac04c);
        if (textView8 != null) {
            textView8.setText(BrandService.INSTANCE.getString(R.string.__res_0x7f11bbe5));
        }
    }

    public final void setSavingUserInfo(boolean z) {
        this.isSavingUserInfo = z;
    }

    public final void setSchoolUserInfo(SchoolUserInfo schoolUserInfo) {
        this.schoolUserInfo = schoolUserInfo;
    }

    public final void setTvwConfirm(TextView textView) {
        this.tvwConfirm = textView;
    }

    public final void setUser(User user) {
        this.user = user;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_school_ChooseSchoolDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        super.show();
        DialogLancet.injectIfEnable(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_school_ChooseSchoolDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(BottomSheetDialog bottomSheetDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_school_ChooseSchoolDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(bottomSheetDialog);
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

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_school_ChooseSchoolDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(BottomSheetDialog bottomSheetDialog) {
        Intrinsics.checkNotNull(bottomSheetDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(bottomSheetDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(bottomSheetDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_school_ChooseSchoolDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_school_ChooseSchoolDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(BottomSheetDialog bottomSheetDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_school_ChooseSchoolDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomSheetDialog);
        } else {
            ModalEventMonitor.record(3, bottomSheetDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_school_ChooseSchoolDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomSheetDialog);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_school_ChooseSchoolDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_school_ChooseSchoolDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(bottomSheetDialog);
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

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_school_ChooseSchoolDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_school_ChooseSchoolDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(bottomSheetDialog);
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
        this.isSavingUserInfo = false;
        DmtToast.makeNegativeToast(getContext(), str).show();
        TextView textView = this.tvwConfirm;
        if (textView != null) {
            textView.setText(R.string.__res_0x7f11bbea);
        }
    }

    @Override // X.C108Q
    public void onUserUpdateFailed(Exception exc, int i) {
        this.isSavingUserInfo = false;
        if (this.activity == null) {
            return;
        }
        TextView textView = this.tvwConfirm;
        if (textView != null) {
            textView.setText(R.string.__res_0x7f11bbea);
        }
        C819590Vyk.LJFF(this.activity, exc, R.string.__res_0x7f11bc2f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChooseSchoolDialog(Activity activity, SchoolUserInfo schoolUserInfo, InterfaceC296260Bcb interfaceC296260Bcb) {
        super(activity, R.style.__res_0x7f120d07);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
        this.schoolUserInfo = schoolUserInfo;
        this.callback = interfaceC296260Bcb;
        this.schoolName = "";
    }

    @Override // X.C108Q
    public void onUserInfoReviewResult(int i, User user, String toast, boolean z, int i2) {
        String str;
        String schoolId;
        Intrinsics.checkNotNullParameter(toast, "toast");
        if (i == 2) {
            onHitIllegalMsg(toast, z);
            return;
        }
        if (i == 1) {
            onHitIllegalMsg(toast, z);
        }
        this.isSavingUserInfo = false;
        Activity activity = this.activity;
        if (activity == null) {
            return;
        }
        if (i == 0) {
            DmtToast.makeNeutralToast(activity, C817760Vvn.LJFF(R.string.__res_0x7f11bc1f)).show();
        }
        AccountProxyService.userService().queryUser("CollegeSelectGuideBottomSheetDialogFragment_onUserUpdateSuccess");
        InterfaceC296260Bcb interfaceC296260Bcb = this.callback;
        if (interfaceC296260Bcb != null) {
            User curUser = AccountProxyService.userService().getCurUser();
            String str2 = "";
            if (curUser == null || (str = curUser.schoolName) == null) {
                str = "";
            }
            User curUser2 = AccountProxyService.userService().getCurUser();
            if (curUser2 != null && (schoolId = curUser2.getSchoolId()) != null) {
                str2 = schoolId;
            }
            interfaceC296260Bcb.LIZ(str, str2);
        }
        EventBusWrapper.post(new C296280Bcd());
        safeDismiss();
    }
}
