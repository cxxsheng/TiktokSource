package com.ss.android.ugc.aweme.ml.infra.init;

import X.C13MF;
import X.C19934412sN;
import X.C19944512u0;
import X.C19944612u1;
import X.C20010813Bf;
import X.C20011813Bp;
import X.C385001Uv;
import X.C997103oM;
import Y.AContinuationS271S0000000_40;
import android.content.Context;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.ml.common.MLConstants;
import com.ss.android.ugc.aweme.ml.infra.IInferenceEngineService;
import com.ss.android.ugc.aweme.teen.api.quality.TeenQualityServiceProxy;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public class LaunchInitTaskImpl implements IInferenceEngineService {
    public static boolean LIZIZ;
    public static volatile LaunchInitTaskImpl LIZJ;
    public boolean LIZ;

    public static LaunchInitTaskImpl LIZJ() {
        if (LIZJ == null) {
            synchronized (LaunchInitTaskImpl.class) {
                if (LIZJ == null) {
                    LIZJ = new LaunchInitTaskImpl();
                }
            }
        }
        return LIZJ;
    }

    public static void LIZIZ(String str) {
        IInferenceEngineService iInferenceEngineServiceLIZJ;
        if (LIZIZ) {
            return;
        }
        LIZIZ = true;
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IInferenceEngineService.class, false);
        if (serviceFromMap != null) {
            iInferenceEngineServiceLIZJ = (IInferenceEngineService) serviceFromMap;
        } else {
            iInferenceEngineServiceLIZJ = LIZJ();
        }
        iInferenceEngineServiceLIZJ.LIZ(applicationContext, str);
    }

    @Override // com.ss.android.ugc.aweme.ml.infra.IInferenceEngineService
    public final void LIZ(Context context, String str) {
        if (this.LIZ) {
            return;
        }
        synchronized (LaunchInitTaskImpl.class) {
            if (!this.LIZ) {
                this.LIZ = true;
                LIZLLL(context, str);
            }
        }
    }

    public static void LIZLLL(Context context, String str) {
        int i;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            long j = C997103oM.LIZ.LJIIIIZZ;
            if (j <= 0) {
                j = jCurrentTimeMillis;
            }
            MLConstants.LIZ = j;
            MLConstants.LIZIZ = j;
            MLConstants.LIZJ = j;
            C20011813Bp.LIZ(context);
            C20010813Bf.LIZ(context);
            if (!C19934412sN.LIZ) {
                C19934412sN.LIZ = true;
                C19934412sN.LIZ();
                C19934412sN.LJIIIZ = AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(C19934412sN.LJIIJ);
            }
            i = 0;
            if (C385001Uv.LJ("ab_repo_cold_boot").LIZ("enable_launch_light_sensor", "com/ss/android/ugc/aweme/ml/ab/LaunchLightSensorExperiment", "ExpGroup2", false) && PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
                C13MF.LIZJ = true;
            }
            Lego lego = Lego.INSTANCE;
            lego.commit(new LegoTask() { // from class: com.ss.android.ugc.aweme.ml.infra.init.LaunchInitTaskImpl.1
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
                public final /* synthetic */ int targetProcess() {
                    return LegoComponent.CC.$default$targetProcess(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoComponent
                public final /* synthetic */ TriggerType triggerType() {
                    return TriggerType.TASK_BOOT_FINISH;
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask
                public final WorkType type() {
                    return WorkType.BOOT_FINISH;
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
                public final void run(Context context2) {
                    C19944512u0.LIZ(3);
                }
            });
            if (!TeenQualityServiceProxy.INSTANCE.LIZIZ()) {
                lego.commit(new LegoTask() { // from class: com.ss.android.ugc.aweme.ml.infra.init.LaunchInitTaskImpl.2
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
                    public final /* synthetic */ int targetProcess() {
                        return LegoComponent.CC.$default$targetProcess(this);
                    }

                    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
                    public final /* synthetic */ TriggerType triggerType() {
                        return TriggerType.TASK_BOOT_FINISH;
                    }

                    @Override // com.ss.android.ugc.aweme.lego.LegoTask
                    public final WorkType type() {
                        return WorkType.SPARSE;
                    }

                    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
                    public final void run(Context context2) {
                        long intValue = ABManager.getInstance().getIntValue(true, "client_ai_init_launch_delay_ms", 31744, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
                        if (intValue > 0) {
                            Task.delay(intValue).continueWith(new AContinuationS271S0000000_40(0), Task.BACKGROUND_EXECUTOR);
                        }
                        long intValue2 = ABManager.getInstance().getIntValue(true, "client_ai_init_emergency_delay_ms", 31744, 10000);
                        if (intValue2 > 0) {
                            Task.delay(intValue2).continueWith(new AContinuationS271S0000000_40(1), Task.BACKGROUND_EXECUTOR);
                        }
                        long intValue3 = ABManager.getInstance().getIntValue(true, "client_ai_global_delay_ms", 31744, 15000);
                        if (intValue3 > 0) {
                            Task.delay(intValue3).continueWith(new AContinuationS271S0000000_40(2), Task.BACKGROUND_EXECUTOR);
                        }
                    }
                });
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.inf1.ini.lau23", "ininn", "java/lang/Throwable", ProfileManager.VERSION);
            i = -1;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        long j2 = jCurrentTimeMillis2 - jCurrentTimeMillis;
        long j3 = jCurrentTimeMillis2 - MLConstants.LIZ;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        C19944612u1.LJIIL = str;
        C19944612u1.LIZ = j2;
        C19944612u1.LIZJ = i;
        C19944612u1.LIZIZ = j3;
    }
}
