package com.ss.android.ugc.incentive_social.sendgold.ui;

import X.AbstractC2184831AVy;
import X.C0WJ2;
import X.C1254790ieI;
import X.C1261570ipE;
import X.C1318604z7;
import X.C1621630sBy;
import X.C1865307Ce;
import X.C2184621AVd;
import X.C2184731AVo;
import X.C2184791AVu;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C818860VxZ;
import X.InterfaceC1512505pI;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS50S0100000_13;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.method.LinkMovementMethod;
import android.view.ContextThemeWrapper;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.comment.list.ICommentListPageContainer;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeLiteStruct;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.goldbooster_api.GoldBoosterDialogDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterDialog;
import com.ss.android.ugc.aweme.goldbooster_api.model.PopKey;
import com.ss.android.ugc.aweme.goldbooster_api.model.PopType;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class GoldInteractionDialog extends Dialog implements InterfaceC1512505pI {
    public final String TAG;
    public final FragmentActivity activity;
    public final String aid;
    public final String authorId;
    public final Lazy mAdapter$delegate;
    public Aweme mAweme;
    public ICommentListPageContainer mCommentListPageContainer;
    public C0WJ2 mDialogInfo;
    public String mEnterFrom;
    public final IGoldBoosterDialog mIGoldBoosterDialog;
    public String mInsertId;
    public boolean mIsInitiated;
    public boolean mIsShownOnce;
    public VideoCommentPageParam mPageParam;
    public final Lazy mViewModel$delegate;

    private final boolean isDarkMode() {
        return false;
    }

    private final boolean isLightOrDarkMode() {
        return false;
    }

    public void com_ss_android_ugc_incentive_social_sendgold_ui_GoldInteractionDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_incentive_social_sendgold_ui_GoldInteractionDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_incentive_social_sendgold_ui_GoldInteractionDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_incentive_social_sendgold_ui_GoldInteractionDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_incentive_social_sendgold_ui_GoldInteractionDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    public final void onLoadMoreResult(C2184791AVu response) {
        Intrinsics.checkNotNullParameter(response, "response");
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_incentive_social_sendgold_ui_GoldInteractionDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_incentive_social_sendgold_ui_GoldInteractionDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final FragmentActivity getActivity() {
        return this.activity;
    }

    public final String getAid() {
        return this.aid;
    }

    public final String getAuthorId() {
        return this.authorId;
    }

    public final IGoldBoosterDialog getMIGoldBoosterDialog() {
        return this.mIGoldBoosterDialog;
    }

    public final void onLoadMoreLoading() {
        getMAdapter().showLoadMoreLoading();
    }

    private final C2184731AVo getMViewModel() {
        return (C2184731AVo) this.mViewModel$delegate.getValue();
    }

    public final C2184621AVd getMAdapter() {
        return (C2184621AVd) this.mAdapter$delegate.getValue();
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_ss_android_ugc_incentive_social_sendgold_ui_GoldInteractionDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        this.mIGoldBoosterDialog.mobShowSuccessEvent(this.mDialogInfo, 0, false);
    }

    private final DmtTextView getStatusTextView() {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        Context context = getContext();
        if (context == null) {
            context = AppContextManager.INSTANCE.getApplicationContext();
        }
        if (isLightOrDarkMode()) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060198);
        } else if (isDarkMode()) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060097);
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextReverse3);
        }
        DmtTextView dmtTextView = new DmtTextView(new ContextThemeWrapper(context, R.style.__res_0x7f120720));
        dmtTextView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        return dmtTextView;
    }

    private final void initVm() {
        NextLiveData<C2184791AVu> nextLiveData;
        NextLiveData<AbstractC2184831AVy> nextLiveData2;
        getMAdapter().o = this;
        C2184731AVo mViewModel = getMViewModel();
        if (mViewModel != null && (nextLiveData2 = mViewModel.a) != null) {
            nextLiveData2.observe(this.activity, new C1318604z7(new ALambdaS930S0100000_46(this, 810)));
        }
        C2184731AVo mViewModel2 = getMViewModel();
        if (mViewModel2 != null && (nextLiveData = mViewModel2.d) != null) {
            nextLiveData.observe(this.activity, new C1318604z7(new ALambdaS930S0100000_46(this, 811)));
        }
    }

    private final void initData() {
        String insertRefId;
        C2184731AVo mViewModel;
        String enterFrom;
        AccountProxyService.userService().getCurUser();
        Aweme aweme = new Aweme();
        this.mAweme = aweme;
        Intrinsics.checkNotNull(aweme);
        aweme.setAuthor(new User());
        Aweme aweme2 = this.mAweme;
        Intrinsics.checkNotNull(aweme2);
        User author = aweme2.getAuthor();
        Intrinsics.checkNotNull(author);
        author.setUid(this.authorId);
        Aweme aweme3 = this.mAweme;
        Intrinsics.checkNotNull(aweme3);
        aweme3.setAid(this.aid);
        this.mIsInitiated = true;
        C2184731AVo mViewModel2 = getMViewModel();
        if (mViewModel2 != null) {
            String str = this.mEnterFrom;
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            mViewModel2.h = str;
        }
        C2184731AVo mViewModel3 = getMViewModel();
        if (mViewModel3 != null) {
            mViewModel3.g = this.mAweme;
        }
        C2184731AVo mViewModel4 = getMViewModel();
        if (mViewModel4 != null) {
            VideoCommentPageParam videoCommentPageParam = this.mPageParam;
            if (videoCommentPageParam == null || (enterFrom = videoCommentPageParam.getEnterFrom()) == null) {
                enterFrom = "";
            }
            mViewModel4.k = enterFrom;
        }
        VideoCommentPageParam videoCommentPageParam2 = this.mPageParam;
        if (videoCommentPageParam2 != null && (insertRefId = videoCommentPageParam2.getInsertRefId()) != null && (mViewModel = getMViewModel()) != null) {
            mViewModel.j = insertRefId;
        }
        doRefresh();
    }

    public final void doRefresh() {
        String aid;
        Object liteInfoV2;
        String aid2;
        String str;
        AwemeLiteStruct liteInfo;
        AwemeLiteStruct liteInfoV22;
        String authorUid;
        String str2 = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dialog doRefresh, aid:");
        Aweme aweme = this.mAweme;
        String str3 = "";
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        sb.append(aid);
        sb.append(" sendGold, liteInfo:");
        Aweme aweme2 = this.mAweme;
        if (aweme2 == null || (liteInfoV2 = aweme2.getLiteInfoV2()) == null) {
            liteInfoV2 = "";
        }
        sb.append(liteInfoV2);
        ALog.i(str2, StringBuilderCache.release(sb));
        ((DmtStatusView) findViewById(R.id._4q0_res_0x7f0ac754)).showLoading();
        C2184731AVo mViewModel = getMViewModel();
        if (mViewModel != null) {
            Aweme aweme3 = this.mAweme;
            if (aweme3 == null || (aid2 = aweme3.getAid()) == null) {
                aid2 = "";
            }
            Aweme aweme4 = this.mAweme;
            if (aweme4 != null && (authorUid = aweme4.getAuthorUid()) != null) {
                str3 = authorUid;
            }
            Aweme aweme5 = this.mAweme;
            String str4 = null;
            if (aweme5 != null && (liteInfoV22 = aweme5.getLiteInfoV2()) != null) {
                str = liteInfoV22.taskToken;
            } else {
                str = null;
            }
            Aweme aweme6 = this.mAweme;
            if (aweme6 != null && (liteInfo = aweme6.getLiteInfo()) != null) {
                str4 = liteInfo.coinTabSource;
            }
            mViewModel.Yk1(aid2, str3, str, str4, false);
        }
    }

    @Override // X.InterfaceC1512505pI
    public void loadMore() {
        String aid;
        String authorUid;
        String str;
        AwemeLiteStruct liteInfo;
        String str2;
        AwemeLiteStruct liteInfoV2;
        C2184731AVo mViewModel = getMViewModel();
        if (mViewModel != null) {
            Aweme aweme = this.mAweme;
            String str3 = "";
            if (aweme == null || (aid = aweme.getAid()) == null) {
                aid = "";
            }
            Aweme aweme2 = this.mAweme;
            if (aweme2 == null || (authorUid = aweme2.getAuthorUid()) == null) {
                authorUid = "";
            }
            Aweme aweme3 = this.mAweme;
            if (aweme3 == null || (liteInfoV2 = aweme3.getLiteInfoV2()) == null || (str = liteInfoV2.taskToken) == null) {
                str = "";
            }
            Aweme aweme4 = this.mAweme;
            if (aweme4 != null && (liteInfo = aweme4.getLiteInfo()) != null && (str2 = liteInfo.coinTabSource) != null) {
                str3 = str2;
            }
            mViewModel.bl1(aid, authorUid, str, str3);
        }
        onLoadMoreLoading();
    }

    private final void initView() {
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.rou);
        recyclerView.setAdapter(getMAdapter());
        recyclerView.setLayoutManager(new WrapLinearLayoutManager(this.activity));
        DmtStatusView dmtStatusView = (DmtStatusView) findViewById(R.id._4q0_res_0x7f0ac754);
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(dmtStatusView.getContext());
        DmtTextView statusTextView = getStatusTextView();
        statusTextView.setText("暂无金币互动");
        statusTextView.setMovementMethod(LinkMovementMethod.getInstance());
        builderCreateDefaultBuilder.setEmptyView(statusTextView);
        DmtTextView statusTextView2 = getStatusTextView();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(statusTextView2, new ACListenerS40S0100000_2(this, 4453));
        statusTextView2.setText(C1621630sBy.LJJIII(R.string.load_status_click_retry));
        builderCreateDefaultBuilder.setErrorView(statusTextView2);
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f06016f);
        getMAdapter().b = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        getMAdapter().c = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.mve), new ACListenerS50S0100000_13(this, 266));
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_incentive_social_sendgold_ui_GoldInteractionDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_incentive_social_sendgold_ui_GoldInteractionDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_incentive_social_sendgold_ui_GoldInteractionDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(GoldInteractionDialog goldInteractionDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(goldInteractionDialog, false);
        }
        goldInteractionDialog.com_ss_android_ugc_incentive_social_sendgold_ui_GoldInteractionDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_incentive_social_sendgold_ui_GoldInteractionDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(GoldInteractionDialog goldInteractionDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(goldInteractionDialog, true);
        }
        goldInteractionDialog.com_ss_android_ugc_incentive_social_sendgold_ui_GoldInteractionDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_incentive_social_sendgold_ui_GoldInteractionDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(GoldInteractionDialog goldInteractionDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(goldInteractionDialog, false);
        }
        goldInteractionDialog.com_ss_android_ugc_incentive_social_sendgold_ui_GoldInteractionDialog__onStop$___twin___();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_incentive_social_sendgold_ui_GoldInteractionDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_incentive_social_sendgold_ui_GoldInteractionDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_incentive_social_sendgold_ui_GoldInteractionDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_incentive_social_sendgold_ui_GoldInteractionDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_incentive_social_sendgold_ui_GoldInteractionDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d147e);
        initView();
        initData();
        initVm();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_incentive_social_sendgold_ui_GoldInteractionDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_incentive_social_sendgold_ui_GoldInteractionDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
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

    public static void INVOKESPECIAL_com_ss_android_ugc_incentive_social_sendgold_ui_GoldInteractionDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_ss_android_ugc_incentive_social_sendgold_ui_GoldInteractionDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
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
    public GoldInteractionDialog(FragmentActivity activity, String aid, String authorId, int i) {
        super(activity, i);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        this.activity = activity;
        this.aid = aid;
        this.authorId = authorId;
        IGoldBoosterDialog iGoldBoosterDialogLIZ = GoldBoosterDialogDowngradeImpl.LIZ();
        Intrinsics.checkNotNullExpressionValue(iGoldBoosterDialogLIZ, "getService(...)");
        this.mIGoldBoosterDialog = iGoldBoosterDialogLIZ;
        this.mDialogInfo = new C0WJ2(PopType.POP_TYPE_NATIVE, PopKey.GOLD_INTERACTION.getValue(), -1);
        this.TAG = "GoldInteractionDialog";
        this.mEnterFrom = "gold_interaction_list";
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.mAdapter$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS877S0100000_46(this, 1022));
        this.mViewModel$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS344S0000000_46.get$arr$(570));
    }
}
