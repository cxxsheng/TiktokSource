package com.ss.android.ugc.aweme.recuserdialog;

import X.C0G0D;
import X.C104P;
import X.C1302540jtJ;
import X.C19326710cY;
import X.C19327210cd;
import X.C19327610ch;
import X.C19327810cj;
import X.C19327910ck;
import X.C19328010cl;
import X.C19328110cm;
import X.C19328210cn;
import X.C19363210iR;
import X.C784800Ujj;
import X.InterfaceC1145690foK;
import X.InterfaceC19328310co;
import X.InterfaceC19329010cv;
import Y.ACListenerS40S0100000_2;
import Y.ASListenerS26S0100000_38;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.ui.BaseDialogFragment;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.IImUserActiveService;
import com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.recuser.config.RelationAdapterConfig;
import com.ss.android.ugc.aweme.recuser.config.RelationItemViewMobParams;
import com.ss.android.ugc.aweme.recuser.core.api.resp.RecommendList;
import com.ss.android.ugc.aweme.recuserdialog.RecommendUserActiveHelper;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import defpackage.v2;
import java.io.Serializable;
import java.util.Calendar;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS529S0200000_4;
import kotlin.jvm.internal.ALambdaS563S0200000_38;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes33.dex */
public final class RecommendUserDialogFragment extends BaseDialogFragment {
    public static boolean isShowing;
    public String closeType = "back_key";
    public TextView coinSubTitle;
    public InterfaceC1145690foK dismissListener;
    public final Lazy followFromPre$delegate;
    public boolean isRefreshed;
    public final C19328110cm mActionManager;
    public final Lazy mEnterFrom$delegate;
    public final InterfaceC19328310co mPerformanceMonitor;
    public final Lazy mPreviousPage$delegate;
    public String mUniqueKey;
    public final Lazy recUserAdapterConfig$delegate;
    public final Lazy recUserConfig$delegate;
    public final Lazy recUserListModule$delegate;
    public final Lazy recUserMobParams$delegate;
    public final Lazy recUserReqParams$delegate;
    public final Lazy refreshCallback$delegate;
    public static final C19327610ch Companion = new C19327610ch();
    public static final double AVATAR_LAYOUT_SIZE = 68.0d;
    public static final double AVATAR_SIZE = 66.0d;
    public static double itemNumber = 5.5d;

    @JvmStatic
    public static final RecommendUserDialogFragment newInstance(RecommendList recommendList, String str, String str2, int i, String str3) {
        Companion.getClass();
        return C19327610ch.LIZ(recommendList, str, str2, i);
    }

    @JvmStatic
    public static final DialogFragment show(FragmentManager fragmentManager, RecommendList recommendList, String str, String str2, int i, String str3) {
        Companion.getClass();
        return C19327610ch.LIZIZ(fragmentManager, recommendList, str, str2, i, str3);
    }

