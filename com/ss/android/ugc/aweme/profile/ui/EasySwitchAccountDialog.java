package com.ss.android.ugc.aweme.profile.ui;

import X.C0VQK;
import X.C0VR0;
import X.C0VRL;
import X.C0VVM;
import X.C0VVO;
import X.C0VVQ;
import X.C1254790ieI;
import X.C1275104s6;
import X.C1865307Ce;
import X.C1892360zEd;
import X.C19512111Fk;
import X.C1DE0;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C2256591DDy;
import X.C2293861Ejl;
import X.C801500VPl;
import X.C806830VeA;
import X.C806850VeC;
import X.C806870VeE;
import X.C816910VuQ;
import X.InterfaceC1315350kDy;
import X.InterfaceC2256521DDr;
import X.InterfaceC793790UyE;
import Y.ACListenerS40S0100000_2;
import Y.ACallableS114S0200000_19;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.AvailableWindowSize;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.logout.AccountSwitcher;
import com.ss.android.ugc.aweme.account.experiment.AccountVCDSwitchFixSettings;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService;
import com.ss.android.ugc.aweme.experiment.ProfileDarkBgExp;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.PadCustomViewServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.experiment.EnableShowSwitchAccountEntranceMinCount;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.ui.EasySwitchAccountDialog;
import com.ss.android.ugc.aweme.profile.ui.SwitchAccountTransitionActivity;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS595S0200000_19;
import kotlin.jvm.internal.ALambdaS956S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;

/* loaded from: classes13.dex */
public final class EasySwitchAccountDialog extends BottomSheetDialog implements InterfaceC2256521DDr {
    public static final C0VVQ Companion = new Object() { // from class: X.0VVQ
    };
    public int accountCount;
    public final C806830VeA accountDataProvider;
    public C816910VuQ adapter;
    public final User curUser;
    public String dismissClickPosition;
    public final String enterFrom;
    public final String enterMethod;
    public boolean isSendAccountShowEventBeforeDataLoaded;
    public final Map<String, Triple<Long, Boolean, Integer>> noticeCacheMap;
    public final boolean noticeShow;
    public final Function1<Boolean, Unit> onAccountSwitchCallback;
    public final Function1<String, Unit> onDialogCloseCallback;
    public RecyclerView recyclerView;
    public final String source;
    public final int type;
    public final List<String> userIds;

