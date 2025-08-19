package com.ss.android.ugc.aweme.legoImp.task;

import X.C1258310ijy;
import X.C1258330ik0;
import X.C1261570ipE;
import X.C1282220jMX;
import X.C1886880z5n;
import X.C1889150z9S;
import X.C1ECV;
import X.C1H0S;
import X.C437490Gyu;
import X.C963930b5A;
import X.C997103oM;
import Y.AContinuationS675S0100000_27;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Debug;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.ICrashCallback;
import com.bytedance.crash.Npth;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.AnrThreadPriorityOpt;
import com.bytedance.sysoptimizer.AnrThreadPriorityOptV2;
import com.bytedance.sysoptimizer.InputAnrOpt;
import com.bytedance.sysoptimizer.anr.AnrListener;
import com.bytedance.sysoptimizer.anr.AnrManager;
import com.facebook.imagepipeline.cache.CountingMemoryCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.ANRDownloaderOptAB;
import com.ss.android.ugc.aweme.experiment.ANRFrescoDelayWriteDiskAB;
import com.ss.android.ugc.aweme.experiment.ANRTimonOptAB;
import com.ss.android.ugc.aweme.experiment.AnrApmDisableFeatureOptAB;
import com.ss.android.ugc.aweme.experiment.AnrBacktroundTaskOpt;
import com.ss.android.ugc.aweme.experiment.AnrDataReportAB;
import com.ss.android.ugc.aweme.experiment.AnrDisableGcOpt;
import com.ss.android.ugc.aweme.experiment.AnrDisableJitOpt;
import com.ss.android.ugc.aweme.experiment.AnrLockThreadPriortyOpt;
import com.ss.android.ugc.aweme.experiment.AnrMainThreadOptV1;
import com.ss.android.ugc.aweme.experiment.AnrMglPreloadAB;
import com.ss.android.ugc.aweme.experiment.AnrMglPreloadConfig;
import com.ss.android.ugc.aweme.experiment.AnrNpthDisableDumpOptAB;
import com.ss.android.ugc.aweme.experiment.AnrNpthDisableFeatureOptAB;
import com.ss.android.ugc.aweme.experiment.AnrPerfLockOpt;
import com.ss.android.ugc.aweme.experiment.AnrReasonAB;
import com.ss.android.ugc.aweme.experiment.AnrReasonConfig;
import com.ss.android.ugc.aweme.experiment.AnrReducedPressureForALogOpt;
import com.ss.android.ugc.aweme.experiment.AnrReducedPressureForNativeALogOpt;
import com.ss.android.ugc.aweme.experiment.AnrReducedPressureOpt;
import com.ss.android.ugc.aweme.experiment.AnrRestoreOpt;
import com.ss.android.ugc.aweme.experiment.AnrSoftOptAB;
import com.ss.android.ugc.aweme.experiment.AnrThreadPriorityAB;
import com.ss.android.ugc.aweme.experiment.AnrThreadPriorityABConfig;
import com.ss.android.ugc.aweme.experiment.AnrThreadPriorityOptAB;
import com.ss.android.ugc.aweme.experiment.DownloaderConfig;
import com.ss.android.ugc.aweme.experiment.FrescoReleaseReferenceAB;
import com.ss.android.ugc.aweme.experiment.FrescoRunInSubThreadAB;
import com.ss.android.ugc.aweme.experiment.FrescoSimpleDraweeViewAnrAB;
import com.ss.android.ugc.aweme.experiment.SystemGcExperiment;
import com.ss.android.ugc.aweme.experiment.ThreadPriortyWhiteListConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.restore.bean.RestoreScene;
import com.ss.android.ugc.aweme.feed.plato.business.experience.restore.impl.RecommendFeedRestoreService;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.lego.business.execution.PageExecutionType;
import com.ss.android.ugc.aweme.lego.condition.AnrDegradeCondition;
import com.ss.android.ugc.aweme.lego.condition.ConditionGroup;
import com.ss.android.ugc.aweme.lego.condition.DynamicConditionHelper;
import com.ss.android.ugc.aweme.legoImp.task.AnrOptTask;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public class AnrOptTask implements LegoTask {
    public static C1ECV l;
    public Context a;
    public DownloaderConfig b;
    public AnrThreadPriorityABConfig c;
    public int d = -1;
    public int e = -1;
    public final C437490Gyu f = new BroadcastReceiver() { // from class: X.0Gyu
        public AsyncContext _async_context;

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                LIZ(intent);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        public final void LIZ(Intent intent) {
            AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
            LocationManagerLancet.dealWithLocationEnableChanged(intent);
            if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                PlayerJatoHelper.onReceiverReceive();
            }
            String action = intent.getAction();
            final int intExtra = intent.getIntExtra("time", 0);
            if (action != null && action.equals("debug_main_thread_sleep_intent")) {
                this.LIZ.getClass();
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "AnrOptTask_mainThreadDelayDebug_handler");
                transmitHandler.post(new Runnable() { // from class: X.02TF
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws InterruptedException {
                        try {
                            Thread.sleep(intExtra);
                        } catch (InterruptedException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.AnrOptTask$3", "ru", "java/lang/InterruptedException", ProfileManager.VERSION);
                            throw new RuntimeException(e);
                        }
                    }
                });
            }
        }
    };
    public final C1H0S g = new C1H0S(this);
    public final C1258310ijy h = new AnrListener() { // from class: X.0ijy
        public boolean a = AnrOptTask.k.booleanValue();

        @Override // com.bytedance.sysoptimizer.anr.AnrListener
        public final void onAnrChange(boolean z2, int i, AnrManager.AnrReason anrReason) {
            try {
                if (z2) {
                    if (this.a == AnrOptTask.k.booleanValue()) {
                        this.a = AnrOptTask.j.booleanValue();
                        if (AnrOptTask.n) {
                            DynamicConditionHelper.INSTANCE.updateCode(ConditionGroup.ANR_CONDITIONS, 101);
                            AnrDegradeCondition.INSTANCE.reschedule();
                            Lego lego = Lego.INSTANCE;
                            lego.toggleExecutionLevel(PageExecutionType.MAIN_THREAD_SLOW_0, 1);
                            lego.toggleExecutionLevel(PageExecutionType.MAIN_THREAD_SLOW_1, 1);
                            AnrOptTask.o = true;
                        }
                        if (AnrOptTask.f10976m) {
                            Lego lego2 = Lego.INSTANCE;
                            lego2.toggleExecutionLevel(PageExecutionType.MAIN_THREAD_SLOW_0, 1);
                            lego2.toggleExecutionLevel(PageExecutionType.MAIN_THREAD_SLOW_1, 1);
                        }
                        if (!((Boolean) AnrDataReportAB.LIZ.getValue()).booleanValue()) {
                            AnrOptTask.LIZ(i, anrReason);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (this.a == AnrOptTask.j.booleanValue()) {
                    this.a = AnrOptTask.k.booleanValue();
                    if (AnrOptTask.f10976m) {
                        Lego lego3 = Lego.INSTANCE;
                        lego3.toggleExecutionLevel(PageExecutionType.MAIN_THREAD_SLOW_0, 0);
                        lego3.toggleExecutionLevel(PageExecutionType.MAIN_THREAD_SLOW_1, 0);
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.AnrOptTask$6", "onAnrChange", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    };
    public final C1258330ik0 i = new AnrListener() { // from class: X.0ik0
        @Override // com.bytedance.sysoptimizer.anr.AnrListener
        public final void onAnrChange(boolean z2, int i, AnrManager.AnrReason anrReason) {
            if (z2) {
                try {
                    AnrOptTask.LIZ(i, anrReason);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.AnrOptTask$7", "onAnrChange", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        }
    };
    public static final Boolean j = Boolean.TRUE;
    public static final Boolean k = Boolean.FALSE;

    /* renamed from: m, reason: collision with root package name */
    public static boolean f10976m = false;
    public static boolean n = false;
    public static boolean o = false;
    public static boolean p = false;
    public static boolean q = false;
    public static boolean r = false;
    public static boolean s = false;

    /* renamed from: t, reason: collision with root package name */
    public static boolean f10977t = false;
    public static boolean u = false;
    public static boolean v = false;
    public static boolean w = false;
    public static boolean x = false;
    public static int y = 0;
    public static boolean z = false;
    public static boolean A = false;
    public static boolean B = false;
    public static boolean C = false;
    public static boolean D = false;
    public static boolean E = false;
    public static boolean F = false;
    public static boolean G = false;
    public static List<String> H = null;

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
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.BACKGROUND;
    }

    public static void LIZJ() {
        if (((int) (System.currentTimeMillis() - C997103oM.LIZ.LJIIIIZZ)) > 60000) {
            Debug.threadCpuTimeNanos();
            RecommendFeedRestoreService.LJII().LIZLLL(RestoreScene.SCENE_PREPARING_ANR);
        }
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        C1ECV c1ecv;
        boolean z9 = false;
        try {
            this.a = context;
            if (((Number) AnrReducedPressureOpt.LIZ.getValue()).intValue() >= 1000) {
                z2 = true;
            } else {
                z2 = false;
            }
            f10976m = z2;
            n = ((Boolean) AnrBacktroundTaskOpt.LIZ.getValue()).booleanValue();
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            boolean zEquals = "local_test".equals(appContextManager.getChannel());
            if (((Boolean) AnrDataReportAB.LIZ.getValue()).booleanValue()) {
                AnrManager.getInstance().registerListener(this.i);
            }
            if (f10976m || n) {
                AnrManager.getInstance().setLooperWaitMs(1000);
                AnrManager.getInstance().registerListener(this.h);
                Task.delay(180000L).continueWith(new AContinuationS675S0100000_27(this, 2));
            }
            if (((Number) AnrReducedPressureForALogOpt.LIZ.getValue()).intValue() >= 1000) {
                z3 = true;
            } else {
                z3 = false;
            }
            p = z3;
            boolean zBooleanValue = ((Boolean) AnrReducedPressureForNativeALogOpt.LIZ.getValue()).booleanValue();
            q = zBooleanValue;
            if (!p && !zBooleanValue) {
                Npth.addTag("AnrHasAlog", "true");
            }
            l = (C1ECV) ABManager.getInstance().getValueSafely(true, "douyin_framework_perflock_control_ab", 31744, C1ECV.class, null);
            if (((Number) AnrPerfLockOpt.LIZ.getValue()).intValue() >= 1000 && (c1ecv = l) != null && c1ecv.LIZ) {
                z4 = true;
            } else {
                z4 = false;
            }
            r = z4;
            s = ((Boolean) AnrDisableJitOpt.LIZ.getValue()).booleanValue();
            f10977t = ((Boolean) AnrDisableGcOpt.LIZ.getValue()).booleanValue();
            Lazy lazy = AnrThreadPriorityOptAB.LIZ;
            u = ((ThreadPriortyWhiteListConfig) lazy.getValue()).getEnable();
            w = ((Boolean) AnrApmDisableFeatureOptAB.LIZ.getValue()).booleanValue();
            v = ((Boolean) AnrNpthDisableFeatureOptAB.LIZ.getValue()).booleanValue();
            Lazy lazy2 = AnrMglPreloadAB.LIZ;
            x = ((AnrMglPreloadConfig) lazy2.getValue()).getEnable();
            y = ((AnrMglPreloadConfig) lazy2.getValue()).getAnrLevel();
            if (((Number) ANRFrescoDelayWriteDiskAB.LIZ.getValue()).intValue() > 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            z = z5;
            if (((Number) ANRTimonOptAB.LIZ.getValue()).intValue() > 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            B = z6;
            C = ((Boolean) AnrMainThreadOptV1.LIZ.getValue()).booleanValue();
            this.b = (DownloaderConfig) ANRDownloaderOptAB.LIZ.getValue();
            D = AnrLockThreadPriortyOpt.LIZIZ;
            if (((Number) AnrSoftOptAB.LIZ.getValue()).intValue() > 0) {
                z7 = true;
            } else {
                z7 = false;
            }
            F = z7;
            Npth.setAnrDisableDumpData(((Boolean) AnrNpthDisableDumpOptAB.LIZ.getValue()).booleanValue());
            G = ((Boolean) SystemGcExperiment.LIZ.getValue()).booleanValue();
            this.c = (AnrThreadPriorityABConfig) AnrThreadPriorityAB.LIZIZ.getValue();
            StringBuilder sb = new StringBuilder("sDisableAlogOpt: ");
            sb.append(p);
            sb.append(", sPerfLockOpt:");
            sb.append(r);
            sb.append(", sDisableJitOpt:");
            sb.append(s);
            sb.append(", sDisableGcOpt:");
            sb.append(f10977t);
            sb.append(", sThreadPriortyOpt:");
            sb.append(u);
            sb.append(", sApmDisableOpt:");
            sb.append(w);
            sb.append(", sNpthDisableOpt:");
            sb.append(v);
            sb.append(", sMglPreloadOpt:");
            sb.append(x);
            sb.append(" sMglPreloadOptLevel: ");
            sb.append(y);
            sb.append(", sTimonOpt:");
            sb.append(B);
            sb.append(", sMainThreadOpt:");
            sb.append(C);
            sb.append(", sFrescoDelayWriteDiskOpt:");
            sb.append(z);
            sb.append(", sDownloaderOpt:");
            sb.append(this.b.getEnable());
            sb.append(", sMainThreadLockOpt:");
            sb.append(D);
            sb.append(", sSoftOpt:");
            sb.append(F);
            sb.append(", sSystemGcOpt:");
            sb.append(G);
            sb.append(", sDisableNativeAlogOpt:");
            sb.append(q);
            sb.append(", anrThreadPriorityOpt:");
            sb.append(this.c.getEnable());
            sb.append(", sAnrRestoreOpt:");
            Lazy lazy3 = AnrRestoreOpt.LIZ;
            if (((Number) lazy3.getValue()).intValue() > 0) {
                z8 = true;
            } else {
                z8 = false;
            }
            sb.append(z8);
            ALog.d("AnrOptTask", sb.toString());
            List<String> listAsList = Arrays.asList(((ThreadPriortyWhiteListConfig) lazy.getValue()).getThreadPriortyWhiteList());
            H = listAsList;
            if (u) {
                AnrThreadPriorityOpt.init(context, listAsList, zEquals);
            }
            if (this.c.getEnable()) {
                AnrThreadPriorityOptV2.getInstance().init(this.c.getThreadPriorityInfo(), zEquals);
            }
            AnrReasonConfig anrReasonConfig = (AnrReasonConfig) AnrReasonAB.LIZ.getValue();
            if (anrReasonConfig.getEnable()) {
                AnrManager.getInstance().setEnableAnrReason(true);
                AnrManager.getInstance().setCpuHighThreshold(anrReasonConfig.getCpuHighThreshold());
                AnrManager.getInstance().setJavaMemHighThreshold(anrReasonConfig.getJavaMemHighThreshold());
                AnrManager.getInstance().setIoHighThreshold(anrReasonConfig.getIoHighThreshold());
                AnrManager.getInstance().setMajFltHighThreshold(anrReasonConfig.getMajFltHighThreshold());
                AnrManager.getInstance().setTotalPssThreshold(anrReasonConfig.getTotalPssThreshold());
                AnrManager.getInstance().setBlockGCCountFor10SecondThreshold(anrReasonConfig.getBlockGCCountFor10Second());
                AnrManager.getInstance().setBlockGCTimeForSecondThreshold(anrReasonConfig.getBlockGCTimeForSecond());
                AnrManager.getInstance().setFreedMBForSecondThreshold(anrReasonConfig.getFreedMBForSecond());
            }
            if (p || r || s || f10977t || w || v || x || z || B || C || this.b.getEnable() || D || F || q || this.c.getEnable() || ((Number) lazy3.getValue()).intValue() > 0) {
                AnrManager.getInstance().init((Application) appContextManager.getApplicationContext());
                AnrManager.getInstance().registerListener(this.g);
            }
            if (((Number) lazy3.getValue()).intValue() > 0 && ((Number) lazy3.getValue()).intValue() == 100000) {
                Npth.registerCrashCallback(new ICrashCallback() { // from class: X.0ixz
                    @Override // com.bytedance.crash.ICrashCallback
                    public final void onCrash(CrashType crashType, String str, Thread thread) {
                        if (crashType == CrashType.ANR || crashType == CrashType.NATIVE || crashType == CrashType.JAVA) {
                            this.a.getClass();
                            AnrOptTask.LIZJ();
                        }
                    }
                }, CrashType.ALL);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.anr5", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        if (((Boolean) FrescoRunInSubThreadAB.LIZ.getValue()).booleanValue()) {
            C1886880z5n.LIZ = true;
        }
        if (((Boolean) FrescoReleaseReferenceAB.LIZ.getValue()).booleanValue()) {
            CountingMemoryCache.isForceRunInSubThread = true;
        }
        if (((Boolean) FrescoSimpleDraweeViewAnrAB.LIZ.getValue()).booleanValue()) {
            C1889150z9S.setOptSimpleDraweeViewAnr(true);
        }
        if (C963930b5A.LIZ().LIZ) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 24 && i <= 33) {
                Npth.addTag("InputAnrOpt", "true");
                AppContextManager appContextManager2 = AppContextManager.INSTANCE;
                if (appContextManager2.getChannel().equals("douyin_outer_test") || appContextManager2.getChannel().startsWith("gray_") || appContextManager2.getChannel().equals("local_test") || appContextManager2.getChannel().equals("debug")) {
                    z9 = true;
                }
                InputAnrOpt.inputAnrOptStart(context, C963930b5A.LIZ().LIZIZ, z9, C963930b5A.LIZ().LIZJ);
            } else {
                return;
            }
        }
        if ("local_test".equals(AppContextManager.INSTANCE.getChannel())) {
            try {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("debug_main_thread_sleep_intent");
                if (Build.VERSION.SDK_INT >= 34) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, this.f, intentFilter, 2);
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, this.f, intentFilter);
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.le.ta.anr5", "localTestDebug", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
            }
        }
    }

    public static void LIZ(int i, AnrManager.AnrReason anrReason) throws JSONException {
        float intExtra;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            int i2 = (int) (jCurrentTimeMillis - C997103oM.LIZ.LJIIIIZZ);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("time", i2);
            jSONObject.put("level", i);
            AppMonitor appMonitor = AppMonitor.INSTANCE;
            if (appMonitor.getCurrentActivity() != null) {
                jSONObject.put("activity", appMonitor.getCurrentActivity().getComponentName().getClassName());
            }
            jSONObject.put("cpu_usage", anrReason.getCpuUsage());
            jSONObject.put("java_mem_usage", anrReason.getJavaMemUsage());
            jSONObject.put("java_mem_size", anrReason.getUsageJavaHeapKb());
            jSONObject.put("average_majFlt_second", anrReason.getAverageMajFltForSecond());
            jSONObject.put("anr_reason", anrReason.getReasonDescription(anrReason.getReason()));
            jSONObject.put("anr_total_pss", anrReason.getTotalPss());
            jSONObject.put("anr_freedMB_second", anrReason.getFreedMBForSecond());
            jSONObject.put("anr_blockgc_time_second", anrReason.getBlockGCTimeForSecond());
            jSONObject.put("anr_blockgc_count_10second", anrReason.getBlockGCCountFor10Second());
            jSONObject.put("anr_total_memory", anrReason.getTotalMemMB());
            jSONObject.put("anr_available_memory", anrReason.getAvailMemMB());
            jSONObject.put("leak_activity", new JSONObject(anrReason.getActivityLeakMap()));
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(AppContextManager.INSTANCE.getApplicationContext(), null, new IntentFilter("android.intent.action.BATTERY_CHANGED")) != null) {
                intExtra = r2.getIntExtra("temperature", -1) / 10.0f;
            } else {
                intExtra = -1.0f;
            }
            jSONObject.put("battery_thermal", intExtra);
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("anr_downgrade", jSONObject, "com.ss.android.ugc.aweme.legoImp.task.AnrOptTask", "com.ss.android.ugc.aweme.legoImp.task.AnrOptTask", "reportAnrDowngrade", "(ILcom/bytedance/sysoptimizer/anr/AnrManager$AnrReason;)V", ProfileManager.VERSION);
            C1261570ipE.LJFF(C1282220jMX.LJJJI, jCurrentTimeMillis, jSONObject, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.anr5", "ranrdow2", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