    @Override // com.ss.android.ugc.aweme.common.ui.BaseDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/recuserdialog/RecommendUserDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.common.ui.BaseDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "RecommendUserDialogFragment";
    }

    @JvmStatic
    public static final boolean isShowing() {
        Companion.getClass();
        return isShowing;
    }

    public final void onAllRecUserRemoved() {
        this.closeType = "delete_all";
        dismiss();
    }

    @Override // com.ss.android.ugc.aweme.common.ui.BaseDialogFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        isShowing = false;
        super.onDestroy();
    }

    private final C19327210cd getRefreshCallback() {
        return (C19327210cd) this.refreshCallback$delegate.getValue();
    }

    public final int getFollowFromPre() {
        return ((Number) this.followFromPre$delegate.getValue()).intValue();
    }

    public final String getMEnterFrom() {
        return (String) this.mEnterFrom$delegate.getValue();
    }

    public final String getMPreviousPage() {
        return (String) this.mPreviousPage$delegate.getValue();
    }

    public final RelationAdapterConfig getRecUserAdapterConfig() {
        return (RelationAdapterConfig) this.recUserAdapterConfig$delegate.getValue();
    }

    public final C104P getRecUserConfig() {
        return (C104P) this.recUserConfig$delegate.getValue();
    }

    public final InterfaceC19329010cv getRecUserListModule() {
        return (InterfaceC19329010cv) this.recUserListModule$delegate.getValue();
    }

    public final RelationItemViewMobParams getRecUserMobParams() {
        return (RelationItemViewMobParams) this.recUserMobParams$delegate.getValue();
    }

    public final C19326710cY getRecUserReqParams() {
        return (C19326710cY) this.recUserReqParams$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.common.ui.BaseDialogFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        C19328110cm c19328110cm = this.mActionManager;
        if (!c19328110cm.LIZJ) {
            c19328110cm.LIZLLL = System.currentTimeMillis();
        }
    }

    public final RecommendList getInitialData() {
        Serializable serializable;
        Bundle arguments = getArguments();
        if (arguments != null) {
            serializable = arguments.getSerializable("data");
        } else {
            serializable = null;
        }
        if (!(serializable instanceof RecommendList)) {
            return null;
        }
        return (RecommendList) serializable;
    }

    @Override // com.ss.android.ugc.aweme.common.ui.BaseDialogFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        C19328110cm c19328110cm = this.mActionManager;
        if (c19328110cm.LIZJ) {
            c19328110cm.LIZJ = false;
            c19328110cm.LIZ += System.currentTimeMillis() - c19328110cm.LIZLLL;
        }
    }

    public final void initData() {
        getRecUserListModule().LJIIIIZZ(getRefreshCallback(), false, false);
        final FragmentActivity activity = getActivity();
        if (activity != null && RecommendDialogInteractionHelper.LIZIZ()) {
            getLifecycle().addObserver(new ByteXGenericLifecycleObserver(activity, this) { // from class: X.0yFZ
                public final Context a;
                public final LifecycleOwner b;

                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_RESUME) {
                        onResume();
                    } else if (event == Lifecycle.Event.ON_PAUSE) {
                        onPause();
                    } else if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
                public final void onPause() {
                    IImUserActiveService userActiveStatusService;
                    IUserActiveViewModel iUserActiveViewModelLIZJ;
                    Context activityContext = this.a;
                    Intrinsics.checkNotNullParameter(activityContext, "activityContext");
                    UserActiveFetchScene userActiveFetchScene = UserActiveFetchScene.RECOMMEND_USER_DIALOG;
                    IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
                    if (iIMServiceCreateIIMServicebyMonsterPlugin != null && (userActiveStatusService = iIMServiceCreateIIMServicebyMonsterPlugin.getUserActiveStatusService()) != null && (iUserActiveViewModelLIZJ = userActiveStatusService.LIZJ(activityContext, userActiveFetchScene)) != null) {
                        iUserActiveViewModelLIZJ.LLILZIL(false);
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    IImUserActiveService userActiveStatusService;
                    IUserActiveViewModel iUserActiveViewModelLIZJ;
                    RecommendUserActiveHelper.LIZLLL("recommend dialog onDialogDismiss");
                    Context activityContext = this.a;
                    Intrinsics.checkNotNullParameter(activityContext, "activityContext");
                    UserActiveFetchScene userActiveFetchScene = UserActiveFetchScene.RECOMMEND_USER_DIALOG;
                    IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
                    if (iIMServiceCreateIIMServicebyMonsterPlugin != null && (userActiveStatusService = iIMServiceCreateIIMServicebyMonsterPlugin.getUserActiveStatusService()) != null && (iUserActiveViewModelLIZJ = userActiveStatusService.LIZJ(activityContext, userActiveFetchScene)) != null) {
                        iUserActiveViewModelLIZJ.onDialogDismiss();
                    }
                    this.b.getLifecycle().removeObserver(this);
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
                public final void onResume() {
                    IImUserActiveService userActiveStatusService;
                    IUserActiveViewModel iUserActiveViewModelLIZJ;
                    Context activityContext = this.a;
                    Intrinsics.checkNotNullParameter(activityContext, "activityContext");
                    UserActiveFetchScene userActiveFetchScene = UserActiveFetchScene.RECOMMEND_USER_DIALOG;
                    IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
                    if (iIMServiceCreateIIMServicebyMonsterPlugin != null && (userActiveStatusService = iIMServiceCreateIIMServicebyMonsterPlugin.getUserActiveStatusService()) != null && (iUserActiveViewModelLIZJ = userActiveStatusService.LIZJ(activityContext, userActiveFetchScene)) != null) {
                        iUserActiveViewModelLIZJ.LLILZIL(true);
                    }
                }

                {
                    Intrinsics.checkNotNullParameter(activity, "activityContext");
                    Intrinsics.checkNotNullParameter(this, "lifecycleOwner");
                    this.a = activity;
                    this.b = this;
                }
            });
        }
    }

    public RecommendUserDialogFragment() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.recUserListModule$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 711));
        this.recUserConfig$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 710));
        this.recUserMobParams$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 712));
        this.recUserAdapterConfig$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 709));
        this.recUserReqParams$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 713));
        this.refreshCallback$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 714));
        this.mEnterFrom$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 611));
        this.mPreviousPage$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 612));
        this.followFromPre$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 610));
        this.mActionManager = new C19328110cm();
        this.mPerformanceMonitor = RelationService.INSTANCE.getRelationListPerformanceMonitor();
        this.mUniqueKey = "";
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [T, kotlin.Unit] */
    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        try {
            dismissAllowingStateLoss();
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rec22.rec133", "dis", "java/lang/IllegalStateException", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere();
        }
        C19328110cm c19328110cm = this.mActionManager;
        boolean zAreEqual = Intrinsics.areEqual(this.closeType, "click_blank");
        if (c19328110cm.LIZJ) {
            c19328110cm.LIZJ = false;
            long jCurrentTimeMillis = c19328110cm.LIZ + (System.currentTimeMillis() - c19328110cm.LIZLLL);
            c19328110cm.LIZ = jCurrentTimeMillis;
            if (!c19328110cm.LIZIZ && jCurrentTimeMillis <= C19327810cj.LIZ) {
                if (!zAreEqual || C19328210cn.LIZ) {
                    String str = C19327910ck.LIZJ;
                    C19327910ck c19327910ckLIZ = C19328010cl.LIZ();
                    int i = c19327910ckLIZ.LIZ.getInt("dialog_close_without_action_in_times", 0) + 1;
                    c19327910ckLIZ.LIZ.storeInt("dialog_close_without_action_in_times", i);
                    if (i >= C19327810cj.LIZIZ) {
                        Keva keva = c19327910ckLIZ.LIZ;
                        Calendar calendar = Calendar.getInstance();
                        calendar.setTimeInMillis(System.currentTimeMillis());
                        calendar.add(6, C19327810cj.LIZJ);
                        keva.storeLong("dialog_close_without_action_in_times_maximum_timestamp", calendar.getTimeInMillis());
                        c19327910ckLIZ.LIZ.storeInt("dialog_close_without_action_in_times", 0);
                    }
                    C1302540jtJ.LIZ("增加退场计数");
                }
            } else {
                C1302540jtJ.LIZ("清空退场计数");
                int i2 = C19327810cj.LIZ;
                String str2 = C19327910ck.LIZJ;
                C19328010cl.LIZ().LIZ.storeInt("dialog_close_without_action_in_times", 0);
            }
        }
        mobDialogState("close");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    public final void setParam(InterfaceC1145690foK interfaceC1145690foK) {
        this.dismissListener = interfaceC1145690foK;
    }

    public final void interactActionPreventExit(int i) {
        this.mActionManager.LIZIZ = true;
        C1302540jtJ.LIZ("进入个人页、关注、移除");
    }

    @Override // com.ss.android.ugc.aweme.common.ui.BaseDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mPerformanceMonitor.LJIIIZ(new C784800Ujj(this.mUniqueKey, "rec_dialog_debug"));
        isShowing = true;
        setStyle(1, R.style.__res_0x7f120738);
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setCancelable(true);
        dialogOnCreateDialog.setCanceledOnTouchOutside(true);
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 67108864);
            window.setAttributes(attributes);
        }
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.10ci
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.a.mobDialogState("impression");
                int i = C19327810cj.LIZ;
                String str = C19327910ck.LIZJ;
                C19328010cl.LIZ().LIZ.storeLong("dialog_last_shown_timestamp", System.currentTimeMillis());
                C19328110cm c19328110cm = this.a.mActionManager;
                if (!c19328110cm.LIZJ) {
                    c19328110cm.LIZJ = true;
                    c19328110cm.LIZ = 0L;
                    c19328110cm.LIZLLL = System.currentTimeMillis();
                }
            }
        });
        return dialogOnCreateDialog;
    }

    public final void mobDialogState(String str) {
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", getMEnterFrom());
        eventMapBuilder.appendParam("event_type", str);
        if (Intrinsics.areEqual(str, "close")) {
            eventMapBuilder.appendParam("duration", this.mActionManager.LIZ);
            eventMapBuilder.appendParam("previous_page", getMPreviousPage());
            eventMapBuilder.appendParam("event_type", this.closeType);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("recommendation_notify", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.recuserdialog.RecommendUserDialogFragment", "com.ss.android.ugc.aweme.recuserdialog.RecommendUserDialogFragment", "mobDialogState", "(Ljava/lang/String;)V", "0");
    }

    private final void checkSize(View view) {
        Boolean boolValueOf;
        int iDp2px;
        int fullScreenHeight = ScreenUtils.getFullScreenHeight(getContext());
        int screenWidth = UIUtils.getScreenWidth(getContext());
        RangesKt___RangesKt.coerceIn((int) (fullScreenHeight * 0.64f), UnitUtils.dp2px(400.0d), UnitUtils.dp2px(600.0d));
        RangesKt___RangesKt.coerceIn((int) (screenWidth * 0.82f), UnitUtils.dp2px(272.0d), UnitUtils.dp2px(350.0d));
        Integer numValueOf = Integer.valueOf(getRecUserListModule().LJIIL());
        RecommendList initialData = getInitialData();
        if (initialData != null) {
            boolValueOf = Boolean.valueOf(initialData.hasMore());
        } else {
            boolValueOf = null;
        }
        Pair pair = new Pair(numValueOf, Boolean.valueOf(C0G0D.LIZLLL(boolValueOf)));
        int iIntValue = ((Number) pair.getFirst()).intValue();
        if (!((Boolean) pair.getSecond()).booleanValue() && iIntValue <= 4) {
            iDp2px = UnitUtils.dp2px(126.0d) + (UnitUtils.dp2px(86.0d) * iIntValue);
        } else {
            iDp2px = UnitUtils.dp2px(541.0d);
        }
        int iDp2px2 = UnitUtils.dp2px(337.0d);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lal);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams().width = iDp2px2;
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams().height = iDp2px;
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.requestLayout();
    }

    public final void initView(View view) {
        checkSize(view);
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rou);
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new WrapLinearLayoutManager(recyclerView.getContext()));
            recyclerView.setAdapter(getRecUserListModule().adapter());
            RecyclerView.ItemAnimator itemAnimator = recyclerView.getItemAnimator();
            if (itemAnimator != null) {
                itemAnimator.setAddDuration(C19363210iR.LIZIZ.LJIIJ());
            }
            RecyclerView.ItemAnimator itemAnimator2 = recyclerView.getItemAnimator();
            if (itemAnimator2 != null) {
                itemAnimator2.setRemoveDuration(C19363210iR.LIZIZ.LJIIJ());
            }
            recyclerView.addOnScrollListener(new ASListenerS26S0100000_38(this, 15));
            FpsMonitorFactory.Companion.create(getMEnterFrom()).startRecyclerView(recyclerView);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l4__res_0x7f0a51bf);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ALambdaS922S0100000_38(this, 848));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.close);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS40S0100000_2(this, 3627));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lal);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new View.OnClickListener() { // from class: X.04hq
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, ViewOnClickListenerC1211504hq.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1211504hq viewOnClickListenerC1211504hq, View view2) {
                    String simpleName;
                    viewOnClickListenerC1211504hq.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1211504hq.toString());
                            sb.append(',');
                            if (view2 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rec22.RecommendUserDialogFragment$initView$4", "com_ss_android_ugc_aweme_recuserdialog_RecommendUserDialogFragment$initView$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.oa7);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, new View.OnClickListener() { // from class: X.04hr
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, ViewOnClickListenerC1211604hr.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1211604hr viewOnClickListenerC1211604hr, View view2) {
                    String simpleName;
                    viewOnClickListenerC1211604hr.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1211604hr.toString());
                            sb.append(',');
                            if (view2 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rec22.RecommendUserDialogFragment$initView$5", "com_ss_android_ugc_aweme_recuserdialog_RecommendUserDialogFragment$initView$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.common.ui.BaseDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.mPerformanceMonitor.LJIIL(this.mUniqueKey, "onViewCreated", new ALambdaS563S0200000_38(this, view, 110));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return (View) this.mPerformanceMonitor.LJIIL(this.mUniqueKey, "onCreateView", new ALambdaS529S0200000_4(inflater, viewGroup, 92));
    }

    @JvmStatic
    public static final DialogFragment show(FragmentManager fragmentManager, RecommendList data, String str, String str2, int i, InterfaceC1145690foK interfaceC1145690foK, String uniqueKey) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        RecommendUserDialogFragment recommendUserDialogFragmentLIZIZ = C19327610ch.LIZIZ(fragmentManager, data, str, str2, i, uniqueKey);
        Intrinsics.checkNotNull(recommendUserDialogFragmentLIZIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.recuserdialog.RecommendUserDialogFragment");
        recommendUserDialogFragmentLIZIZ.setParam(interfaceC1145690foK);
        return recommendUserDialogFragmentLIZIZ;
    }
}