    public final Activity getActivity() {
        return C0VVO.LIZ(getContext());
    }

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return new C2256591DDy(R.color.__res_0x7f060004, false, new C1DE0(2.0f, 2.0f, 2.0f, 12.0f), null, false, false, false, false, false, false, 4090);
    }

    @Override // X.InterfaceC2256521DDr
    public boolean isNeedTopBar() {
        boolean z;
        IFoldCommonServiceDelegate iFoldCommonServiceDelegate = IFoldCommonServiceDelegate.INSTANCE;
        if (iFoldCommonServiceDelegate.isFoldDevice() && iFoldCommonServiceDelegate.getFoldStatus() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (this.type != 1 || z) {
            return false;
        }
        return true;
    }

    public final void setupAdapter() {
        C816910VuQ c816910VuQ = new C816910VuQ(this.userIds.size(), new ALambdaS956S0100000_19(this, 35));
        this.adapter = c816910VuQ;
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            recyclerView.setAdapter(c816910VuQ);
        }
    }

    private final boolean hasOngoingVideoPublish() {
        if (IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).publishService().isPublishing()) {
            if (getActivity() != null) {
                DmtToast.makeNeutralToast(getActivity(), R.string.__res_0x7f11721a).show();
            }
            return true;
        }
        return false;
    }

    private final void initMultiView() {
        View viewFindViewById = findViewById(R.id.kz__res_0x7f0a4a89);
        if (viewFindViewById != null) {
            C1275104s6.LIZ(this, viewFindViewById);
        }
        this.recyclerView = (RecyclerView) findViewById(R.id.recycler_view);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext(), 1, false);
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(linearLayoutManager);
        }
        setupAdapter();
    }

    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
        View viewFindViewById;
        View viewFindViewById2 = findViewById(R.id._4ow_res_0x7f0ac6ff);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(8);
        }
        if (this.type == 1 && (viewFindViewById = findViewById(R.id.kz__res_0x7f0a4a89)) != null) {
            viewFindViewById.setBackground(null);
        }
    }

    private final void initSingleView() {
        View viewFindViewById = findViewById(R.id.kz__res_0x7f0a4a89);
        SmartImageView smartImageView = (SmartImageView) findViewById(R.id.iv_avatar);
        View viewFindViewById2 = findViewById(R.id.ceb);
        View viewFindViewById3 = findViewById(R.id.bex);
        if (viewFindViewById != null) {
            C1275104s6.LIZ(this, viewFindViewById);
        }
        User curUser = AccountProxyService.userService().getCurUser();
        UrlModel urlModel = curUser.avatar168x168;
        List<String> urlList = null;
        if (urlModel != null && urlModel.getUrlList() != null) {
            if (smartImageView != null) {
                UrlModel urlModel2 = curUser.avatar168x168;
                if (urlModel2 != null) {
                    urlList = urlModel2.getUrlList();
                }
                smartImageView.display(new C1892360zEd(new LightenImageRequestBuilder(new BaseImageUrlModel(urlList))));
            }
        } else if (smartImageView != null) {
            smartImageView.setPlaceholderImage(R.drawable.__res_0x7f084fff);
        }
        if (viewFindViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS40S0100000_2(this, 3538));
        }
        if (viewFindViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById3, new ACListenerS40S0100000_2(this, 3539));
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        if (this.type == 1) {
            C806830VeA c806830VeA = this.accountDataProvider;
            if (!c806830VeA.LJFF.getAndSet(true)) {
                Iterator<Disposable> it = c806830VeA.LJI.iterator();
                while (it.hasNext()) {
                    Disposable next = it.next();
                    AFLambdaS377S0000000_19 block = AFLambdaS377S0000000_19.get$arr$(443);
                    Intrinsics.checkNotNullParameter(block, "block");
                    if (next != null && !next.isDisposed()) {
                        block.invoke(next);
                    }
                }
            }
            RecyclerView recyclerView = this.recyclerView;
            if (recyclerView != null) {
                recyclerView.setAdapter(null);
            }
        }
        if (!Intrinsics.areEqual(this.dismissClickPosition, "ignore")) {
            C0VRL.LIZIZ(this.enterFrom, "exit", null, this.source);
            this.dismissClickPosition = "ignore";
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onStart() {
        int screenHeight;
        INVOKESPECIAL_com_ss_android_ugc_aweme_profile_ui_EasySwitchAccountDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        final BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(findViewById(R.id.ehu));
        if (IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
            DuxWindowAdaptManager.INSTANCE.getClass();
            screenHeight = DuxWindowAdaptManager.LJI(null).LIZLLL;
        } else {
            screenHeight = ScreenUtils.getScreenHeight(getContext());
        }
        int i = (int) (screenHeight * 0.9d);
        bottomSheetBehaviorFrom.setPeekHeight(i);
        bottomSheetBehaviorFrom.setState(3);
        bottomSheetBehaviorFrom.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0VVL
            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public final void onSlide(View bottomSheet, float f) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            }

            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public final void onStateChanged(View bottomSheet, int i2) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                if (i2 == 5) {
                    this.LIZ.cancel();
                    bottomSheetBehaviorFrom.setState(4);
                }
            }
        });
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, i);
            window.setGravity(80);
            window.getAttributes().gravity = 80;
        }
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [T, kotlin.Unit] */
    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog
    public void show() {
        int iSumOfInt;
        INVOKESPECIAL_com_ss_android_ugc_aweme_profile_ui_EasySwitchAccountDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        if (this.type == 1) {
            this.accountDataProvider.loadAsync();
        }
        String enterFrom = this.enterFrom;
        String enterMethod = this.enterMethod;
        if (this.noticeShow) {
            Collection<Triple<Long, Boolean, Integer>> collectionValues = this.noticeCacheMap.values();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collectionValues, 10));
            Iterator<T> it = collectionValues.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((Number) ((Triple) it.next()).getThird()).intValue()));
            }
            iSumOfInt = CollectionsKt___CollectionsKt.sumOfInt(arrayList);
        } else {
            iSumOfInt = 0;
        }
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
        eventMapBuilderNewBuilder.appendParam("show_cnt", iSumOfInt);
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_switch_account", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.util.EasySwitchAccountMob", "com.ss.android.ugc.aweme.profile.util.EasySwitchAccountMob", "enterSwitchAccountEvent", "(Ljava/lang/String;Ljava/lang/String;I)V", ProfileManager.VERSION);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0100  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void addAccount() {
        /*
            Method dump skipped, instructions count: 313
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.ui.EasySwitchAccountDialog.addAccount():void");
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_profile_ui_EasySwitchAccountDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        super.show();
        DialogLancet.injectIfEnable(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_profile_ui_EasySwitchAccountDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(BottomSheetDialog bottomSheetDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_profile_ui_EasySwitchAccountDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(bottomSheetDialog);
        C1254790ieI.LIZ(bottomSheetDialog);
    }

    @Override // X.InterfaceC2256511DDq
    public int getPadAdaptMaxHeight(AvailableWindowSize currentPageSize) {
        Intrinsics.checkNotNullParameter(currentPageSize, "currentPageSize");
        return -1;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_profile_ui_EasySwitchAccountDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(BottomSheetDialog bottomSheetDialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(bottomSheetDialog);
        }
        super.onStart();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_profile_ui_EasySwitchAccountDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(BottomSheetDialog bottomSheetDialog) {
        Intrinsics.checkNotNull(bottomSheetDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(bottomSheetDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(bottomSheetDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_profile_ui_EasySwitchAccountDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_profile_ui_EasySwitchAccountDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(BottomSheetDialog bottomSheetDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_profile_ui_EasySwitchAccountDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomSheetDialog);
        } else {
            ModalEventMonitor.record(3, bottomSheetDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_profile_ui_EasySwitchAccountDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomSheetDialog);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_profile_ui_EasySwitchAccountDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_profile_ui_EasySwitchAccountDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(bottomSheetDialog);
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

    private final void switchVcdAccount(C801500VPl userInfo) {
        Activity activity = getActivity();
        if (activity != null) {
            InterfaceC793790UyE interfaceC793790UyEVcdService = AccountProxyService.vcdService();
            ALambdaS595S0200000_19 aLambdaS595S0200000_19 = new ALambdaS595S0200000_19(this, userInfo, 16);
            interfaceC793790UyEVcdService.getClass();
            Intrinsics.checkNotNullParameter(userInfo, "userInfo");
            AccountSwitcher.LIZ.getClass();
            AccountSwitcher.LJIILIIL(activity, userInfo, aLambdaS595S0200000_19);
        }
    }

    public final void addTransitionPage(C801500VPl c801500VPl) {
        try {
            C19512111Fk.LIZIZ.getAccountService().LIZIZ(C2293861Ejl.LIZ(screenShotWithoutStatusBar(getActivity())));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.eas2", "atra6pag", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log(e.getMessage());
        }
        realSwitchAccount(c801500VPl);
    }

    public final Bitmap screenShotWithoutStatusBar(Activity activity) {
        if (activity == null) {
            return null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow());
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "getDecorView(...)");
        viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setDrawingCacheEnabled(true);
        viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.buildDrawingCache();
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getDrawingCache(), viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getMeasuredWidth(), viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getMeasuredHeight(), true);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, "createScaledBitmap(...)");
        viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.destroyDrawingCache();
        viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setDrawingCacheEnabled(false);
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap;
    }

    public final void showErrorToast(String str) {
        if (str == null || str.length() == 0) {
            str = "切换账号失败";
        }
        Activity activity = getActivity();
        if (activity != null) {
            DuxToastV2.INSTANCE.LJFF(activity, new DuxToastContent.DuxToastTextContent(str), null, new DuxToastCenterLocation(0, 0), 3000, false, false, false);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_profile_ui_EasySwitchAccountDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_profile_ui_EasySwitchAccountDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(bottomSheetDialog);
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

    private final void realSwitchAccount(final C801500VPl c801500VPl) {
        C19512111Fk c19512111Fk = C19512111Fk.LIZIZ;
        c19512111Fk.getAccountService().LJIIL();
        if (((Boolean) AccountVCDSwitchFixSettings.LIZ.getValue()).booleanValue()) {
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0VVE
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Activity activity = this.a.getActivity();
                    if (activity != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, new Intent(activity, (Class<?>) SwitchAccountTransitionActivity.class));
                    }
                }
            });
        } else {
            Activity activity = getActivity();
            if (activity != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, new Intent(activity, (Class<?>) SwitchAccountTransitionActivity.class));
            }
        }
        Bundle bundle = new Bundle();
        bundle.putString("enter_from", "profile");
        bundle.putString("enter_method", "halfscreen");
        if (C0VVM.LIZ()) {
            bundle.putString("com.ss.android.ugc.aweme.intent.extra.EXTRA_AWEME_PUSH_TAB", "USER");
            bundle.putString("route_cid", "EasySwitchAccountDialog_realSwitchAccount_MultiAccountNoticeExperiment_enable");
        }
        bundle.putBoolean("switch_account_opt", true);
        bundle.putBoolean("switch_account_to_profile", true);
        bundle.putString("switch_from", this.source);
        c19512111Fk.getAccountService().LJI("profile", "点击切换账号", this.curUser.getUid(), c801500VPl.LJIIIZ());
        Task.callInBackground(new ACallableS114S0200000_19(c801500VPl, this, 7));
        AccountProxyService.loginService().LIZIZ(getActivity(), c801500VPl, bundle, new C0VQK() { // from class: X.0VTu
            @Override // X.C0VQK
            public final void onSuccess() {
                EasySwitchAccountDialog easySwitchAccountDialog = this.LIZ;
                C0VRL.LIZLLL(easySwitchAccountDialog.enterFrom, c801500VPl, 1, null, "", easySwitchAccountDialog.source);
                C19512111Fk.LIZIZ.getAccountService().LJI("profile", "请求成功", this.LIZ.curUser.getUid(), c801500VPl.LJIIIZ());
                EventBus.getDefault().post(new C802680VTz());
                Function1<Boolean, Unit> function1 = this.LIZ.onAccountSwitchCallback;
                if (function1 != null) {
                    function1.invoke(Boolean.TRUE);
                }
            }

            @Override // X.C0VQK
            public final void onError(Integer num, String str) {
                EasySwitchAccountDialog easySwitchAccountDialog = this.LIZ;
                C0VRL.LIZLLL(easySwitchAccountDialog.enterFrom, c801500VPl, 0, num, str, easySwitchAccountDialog.source);
                C19512111Fk.LIZIZ.getAccountService().LJI("profile", "请求失败", this.LIZ.curUser.getUid(), c801500VPl.LJIIIZ());
                EventBus.getDefault().post(new C802670VTy());
                this.LIZ.showErrorToast(str);
                Function1<Boolean, Unit> function1 = this.LIZ.onAccountSwitchCallback;
                if (function1 != null) {
                    function1.invoke(Boolean.FALSE);
                }
            }
        });
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (this.type == 1) {
            Window window = getWindow();
            if (window != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F3F3F4"));
            }
            setContentView(R.layout.__res_0x7f0d2a6d);
            initMultiView();
        } else {
            Window window2 = getWindow();
            if (window2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window2, -1);
            }
            setContentView(R.layout.__res_0x7f0d2a6e);
            initSingleView();
        }
        Window window3 = getWindow();
        if (window3 != null) {
            window3.setStatusBarColor(0);
        }
        View viewFindViewById = findViewById(R.id.kz__res_0x7f0a4a89);
        if (viewFindViewById != null && ProfileDarkBgExp.LIZIZ) {
            float fLJIIL = PandaViewUtils.LJIIL(12.0f);
            ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{fLJIIL, fLJIIL, fLJIIL, fLJIIL, 0.0f, 0.0f, 0.0f, 0.0f}, null, null));
            shapeDrawable.getPaint().setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060004));
            viewFindViewById.setBackgroundDrawable(shapeDrawable);
        }
        setCanceledOnTouchOutside(true);
        View viewFindViewById2 = findViewById(R.id.v9__res_0x7f0a9185);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setContentDescription("返回");
            viewFindViewById2.setImportantForAccessibility(1);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS40S0100000_2(this, 3540));
        }
        GlobalProxyLancet.com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener(this, new DialogInterface.OnCancelListener() { // from class: X.05FL
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                Function1<String, Unit> function1 = this.a.onDialogCloseCallback;
                if (function1 != null) {
                    function1.invoke("manual");
                }
            }
        });
    }

    public final void switchAccount(C806850VeC c806850VeC) {
        C801500VPl c801500VPl;
        Object next;
        this.dismissClickPosition = "ignore";
        C0VRL.LIZIZ(this.enterFrom, "switch", c806850VeC.LJIILIIL(), this.source);
        dismiss();
        C801500VPl c801500VPlLIZ = C806870VeE.LIZ(c806850VeC);
        if (hasOngoingVideoPublish()) {
            ALog.w("EasySwitchAccountDialog", "can not add account: publishing video");
            return;
        }
        Set<C801500VPl> set = this.accountDataProvider.LIZIZ;
        String strLJIIIZ = null;
        if (set != null) {
            Iterator<T> it = set.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(c801500VPlLIZ.LJIIIZ(), ((C801500VPl) next).LJIIIZ())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            c801500VPl = (C801500VPl) next;
        } else {
            c801500VPl = null;
        }
        String strLJIIIZ2 = c801500VPlLIZ.LJIIIZ();
        if (c801500VPl != null) {
            strLJIIIZ = c801500VPl.LJIIIZ();
        }
        if (Intrinsics.areEqual(strLJIIIZ2, strLJIIIZ)) {
            c801500VPlLIZ.LJIILJJIL = true;
            switchVcdAccount(c801500VPlLIZ);
        } else {
            addTransitionPage(c801500VPlLIZ);
        }
        String enterFrom = this.enterFrom;
        String source = this.source;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(source, "source");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("login_panel_type", "halfscreen");
        eventMapBuilderNewBuilder.appendParam("switch_account_type", C0VRL.LIZJ(c801500VPlLIZ));
        eventMapBuilderNewBuilder.appendParam("source", source);
        eventMapBuilderNewBuilder.appendParam("params_for_special", "uc_login");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("switch_account_submit", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.util.EasySwitchAccountMob", "com.ss.android.ugc.aweme.profile.util.EasySwitchAccountMob", "switchAccountSubmitEvent", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/account/user/SignificantUserInfo;Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    private final void checkTeenagerMode(final Function0<Unit> function0, final Function0<Unit> function02, String str) {
        int i;
        if (ComplianceServiceProvider.teenModeService().isRuleValid()) {
            if (ComplianceServiceProvider.parentalService().getRole() != IParentalPlatformService.Role.CHILD && ComplianceServiceProvider.parentalService().getRole() != IParentalPlatformService.Role.UNLINK_LOCKED) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", "logout");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("time_lock_block_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.EasySwitchAccountDialog", "com.ss.android.ugc.aweme.profile.ui.EasySwitchAccountDialog", "checkTeenagerMode", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ljava/lang/String;)V", "0");
                ComplianceServiceProvider.teenModeService().showLock(new InterfaceC1315350kDy<Boolean>() { // from class: X.0VVN
                    @Override // X.InterfaceC1315350kDy
                    public final void onSuccess(Boolean bool) {
                        function0.invoke();
                    }
                }, str);
                return;
            }
            boolean zIsTimeLockOn = ComplianceServiceProvider.teenModeService().isTimeLockOn();
            boolean zIsContentFilterOn = ComplianceServiceProvider.teenModeService().isContentFilterOn();
            if (!zIsTimeLockOn) {
                if (!zIsContentFilterOn) {
                    function0.invoke();
                    return;
                }
            } else {
                if (!zIsContentFilterOn) {
                    i = R.string.__res_0x7f1170b4;
                }
                function02.invoke();
                DmtToast.makePositiveToast(AppContextManager.INSTANCE.getApplicationContext(), i).show();
                return;
            }
            i = R.string.__res_0x7f1170b3;
            function02.invoke();
            DmtToast.makePositiveToast(AppContextManager.INSTANCE.getApplicationContext(), i).show();
            return;
        }
        function0.invoke();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ca A[PHI: r10
      0x00ca: PHI (r10v4 int) = (r10v1 int), (r10v9 int) binds: [B:38:0x00c6, B:11:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0107 A[PHI: r10 r11
      0x0107: PHI (r10v5 int) = (r10v4 int), (r10v8 int) binds: [B:52:0x0103, B:14:0x0034] A[DONT_GENERATE, DONT_INLINE]
      0x0107: PHI (r11v4 int) = (r11v1 int), (r11v7 int) binds: [B:52:0x0103, B:14:0x0034] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:95:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mobAccountShow(java.util.List<X.C806850VeC> r17, boolean r18, java.lang.String r19) {
        /*
            Method dump skipped, instructions count: 296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.ui.EasySwitchAccountDialog.mobAccountShow(java.util.List, boolean, java.lang.String):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public EasySwitchAccountDialog(Context context, String enterFrom, String enterMethod, String source, Map<String, Triple<Long, Boolean, Integer>> noticeCacheMap, boolean z, Function1<? super String, Unit> function1, Function1<? super Boolean, Unit> function12) {
        super(context, PadCustomViewServiceImpl.LIZIZ().LJIIIIZZ(R.style.__res_0x7f120ccc, true));
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(noticeCacheMap, "noticeCacheMap");
        this.enterFrom = enterFrom;
        this.enterMethod = enterMethod;
        this.source = source;
        this.noticeCacheMap = noticeCacheMap;
        this.noticeShow = z;
        this.onDialogCloseCallback = function1;
        this.onAccountSwitchCallback = function12;
        this.curUser = AccountProxyService.userService().getCurUser();
        List<String> listAllUidList = AccountProxyService.userService().allUidList();
        Intrinsics.checkNotNullExpressionValue(listAllUidList, "allUidList(...)");
        this.userIds = listAllUidList;
        this.accountDataProvider = new C806830VeA(new Function5<C806850VeC, List<? extends C806850VeC>, Set<? extends C801500VPl>, Map<String, ? extends Triple<? extends Long, ? extends Boolean, ? extends Integer>>, Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.profile.ui.EasySwitchAccountDialog$accountDataProvider$1
            {
                super(5);
            }

            @Override // kotlin.jvm.functions.Function5
            public /* bridge */ /* synthetic */ Unit invoke(C806850VeC c806850VeC, List<? extends C806850VeC> list, Set<? extends C801500VPl> set, Map<String, ? extends Triple<? extends Long, ? extends Boolean, ? extends Integer>> map, Boolean bool) {
                C801500VPl c801500VPl;
                Object next;
                C806850VeC c806850VeC2 = c806850VeC;
                List<? extends C806850VeC> others = list;
                Set<? extends C801500VPl> set2 = set;
                boolean zBooleanValue = bool.booleanValue();
                Intrinsics.checkNotNullParameter(others, "others");
                Intrinsics.checkNotNullParameter(map, "<unused var>");
                if (c806850VeC2 != null) {
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(others, 10));
                    Iterator<T> it = others.iterator();
                    String strLJIIIZ = "";
                    while (true) {
                        boolean z2 = true;
                        if (!it.hasNext()) {
                            break;
                        }
                        C806850VeC c806850VeC3 = (C806850VeC) it.next();
                        C0VR0 c0vr0 = new C0VR0(c806850VeC3);
                        if (set2 != null) {
                            Iterator<T> it2 = set2.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    next = it2.next();
                                    if (Intrinsics.areEqual(c806850VeC3.LJIILIIL(), ((C801500VPl) next).LJIIIZ())) {
                                        break;
                                    }
                                } else {
                                    next = null;
                                    break;
                                }
                            }
                            c801500VPl = (C801500VPl) next;
                            if (c801500VPl == null) {
                            }
                            c0vr0.LIZIZ = z2;
                            if (!z2 && (c801500VPl == null || (strLJIIIZ = c801500VPl.LJIIIZ()) == null)) {
                                strLJIIIZ = "";
                            }
                            arrayList.add(c0vr0);
                        } else {
                            c801500VPl = null;
                        }
                        z2 = false;
                        c0vr0.LIZIZ = z2;
                        if (!z2) {
                        }
                        arrayList.add(c0vr0);
                    }
                    List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
                    this.this$0.setupAdapter();
                    List<C806850VeC> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(c806850VeC2);
                    listMutableListOf.addAll(others);
                    if (zBooleanValue) {
                        this.this$0.accountCount = listMutableListOf.size();
                    }
                    this.this$0.mobAccountShow(listMutableListOf, zBooleanValue, strLJIIIZ);
                    C816910VuQ c816910VuQ = this.this$0.adapter;
                    if (c816910VuQ != null) {
                        c816910VuQ.LLLLIL(new C0VR0(c806850VeC2), mutableList, this.this$0.noticeCacheMap);
                    }
                }
                return Unit.INSTANCE;
            }
        });
        this.type = listAllUidList.size() < EnableShowSwitchAccountEntranceMinCount.LIZ() ? 0 : 1;
        this.dismissClickPosition = "ignore";
    }
}
