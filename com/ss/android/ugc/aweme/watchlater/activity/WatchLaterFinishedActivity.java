package com.ss.android.ugc.aweme.watchlater.activity;

import X.C0XNL;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1318104z2;
import X.C1498705n4;
import X.C1499105n8;
import X.C1500005nH;
import X.C564870Lys;
import X.C565040Lz9;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.DownLoadUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.DeviceInfo;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import com.ss.android.ugc.aweme.watchlater.experiment.WatchLaterPageOptExperiment;
import com.ss.android.ugc.aweme.watchlater.fragment.BasePanelFragment;
import com.ss.android.ugc.aweme.watchlater.network.model.request.FilterType;
import com.ss.android.ugc.aweme.watchlater.vm.dataflow.WatchLaterDataFlow;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.AFLambdaS415S0000000_2;
import kotlin.jvm.internal.ALambdaS277S0300000_2;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS939S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class WatchLaterFinishedActivity extends AmeSSActivity {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 454));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 713));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(410));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 455));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 458));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 459));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 457));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 456));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 460));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 461));
    public boolean k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public String f13695m;
    public String n;

    public final C1499105n8 X3() {
        return (C1499105n8) this.a.getValue();
    }

    public final AppCompatImageView Y3() {
        return (AppCompatImageView) this.e.getValue();
    }

    public final DuxButton Z3() {
        return (DuxButton) this.f.getValue();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        if (X3().l) {
            X3().l = false;
            this.k = false;
            this.n = "watch_later_play";
            a4();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.wat1.act.WatchLaterFinishedActivity", "com_ss_android_ugc_aweme_watchlater_activity_WatchLaterFinishedActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.wat1.act.WatchLaterFinishedActivity", "com_ss_android_ugc_aweme_watchlater_activity_WatchLaterFinishedActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void a4() {
        int i;
        Integer numValueOf;
        List<Aweme> listBl1;
        if (this.k) {
            return;
        }
        this.k = true;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "watch_later_list");
        WatchLaterDataFlow watchLaterDataFlow = ((BasePanelFragment) this.c.getValue()).getWatchLaterDataFlow();
        if (watchLaterDataFlow != null) {
            i = watchLaterDataFlow.y;
        } else {
            i = 0;
        }
        eventMapBuilderNewBuilder.appendParam("item_num", i);
        String str = this.f13695m;
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("from_group_id", str);
        eventMapBuilderNewBuilder.appendParamIfNotNull("previous_page", this.n);
        String stringExtra = this.l;
        if (stringExtra == null) {
            stringExtra = getIntent().getStringExtra("ancestor_enter_method");
        }
        eventMapBuilderNewBuilder.appendParam("ancestor_enter_method", stringExtra);
        if (WatchLaterPageOptExperiment.LIZIZ) {
            eventMapBuilderNewBuilder.appendParam("is_already", 1);
            WatchLaterDataFlow watchLaterDataFlow2 = ((C564870Lys) this.b.getValue()).a;
            if (watchLaterDataFlow2 != null && (listBl1 = watchLaterDataFlow2.bl1()) != null) {
                numValueOf = Integer.valueOf(listBl1.size());
            } else {
                numValueOf = null;
            }
            eventMapBuilderNewBuilder.appendParam("single_item_num", numValueOf);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_watch_later_list", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.watchlater.activity.WatchLaterFinishedActivity", "com.ss.android.ugc.aweme.watchlater.activity.WatchLaterFinishedActivity", "logShow", "()V", "0");
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String stringExtra;
        Bundle bundle2;
        String name = WatchLaterFinishedActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        if (((C564870Lys) this.b.getValue()).a == null) {
            ((C564870Lys) this.b.getValue()).a = C565040Lz9.LIZ(this, null, FilterType.ITEM_FINISH.getValue(), 1, 4);
        }
        String stringExtra2 = getIntent().getStringExtra("enter_method");
        this.l = stringExtra2;
        if (!Intrinsics.areEqual(stringExtra2, "personal_function") && !Intrinsics.areEqual(this.l, "personal_sidebar") && !Intrinsics.areEqual(this.l, "personal_center")) {
            stringExtra = getIntent().getStringExtra("previous_page");
        } else {
            stringExtra = "personal_homepage";
        }
        this.n = stringExtra;
        getIntent().getStringExtra("origin_page");
        this.f13695m = getIntent().getStringExtra("from_group_id");
        getIntent().getStringExtra("aid");
        this.k = false;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d44e7);
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarColor(R.color.BGPrimary);
        immersionBarWith.autoStatusBarDarkModeEnable(true);
        immersionBarWith.init();
        DuxImageView duxImageView = (DuxImageView) this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(duxImageView, "<get-backBtn>(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS16S0200000_2(duxImageView, this, 1189));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(Z3(), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.watchlater.activity.WatchLaterFinishedActivity$initTitleBar$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, WatchLaterFinishedActivity$initTitleBar$2.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(WatchLaterFinishedActivity$initTitleBar$2 watchLaterFinishedActivity$initTitleBar$2, View view) {
                String simpleName;
                watchLaterFinishedActivity$initTitleBar$2.getClass();
                DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(watchLaterFinishedActivity$initTitleBar$2.a);
                duxAlertDialogBuilder.message("确认将清除所有已看完视频？");
                duxAlertDialogBuilder.negativeButton("取消", AFLambdaS415S0000000_2.get$arr$(46));
                duxAlertDialogBuilder.positiveButton("确认", new ALambdaS939S0100000_2(watchLaterFinishedActivity$initTitleBar$2.a, 82));
                duxAlertDialogBuilder.show();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(watchLaterFinishedActivity$initTitleBar$2.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.wat1.act.WatchLaterFinishedActivity$initTitleBar$2", "com_ss_android_ugc_aweme_watchlater_activity_WatchLaterFinishedActivity$initTitleBar$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        if (C1498705n4.LIZ) {
            AppCompatImageView appCompatImageViewY3 = Y3();
            Intrinsics.checkNotNullExpressionValue(appCompatImageViewY3, "<get-downloadVideoBtn>(...)");
            ViewExtensionsKt.LJIIIIZZ(appCompatImageViewY3);
            View view = (View) this.g.getValue();
            if (view != null) {
                ViewExtensionsKt.makeGone(view);
            }
            DuxButton duxButton = (DuxButton) this.i.getValue();
            if (duxButton != null) {
                duxButton.setEnabled(false);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(Y3(), new ACListenerS40S0100000_2(this, 4376));
            View view2 = (View) this.h.getValue();
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS40S0100000_2(this, 4377));
            }
            View view3 = (View) this.i.getValue();
            if (view3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.watchlater.activity.WatchLaterFinishedActivity$initActiveDownloadView$3
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view4) {
                        ViewEventTracker.onViewClick(view4);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view4);
                        } else {
                            OperateMonitor.onClick(view4, WatchLaterFinishedActivity$initActiveDownloadView$3.class.getName());
                            LIZ(this, view4);
                        }
                    }

                    public static void LIZ(WatchLaterFinishedActivity$initActiveDownloadView$3 watchLaterFinishedActivity$initActiveDownloadView$3, View view4) {
                        String simpleName;
                        watchLaterFinishedActivity$initActiveDownloadView$3.getClass();
                        if (!NoDoubleClickUtils.isDoubleClick(view4)) {
                            HashMap<Aweme, Boolean> map = watchLaterFinishedActivity$initActiveDownloadView$3.a.X3().k;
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
                            downLoadUtils.LIZIZ(context, list, new ALambdaS277S0300000_2(watchLaterFinishedActivity$initActiveDownloadView$3.a, (WatchLaterFinishedActivity) list, (List<? extends Aweme>) view4, (View) 7));
                        }
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(watchLaterFinishedActivity$initActiveDownloadView$3.toString());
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
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.wat1.act.WatchLaterFinishedActivity$initActiveDownloadView$3", "com_ss_android_ugc_aweme_watchlater_activity_WatchLaterFinishedActivity$initActiveDownloadView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
            X3().f.observe(this, new C1318104z2(new ALambdaS886S0100000_2(this, 413)));
            TextView textView = (TextView) this.j.getValue();
            if (textView != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("预计离线视频占 0MB，剩余");
                sb.append(C1500005nH.LIZ(DeviceInfo.getAvailableInternalStorageSize()));
                sb.append(" 空间");
                textView.setText(StringBuilderCache.release(sb));
            }
        }
        Intent intent = getIntent();
        if (intent == null || (bundle2 = intent.getExtras()) == null) {
            bundle2 = new Bundle();
        }
        FragmentBundleDataDelegateKt.put(bundle2, "enter_from", "watch_later_finished_list");
        FragmentBundleDataDelegateKt.put(bundle2, "previous_page", this.n);
        if (getSupportFragmentManager().findFragmentById(R.id.lwo) == null) {
            Fragment fragment = (Fragment) this.c.getValue();
            fragment.setArguments(bundle2);
            FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.replace(R.id.lwo, fragment);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        X3().c.setValue(Boolean.FALSE);
        X3().c.observe(this, new C1318104z2(AFLambdaS354S0000000_2.get$arr$(181)), true);
        X3().g.observe(this, new C1318104z2(new ALambdaS886S0100000_2(this, 414)));
        C1499105n8 c1499105n8X3 = X3();
        String stringExtra3 = getIntent().getStringExtra("ancestor_enter_method");
        if (stringExtra3 == null) {
            stringExtra3 = "";
        }
        c1499105n8X3.getClass();
        c1499105n8X3.r = stringExtra3;
        X3().d.observe(this, new C1318104z2(new ALambdaS886S0100000_2(this, 415)));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), WatchLaterFinishedActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
