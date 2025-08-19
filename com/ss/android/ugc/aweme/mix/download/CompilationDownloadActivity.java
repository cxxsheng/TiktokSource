package com.ss.android.ugc.aweme.mix.download;

import O.O;
import X.C0JXY;
import X.C0XNL;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1312204y5;
import X.C1500005nH;
import X.C1509205ol;
import X.C1699210uD6;
import X.C1699430uDS;
import X.C1699440uDT;
import X.C1699650uDo;
import X.C1699660uDp;
import X.C1699670uDq;
import X.C1699700uDt;
import X.InterfaceC1699710uDu;
import Y.ACListenerS40S0100000_2;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.widget.DuxCheckBox;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.DownLoadUtils;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.manager.OfflineActiveDownloadManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.mix.api.CompilationFlow;
import com.ss.android.ugc.aweme.mix.dialog.SCENE;
import com.ss.android.ugc.aweme.mix.dialog.UIMode;
import com.ss.android.ugc.aweme.mix.refactor.dialog.CompilationListFragment;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.DeviceInfo;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.io.Serializable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.ALambdaS527S0200000_2;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class CompilationDownloadActivity extends AmeSSActivity implements InterfaceC1699710uDu, C0JXY {
    public MixStruct g;
    public long k;

    /* renamed from: m, reason: collision with root package name */
    public C1699660uDp f11296m;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 541));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 544));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 545));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 542));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 546));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 547));
    public final String h = "";
    public long i = 1;
    public long j = 1;
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 543));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 658));

    @Override // X.InterfaceC1699710uDu
    public final C1699700uDt SM() {
        return null;
    }

    @Override // X.InterfaceC1699710uDu
    public final C1699660uDp lE() {
        return this.f11296m;
    }

    @Override // X.InterfaceC1699710uDu
    public final C1699210uD6 H2() {
        return (C1699210uD6) this.l.getValue();
    }

    public final C1509205ol X3() {
        return (C1509205ol) this.n.getValue();
    }

    public final DuxCheckBox Y3() {
        return (DuxCheckBox) this.c.getValue();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final int getStatusBarColor() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.Transparent);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
    }

    @Override // X.InterfaceC1699710uDu
    public final C1699650uDo tr() {
        return ((C1699210uD6) this.l.getValue()).Yk1(null);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarColor(R.color.__res_0x7f060004);
        immersionBarWith.autoStatusBarDarkModeEnable(true);
        immersionBarWith.init();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mix1.do.CompilationDownloadActivity", "com_ss_android_ugc_aweme_mix_download_CompilationDownloadActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.mix1.do.CompilationDownloadActivity", "com_ss_android_ugc_aweme_mix_download_CompilationDownloadActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void Z3(final Map<Aweme, Boolean> map) {
        int size = map.size();
        if (size == 0) {
            TextView textView = (TextView) this.e.getValue();
            if (textView != null) {
                textView.setText("开始缓存");
            }
            DuxButton duxButton = (DuxButton) this.e.getValue();
            if (duxButton != null) {
                duxButton.setEnabled(false);
                return;
            }
            return;
        }
        DuxButton duxButton2 = (DuxButton) this.e.getValue();
        if (duxButton2 != null) {
            duxButton2.setEnabled(true);
        }
        TextView textView2 = (TextView) this.e.getValue();
        if (textView2 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("开始缓存(");
            sb.append(size);
            sb.append(')');
            textView2.setText(StringBuilderCache.release(sb));
        }
        View view = (View) this.e.getValue();
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.mix.download.CompilationDownloadActivity$updateDownloadButtonState$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, CompilationDownloadActivity$updateDownloadButtonState$1.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(CompilationDownloadActivity$updateDownloadButtonState$1 compilationDownloadActivity$updateDownloadButtonState$1, View view2) {
                    String simpleName;
                    compilationDownloadActivity$updateDownloadButtonState$1.getClass();
                    if (!NoDoubleClickUtils.isDoubleClick(view2)) {
                        Set<Aweme> setKeySet = map.keySet();
                        CompilationDownloadActivity compilationDownloadActivity = this;
                        if (setKeySet.isEmpty()) {
                            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, AppContextManager.INSTANCE.getApplicationContext(), "请选择要缓存的视频", null, null, 0, true, null, false, 220, null);
                        } else {
                            DownLoadUtils.LIZ.LIZIZ(compilationDownloadActivity, CollectionsKt___CollectionsKt.toList(setKeySet), new ALambdaS527S0200000_2((Set) setKeySet, (Set<? extends Aweme>) compilationDownloadActivity, (CompilationDownloadActivity) 45));
                        }
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(System.currentTimeMillis());
                            sb2.append(",2,");
                            sb2.append(compilationDownloadActivity$updateDownloadButtonState$1.toString());
                            sb2.append(',');
                            if (view2 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb2.append(simpleName);
                            sb2.append(',');
                            sb2.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb2.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mix1.do.CompilationDownloadActivity$updateDownloadButtonState$1", "com_ss_android_ugc_aweme_mix_download_CompilationDownloadActivity$updateDownloadButtonState$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        MixStruct mixStruct;
        Bundle bundle2;
        CompilationFlow compilationFlowLIZ;
        C1699670uDq c1699670uDq;
        CompilationFlow compilationFlowLIZ2;
        String name = CompilationDownloadActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d00e5);
        Serializable serializableExtra = getIntent().getSerializableExtra("mix_info");
        String str = null;
        if (serializableExtra instanceof MixStruct) {
            mixStruct = (MixStruct) serializableExtra;
        } else {
            mixStruct = null;
        }
        this.g = mixStruct;
        this.i = getIntent().getLongExtra("latest_watched_episode", 1L);
        this.j = getIntent().getLongExtra("just_watched_episode", 1L);
        C1699660uDp c1699660uDpLIZ = C1699650uDo.LIZ(((C1699210uD6) this.l.getValue()).Yk1(null), 0L, null, null, 6);
        this.f11296m = c1699660uDpLIZ;
        if (c1699660uDpLIZ != null && (compilationFlowLIZ2 = c1699660uDpLIZ.LIZ()) != null) {
            compilationFlowLIZ2.u = "compilation_download";
        }
        C1699660uDp c1699660uDp = this.f11296m;
        if (c1699660uDp != null && (c1699670uDq = c1699660uDp.LIZ) != null) {
            c1699670uDq.observeForever(new C1312204y5(AFLambdaS391S0000000_33.get$arr$(184)));
        }
        C1699660uDp c1699660uDp2 = this.f11296m;
        if (c1699660uDp2 != null && (compilationFlowLIZ = c1699660uDp2.LIZ()) != null) {
            compilationFlowLIZ.qU(null);
        }
        TextView textView = (TextView) this.b.getValue();
        if (textView != null) {
            MixStruct mixStruct2 = this.g;
            if (mixStruct2 != null) {
                str = mixStruct2.mixName;
            }
            textView.setText(str);
        }
        View view = (View) this.a.getValue();
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 3159));
        }
        DuxCheckBox duxCheckBoxY3 = Y3();
        if (duxCheckBoxY3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxCheckBoxY3, new ACListenerS40S0100000_2(this, 3160));
        }
        X3().a.observe(this, new C1312204y5(new ALambdaS886S0100000_2(this, 295)));
        X3().b.observe(this, new C1312204y5(new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.mix.download.CompilationDownloadActivity$initView$4
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                CompilationDownloadActivity compilationDownloadActivity = this.this$0;
                compilationDownloadActivity.k = 0L;
                HashMap<Aweme, Boolean> map = compilationDownloadActivity.X3().c;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry<Aweme, Boolean> entry : map.entrySet()) {
                    if (entry.getValue().booleanValue()) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                Set<Aweme> setKeySet = linkedHashMap.keySet();
                CompilationDownloadActivity compilationDownloadActivity2 = this.this$0;
                for (Aweme aweme : setKeySet) {
                    long j = compilationDownloadActivity2.k;
                    OfflineActiveDownloadManager offlineActiveDownloadManager = OfflineActiveDownloadManager.LIZ;
                    compilationDownloadActivity2.k = j + OfflineActiveDownloadManager.LJIILIIL(aweme);
                }
                String strLIZ = C1500005nH.LIZ(this.this$0.k);
                String strLIZ2 = C1500005nH.LIZ(DeviceInfo.getAvailableInternalStorageSize());
                TextView textView2 = (TextView) this.this$0.f.getValue();
                if (textView2 != null) {
                    textView2.setText(O.C("预计离线视频占 ", strLIZ, "，剩余", strLIZ2, " 空间"));
                }
                this.this$0.Z3(linkedHashMap);
                return Unit.INSTANCE;
            }
        }));
        View view2 = (View) this.d.getValue();
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS40S0100000_2(this, 3161));
        }
        TextView textView2 = (TextView) this.f.getValue();
        if (textView2 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("预计离线视频占 0MB，剩余");
            sb.append(C1500005nH.LIZ(DeviceInfo.getAvailableInternalStorageSize()));
            sb.append(" 空间");
            textView2.setText(StringBuilderCache.release(sb));
        }
        Intent intent = getIntent();
        if (intent == null || (bundle2 = intent.getExtras()) == null) {
            bundle2 = new Bundle();
        }
        FragmentBundleDataDelegateKt.put(bundle2, "enter_from", "compilation_download");
        FragmentBundleDataDelegateKt.put(bundle2, "previous_page", this.h);
        if (getSupportFragmentManager().findFragmentById(R.id.lwo) == null) {
            C1699430uDS c1699430uDS = new C1699430uDS();
            c1699430uDS.LIZIZ = true;
            UIMode uIMode = UIMode.AUTO;
            Intrinsics.checkNotNullParameter(uIMode, "<set-?>");
            c1699430uDS.LJI = uIMode;
            SCENE scene = SCENE.DOWNLOAD;
            Intrinsics.checkNotNullParameter(scene, "<set-?>");
            c1699430uDS.LIZ = scene;
            c1699430uDS.LJ = false;
            c1699430uDS.LIZLLL = false;
            c1699430uDS.LJIIIZ = true;
            c1699430uDS.LJIIJ = this;
            C1699440uDT c1699440uDT = new C1699440uDT("compilation_download", this.h, this.i, this.j, null, 16);
            CompilationListFragment compilationListFragment = new CompilationListFragment() { // from class: X.0uE0
                public static final /* synthetic */ int H = 0;

                @Override // com.ss.android.ugc.aweme.mix.refactor.dialog.CompilationListFragment, com.ss.android.ugc.aweme.mix.refactor.dialog.BaseListFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                public final String getSceneFullName() {
                    return "com/ss/android/ugc/aweme/mix/download/CompilationDownloadListFragment";
                }

                @Override // com.ss.android.ugc.aweme.mix.refactor.dialog.CompilationListFragment, com.ss.android.ugc.aweme.mix.refactor.dialog.BaseListFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                public final String getSceneSimpleName() {
                    return "CompilationDownloadListFragment";
                }
            };
            compilationListFragment.g = c1699430uDS;
            compilationListFragment.h = c1699440uDT;
            compilationListFragment.f11304m = this;
            compilationListFragment.setArguments(bundle2);
            FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.replace(R.id.lwo, compilationListFragment);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), CompilationDownloadActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // X.C0JXY
    public final void zC(View view, Aweme item, String str, Map<String, ? extends Object> map) {
        DuxCheckBox duxCheckBoxY3;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(item, "item");
        HashMap<Aweme, Boolean> map2 = X3().c;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<Aweme, Boolean> entry : map2.entrySet()) {
            if (entry.getValue().booleanValue()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        if (linkedHashMap.size() == X3().c.size() && (duxCheckBoxY3 = Y3()) != null) {
            duxCheckBoxY3.setChecked(true);
        }
        if (Intrinsics.areEqual(X3().c.get(item), Boolean.TRUE)) {
            long j = this.k;
            OfflineActiveDownloadManager offlineActiveDownloadManager = OfflineActiveDownloadManager.LIZ;
            this.k = j + OfflineActiveDownloadManager.LJIILIIL(item);
        } else {
            long j2 = this.k;
            OfflineActiveDownloadManager offlineActiveDownloadManager2 = OfflineActiveDownloadManager.LIZ;
            this.k = j2 - OfflineActiveDownloadManager.LJIILIIL(item);
        }
        String strLIZ = C1500005nH.LIZ(this.k);
        String strLIZ2 = C1500005nH.LIZ(DeviceInfo.getAvailableInternalStorageSize());
        TextView textView = (TextView) this.f.getValue();
        if (textView != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("预计离线视频占 ");
            sb.append(strLIZ);
            sb.append("，剩余");
            sb.append(strLIZ2);
            sb.append(" 空间");
            textView.setText(StringBuilderCache.release(sb));
        }
        Z3(linkedHashMap);
    }
}
