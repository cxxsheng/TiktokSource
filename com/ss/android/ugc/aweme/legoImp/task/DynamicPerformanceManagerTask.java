package com.ss.android.ugc.aweme.legoImp.task;

import X.AbstractC1268240izz;
import X.AbstractC1268260j01;
import X.AbstractC1268270j02;
import X.AbstractC1268410j0G;
import X.AbstractC1268480j0N;
import X.C063V;
import X.C1268490j0O;
import X.C1268510j0Q;
import X.C1272010j64;
import X.C1272100j6D;
import X.C1272370j6e;
import X.C1272530j6u;
import X.C1272570j6y;
import X.C1275880jCJ;
import X.C1276310jD0;
import X.C1276410jDA;
import X.C1276560jDP;
import X.C1276570jDQ;
import X.C1276580jDR;
import X.C1276610jDU;
import X.C1276660jDZ;
import X.C1276670jDa;
import X.C1276700jDd;
import X.C1276770jDk;
import X.InterfaceC1272120j6F;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.PowerManager;
import android.os.Process;
import com.bytedance.common.jato.boost.DexCacheExpandOpt;
import com.bytedance.common.jato.boost.PrePageFaultOpt;
import com.bytedance.common.jato.gc.GCMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.safemode.SmartProtected.utils.gson.JsonObjectExtensionKt;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.anr.AnrManager;
import com.bytedance.sysoptimizer.perflock.PerfLockBooster;
import com.bytedance.sysoptimizer.perflock.TaskScheduler;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.SearchBridgeImpl;
import com.ss.android.ugc.aweme.awemepaas_adapt.DefaultPerformanceOptFlavorService;
import com.ss.android.ugc.aweme.awemepaas_adapt.IPerformanceOptFlavorService;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.dpf.ScenarioAndActionContext;
import com.ss.android.ugc.aweme.dpf.ThreadPriorityManager;
import com.ss.android.ugc.aweme.dpf.action.JITPrecompileAction;
import com.ss.android.ugc.aweme.dpf.action.ListWrapperAction;
import com.ss.android.ugc.aweme.dpf.experiment.AnrScenarioAB;
import com.ss.android.ugc.aweme.dpf.experiment.CommentScenarioAB;
import com.ss.android.ugc.aweme.dpf.experiment.DexCacheExpandAB$DexCacheExpandSessionConfig;
import com.ss.android.ugc.aweme.dpf.experiment.DexReclaimAB$DexReclaimSessionConfig;
import com.ss.android.ugc.aweme.dpf.experiment.FeedScenarioAB;
import com.ss.android.ugc.aweme.dpf.experiment.LiveScenarioAB;
import com.ss.android.ugc.aweme.dpf.experiment.LowInteractiveScenarioAB;
import com.ss.android.ugc.aweme.dpf.experiment.LynxScenarioAB;
import com.ss.android.ugc.aweme.dpf.experiment.MainJankScenarioAB;
import com.ss.android.ugc.aweme.dpf.experiment.NetworkStatAB;
import com.ss.android.ugc.aweme.dpf.experiment.PathPredictScenarioAB;
import com.ss.android.ugc.aweme.dpf.experiment.PowerAbnormalAB;
import com.ss.android.ugc.aweme.dpf.experiment.SearchScenarioAB;
import com.ss.android.ugc.aweme.dpf.experiment.SmartGCAB;
import com.ss.android.ugc.aweme.dpf.model.IActionFactory;
import com.ss.android.ugc.aweme.dpf.scenario.FeedEventCenter;
import com.ss.android.ugc.aweme.dpf.scenario.GCScenario;
import com.ss.android.ugc.aweme.dpf.scenario.ISearchBridge;
import com.ss.android.ugc.aweme.dpf.scenario.LiveScenario;
import com.ss.android.ugc.aweme.dpf.scenario.LowInteractiveTrigger;
import com.ss.android.ugc.aweme.dpf.scenario.LowInteractiveTriggerDelayStartAB;
import com.ss.android.ugc.aweme.dpf.scenario.LynxScenario;
import com.ss.android.ugc.aweme.dpf.scenario.MainThreadJankScenario;
import com.ss.android.ugc.aweme.dpf.session.ExpMapSession;
import com.ss.android.ugc.aweme.dpf.session.JITPrecompileAdjConfig;
import com.ss.android.ugc.aweme.dpf.session.MemoryLevelAdjConfig;
import com.ss.android.ugc.aweme.dpf.session.ThreadPrioAdjConfig;
import com.ss.android.ugc.aweme.dpf.session.ThreadPrioProtectConfig;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.nita.inflate.DynamicInflateService;
import com.ss.android.ugc.aweme.player.dasp.DaspPlayerListeners;
import com.ss.android.ugc.aweme.power.monitor.PowerMonitorService;
import com.ss.android.ugc.aweme.service.HomepageComplexServiceImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes21.dex */
public final class DynamicPerformanceManagerTask implements LegoTask {
    public static InterfaceC1272120j6F a;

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

