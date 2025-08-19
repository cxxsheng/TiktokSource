package com.ss.android.ugc.aweme.legoImp.task.allProcessTask;

import X.C1547190qFu;
import X.C1547200qFv;
import X.C1563800qgh;
import X.C1563820qgj;
import X.C1GWI;
import X.C2305671F6s;
import X.C2338111GXm;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import com.bytedance.android.anniex.monitor.salamander.SLMonitorCompat;
import com.bytedance.android.monitorV2.HybridMultiMonitor;
import com.bytedance.android.monitorV2.hybridSetting.entity.HybridSettingInitConfig;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ugc.aweme.experiment.AnnieXMonitorRefactorExperiment;
import com.ss.android.ugc.aweme.experiment.HybridMonitorBidRegexExperiment;
import com.ss.android.ugc.aweme.experiment.HybridMonitorBlankExperiment;
import com.ss.android.ugc.aweme.experiment.HybridMonitorInitOptExperiment;
import com.ss.android.ugc.aweme.experiment.SLAnnieXMonitorExperiment;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes26.dex */
public final class HybridMultiMonitorInit implements LegoTask {
    public final WorkType a;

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

    public static final class HybridMultiMonitorConfigParse implements LegoTask {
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
        public final void run(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            HybridMultiMonitor.getInstance().getHybridSettingManager().parseSettings();
        }
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return this.a;
    }

    public HybridMultiMonitorInit(WorkType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.a = type;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) throws JSONException {
        boolean z;
        if (HybridMonitorInitOptExperiment.LIZ() != 3 && context != null) {
            boolean z2 = false;
            if ((AnnieXMonitorRefactorExperiment.LIZ() & 2) > 0) {
                C1563820qgj.LIZ = true;
                int iLIZ = AnnieXMonitorRefactorExperiment.LIZ() & 8;
                C2338111GXm.LIZ = new HybridMultiMonitorInit$initJsonOptConfig$1();
            }
            HybridMultiMonitor hybridMultiMonitor = HybridMultiMonitor.getInstance();
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
            hybridMultiMonitor.init((Application) applicationContext);
            C1GWI.LIZ = false;
            HybridMultiMonitor.getInstance();
            String element = TeaAgent.getServerDeviceId();
            String serverDeviceId = TeaAgent.getServerDeviceId();
            if (serverDeviceId == null || serverDeviceId.length() == 0) {
                element = "0";
            }
            HybridSettingInitConfig.Builder builder = new HybridSettingInitConfig.Builder();
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            builder.setAid(String.valueOf(appContextManager.getAppId()));
            builder.setInstallId(TeaAgent.getInstallId());
            builder.setHost("https://mon.snssdk.com");
            builder.setDeviceId(element);
            builder.setChannel(appContextManager.getChannel());
            builder.setVersionCode(appContextManager.getBussinessVersionName());
            builder.setUpdateVersionCode(String.valueOf(appContextManager.getUpdateVersionCode()));
            builder.setRegion("CN");
            builder.setLanguage("zh");
            HybridMultiMonitor.getInstance().LIZIZ(builder.build(), true);
            if (HybridMonitorInitOptExperiment.LIZ() == 2) {
                Lego.Transaction transaction = Lego.INSTANCE.transaction();
                transaction.add((LegoTask) new HybridMultiMonitorConfigParse());
                transaction.commit();
            } else {
                new HybridMultiMonitorConfigParse().run(context);
            }
            C1563800qgh.LIZ = ((Boolean) HybridMonitorBidRegexExperiment.LIZ.getValue()).booleanValue();
            C1563800qgh.LIZIZ = ((Boolean) HybridMonitorBlankExperiment.LIZ.getValue()).booleanValue();
            if ((AnnieXMonitorRefactorExperiment.LIZ() & 1) > 0) {
                z = true;
            } else {
                z = false;
            }
            C1563800qgh.LIZJ = z;
            if ((AnnieXMonitorRefactorExperiment.LIZ() & 4) > 0) {
                z2 = true;
            }
            C1563800qgh.LIZLLL = z2;
            if (((Boolean) SLAnnieXMonitorExperiment.LIZ.getValue()).booleanValue()) {
                SLMonitorCompat.LIZ.getClass();
                SLMonitorCompat.LIZIZ = true;
                C2305671F6s c2305671F6s = C1547190qFu.LIZ;
                C1547200qFv c1547200qFv = new C1547200qFv();
                new Object() { // from class: X.0qgi
                };
                Intrinsics.checkNotNullParameter(String.valueOf(appContextManager.getAppId()), "<set-?>");
                String RELEASE = Build.VERSION.RELEASE;
                Intrinsics.checkNotNullExpressionValue(RELEASE, "RELEASE");
                TeaAgent.getInstallId();
                Intrinsics.checkNotNullExpressionValue(element, "element");
                Intrinsics.checkNotNullParameter(appContextManager.getChannel(), "<set-?>");
                Intrinsics.checkNotNullParameter(appContextManager.getBussinessVersionName(), "<set-?>");
                Intrinsics.checkNotNullParameter(String.valueOf(appContextManager.getUpdateVersionCode()), "<set-?>");
                String MODEL = Build.MODEL;
                Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
                String BRAND = Build.BRAND;
                Intrinsics.checkNotNullExpressionValue(BRAND, "BRAND");
                c1547200qFv.LIZ = true;
                c2305671F6s.getClass();
                c2305671F6s.LIZ = true;
                c2305671F6s.LIZJ = c1547200qFv;
            }
        }
    }
}
