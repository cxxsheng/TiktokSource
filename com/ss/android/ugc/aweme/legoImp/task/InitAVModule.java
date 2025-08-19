package com.ss.android.ugc.aweme.legoImp.task;

import X.C1259950imc;
import X.C2317861FhN;
import X.C2317871FhO;
import X.C702490RaG;
import X.C822110W6s;
import X.C997103oM;
import android.content.Context;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.dmt_integration.AVInitializerImpl;
import com.ss.android.ugc.aweme.experiment.LegoPreloadSwitch;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.framework.services.dyext.api.IPluginInitializer;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.services.IAVInitializer;
import com.ss.android.ugc.aweme.setting.performance.EnableInitAVLazyOuter;
import com.ss.android.ugc.aweme.tools.extension.SupportedBusiness;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes47.dex */
public class InitAVModule implements LegoTask {
    public final int a = 524305;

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
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final int targetProcess() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.MAIN;
    }

    public InitAVModule() {
    }

    public InitAVModule(int i) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.1FhN] */
    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        if (EnableInitAVLazyOuter.LIZ()) {
            return;
        }
        C1259950imc c1259950imc = C997103oM.LIZ;
        c1259950imc.LIZLLL("method_av_module_init_duration", false);
        IAVInitializer iAVInitializer = (IAVInitializer) ServiceManagerExt.getOrNull(IAVInitializer.class);
        if (iAVInitializer != null) {
            C822110W6s.LIZ = true;
            iAVInitializer.initAvEnv(ApplicationHolder.getApplication(), true);
            if (((Boolean) LegoPreloadSwitch.LIZJ.getValue()).booleanValue()) {
                iAVInitializer.preload(ApplicationHolder.getApplication());
            }
            iAVInitializer.initialize(ApplicationHolder.getApplication(), true);
        } else {
            ServiceManagerExt.registerBeforeLoadPluginInitializer("m.l.plugin.tools_plugin", new IPluginInitializer() { // from class: X.1Fgt
                @Override // com.ss.android.ugc.aweme.framework.services.dyext.api.IPluginInitializer
                public final void init() {
                    C822110W6s.LIZ = true;
                    CrashlyticsWrapper.log("Tools-Client", "init head initializer");
                    AVInitializerImpl.LIZIZ().initAvEnv(ApplicationHolder.getApplication());
                    AVInitializerImpl.LIZIZ().initialize(ApplicationHolder.getApplication());
                }
            });
        }
        C702490RaG.LIZIZ = false;
        SupportedBusiness supportedBusiness = SupportedBusiness.MAIN_BUSINESS;
        C2317871FhO c2317871FhO = new C2317871FhO();
        if (C702490RaG.LIZIZ) {
            c2317871FhO = new C2317861FhN(c2317871FhO);
        }
        ((ConcurrentHashMap) C702490RaG.LIZ).put(supportedBusiness, c2317871FhO);
        c1259950imc.LJI("method_av_module_init_duration", false);
    }
}
