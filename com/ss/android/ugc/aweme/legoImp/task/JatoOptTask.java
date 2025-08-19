package com.ss.android.ugc.aweme.legoImp.task;

import X.C08CB;
import X.C1234630i7m;
import X.C1268720j0l;
import X.C1275840jCF;
import X.C1275850jCG;
import X.C1276170jCm;
import X.C385001Uv;
import X.C458780Hs9;
import Y.AConsumerS114S0100000_27;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Process;
import com.bytedance.common.jato.JatoFeatureReporter;
import com.bytedance.common.jato.JatoNativeLoader;
import com.bytedance.common.jato.JatoXL;
import com.bytedance.common.jato.JatoXLConfig;
import com.bytedance.common.jato.boost.sched.ThreadPrioProtector;
import com.bytedance.common.jato.gfx.JatoWebViewUtil;
import com.bytedance.common.jato.gfx.RenderThreadOpt;
import com.bytedance.common.jato.jit.JitBlock;
import com.bytedance.common.jato.logcut.LogCut;
import com.bytedance.common.jato.memory.LeakRepair.ActivityLeakDetector;
import com.bytedance.common.jato.memory.gcblocker.GcBlocker;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.profilesdk.snapboost.SnapBoost;
import com.bytedance.crash.Npth;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.plugin.trip.opt.Turbo;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.ab.ActivitySceneConfig;
import com.ss.android.ugc.aweme.ab.BaseSchedulePriorityTaskConfig;
import com.ss.android.ugc.aweme.ab.BaseThreadConfig;
import com.ss.android.ugc.aweme.ab.DebugDirtyDraw;
import com.ss.android.ugc.aweme.ab.LogcatOptimizeAB;
import com.ss.android.ugc.aweme.ab.MainSchedulePriorityTaskConfig;
import com.ss.android.ugc.aweme.ab.RenderSchedulePriorityTaskConfig;
import com.ss.android.ugc.aweme.experiment.AnrSnapBoostDisableOptBlackListAB;
import com.ss.android.ugc.aweme.experiment.AnrSnapBoostOptAB;
import com.ss.android.ugc.aweme.experiment.JITBlockCheckExperiment;
import com.ss.android.ugc.aweme.experiment.JatoBootDisableClassVerify;
import com.ss.android.ugc.aweme.experiment.JatoCpuSetBindAB;
import com.ss.android.ugc.aweme.experiment.JatoDisableClassVerifyExperiment;
import com.ss.android.ugc.aweme.experiment.JatoDisableGCAfterLaunch;
import com.ss.android.ugc.aweme.experiment.JatoFeatureReportUpload;
import com.ss.android.ugc.aweme.experiment.JatoGCBlockerDDPFAB;
import com.ss.android.ugc.aweme.experiment.JatoGcBlockerHeapSizeExp;
import com.ss.android.ugc.aweme.experiment.JatoGcBlockerSupportAPEXExpAB;
import com.ss.android.ugc.aweme.experiment.JatoGlesInitOptExperiment;
import com.ss.android.ugc.aweme.experiment.JatoJNIGuardAB;
import com.ss.android.ugc.aweme.experiment.JatoPrioProtectAB;
import com.ss.android.ugc.aweme.experiment.JatoPrioProtectForOtherThreadAB;
import com.ss.android.ugc.aweme.experiment.JatoSchedulerExperiment;
import com.ss.android.ugc.aweme.experiment.JatoUnblockOptAB;
import com.ss.android.ugc.aweme.experiment.JatoWebViewOptAB;
import com.ss.android.ugc.aweme.experiment.JatoXLEnableExperiment;
import com.ss.android.ugc.aweme.experiment.JitBlockConfig;
import com.ss.android.ugc.aweme.experiment.JitBlockExperiment;
import com.ss.android.ugc.aweme.experiment.PluginRegisterDexOptAB;
import com.ss.android.ugc.aweme.experiment.TurboInitWithJatoOptAB;
import com.ss.android.ugc.aweme.experiment.ViewObserverOptFlagsAB;
import com.ss.android.ugc.aweme.experiment.ViewObserverReportAB;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.legoImp.dex2oat.Dex2oatUtils;
import com.ss.android.ugc.aweme.legoImp.task.JatoOptTask;
import com.ss.android.ugc.aweme.rig.RigServiceImpl;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.vivo.push.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class JatoOptTask implements LegoTask {
    public static volatile int a = -1;
    public static final Lazy<Integer> b = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1235));
    public static final ActivityStack.OnAppBackGroundListener c = new ActivityStack.OnAppBackGroundListener() { // from class: X.0j0m
        @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
        public final void onAppBackground() {
        }

        @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
        public final void onAppForeground() {
            C1986807jb c1986807jb = new BaseThreadConfig() { // from class: X.07jb
                @Override // com.ss.android.ugc.aweme.ab.BaseThreadConfig
                public final C1986707ja LIZ() {
                    return C1986607jZ.LIZ(ABManager.getInstance().getIntValue(true, "foreground_main_thread_config", 31744, BuildConfig.VERSION_CODE));
                }
            };
            if (c1986807jb.LIZIZ()) {
                int i = JatoOptTask.a;
                C1268720j0l.LIZ(C1268720j0l.LIZIZ(), c1986807jb);
            }
            C08CA c08ca = new BaseThreadConfig() { // from class: X.08CA
                @Override // com.ss.android.ugc.aweme.ab.BaseThreadConfig
                public final C1986707ja LIZ() {
                    return C1986607jZ.LIZ(Keva.getRepo("ab_repo_cold_boot").getInt("RenderThreadPriority", BuildConfig.VERSION_CODE));
                }
            };
            if (c08ca.LIZIZ()) {
                int i2 = JatoOptTask.a;
                C1268720j0l.LIZ(C1268720j0l.LIZJ(), c08ca);
            }
        }
    };

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
    public final /* synthetic */ Worker.Result doWork() {
        return LegoTask.CC.$default$doWork(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Condition getCondition() {
        return LegoTask.CC.$default$getCondition(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ int getPriority() {
        return LegoTask.CC.$default$getPriority(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ResourceType getResourceType() {
        return LegoTask.CC.$default$getResourceType(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ScheduleType getScheduleType() {
        return LegoTask.CC.$default$getScheduleType(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ int getState() {
        return LegoTask.CC.$default$getState(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Worker getWorker() {
        LegoComponent.CC.$default$getWorker(this);
        return this;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ String key() {
        return getClass().getSimpleName();
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ ProcessType process() {
        return ProcessType.MAIN;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ boolean serialExecute() {
        return LegoTask.CC.$default$serialExecute(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final int targetProcess() {
        return 524289;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.BACKGROUND;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        int priority;
        boolean z;
        List listEmptyList;
        String str;
        if (context == null) {
            return;
        }
        if (((Boolean) TurboInitWithJatoOptAB.LIZ.getValue()).booleanValue()) {
            Turbo.init(new C458780Hs9());
            if (((Boolean) PluginRegisterDexOptAB.LIZ.getValue()).booleanValue()) {
                Turbo.optRegisterDexFile();
            }
        }
        if (((Boolean) JatoXLEnableExperiment.LIZ.getValue()).booleanValue()) {
            Lazy lazy = JatoJNIGuardAB.LIZ;
            if (!((List) lazy.getValue()).isEmpty()) {
                JatoNativeLoader.addJNIGuardBlockFunc((List) lazy.getValue());
            }
            JatoXLConfig.Builder builder = new JatoXLConfig.Builder();
            builder.setContext(context);
            builder.setExecutor(ThreadPoolHelper.getIOExecutor());
            builder.setIsCpusetEnabled(((Boolean) JatoCpuSetBindAB.LIZ.getValue()).booleanValue());
            if (((Boolean) JatoFeatureReportUpload.LIZ.getValue()).booleanValue()) {
                builder.setEnabledJatoReporter(true, new JatoFeatureReporter.ReportCallback() { // from class: X.0j9u
                    @Override // com.bytedance.common.jato.JatoFeatureReporter.ReportCallback
                    public final void onReport(JatoFeatureReporter.DataItem dataItem) throws JSONException {
                        String str2;
                        Integer numValueOf;
                        Long lValueOf;
                        this.LIZ.getClass();
                        try {
                            JSONObject jSONObject = new JSONObject();
                            String str3 = null;
                            if (dataItem != null) {
                                str2 = dataItem.phrase;
                            } else {
                                str2 = null;
                            }
                            jSONObject.put("phrase", str2);
                            if (dataItem != null) {
                                numValueOf = Integer.valueOf(dataItem.retCode);
                            } else {
                                numValueOf = null;
                            }
                            jSONObject.put("ret_code", numValueOf);
                            if (dataItem != null) {
                                lValueOf = Long.valueOf(dataItem.duration);
                            } else {
                                lValueOf = null;
                            }
                            jSONObject.put("duration", lValueOf);
                            if (dataItem != null) {
                                str3 = dataItem.extra;
                            }
                            jSONObject.put(MiPushMessage.KEY_EXTRA, str3);
                            RigServiceImpl.LIZLLL().reportEvent("prf_jato_feature_report", jSONObject);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.jat7", "reportJatoFeatureEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
            boolean z2 = false;
            if (((Number) JatoPrioProtectAB.LIZ.getValue()).intValue() == 1) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                builder.setPrioManagerVersion(2, false, true);
            }
            boolean zBooleanValue = ((Boolean) LogcatOptimizeAB.LIZ.getValue()).booleanValue();
            if (zBooleanValue) {
                builder.setLogCutType(LogCut.LOGCUT_ALL_LOG);
                builder.setUseLogCut(true);
            }
            Lazy lazy2 = JatoGcBlockerHeapSizeExp.LIZ;
            if (((Number) lazy2.getValue()).intValue() > 0) {
                builder.setGcHeapLimit(((Number) lazy2.getValue()).intValue());
            }
            if (((Boolean) JatoGcBlockerSupportAPEXExpAB.LIZ.getValue()).booleanValue()) {
                builder.setIsSupportApex(true);
            }
            if (((Boolean) JatoGCBlockerDDPFAB.LIZ.getValue()).booleanValue()) {
                JatoXL.switchGcBlockerVersion(2);
            }
            if (((Boolean) JatoDisableGCAfterLaunch.LIZ.getValue()).booleanValue()) {
                JatoXL.setDisableGcBlocker(true);
            }
            if (C385001Uv.LJ("ab_repo_cold_boot").LIZ("jato_gc_blocker_enable_all", "com/ss/android/ugc/aweme/experiment/JatoRemoveLimitExp", "default", false)) {
                GcBlocker.setHeapSizeLimit(Long.MAX_VALUE);
            }
            for (SnapBoost.CODE code : CollectionsKt__CollectionsKt.listOf((Object[]) new SnapBoost.CODE[]{SnapBoost.CODE.CODE_PROFILE_EDITER, SnapBoost.CODE.CODE_CLASSLIST_PRELOAD})) {
                Lazy lazy3 = AnrSnapBoostOptAB.LIZ;
                int iOrdinal = 1 << code.ordinal();
                if ((((Number) AnrSnapBoostOptAB.LIZ.getValue()).intValue() & iOrdinal) == iOrdinal) {
                    SnapBoost.setIsEnabled(code, false);
                }
            }
            Lazy lazy4 = AnrSnapBoostDisableOptBlackListAB.LIZ;
            String str2 = (String) lazy4.getValue();
            if (str2 != null && str2.length() != 0) {
                String str3 = (String) lazy4.getValue();
                Intrinsics.checkNotNullExpressionValue(str3, "<get-blacklistStr>(...)");
                listEmptyList = StringsKt__StringsKt.split$default((CharSequence) str3, new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null);
            } else {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            if (!listEmptyList.isEmpty()) {
                Iterator it = listEmptyList.iterator();
                while (it.hasNext()) {
                    SnapBoost.addClassListBlackList((String) it.next(), true);
                }
            }
            JatoXL.init(builder.build());
            if (zBooleanValue) {
                JatoXL.logCutStart();
                str = "false";
            } else {
                str = "true";
            }
            Npth.addTag("has_native_log", str);
            Lazy lazy5 = JatoSchedulerExperiment.LIZ;
            if (((Number) lazy5.getValue()).intValue() >= 0) {
                JatoXL.initScheduler(((Number) lazy5.getValue()).intValue());
            }
            if ((((Boolean) JatoDisableClassVerifyExperiment.LIZ.getValue()).booleanValue() || Intrinsics.areEqual("qtp", AppContextManager.INSTANCE.getChannel())) && !((Boolean) JatoBootDisableClassVerify.LIZ.getValue()).booleanValue()) {
                JatoXL.disableClassVerify();
            }
            C08CB c08cb = new BaseThreadConfig() { // from class: X.08CB
                @Override // com.ss.android.ugc.aweme.ab.BaseThreadConfig
                public final C1986707ja LIZ() {
                    return C1986607jZ.LIZ(Keva.getRepo("ab_repo_cold_boot").getInt("COLD_BOOT_SCENE_CONFIG", BuildConfig.VERSION_CODE));
                }
            };
            if (c08cb.LIZIZ()) {
                C1268720j0l.LIZ(C1268720j0l.LIZIZ(), c08cb);
            }
            Lazy lazy6 = JatoWebViewOptAB.LIZ;
            if (((Number) lazy6.getValue()).intValue() > -20 || ((Number) lazy6.getValue()).intValue() < 19) {
                JatoWebViewUtil.initVizThreadOpt(((Number) lazy6.getValue()).intValue());
            }
            Lazy lazy7 = JatoUnblockOptAB.LIZ;
            if (((Number) lazy7.getValue()).intValue() > 0) {
                JatoXL.unblockRenderThreadTask(((Number) lazy7.getValue()).intValue());
            }
            try {
                Lazy lazy8 = JatoPrioProtectAB.LIZ;
                if (((Number) lazy8.getValue()).intValue() == 1) {
                    JatoXL.setPriority(Process.myPid(), -20);
                    JatoXL.addThreadPrioProtect(Process.myPid(), -20, -20);
                    if (((Boolean) JatoPrioProtectForOtherThreadAB.LIZ.getValue()).booleanValue()) {
                        JatoXL.addThreadPrioProtect(-1000, -19, 19);
                    }
                } else if (((Number) lazy8.getValue()).intValue() == 3) {
                    JatoXL.setPriority(Process.myPid(), -20);
                    ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0jCE
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ThreadPrioProtector.nativeInit();
                            JatoXL.addThreadPrioProtect(Process.myPid(), -20, -20);
                            if (((Boolean) JatoPrioProtectForOtherThreadAB.LIZ.getValue()).booleanValue()) {
                                JatoXL.addThreadPrioProtect(-1000, -19, 19);
                            }
                        }
                    });
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.jat7", "ru", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (C1275850jCG.LIZ) {
                ActivityLeakDetector activityLeakDetector = ActivityLeakDetector.getInstance();
                for (String str4 : C1275850jCG.LIZIZ) {
                    activityLeakDetector.addConfigActivityWithWhiteList(str4);
                }
                long j = C1275850jCG.LIZJ;
                long j2 = C1275850jCG.LIZLLL;
                int i = C1275850jCG.LJ;
                activityLeakDetector.setConfig(j, j2, i);
                Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
                activityLeakDetector.initLeakCheck((Application) applicationContext);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("actLeakFix: leakInterval:");
                sb.append(j);
                sb.append(" leakObjDur:");
                sb.append(j);
                sb.append(" flags:");
                sb.append(i);
                StringBuilderCache.release(sb);
            }
            Lazy lazy9 = ViewObserverOptFlagsAB.LIZ;
            if (((Number) lazy9.getValue()).intValue() != 0) {
                C1276170jCm c1276170jCmLIZJ = C1276170jCm.LIZJ();
                int iIntValue = ((Number) lazy9.getValue()).intValue();
                c1276170jCmLIZJ.LIZJ = true;
                c1276170jCmLIZJ.LIZLLL = iIntValue;
            }
            if (((Boolean) ViewObserverReportAB.LIZ.getValue()).booleanValue()) {
                C1276170jCm.LIZJ().LJ = new C1234630i7m();
            }
            ActivityStack.addAppBackGroundListener(c);
            int iIntValue2 = ((Number) JatoGlesInitOptExperiment.LIZ.getValue()).intValue();
            if (iIntValue2 > 0) {
                if (iIntValue2 == 2) {
                    z2 = true;
                }
                JatoXL.boostGLESInit(z2);
            }
            Context applicationContext2 = AppContextManager.INSTANCE.getApplicationContext();
            Intrinsics.checkNotNull(applicationContext2, "null cannot be cast to non-null type android.app.Application");
            ((Application) applicationContext2).registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: X.0iip
                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityDestroyed(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityPaused(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(outState, "outState");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStarted(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityResumed(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    if (((HashSet) ActivitySceneConfig.LIZIZ.getValue()).contains(activity.getClass().getSimpleName())) {
                        int i2 = JatoOptTask.a;
                        JatoXL.bindBigCore(C1268720j0l.LIZIZ());
                        JatoXL.setPriority(C1268720j0l.LIZIZ(), -20);
                    }
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStopped(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    if (((HashSet) ActivitySceneConfig.LIZIZ.getValue()).contains(activity.getClass().getSimpleName())) {
                        int i2 = JatoOptTask.a;
                        JatoXL.resetCoreBind(C1268720j0l.LIZIZ());
                    }
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityCreated(Activity activity, Bundle bundle) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    if (((HashSet) ActivitySceneConfig.LIZIZ.getValue()).isEmpty()) {
                        Context applicationContext3 = AppContextManager.INSTANCE.getApplicationContext();
                        Intrinsics.checkNotNull(applicationContext3, "null cannot be cast to non-null type android.app.Application");
                        ((Application) applicationContext3).unregisterActivityLifecycleCallbacks(this);
                    }
                }
            });
            PlayerJatoHelper.onAppStart();
            if (((Boolean) DebugDirtyDraw.LIZ.getValue()).booleanValue()) {
                RenderThreadOpt.printDirty();
            }
        }
        LIZ(C1268720j0l.LIZIZ(), MainSchedulePriorityTaskConfig.LJIIIZ);
        LIZ(-1, RenderSchedulePriorityTaskConfig.LJIIIZ);
        if (ToolUtils.isMainProcess(context)) {
            JitBlockConfig jitBlockConfig = (JitBlockConfig) JitBlockExperiment.LIZIZ.getValue();
            if (jitBlockConfig.getBlockTime() > 0 || (jitBlockConfig.getPriority() >= -20 && jitBlockConfig.getPriority() <= 19)) {
                if (((Boolean) JITBlockCheckExperiment.LIZJ.getValue()).booleanValue() && !Dex2oatUtils.LJII(context)) {
                    return;
                }
                if (!jitBlockConfig.isBootFinishBlock() && jitBlockConfig.getBlockTime() > 0) {
                    C1275840jCF.LIZ(jitBlockConfig.getBlockTime());
                }
                if (jitBlockConfig.getPriority() < -20 || jitBlockConfig.getPriority() > 19 || (priority = jitBlockConfig.getPriority()) < -20 || priority > 19) {
                    return;
                }
                if (!C1275840jCF.LIZ) {
                    JitBlock.initJitBlock(true);
                    C1275840jCF.LIZ = true;
                }
                JitBlock.setPriority(priority);
            }
        }
    }

    public static void LIZ(final int i, final BaseSchedulePriorityTaskConfig baseSchedulePriorityTaskConfig) {
        if (((Boolean) baseSchedulePriorityTaskConfig.LJFF.getValue()).booleanValue()) {
            Observable.interval(((Number) baseSchedulePriorityTaskConfig.LJI.getValue()).longValue(), ((Number) baseSchedulePriorityTaskConfig.LJIIIIZZ.getValue()).longValue(), TimeUnit.SECONDS).subscribe(new AConsumerS114S0100000_27((Function1) new Function1<Long, Unit>() { // from class: com.ss.android.ugc.aweme.legoImp.task.JatoOptTask$startIntervalPriorityAdjustTaskIfNeeded$disposable$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Long l) {
                    int iLIZJ = i;
                    if (iLIZJ < 0 && (baseSchedulePriorityTaskConfig instanceof RenderSchedulePriorityTaskConfig)) {
                        int i2 = JatoOptTask.a;
                        iLIZJ = C1268720j0l.LIZJ();
                    }
                    JatoXL.setPriority(iLIZJ, ((Number) baseSchedulePriorityTaskConfig.LJII.getValue()).intValue());
                    return Unit.INSTANCE;
                }
            }, 64), new AConsumerS114S0100000_27((Function1) AFLambdaS383S0000000_25.get$arr$(424), 64));
        }
    }
}
