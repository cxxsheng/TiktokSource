package com.ss.android.ugc.aweme.launch;

import X.C01LP;
import X.C1275410jBY;
import X.C1528750pmA;
import X.C16PI;
import X.C16PJ;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.Forest;
import com.bytedance.forest.model.RequestOperation;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.forest.model.Response;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.aweme.cube.Cube;
import com.bytedance.ies.ugc.aweme.cube.api.i.ICubeGlobalListener;
import com.bytedance.ies.ugc.aweme.cube.preload.Type;
import com.bytedance.ies.ugc.aweme.poi.toolkit.res.ResLoader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.poi.anchor.settings.PoiVideoGeckoPrefetchConfig;
import com.ss.android.ugc.aweme.poi.anchor.settings.PoiVideoSetting;
import com.ss.android.ugc.aweme.poi.anchor.settings.PoiVideoSettingEntity;
import com.ss.android.ugc.aweme.poi.experiment.LocalLifeTemplatePreOptimizeExperiment;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS389S0000000_31;

/* loaded from: classes26.dex */
public class BasePoiLynxPreloadTask implements LegoTask {
    public static final AtomicBoolean a = new AtomicBoolean();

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
    public /* synthetic */ String key() {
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
    public final /* synthetic */ int targetProcess() {
        return LegoComponent.CC.$default$targetProcess(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public WorkType type() {
        return WorkType.BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public void run(Context context) {
        boolean z;
        PoiVideoGeckoPrefetchConfig poiVideoGeckoPrefetchConfigLJIILIIL;
        Boolean enableGeckoPrefetchOnLaunch;
        boolean zBooleanValue;
        String[] strArrLJJIJ;
        Type type;
        Boolean boolLJJIIJ;
        Boolean boolLJJII;
        boolean zBooleanValue2 = true;
        if (!a.compareAndSet(false, true)) {
            return;
        }
        String[] strArr = C16PJ.LIZ;
        C16PI c16pi = (C16PI) SettingsManager.getInstance().getValueSafely("poi_trade_setting", C16PI.class, null);
        if (c16pi != null && (c16pi.LJJJIL() & 32) != 0) {
            z = true;
        } else {
            z = false;
        }
        if (z && LocalLifeTemplatePreOptimizeExperiment.LIZ()) {
            C16PI c16pi2 = (C16PI) SettingsManager.getInstance().getValueSafely("poi_trade_setting", C16PI.class, null);
            if (c16pi2 != null && (boolLJJII = c16pi2.LJJII()) != null) {
                zBooleanValue2 = boolLJJII.booleanValue();
            }
            C16PI c16pi3 = (C16PI) SettingsManager.getInstance().getValueSafely("poi_trade_setting", C16PI.class, null);
            if (c16pi3 != null && (boolLJJIIJ = c16pi3.LJJIIJ()) != null) {
                zBooleanValue = boolLJJIIJ.booleanValue();
            } else {
                zBooleanValue = false;
            }
            if (zBooleanValue2 || zBooleanValue) {
                ConcurrentHashSet<ICubeGlobalListener> concurrentHashSet = Cube.LIZ;
                C16PI c16pi4 = (C16PI) SettingsManager.getInstance().getValueSafely("poi_trade_setting", C16PI.class, null);
                if (c16pi4 == null || (strArrLJJIJ = c16pi4.LJJIJ()) == null) {
                    strArrLJJIJ = C16PJ.LIZ;
                }
                List listFilterNotNull = ArraysKt___ArraysKt.filterNotNull(strArrLJJIJ);
                if (zBooleanValue2) {
                    type = Type.DownloadIfNotExist;
                } else {
                    type = Type.FromLocal;
                }
                Cube.LJII("lego", listFilterNotNull, zBooleanValue, type);
            }
        }
        PoiVideoSetting.LIZ.getClass();
        PoiVideoSettingEntity poiVideoSettingEntityLJFF = PoiVideoSetting.LJFF();
        if (poiVideoSettingEntityLJFF != null && (poiVideoGeckoPrefetchConfigLJIILIIL = poiVideoSettingEntityLJFF.LJIILIIL()) != null && (enableGeckoPrefetchOnLaunch = poiVideoGeckoPrefetchConfigLJIILIIL.getEnableGeckoPrefetchOnLaunch()) != null && enableGeckoPrefetchOnLaunch.booleanValue() && LocalLifeTemplatePreOptimizeExperiment.LIZ()) {
            try {
                List listFilterNotNull2 = ArraysKt___ArraysKt.filterNotNull(PoiVideoSetting.LIZLLL());
                StringBuilder sb = StringBuilderCache.get();
                sb.append("tryUpdateResOnLaunch, schemas = ");
                sb.append(listFilterNotNull2);
                ALog.d("PoiVideoGeckoResUtil", StringBuilderCache.release(sb));
                ConcurrentHashSet<ICubeGlobalListener> concurrentHashSet2 = Cube.LIZ;
                Cube.LJII("lego", listFilterNotNull2, false, Type.DownloadIfNotExist);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.uti.poi31", "trures4olau", "java/lang/Throwable", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(th, "PoiVideoGeckoResUtil tryUpdateResOnLaunch error");
            }
        }
        ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: com.ss.android.ugc.aweme.launch.BasePoiLynxPreloadTask$preloadTempoTemplate$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                for (String str : C01LP.LIZ()) {
                    if (str != null) {
                        ResLoader resLoader = new ResLoader("", str);
                        if (C1275410jBY.LIZ == 0) {
                            resLoader.LIZIZ(AFLambdaS389S0000000_31.get$arr$(101));
                        } else if (resLoader.LIZJ == null) {
                            Forest forestLIZ = C1528750pmA.LIZ.LIZ();
                            Response responseExecute = null;
                            if (forestLIZ != null) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(resLoader.LIZ);
                                sb2.append(resLoader.LIZIZ);
                                String strRelease = StringBuilderCache.release(sb2);
                                RequestParams requestParams = new RequestParams(null, 1, null);
                                requestParams.setDisableCdn(true);
                                requestParams.setDisableBuiltin(true);
                                requestParams.setDisableOffline(false);
                                requestParams.setWaitGeckoUpdate(false);
                                requestParams.LJI = true;
                                requestParams.setCheckGeckoFileAvailable(false);
                                RequestOperation requestOperationCreateSyncRequest = forestLIZ.createSyncRequest(strRelease, requestParams);
                                if (requestOperationCreateSyncRequest != null) {
                                    responseExecute = requestOperationCreateSyncRequest.execute();
                                }
                            }
                            ResLoader.LJ(responseExecute, resLoader.LIZIZ);
                        }
                    }
                }
            }
        });
    }
}
