package com.ss.android.ugc.aweme.legoImp.task;

import X.C1257400iiV;
import X.C1257410iiW;
import X.C1257420iiX;
import X.C20016313Di;
import X.C997103oM;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.aweme.smart_client_api.experiment.SmartClientExperiment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.pitaya.api.PitayaProxy;
import com.bytedance.pitaya.api.bean.PTYProxySetting;
import com.bytedance.pitaya.api.mutilinstance.HostSetupWatcher;
import com.bytedance.pitaya.api.mutilinstance.LiteHostSetupWatcher;
import com.bytedance.pitaya.api.mutilinstance.PreHostSetupWatcher;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.awemepaas_adapt.DouyinLauncherFlavorService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.main.smartclient.SmartClientPluginInitHelper;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class PitayaProxyInitTask implements LegoTask {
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
        return DouyinLauncherFlavorService.LJJ().LJIL();
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        boolean zLIZ;
        int iLJ;
        boolean zLIZLLL;
        long jLIZIZ;
        long jLIZJ;
        double d;
        ABManager aBManager = ABManager.getInstance();
        C1257400iiV c1257400iiV = C1257410iiW.LIZ;
        C1257400iiV c1257400iiV2 = (C1257400iiV) aBManager.getValueSafely(true, "pitaya_proxy_initialization_config", 31744, C1257400iiV.class, c1257400iiV);
        if (c1257400iiV2 != null) {
            zLIZ = c1257400iiV2.LIZ();
        } else {
            zLIZ = c1257400iiV.LIZ();
        }
        if (zLIZ) {
            C1257400iiV c1257400iiV3 = (C1257400iiV) ABManager.getInstance().getValueSafely(true, "pitaya_proxy_initialization_config", 31744, C1257400iiV.class, c1257400iiV);
            if (c1257400iiV3 != null) {
                jLIZIZ = c1257400iiV3.LIZIZ();
            } else {
                jLIZIZ = c1257400iiV.LIZIZ();
            }
            C1257400iiV c1257400iiV4 = (C1257400iiV) ABManager.getInstance().getValueSafely(true, "pitaya_proxy_initialization_config", 31744, C1257400iiV.class, c1257400iiV);
            if (c1257400iiV4 != null) {
                jLIZJ = c1257400iiV4.LIZJ();
            } else {
                jLIZJ = c1257400iiV.LIZJ();
            }
            C20016313Di.LIZ = jLIZJ;
            if (AppContextManager.INSTANCE.getUpdateVersionCode() % 10000 == 9900) {
                d = 2.0E-4d;
            } else {
                d = 0.02d;
            }
            if (Random.Default.nextDouble() < d) {
                new PthreadTimer("SmartClientCoverStatics").scheduleAtFixedRate(new TransmitTimerTask() { // from class: X.13Dh
                    public CallbackRunnable _d_p;

                    @Override // java.util.TimerTask, java.lang.Runnable
                    public final void run() {
                        try {
                            StackCarrier.replay(this);
                            LIZ();
                        } finally {
                            StackCarrier.restore(this);
                        }
                    }

                    public static void LIZ() {
                        if (!AppMonitor.INSTANCE.isAppBackground()) {
                            C20016313Di.LIZIZ++;
                            if (!PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId())).isReady()) {
                                C20016313Di.LIZJ++;
                            } else if (HostSetupWatcher.INSTANCE.isHostSetup()) {
                                C20016313Di.LJFF++;
                                C20016313Di.LJ++;
                                C20016313Di.LIZLLL++;
                            } else if (LiteHostSetupWatcher.INSTANCE.isLiteHostSetup()) {
                                C20016313Di.LJ++;
                                C20016313Di.LIZLLL++;
                            } else if (PreHostSetupWatcher.INSTANCE.isPreHostSetup()) {
                                C20016313Di.LIZLLL++;
                            }
                            if (C20016313Di.LIZIZ % C20016313Di.LIZ == 0) {
                                try {
                                    TrackerAttributionWrapper.appLogNewUtilsOnEventV3("pitaya_coverage", new JSONObject().put("unready_count", C20016313Di.LIZJ).put("lite_ready_count", C20016313Di.LJ).put("normal_ready_count", C20016313Di.LJFF).put("pre_ready_count", C20016313Di.LIZLLL).put("total_count", C20016313Di.LIZIZ).put("is_open", SmartClientExperiment.isOpenSmartClient()).put("has_try_load", SmartClientPluginInitHelper.INSTANCE.hasTryLoadPitaya()), "com.ss.android.ugc.aweme.main.smartclient.SmartClientCoverStatics", "com.ss.android.ugc.aweme.main.smartclient.SmartClientCoverStatics", "reportStatistics", "()V", "0");
                                    C20016313Di.LIZIZ = 0;
                                    C20016313Di.LIZJ = 0;
                                    C20016313Di.LJ = 0;
                                    C20016313Di.LJFF = 0;
                                    C20016313Di.LIZLLL = 0;
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mai.sma12.sma46", "rsta12", "java/lang/Exception", ProfileManager.VERSION);
                                    C20016313Di.LIZIZ = 0;
                                    C20016313Di.LIZJ = 0;
                                    C20016313Di.LJ = 0;
                                    C20016313Di.LJFF = 0;
                                    C20016313Di.LIZLLL = 0;
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                }
                            }
                        }
                    }
                }, 0L, jLIZIZ);
            }
        }
        if (context != null) {
            if (C1257420iiX.LIZ == null) {
                try {
                    C1257420iiX.LIZ = Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "pitaya_proxy_init_switch", 31744, false));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.aw.sma1.ex.pit6", "gpipro3inena2", "java/lang/Exception", ProfileManager.VERSION);
                    C1257420iiX.LIZ = null;
                    return;
                }
            }
            Boolean bool = C1257420iiX.LIZ;
            Intrinsics.checkNotNull(bool, "null cannot be cast to non-null type kotlin.Boolean");
            if (bool.booleanValue()) {
                PTYProxySetting pTYProxySetting = new PTYProxySetting(true);
                pTYProxySetting.setApplogProxyEnabled(true);
                pTYProxySetting.setFeatureStoreProxyEnabled(false);
                ABManager aBManager2 = ABManager.getInstance();
                C1257400iiV c1257400iiV5 = C1257410iiW.LIZ;
                C1257400iiV c1257400iiV6 = (C1257400iiV) aBManager2.getValueSafely(true, "pitaya_proxy_initialization_config", 31744, C1257400iiV.class, c1257400iiV5);
                if (c1257400iiV6 != null) {
                    iLJ = c1257400iiV6.LJ();
                } else {
                    iLJ = c1257400iiV5.LJ();
                }
                pTYProxySetting.setMaxApplogEventCacheNum(iLJ);
                PitayaProxy.init(AppContextManager.INSTANCE.getApplicationContext(), pTYProxySetting);
                long jCurrentTimeMillis = System.currentTimeMillis() - C997103oM.LIZ.LJIIIIZZ;
                C1257400iiV c1257400iiV7 = (C1257400iiV) ABManager.getInstance().getValueSafely(true, "pitaya_proxy_initialization_config", 31744, C1257400iiV.class, c1257400iiV5);
                if (c1257400iiV7 != null) {
                    zLIZLLL = c1257400iiV7.LIZLLL();
                } else {
                    zLIZLLL = c1257400iiV5.LIZLLL();
                }
                if (zLIZLLL) {
                    TrackerAttributionWrapper.appLogNewUtilsOnEventV3("pitaya_proxy_ready", new JSONObject().put("duration", jCurrentTimeMillis).put("delay_time", -1).put("task_priority", -1), "com.ss.android.ugc.aweme.legoImp.task.PitayaProxyInitTask", "com.ss.android.ugc.aweme.legoImp.task.PitayaProxyInitTask", "run", "(Landroid/content/Context;)V", "0");
                }
            }
        }
    }
}
