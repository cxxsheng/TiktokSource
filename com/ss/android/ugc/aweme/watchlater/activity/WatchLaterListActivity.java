package com.ss.android.ugc.aweme.watchlater.activity;

import X.C0XNL;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1367305Gq;
import X.C1498705n4;
import X.C1499105n8;
import X.C1500005nH;
import X.C1501105nS;
import X.C1987907jm;
import X.C564870Lys;
import X.C565040Lz9;
import X.C565170LzM;
import X.InterfaceC675100QTh;
import X.RunnableC564970Lz2;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.infopanel.DuxInfoPanelView;
import com.bytedance.dux.infopanel.action.DuxInfoPanelSingleBtnActionView;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.widget.DuxCheckBox;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.DownLoadUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.DeviceInfo;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import com.ss.android.ugc.aweme.watchlater.experiment.WatchLaterPageOptExperiment;
import com.ss.android.ugc.aweme.watchlater.fragment.WatchLaterListFragment;
import com.ss.android.ugc.aweme.watchlater.network.model.request.FilterType;
import com.ss.android.ugc.aweme.watchlater.utils.WatchLaterDiversionUtils;
import com.ss.android.ugc.aweme.watchlater.utils.WatchLaterKeva;
import com.ss.android.ugc.aweme.watchlater.vm.dataflow.WatchLaterDataFlow;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import defpackage.v2;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.AFLambdaS415S0000000_2;
import kotlin.jvm.internal.ALambdaS277S0300000_2;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS939S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes23.dex */
public final class WatchLaterListActivity extends AmeSSActivity {
    public static List<? extends Aweme> C;
    public boolean A;
    public long a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 462));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 478));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 714));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 464));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 474));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 476));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f13696m = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 481));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 471));
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 465));
    public final Lazy p = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 466));
    public final Lazy q = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 482));
    public final Lazy r = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 468));
    public final Lazy s = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 469));

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f13697t = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 467));
    public final Lazy u = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 463));
    public final Lazy v = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 472));
    public final Lazy w = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 473));
    public final Lazy x = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 470));
    public final Lazy y = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 479));
    public final Lazy z = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 480));
    public final Lazy B = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(189));

    public final C1499105n8 a4() {
        return (C1499105n8) this.g.getValue();
    }

    public final DuxCheckBox c4() {
        return (DuxCheckBox) this.f13697t.getValue();
    }

    public final DuxButton d4() {
        return (DuxButton) this.n.getValue();
    }

    public final AppCompatImageView h4() {
        return (AppCompatImageView) this.k.getValue();
    }

    public final WatchLaterListFragment j4() {
        return (WatchLaterListFragment) this.B.getValue();
    }

    public final DuxButton k4() {
        return (DuxButton) this.l.getValue();
    }

    public final C564870Lys l4() {
        return (C564870Lys) this.i.getValue();
    }

    public final DuxButton n4() {
        return (DuxButton) this.q.getValue();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, kotlin.Unit] */
    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            Y3(new ALambdaS833S0100000_2(this, 477));
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
        if (WatchLaterDiversionUtils.LIZ) {
            WatchLaterDiversionUtils.LIZIZ().storeInt("watch_later_diversion_show_cnt", WatchLaterDiversionUtils.LIZIZ().getInt("watch_later_diversion_show_cnt", 0) + 1);
        }
        C = null;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.wat1.act.WatchLaterListActivity", "com_ss_android_ugc_aweme_watchlater_activity_WatchLaterListActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.wat1.act.WatchLaterListActivity", "com_ss_android_ugc_aweme_watchlater_activity_WatchLaterListActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void Z3() {
        Boolean value = a4().c.getValue();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(value, bool) || j4().VV() <= 0) {
            return;
        }
        if (Intrinsics.areEqual(a4().g.getValue(), bool)) {
            DuxButton duxButtonD4 = d4();
            Intrinsics.checkNotNullExpressionValue(duxButtonD4, "<get-deleteWatchDoneBtn>(...)");
            ViewExtensionsKt.makeGone(duxButtonD4);
        } else {
            DuxButton duxButtonD42 = d4();
            Intrinsics.checkNotNullExpressionValue(duxButtonD42, "<get-deleteWatchDoneBtn>(...)");
            ViewExtensionsKt.LJIIIIZZ(duxButtonD42);
        }
    }

    public final void o4() {
        int i;
        Integer numValueOf;
        List<Aweme> listBl1;
        if (this.A) {
            return;
        }
        this.A = true;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "watch_later_list");
        WatchLaterDataFlow watchLaterDataFlow = j4().getWatchLaterDataFlow();
        if (watchLaterDataFlow != null) {
            i = watchLaterDataFlow.y;
        } else {
            i = 0;
        }
        eventMapBuilderNewBuilder.appendParam("item_num", i);
        String str = this.c;
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("from_group_id", str);
        eventMapBuilderNewBuilder.appendParamIfNotNull("previous_page", this.d);
        eventMapBuilderNewBuilder.appendParam("ancestor_enter_method", this.b);
        if (WatchLaterPageOptExperiment.LIZIZ) {
            eventMapBuilderNewBuilder.appendParam("is_already", 0);
            WatchLaterDataFlow watchLaterDataFlow2 = l4().a;
            if (watchLaterDataFlow2 != null && (listBl1 = watchLaterDataFlow2.bl1()) != null) {
                numValueOf = Integer.valueOf(listBl1.size());
            } else {
                numValueOf = null;
            }
            eventMapBuilderNewBuilder.appendParam("single_item_num", numValueOf);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_watch_later_list", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.watchlater.activity.WatchLaterListActivity", "com.ss.android.ugc.aweme.watchlater.activity.WatchLaterListActivity", "logShow", "()V", "0");
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.a;
        if (jElapsedRealtime >= 0) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "watch_later_list");
            eventMapBuilderNewBuilder.appendParam("duration", jElapsedRealtime);
            eventMapBuilderNewBuilder.appendParam("previous_page", this.d);
            eventMapBuilderNewBuilder.appendParam("ancestor_enter_method", this.b);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("stay_time", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.watchlater.activity.WatchLaterListActivity", "com.ss.android.ugc.aweme.watchlater.activity.WatchLaterListActivity", "onPause", "()V", "0");
        }
        if (isFinishing() && C1987907jm.LIZ) {
            EventBusWrapper.post(new C565170LzM(null, true, false, false, false, false, 0, 125));
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        this.a = SystemClock.elapsedRealtime();
        WatchLaterListFragment watchLaterListFragmentJ4 = j4();
        String str = this.f;
        watchLaterListFragmentJ4.getClass();
        if (str != null) {
            watchLaterListFragmentJ4.e = new RunnableC564970Lz2(watchLaterListFragmentJ4, str);
        }
        boolean z = WatchLaterDiversionUtils.LIZ;
        getIntent();
        j4();
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        if (a4().l) {
            a4().l = false;
            this.A = false;
            this.d = "watch_later_play";
            o4();
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.base.AmeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        boolean z = WatchLaterDiversionUtils.LIZ;
        l4();
        C1499105n8 activityVM = a4();
        Intrinsics.checkNotNullParameter(activityVM, "activityVM");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    /* JADX WARN: Type inference failed for: r2v8, types: [T, androidx.fragment.app.DialogFragment, com.bytedance.dux.panel.DuxBasicPanel] */
    public final void Y3(final Function0<Unit> function0) {
        AppContextManager.INSTANCE.getApplicationContext();
        if (j4().VV() > 0 && !WatchLaterKeva.LIZ().contains("watch_later_show_guide")) {
            WatchLaterKeva.LIZ().storeInt("watch_later_show_guide", 1);
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            int screenWidth = (int) (UIUtils.getScreenWidth(this) * 0.49866667f);
            DuxInfoPanelView duxInfoPanelView = new DuxInfoPanelView(this, 0);
            ImageView topBannerView = duxInfoPanelView.getTopBannerView();
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load("https://lf3-static.bytednsdoc.com/obj/eden-cn/ljupyweh7nulopgnuhd/watch_later_guide_bg.png");
            lightenImageRequestBuilderLoad.intoImageView(topBannerView);
            lightenImageRequestBuilderLoad.display();
            ViewGroup.LayoutParams layoutParams = topBannerView.getLayoutParams();
            layoutParams.height = screenWidth;
            layoutParams.width = -1;
            Context context = duxInfoPanelView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            DuxInfoPanelSingleBtnActionView duxInfoPanelSingleBtnActionView = new DuxInfoPanelSingleBtnActionView(context, DuxInfoPanelSingleBtnActionView.Style.PRIMARY);
            duxInfoPanelSingleBtnActionView.setBtnText("我知道了");
            duxInfoPanelSingleBtnActionView.setBtnOnClickListener(new ACListenerS40S0100000_2(objectRef, 4385));
            duxInfoPanelView.setBottomActionView(duxInfoPanelSingleBtnActionView, true);
            duxInfoPanelView.setTitle("已将「稍后再看」添加到 「我-常用功能」");
            duxInfoPanelView.setDesc("后续可在「编辑资料-编辑服务」中移除");
            BasicPanelDefaultHeader basicPanelDefaultHeader = new BasicPanelDefaultHeader(this, null, null, false, false, 30, null);
            basicPanelDefaultHeader.setOnCloseClickListener(new ACListenerS40S0100000_2(objectRef, 4386));
            basicPanelDefaultHeader.setForceSupportSwipeToClose(false);
            DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
            builder.maxPanelHeight(screenWidth + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, BuildConfig.VERSION_CODE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            builder.content(duxInfoPanelView);
            builder.allowHeaderFloating(true);
            builder.header(basicPanelDefaultHeader);
            DialogInterface.OnDismissListener onDismissListener = new DialogInterface.OnDismissListener() { // from class: X.05eG
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    if (!this.a.getSupportFragmentManager().isDestroyed()) {
                        function0.invoke();
                    }
                }
            };
            builder.getClass();
            builder.LJIIJJI = onDismissListener;
            builder.onCancelListener(new DialogInterface.OnCancelListener() { // from class: X.05eH
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    if (!this.a.getSupportFragmentManager().isDestroyed()) {
                        function0.invoke();
                    }
                }
            });
            ACListenerS40S0100000_2 aCListenerS40S0100000_2 = new ACListenerS40S0100000_2(objectRef, 4384);
            builder.getClass();
            builder.LJJIIZ = aCListenerS40S0100000_2;
            ?? Build = builder.build();
            objectRef.element = Build;
            Build.show(getSupportFragmentManager(), "watch_later_guide_dialog");
            return;
        }
        if (getSupportFragmentManager().isDestroyed()) {
            return;
        }
        function0.invoke();
    }

    /* JADX WARN: Type inference failed for: r0v73, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String stringExtra;
        Bundle bundle2;
        int value;
        String name = WatchLaterListActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        if (l4().a == null) {
            int longExtra = (int) getIntent().getLongExtra("total_list_num", -1L);
            if (WatchLaterPageOptExperiment.LIZIZ) {
                value = FilterType.ITEM_UN_FINISH.getValue();
            } else {
                value = FilterType.ITEM_DURATION.getValue();
            }
            C564870Lys c564870LysL4 = l4();
            WatchLaterDataFlow watchLaterDataFlowLIZ = C565040Lz9.LIZ(this, C, value, 0, 20);
            if (watchLaterDataFlowLIZ != null) {
                if (longExtra > 0) {
                    watchLaterDataFlowLIZ.y = longExtra;
                    l4().b.setValue(Integer.valueOf(longExtra));
                }
            } else {
                watchLaterDataFlowLIZ = null;
            }
            c564870LysL4.a = watchLaterDataFlowLIZ;
        }
        String stringExtra2 = getIntent().getStringExtra("enter_method");
        this.b = stringExtra2;
        if (!Intrinsics.areEqual(stringExtra2, "personal_function") && !Intrinsics.areEqual(this.b, "personal_sidebar") && !Intrinsics.areEqual(this.b, "personal_center")) {
            stringExtra = getIntent().getStringExtra("previous_page");
        } else {
            stringExtra = "personal_homepage";
        }
        this.d = stringExtra;
        this.e = getIntent().getStringExtra("origin_page");
        this.c = getIntent().getStringExtra("from_group_id");
        this.f = getIntent().getStringExtra("aid");
        this.A = false;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d44e9);
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarColor(R.color.BGPrimary);
        immersionBarWith.autoStatusBarDarkModeEnable(true);
        immersionBarWith.init();
        DuxImageView duxImageView = (DuxImageView) this.j.getValue();
        Intrinsics.checkNotNullExpressionValue(duxImageView, "<get-backBtn>(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS16S0200000_2(duxImageView, this, 1191));
        boolean z = WatchLaterPageOptExperiment.LIZIZ;
        if (z) {
            k4().setText("全部清除");
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(k4(), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.watchlater.activity.WatchLaterListActivity$initTitleBar$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, WatchLaterListActivity$initTitleBar$2.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(WatchLaterListActivity$initTitleBar$2 watchLaterListActivity$initTitleBar$2, View view) {
                Boolean boolValueOf;
                String simpleName;
                watchLaterListActivity$initTitleBar$2.getClass();
                if (WatchLaterPageOptExperiment.LIZIZ) {
                    DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(watchLaterListActivity$initTitleBar$2.a);
                    duxAlertDialogBuilder.message("确认将全部视频从“稍后再看”移除？");
                    duxAlertDialogBuilder.negativeButton("取消", AFLambdaS415S0000000_2.get$arr$(49));
                    duxAlertDialogBuilder.positiveButton("确认", new ALambdaS939S0100000_2(watchLaterListActivity$initTitleBar$2.a, 85));
                    duxAlertDialogBuilder.show();
                } else if (watchLaterListActivity$initTitleBar$2.a.j4().VV() > 0) {
                    watchLaterListActivity$initTitleBar$2.a.a4().b.setValue(Boolean.FALSE);
                    NextLiveData<Boolean> nextLiveData = watchLaterListActivity$initTitleBar$2.a.a4().c;
                    if (watchLaterListActivity$initTitleBar$2.a.a4().c.getValue() != null) {
                        boolValueOf = Boolean.valueOf(!r0.booleanValue());
                    } else {
                        boolValueOf = Boolean.TRUE;
                    }
                    nextLiveData.setValue(boolValueOf);
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(watchLaterListActivity$initTitleBar$2.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.wat1.act.WatchLaterListActivity$initTitleBar$2", "com_ss_android_ugc_aweme_watchlater_activity_WatchLaterListActivity$initTitleBar$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        DuxButton duxButtonD4 = d4();
        Intrinsics.checkNotNullExpressionValue(duxButtonD4, "<get-deleteWatchDoneBtn>(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButtonD4, new ACListenerS16S0200000_2(duxButtonD4, this, 1190));
        Intent intent = getIntent();
        if (intent == null || (bundle2 = intent.getExtras()) == null) {
            bundle2 = new Bundle();
        }
        FragmentBundleDataDelegateKt.put(bundle2, "enter_from", "watch_later_list");
        FragmentBundleDataDelegateKt.put(bundle2, "previous_page", this.d);
        if (getSupportFragmentManager().findFragmentById(R.id.lwo) == null) {
            WatchLaterListFragment watchLaterListFragmentJ4 = j4();
            watchLaterListFragmentJ4.setArguments(bundle2);
            FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.replace(R.id.lwo, watchLaterListFragmentJ4);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        if (z) {
            ((View) this.o.getValue()).setVisibility(8);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c4(), new ACListenerS40S0100000_2(this, 4380));
            c4().setOnCheckedChangeListener(new InterfaceC675100QTh() { // from class: X.05gH
                @Override // X.InterfaceC675100QTh
                public final void LIZ(DuxCheckBox buttonView, boolean z2) {
                    Intrinsics.checkNotNullParameter(buttonView, "buttonView");
                    if (z2) {
                        ((View) this.LIZ.r.getValue()).setContentDescription(this.LIZ.getString(R.string.__res_0x7f11b858));
                    } else {
                        ((View) this.LIZ.r.getValue()).setContentDescription(this.LIZ.getString(R.string.__res_0x7f11b857));
                    }
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.p.getValue(), new ACListenerS40S0100000_2(this, 4381));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.s.getValue(), new ACListenerS40S0100000_2(this, 4382));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(n4(), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.watchlater.activity.WatchLaterListActivity$initBottomBar$5
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, WatchLaterListActivity$initBottomBar$5.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(WatchLaterListActivity$initBottomBar$5 watchLaterListActivity$initBottomBar$5, View view) {
                    String simpleName;
                    String str;
                    watchLaterListActivity$initBottomBar$5.getClass();
                    if (!NoDoubleClickUtils.isDoubleClick(view)) {
                        if (watchLaterListActivity$initBottomBar$5.a.c4().isChecked()) {
                            str = "确认将全部视频从“稍后再看”移除";
                        } else {
                            str = "确认将选中视频从“稍后再看”移除";
                        }
                        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(watchLaterListActivity$initBottomBar$5.a);
                        duxAlertDialogBuilder.message(str);
                        duxAlertDialogBuilder.negativeButton("取消", AFLambdaS415S0000000_2.get$arr$(47));
                        duxAlertDialogBuilder.positiveButton("确认", new ALambdaS939S0100000_2(watchLaterListActivity$initBottomBar$5.a, 83));
                        duxAlertDialogBuilder.show();
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(watchLaterListActivity$initBottomBar$5.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.wat1.act.WatchLaterListActivity$initBottomBar$5", "com_ss_android_ugc_aweme_watchlater_activity_WatchLaterListActivity$initBottomBar$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            if (C1987907jm.LIZ) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.u.getValue(), new ACListenerS40S0100000_2(this, 4383));
            }
        }
        if (C1498705n4.LIZ) {
            View view = (View) this.w.getValue();
            if (view != null) {
                ViewExtensionsKt.makeGone(view);
            }
            DuxButton duxButton = (DuxButton) this.y.getValue();
            if (duxButton != null) {
                duxButton.setEnabled(false);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(h4(), new ACListenerS40S0100000_2(this, 4378));
            View view2 = (View) this.x.getValue();
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS40S0100000_2(this, 4379));
            }
            View view3 = (View) this.y.getValue();
            if (view3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.watchlater.activity.WatchLaterListActivity$initActiveDownloadView$3
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view4) {
                        ViewEventTracker.onViewClick(view4);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view4);
                        } else {
                            OperateMonitor.onClick(view4, WatchLaterListActivity$initActiveDownloadView$3.class.getName());
                            LIZ(this, view4);
                        }
                    }

                    public static void LIZ(WatchLaterListActivity$initActiveDownloadView$3 watchLaterListActivity$initActiveDownloadView$3, View view4) {
                        String simpleName;
                        watchLaterListActivity$initActiveDownloadView$3.getClass();
                        if (!NoDoubleClickUtils.isDoubleClick(view4)) {
                            HashMap<Aweme, Boolean> map = watchLaterListActivity$initActiveDownloadView$3.a.a4().k;
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            for (Map.Entry<Aweme, Boolean> entry : map.entrySet()) {
                                if (entry.getValue().booleanValue()) {
                                    linkedHashMap.put(entry.getKey(), entry.getValue());
                                }
                            }
                            List<? extends Aweme> list = CollectionsKt___CollectionsKt.toList(linkedHashMap.keySet());
                            DownLoadUtils downLoadUtils = DownLoadUtils.LIZ;
                            Context context = view4.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            downLoadUtils.LIZIZ(context, list, new ALambdaS277S0300000_2(watchLaterListActivity$initActiveDownloadView$3.a, (WatchLaterListActivity) list, (List<? extends Aweme>) view4, (View) 8));
                        }
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(watchLaterListActivity$initActiveDownloadView$3.toString());
                                sb.append(',');
                                if (view4 == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view4.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.wat1.act.WatchLaterListActivity$initActiveDownloadView$3", "com_ss_android_ugc_aweme_watchlater_activity_WatchLaterListActivity$initActiveDownloadView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
            a4().f.observe(this, new C1367305Gq(new ALambdaS886S0100000_2(this, 416)));
            TextView textView = (TextView) this.z.getValue();
            if (textView != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("预计离线视频占 0MB，剩余");
                sb.append(C1500005nH.LIZ(DeviceInfo.getAvailableInternalStorageSize()));
                sb.append(" 空间");
                textView.setText(StringBuilderCache.release(sb));
            }
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            boolean z2 = WatchLaterDiversionUtils.LIZ;
            C1499105n8 c1499105n8A4 = a4();
            View view4 = (View) this.v.getValue();
            Intrinsics.checkNotNullExpressionValue(view4, "<get-diversionInfoView>(...)");
            WatchLaterDiversionUtils.LIZJ(c1499105n8A4, view4);
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        a4().c.setValue(Boolean.FALSE);
        a4().c.observe(this, new C1367305Gq(new ALambdaS886S0100000_2(this, 420)), true);
        a4().f.observe(this, new C1367305Gq(new ALambdaS886S0100000_2(this, 421)));
        a4().d.observe(this, new C1367305Gq(new ALambdaS886S0100000_2(this, 422)));
        a4().g.observe(this, new C1367305Gq(new ALambdaS886S0100000_2(this, 423)));
        if (C1987907jm.LIZ) {
            a4().o.observe(this, new C1367305Gq(new ALambdaS886S0100000_2(this, 424)));
        }
        C1501105nS.LIZ((View) this.j.getValue(), 24, 24, 1.15f, 1.3f);
        C1501105nS.LIZJ(k4(), 15.0f, 0.0f, 6);
        C1501105nS.LIZJ((TextView) this.f13696m.getValue(), 17.0f, 0.0f, 6);
        C1501105nS.LIZJ(d4(), 13.0f, 0.0f, 6);
        C1501105nS.LIZJ(n4(), 13.0f, 0.0f, 6);
        C1501105nS.LIZJ((TextView) this.p.getValue(), 13.0f, 0.0f, 6);
        C1501105nS.LIZ(c4(), 20, 20, 1.15f, 1.3f);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), WatchLaterListActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