    /* loaded from: classes.dex */
    public static abstract class BackgroundTask implements LegoTask {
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
    }

    /* loaded from: classes.dex */
    public static abstract class BootFinishTask implements LegoTask {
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
            return WorkType.BOOT_FINISH;
        }
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.BACKGROUND;
    }

    /* JADX WARN: Type inference failed for: r2v10, types: [X.0jDO] */
    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(final Context context) {
        ISearchBridge iSearchBridgeLIZIZ;
        if (context != null) {
            SmartService service = SmartServiceManager.Companion.instance().getService("smart_art_prf_score");
            if (service != null) {
                service.LIZIZ(new C1276700jDd(context));
            }
            C1276310jD0 c1276310jD0 = new C1276310jD0(context);
            HomepageComplexServiceImpl.LIZ().LJFF().LIZJ(c1276310jD0);
            C1275880jCJ.LJII.add(c1276310jD0);
            a = c1276310jD0;
            final float floatValue = ABManager.getInstance().getFloatValue(true, "douyin_global_perflock_time_ctl_ab", 31744, 1.0f);
            if (floatValue != 1.0f) {
                C1268490j0O c1268490j0O = C1268490j0O.LIZ;
                final ?? r2 = new AbstractC1268410j0G(floatValue) { // from class: X.0jDO
                    public final float LIZ;

                    {
                        this.LIZ = 1.0f;
                        this.LIZ = floatValue;
                    }

                    @Override // X.AbstractC1268410j0G
                    public final int LIZ(ScenarioAndActionContext scenarioAndActionContext) {
                        float f = this.LIZ;
                        if (f != 1.0f) {
                            PerfLockBooster.setsGlobalBoostControlLevel(f);
                            return 0;
                        }
                        return 0;
                    }
                };
                c1268490j0O.getClass();
                C1268490j0O.LIZIZ.LIZIZ().post(new Runnable() { // from class: X.0jDN
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        r2.LIZ(C1268490j0O.LIZIZ);
                    }
                });
            }
            int intValue = ABManager.getInstance().getIntValue(true, "douyin_main_gc_callback_ctl_ab", 31744, 0);
            if (intValue == 1) {
                GCMonitor.getInstance().addListener(new GCScenario());
            } else if (intValue == 2) {
                Lego.Transaction transaction = Lego.INSTANCE.transaction();
                transaction.add((LegoTask) new BootFinishTask() { // from class: com.ss.android.ugc.aweme.legoImp.task.DynamicPerformanceManagerTask$doDynamicOptimize$1
                    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
                    public final void run(Context context2) {
                        Intrinsics.checkNotNullParameter(context2, "context");
                        GCMonitor.getInstance().addListener(new GCScenario());
                    }
                });
                transaction.commit();
            }
            final C1276410jDA c1276410jDA = new C1276410jDA(context);
            DaspPlayerListeners.LIZ.add(new DaspPlayerListeners.PlayerDemandListener(c1276410jDA) { // from class: X.0jD1
                public final C1276410jDA LIZ;

                {
                    this.LIZ = c1276410jDA;
                }

                @Override // com.ss.android.ugc.aweme.player.dasp.DaspPlayerListeners.PlayerDemandListener
                public final void LIZ(DaspPlayerListeners.PlayerDemandListener.DemandType type, int i) {
                    boolean z;
                    Intrinsics.checkNotNullParameter(type, "type");
                    final C1276410jDA c1276410jDA2 = this.LIZ;
                    if (c1276410jDA2 != null && type == DaspPlayerListeners.PlayerDemandListener.DemandType.Default) {
                        Intrinsics.checkNotNull(c1276410jDA2);
                        HashMap map = new HashMap();
                        map.put("demand", Integer.valueOf(i));
                        c1276410jDA2.LJJJIL().LJ("on_player_demand", map);
                        if (i == 100) {
                            c1276410jDA2.LJJJIL().LJ("on_player_demand_high", null);
                            c1276410jDA2.onEvent("PlayerDemandScenario", 0, "onPlayerDemandHigh", null);
                        } else if (i == 50) {
                            c1276410jDA2.LJJJIL().LJ("on_player_demand_normal", null);
                            c1276410jDA2.onEvent("PlayerDemandScenario", 0, "onPlayerDemandNormal", null);
                        } else if (i == 10) {
                            c1276410jDA2.LJJJIL().LJ("on_player_demand_low", null);
                            c1276410jDA2.onEvent("PlayerDemandScenario", 0, "onPlayerDemandLow", null);
                        }
                        C1276470jDG c1276470jDG = (C1276470jDG) ABManager.getInstance().getValueSafely(true, "douyin_task_player_demand_ab", 31744, C1276470jDG.class, null);
                        if (c1276470jDG != null && c1276470jDG.LIZ) {
                            int i2 = c1276470jDG.LIZJ;
                            if (i2 > 0 && i == 100) {
                                C1268490j0O.LIZ.getClass();
                                C1268490j0O.LIZ(i2);
                            }
                            if (c1276410jDA2.b == null) {
                                c1276410jDA2.b = C1275950jCQ.LIZ(c1276470jDG.LIZIZ);
                            }
                            if (c1276410jDA2.c == null) {
                                c1276410jDA2.c = C1275950jCQ.LIZ(c1276470jDG.LIZLLL);
                            }
                            List<C1275930jCO> list = c1276410jDA2.b;
                            if (list != null && c1276410jDA2.c != null && !((ArrayList) list).isEmpty() && !((ArrayList) c1276410jDA2.c).isEmpty()) {
                                ArrayList arrayList = new ArrayList();
                                if (c1276410jDA2.a != null && !TaskScheduler.isDataPopulated()) {
                                    C1268460j0L c1268460j0L = new C1268460j0L();
                                    c1268460j0L.LIZIZ(new Runnable() { // from class: X.0jDC
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            TaskScheduler.populateDatas(c1276410jDA2.a);
                                        }
                                    });
                                    arrayList.add(c1268460j0L);
                                    c1276410jDA2.LJJJI(arrayList);
                                    return;
                                }
                                if (!TaskScheduler.isDataPopulated()) {
                                    return;
                                }
                                if (i == 100) {
                                    arrayList.add(new C1275940jCP(c1276410jDA2.b));
                                } else if (i == 50) {
                                    arrayList.add(new C1275940jCP(c1276410jDA2.c));
                                } else if (i == 10) {
                                    C1276520jDL c1276520jDLLIZ = C1276520jDL.LIZ();
                                    synchronized (c1276520jDLLIZ) {
                                        z = c1276520jDLLIZ.LIZ;
                                    }
                                    if (!z && (c1276470jDG.LJ & 1) == 1) {
                                        arrayList.add(new C1272300j6X(c1276410jDA2.a, -19));
                                    }
                                }
                                c1276410jDA2.LJJJI(arrayList);
                            }
                        }
                    }
                }
            });
            C1268490j0O.LIZ.getClass();
            ScenarioAndActionContext scenarioAndActionContext = C1268490j0O.LIZIZ;
            scenarioAndActionContext.getClass();
            scenarioAndActionContext.LIZJ = context;
            if (((Boolean) AnrScenarioAB.LIZ.getValue()).booleanValue()) {
                C1272530j6u c1272530j6u = new C1272530j6u(context);
                C1268490j0O.LIZLLL.put("AnrScenario", c1272530j6u);
                AnrManager.getInstance().registerListener(c1272530j6u);
            }
            if (((Boolean) SearchScenarioAB.LIZ.getValue()).booleanValue()) {
                C1276770jDk c1276770jDk = new C1276770jDk();
                C1268490j0O.LIZLLL.put(c1276770jDk.a, c1276770jDk);
                Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISearchBridge.class, false);
                if (serviceFromMap != null) {
                    iSearchBridgeLIZIZ = (ISearchBridge) serviceFromMap;
                } else {
                    iSearchBridgeLIZIZ = SearchBridgeImpl.LIZIZ();
                }
                iSearchBridgeLIZIZ.LIZ(c1276770jDk);
            }
            IPerformanceOptFlavorService iPerformanceOptFlavorServiceLJII = DefaultPerformanceOptFlavorService.LJII();
            HashMap<String, AbstractC1268480j0N> map = C1268490j0O.LIZLLL;
            iPerformanceOptFlavorServiceLJII.LJ(map);
            C1268510j0Q c1268510j0Q = new C1268510j0Q(0);
            map.put("ActivityLifecycleScenario", c1268510j0Q);
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
            ((Application) applicationContext).registerActivityLifecycleCallbacks(c1268510j0Q);
            if (((Boolean) LowInteractiveScenarioAB.LIZ.getValue()).booleanValue()) {
                scenarioAndActionContext.LIZIZ().postDelayed(new Runnable() { // from class: X.0jDW
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        LowInteractiveTrigger.LIZ();
                    }
                }, ((Number) LowInteractiveTriggerDelayStartAB.LIZ.getValue()).intValue());
            }
            if (Build.VERSION.SDK_INT >= 29) {
                try {
                    C1276560jDP c1276560jDP = new C1276560jDP(context);
                    map.put("ADPFThermalScenario", c1276560jDP);
                    Object systemService = context.getSystemService("power");
                    Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.PowerManager");
                    ((PowerManager) systemService).addThermalStatusListener(c1276560jDP);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dp.dyn46", "regsce5", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            if (((Boolean) LiveScenarioAB.LIZ.getValue()).booleanValue()) {
                LiveScenario liveScenario = new LiveScenario();
                C1268490j0O.LIZLLL.put(liveScenario.a, liveScenario);
                C063V.LIZ.add(liveScenario);
            }
            C1276570jDQ c1276570jDQ = new C1276570jDQ();
            HashMap<String, AbstractC1268480j0N> map2 = C1268490j0O.LIZLLL;
            map2.put("MemoryStateScenario", c1276570jDQ);
            C1272570j6y c1272570j6yLIZ = C1272570j6y.LIZ();
            synchronized (c1272570j6yLIZ) {
                if (!c1272570j6yLIZ.LIZ.contains(c1276570jDQ)) {
                    c1272570j6yLIZ.LIZ.add(c1276570jDQ);
                }
            }
            map2.put("CpuStateScenario", new AbstractC1268480j0N() { // from class: X.0jDV
                @Override // X.InterfaceC1268310j06
                public final String name() {
                    return "CpuStateScenario";
                }
            });
            if (((Boolean) CommentScenarioAB.LIZ.getValue()).booleanValue()) {
                C1276610jDU c1276610jDU = new C1276610jDU();
                map2.put(c1276610jDU.a, c1276610jDU);
            }
            if (((Boolean) FeedScenarioAB.LIZ.getValue()).booleanValue()) {
                C1276660jDZ c1276660jDZ = new C1276660jDZ();
                map2.put(c1276660jDZ.a, c1276660jDZ);
                FeedEventCenter feedEventCenter = FeedEventCenter.LIZ;
                FeedEventCenter.LIZIZ.add(c1276660jDZ);
            }
            if (((Boolean) PowerAbnormalAB.LIZ.getValue()).booleanValue()) {
                C1276580jDR c1276580jDR = new C1276580jDR();
                map2.put(c1276580jDR.a, c1276580jDR);
                PowerMonitorService.LIZJ().LIZ(c1276580jDR);
            }
            if (((Boolean) NetworkStatAB.LIZ.getValue()).booleanValue()) {
                C1276670jDa c1276670jDa = new C1276670jDa();
                map2.put("NetworkScenario", c1276670jDa);
                NetworkStateManager.getInstance().registerChangeListener(c1276670jDa);
            }
            if (a != null) {
                Lego lego = Lego.INSTANCE;
                Lego.Transaction transaction2 = lego.transaction();
                transaction2.add((LegoTask) new BootFinishTask() { // from class: com.ss.android.ugc.aweme.legoImp.task.DynamicPerformanceManagerTask$run$1$1
                    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
                    public final void run(Context context2) {
                        Intrinsics.checkNotNullParameter(context2, "context");
                        InterfaceC1272120j6F interfaceC1272120j6F = DynamicPerformanceManagerTask.a;
                        if (interfaceC1272120j6F != null) {
                            interfaceC1272120j6F.LJJ(context);
                        }
                        C1268490j0O c1268490j0O2 = C1268490j0O.LIZ;
                        Context context3 = context;
                        c1268490j0O2.getClass();
                        Intrinsics.checkNotNullParameter(context3, "context");
                        C1272100j6D c1272100j6D = new C1272100j6D();
                        HashMap<String, AbstractC1268240izz> map3 = C1268490j0O.LJ;
                        map3.put("PerflockBoostSession", c1272100j6D);
                        c1272100j6D.c = context3;
                        map3.put("SmartGCSession", new AbstractC1268260j01() { // from class: X.0j6A
                            public static boolean c;

                            @Override // X.InterfaceC1268310j06
                            public final String name() {
                                return "SmartGCSession";
                            }

                            @Override // X.AbstractC1268270j02, X.AbstractC1268240izz
                            public final void LIZIZ() {
                                if (!c) {
                                    super.LIZIZ();
                                    c = true;
                                }
                            }

                            @Override // X.AbstractC1268270j02
                            public final JsonObject LIZJ() {
                                JsonObject jsonObject = SmartGCAB.HeapGCAdjustAB.LIZ;
                                return (JsonObject) SmartGCAB.HeapGCAdjustAB.LIZIZ.getValue();
                            }

                            @Override // X.AbstractC1268270j02
                            public final AbstractC1268410j0G LIZLLL(JsonObject value, String key) {
                                Intrinsics.checkNotNullParameter(key, "key");
                                Intrinsics.checkNotNullParameter(value, "value");
                                return LJII(value, key);
                            }

                            public final AbstractC1268410j0G LJII(JsonObject value, String key) {
                                Intrinsics.checkNotNullParameter(key, "key");
                                Intrinsics.checkNotNullParameter(value, "value");
                                ArrayList arrayList = new ArrayList();
                                ServiceManager.get();
                                Set setCom_ss_android_ugc_aweme_dpf_model_IActionFactory = MonsterSingleTon.com_ss_android_ugc_aweme_dpf_model_IActionFactory(false);
                                Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_dpf_model_IActionFactory, "getServices(...)");
                                ArrayList arrayList2 = new ArrayList();
                                for (Object obj : setCom_ss_android_ugc_aweme_dpf_model_IActionFactory) {
                                    LinkedHashSet<String> linkedHashSet = SmartGCAB.LIZ;
                                    if (SmartGCAB.LIZ.contains(((IActionFactory) obj).getKey())) {
                                        arrayList2.add(obj);
                                    }
                                }
                                Iterator it = arrayList2.iterator();
                                while (it.hasNext()) {
                                    IActionFactory iActionFactory = (IActionFactory) it.next();
                                    JsonElement jsonElement = value.get(iActionFactory.getKey());
                                    if (jsonElement != null) {
                                        if (jsonElement.isJsonObject()) {
                                            JsonObject asJsonObject = jsonElement.getAsJsonObject();
                                            Intrinsics.checkNotNullExpressionValue(asJsonObject, "getAsJsonObject(...)");
                                            arrayList.add(iActionFactory.LIZIZ(asJsonObject));
                                        } else if (jsonElement.isJsonPrimitive()) {
                                            JsonPrimitive asJsonPrimitive = jsonElement.getAsJsonPrimitive();
                                            Intrinsics.checkNotNullExpressionValue(asJsonPrimitive, "getAsJsonPrimitive(...)");
                                            arrayList.add(iActionFactory.LIZ(asJsonPrimitive));
                                        }
                                    }
                                }
                                return new ListWrapperAction(arrayList);
                            }

                            @Override // X.AbstractC1268260j01
                            public final AbstractC1268410j0G LJFF(String signal, List<Float> range, JsonObject value) {
                                Intrinsics.checkNotNullParameter(signal, "signal");
                                Intrinsics.checkNotNullParameter(range, "range");
                                Intrinsics.checkNotNullParameter(value, "value");
                                return LJII(value, signal);
                            }

                            @Override // X.AbstractC1268260j01
                            public final AbstractC1268410j0G LJI(String signal, JsonObject value, String flatKey) {
                                Intrinsics.checkNotNullParameter(signal, "signal");
                                Intrinsics.checkNotNullParameter(flatKey, "flatKey");
                                Intrinsics.checkNotNullParameter(value, "value");
                                return LJII(value, signal);
                            }
                        });
                        C1272370j6e c1272370j6e = new C1272370j6e();
                        map3.put("JatoOptSession", c1272370j6e);
                        c1272370j6e.b = context3;
                        C1272010j64 c1272010j64 = new C1272010j64();
                        map3.put("SmartJITSession", c1272010j64);
                        c1272010j64.c = context3;
                        map3.put("ThreadPrioAdjSession2", new AbstractC1268270j02() { // from class: X.0j6c
                            @Override // X.AbstractC1268270j02
                            public final JsonObject LIZJ() {
                                JsonObject jsonObject = ThreadPrioAdjConfig.LIZ;
                                return (JsonObject) ThreadPrioAdjConfig.LIZJ.getValue();
                            }

                            @Override // X.AbstractC1268270j02
                            public final AbstractC1268410j0G LIZLLL(JsonObject value, String key) {
                                Intrinsics.checkNotNullParameter(key, "key");
                                Intrinsics.checkNotNullParameter(value, "value");
                                return new C1272480j6p(JsonObjectExtensionKt.LJFF(value, "thread_config"), JsonObjectExtensionKt.LJ(value, "priority", 0));
                            }
                        });
                        map3.put("ThreadPrioProtectSession", new AbstractC1268270j02() { // from class: X.0j6d
                            @Override // X.AbstractC1268270j02
                            public final JsonObject LIZJ() {
                                JsonObject jsonObject = ThreadPrioProtectConfig.LIZ;
                                return (JsonObject) ThreadPrioProtectConfig.LIZJ.getValue();
                            }

                            @Override // X.AbstractC1268270j02
                            public final AbstractC1268410j0G LIZLLL(JsonObject value, String key) {
                                Intrinsics.checkNotNullParameter(key, "key");
                                Intrinsics.checkNotNullParameter(value, "value");
                                return new C1275920jCN(JsonObjectExtensionKt.LJFF(value, "thread_config"));
                            }
                        });
                        map3.put("ExpMapSession", new ExpMapSession());
                        map3.put("JITPrecompileSession", new AbstractC1268270j02() { // from class: X.0j0J
                            @Override // X.AbstractC1268270j02
                            public final JsonObject LIZJ() {
                                JsonObject jsonObject = JITPrecompileAdjConfig.LIZ;
                                return (JsonObject) JITPrecompileAdjConfig.LIZIZ.getValue();
                            }

                            @Override // X.AbstractC1268270j02
                            public final AbstractC1268410j0G LIZLLL(JsonObject value, String key) {
                                Intrinsics.checkNotNullParameter(key, "key");
                                Intrinsics.checkNotNullParameter(value, "value");
                                if (value.has("class_list")) {
                                    try {
                                        JsonArray asJsonArray = value.getAsJsonArray("class_list");
                                        if (asJsonArray != null) {
                                            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(asJsonArray, 10));
                                            Iterator<JsonElement> it = asJsonArray.iterator();
                                            while (it.hasNext()) {
                                                arrayList.add(it.next().getAsString());
                                            }
                                            return new JITPrecompileAction(arrayList);
                                        }
                                        return new JITPrecompileAction(CollectionsKt__CollectionsKt.emptyList());
                                    } catch (Exception e2) {
                                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.dp.ses.JITPrecompileSession", "parseAction", "java/lang/Exception", ProfileManager.VERSION);
                                        return new C1268460j0L();
                                    }
                                }
                                return new C1268460j0L();
                            }
                        });
                        map3.put("MemoryLevelSession", new AbstractC1268260j01() { // from class: X.0j67
                            @Override // X.InterfaceC1268310j06
                            public final String name() {
                                return "MemoryLevelSession";
                            }

                            @Override // X.AbstractC1268270j02
                            public final JsonObject LIZJ() {
                                JsonObject jsonObject = MemoryLevelAdjConfig.LIZ;
                                return (JsonObject) MemoryLevelAdjConfig.LIZIZ.getValue();
                            }

                            @Override // X.AbstractC1268270j02
                            public final AbstractC1268410j0G LIZLLL(JsonObject value, String key) {
                                Intrinsics.checkNotNullParameter(key, "key");
                                Intrinsics.checkNotNullParameter(value, "value");
                                return new C1272060j69();
                            }

                            @Override // X.AbstractC1268260j01
                            public final AbstractC1268410j0G LJFF(String signal, List<Float> range, final JsonObject value) {
                                Intrinsics.checkNotNullParameter(signal, "signal");
                                Intrinsics.checkNotNullParameter(range, "range");
                                Intrinsics.checkNotNullParameter(value, "value");
                                if (range.isEmpty()) {
                                    return new C1272060j69();
                                }
                                if (Intrinsics.areEqual(range, this.b)) {
                                    C1272020j65 c1272020j65 = new C1272020j65();
                                    if (value.has("thread")) {
                                        final JsonObject asJsonObject = value.getAsJsonObject("thread");
                                        c1272020j65.LIZIZ(new Runnable() { // from class: X.0j6m
                                            public CallbackRunnable _d_p;

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                JsonObject jsonObject = asJsonObject;
                                                Intrinsics.checkNotNull(jsonObject);
                                                List<C1275930jCO> listLIZ = C1275950jCQ.LIZ(JsonObjectExtensionKt.LJFF(jsonObject, "thread_config"));
                                                if (listLIZ == null) {
                                                    listLIZ = CollectionsKt__CollectionsKt.emptyList();
                                                }
                                                JsonObject jsonObject2 = asJsonObject;
                                                Intrinsics.checkNotNull(jsonObject2);
                                                ThreadPriorityManager.LIZIZ(JsonObjectExtensionKt.LJ(jsonObject2, "priority", 0), listLIZ);
                                            }
                                        });
                                    }
                                    return c1272020j65;
                                }
                                ((Number) CollectionsKt___CollectionsKt.first((List) range)).floatValue();
                                ((Number) CollectionsKt___CollectionsKt.last((List) range)).floatValue();
                                C1272020j65 c1272020j652 = new C1272020j65();
                                if (value.has("thread")) {
                                    final JsonObject asJsonObject2 = value.getAsJsonObject("thread");
                                    c1272020j652.LIZIZ(new Runnable() { // from class: X.0j6n
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            JsonObject jsonObject = asJsonObject2;
                                            Intrinsics.checkNotNull(jsonObject);
                                            List<C1275930jCO> listLIZ = C1275950jCQ.LIZ(JsonObjectExtensionKt.LJFF(jsonObject, "thread_config"));
                                            if (listLIZ == null) {
                                                listLIZ = CollectionsKt__CollectionsKt.emptyList();
                                            }
                                            ThreadPriorityManager.LIZIZ(JsonObjectExtensionKt.LJ(value, "priority", 0), listLIZ);
                                        }
                                    });
                                }
                                return c1272020j652;
                            }

                            @Override // X.AbstractC1268260j01
                            public final AbstractC1268410j0G LJI(String signal, JsonObject value, String flatKey) {
                                final C1IOK c1iok;
                                Intrinsics.checkNotNullParameter(signal, "signal");
                                Intrinsics.checkNotNullParameter(flatKey, "flatKey");
                                Intrinsics.checkNotNullParameter(value, "value");
                                C1272020j65 c1272020j65 = new C1272020j65();
                                if (value.has("thread")) {
                                    final JsonObject asJsonObject = value.getAsJsonObject("thread");
                                    c1272020j65.LIZIZ(new Runnable() { // from class: X.0j6o
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            JsonObject jsonObject = asJsonObject;
                                            Intrinsics.checkNotNull(jsonObject);
                                            List<C1275930jCO> listLIZ = C1275950jCQ.LIZ(JsonObjectExtensionKt.LJFF(jsonObject, "thread_config"));
                                            if (listLIZ == null) {
                                                listLIZ = CollectionsKt__CollectionsKt.emptyList();
                                            }
                                            JsonObject jsonObject2 = asJsonObject;
                                            Intrinsics.checkNotNull(jsonObject2);
                                            ThreadPriorityManager.LIZIZ(JsonObjectExtensionKt.LJ(jsonObject2, "priority", 0), listLIZ);
                                        }
                                    });
                                }
                                if (value.has("fresco")) {
                                    JsonObject frescoConfig = value.getAsJsonObject("fresco");
                                    Intrinsics.checkNotNull(frescoConfig);
                                    Intrinsics.checkNotNullParameter(frescoConfig, "frescoConfig");
                                    try {
                                        c1iok = (C1IOK) new Gson().fromJson((JsonElement) frescoConfig, C1IOK.class);
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.dp.ses.fre.FrescoMemoryCacheManager", "parseFrescoMemoryLevelConfig", "java/lang/Throwable", ProfileManager.VERSION);
                                        c1iok = null;
                                    }
                                    c1272020j65.LIZIZ(new Runnable() { // from class: X.0j68
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            C1IOI.LJI = c1iok;
                                            if (C1IOI.LIZIZ().LJ()) {
                                                Fresco.getImagePipeline().clearBitmapMemoryCaches();
                                            }
                                        }
                                    });
                                }
                                return c1272020j65;
                            }
                        });
                        map3.put("DexReclaimSession", new AbstractC1268270j02() { // from class: X.0j6P
                            @Override // X.AbstractC1268270j02
                            public final JsonObject LIZJ() {
                                JsonObject jsonObject = DexReclaimAB$DexReclaimSessionConfig.LIZ;
                                return (JsonObject) DexReclaimAB$DexReclaimSessionConfig.LIZIZ.getValue();
                            }

                            /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.Object] */
                            @Override // X.AbstractC1268270j02
                            public final AbstractC1268410j0G LIZLLL(JsonObject value, String key) {
                                Intrinsics.checkNotNullParameter(key, "key");
                                Intrinsics.checkNotNullParameter(value, "value");
                                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                                ?? FromJson = GsonProtectorUtils.fromJson(new Gson(), (JsonElement) value, (Class<??>) C2372721Hnf.class);
                                Intrinsics.checkNotNullExpressionValue(FromJson, "fromJson(...)");
                                objectRef.element = FromJson;
                                C1272020j65 c1272020j65 = new C1272020j65();
                                c1272020j65.LIZIZ(new Runnable() { // from class: X.1Hne
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        if (objectRef.element.LIZJ() > 0) {
                                            PrePageFaultOpt.reclaimCodeItem(objectRef.element.LIZJ());
                                        }
                                        if (objectRef.element.LIZIZ()) {
                                            PrePageFaultOpt.munlockInBackground();
                                        }
                                        if (objectRef.element.LIZ() > 0) {
                                            PrePageFaultOpt.mlockCodeItem(objectRef.element.LIZ());
                                        }
                                    }
                                });
                                return c1272020j65;
                            }
                        });
                        map3.put("ml#ddpf_signal", new AbstractC1268270j02() { // from class: X.0j6I
                            @Override // X.AbstractC1268270j02
                            public final JsonObject LIZJ() {
                                JsonObject jsonObject;
                                if (!C1272160j6J.LIZIZ) {
                                    ABManager aBManager = ABManager.getInstance();
                                    JsonObject jsonObject2 = C1272160j6J.LIZ;
                                    JsonObject jsonObject3 = (JsonObject) aBManager.getValueSafely(true, "ddpf_signal_producer_experiment", 31744, JsonObject.class, jsonObject2);
                                    if (jsonObject3 != null) {
                                        jsonObject2 = jsonObject3;
                                    }
                                    JsonObject jsonObject4 = new JsonObject();
                                    Iterator<Map.Entry<String, JsonElement>> it = jsonObject2.entrySet().iterator();
                                    while (it.hasNext()) {
                                        JsonElement value = it.next().getValue();
                                        if ((value instanceof JsonObject) && (jsonObject = (JsonObject) value) != null) {
                                            for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
                                                String key = entry.getKey();
                                                Intrinsics.checkNotNull(key, "null cannot be cast to non-null type kotlin.String");
                                                String str = key;
                                                JsonElement value2 = entry.getValue();
                                                Intrinsics.checkNotNull(value2, "null cannot be cast to non-null type com.google.gson.JsonObject");
                                                JsonElement jsonElement = value2;
                                                if (!jsonObject4.has(str)) {
                                                    jsonObject4.add(str, jsonElement);
                                                }
                                            }
                                        }
                                    }
                                    C1272160j6J.LIZJ = jsonObject4;
                                    C1272160j6J.LIZIZ = true;
                                }
                                return C1272160j6J.LIZJ;
                            }

                            @Override // X.AbstractC1268270j02
                            public final AbstractC1268410j0G LIZLLL(JsonObject value, final String key) {
                                Intrinsics.checkNotNullParameter(key, "key");
                                Intrinsics.checkNotNullParameter(value, "value");
                                C1272020j65 c1272020j65 = new C1272020j65();
                                c1272020j65.LIZIZ(new Runnable() { // from class: X.0kAm
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        MLCommonService.Companion.getClass();
                                        C03W1.LIZ.onNotifyCommonEvent(key, new C19948512ue());
                                    }
                                });
                                return c1272020j65;
                            }
                        });
                        map3.put("DexCacheExpandSession", new AbstractC1268270j02() { // from class: X.0j6L
                            @Override // X.AbstractC1268270j02
                            public final JsonObject LIZJ() {
                                JsonObject jsonObject = DexCacheExpandAB$DexCacheExpandSessionConfig.LIZ;
                                return (JsonObject) DexCacheExpandAB$DexCacheExpandSessionConfig.LIZIZ.getValue();
                            }

                            /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.Object] */
                            @Override // X.AbstractC1268270j02
                            public final AbstractC1268410j0G LIZLLL(JsonObject value, String key) {
                                Intrinsics.checkNotNullParameter(key, "key");
                                Intrinsics.checkNotNullParameter(value, "value");
                                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                                ?? FromJson = GsonProtectorUtils.fromJson(new Gson(), (JsonElement) value, (Class<??>) C1272200j6N.class);
                                Intrinsics.checkNotNullExpressionValue(FromJson, "fromJson(...)");
                                objectRef.element = FromJson;
                                C1272020j65 c1272020j65 = new C1272020j65();
                                c1272020j65.LIZIZ(new Runnable() { // from class: X.0j6M
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        if (Build.VERSION.SDK_INT >= 34 && Process.is64Bit()) {
                                            if (objectRef.element.LIZ() > 0) {
                                                DexCacheExpandOpt.expand(objectRef.element.LIZ());
                                            } else {
                                                DexCacheExpandOpt.disableExpand();
                                            }
                                        }
                                    }
                                });
                                return c1272020j65;
                            }
                        });
                        C1268490j0O.LIZIZ.LIZIZ().post(new Runnable() { // from class: X.0j00
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                Iterator<Map.Entry<String, AbstractC1268240izz>> it = C1268490j0O.LJ.entrySet().iterator();
                                while (it.hasNext()) {
                                    it.next().getValue().LIZIZ();
                                }
                                C1268490j0O.LIZ.getClass();
                                C1268490j0O.LIZIZ.LJ("on_session_start", null);
                            }
                        });
                        if (((Boolean) LynxScenarioAB.LIZ.getValue()).booleanValue()) {
                            LynxScenario lynxScenario = new LynxScenario();
                            C1268490j0O.LIZLLL.put(lynxScenario.a, lynxScenario);
                        }
                        if (((Boolean) MainJankScenarioAB.LIZ.getValue()).booleanValue()) {
                            MainThreadJankScenario mainThreadJankScenario = new MainThreadJankScenario();
                            C1268490j0O.LIZLLL.put(mainThreadJankScenario.a, mainThreadJankScenario);
                        }
                        if (((Boolean) PathPredictScenarioAB.LIZ.getValue()).booleanValue()) {
                            C1268490j0O.LIZLLL.put("PathPredictScenario", new AbstractC1268480j0N() { // from class: X.0jDS
                                @Override // X.InterfaceC1268310j06
                                public final String name() {
                                    return "PathPredictScenario";
                                }

                                {
                                    SmartService service2 = SmartServiceManager.Companion.instance().getService("smart_user_activity_service");
                                    if (service2 != null) {
                                        service2.LIZIZ(new InterfaceC19956812vz() { // from class: X.0jDe
                                            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
                                            java.lang.NullPointerException
                                             */
                                            @Override // X.InterfaceC19956812vz
                                            public final void LJIIZILJ(SmartOutputData smartOutputData) {
                                                if (smartOutputData != null && smartOutputData.success()) {
                                                    String label = smartOutputData.getLabel();
                                                    Float fLIZ = smartOutputData.LIZ();
                                                    if (fLIZ != null) {
                                                        C1276590jDS c1276590jDS = this.a;
                                                        fLIZ.floatValue();
                                                        if (label == null) {
                                                            return;
                                                        }
                                                        switch (label.hashCode()) {
                                                            case 48:
                                                                if (label.equals("0")) {
                                                                    fLIZ.floatValue();
                                                                    c1276590jDS.getClass();
                                                                    break;
                                                                }
                                                                break;
                                                            case 49:
                                                                if (label.equals(ProfileManager.VERSION)) {
                                                                    fLIZ.floatValue();
                                                                    c1276590jDS.getClass();
                                                                    DynamicInflateService.INSTANCE.inflateForName(CollectionsKt__CollectionsJVMKt.listOf("common_feed_item_feed"));
                                                                    break;
                                                                }
                                                                break;
                                                            case 50:
                                                                if (label.equals("2")) {
                                                                    fLIZ.floatValue();
                                                                    c1276590jDS.getClass();
                                                                    break;
                                                                }
                                                                break;
                                                        }
                                                    }
                                                }
                                            }
                                        });
                                    }
                                }
                            });
                        }
                    }
                });
                transaction2.commit();
                Lego.Transaction transaction3 = lego.transaction();
                transaction3.add((LegoTask) new BackgroundTask() { // from class: com.ss.android.ugc.aweme.legoImp.task.DynamicPerformanceManagerTask$run$1$2
                    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
                    public final void run(Context context2) {
                        Intrinsics.checkNotNullParameter(context2, "context");
                        InterfaceC1272120j6F interfaceC1272120j6F = DynamicPerformanceManagerTask.a;
                        if (interfaceC1272120j6F != null) {
                            interfaceC1272120j6F.LJIJJ(context);
                        }
                    }
                });
                transaction3.commit();
            }
        }
    }
}
