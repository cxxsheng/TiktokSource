package com.ss.android.ecomcs.service;

import X.C524400Kah;
import android.content.Context;
import com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory;
import com.bytedance.android.annie.api.bridge.IJSBridgeManager;
import com.bytedance.android.annie.service.bridge.JSBridgeService;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class EcomCsInitAfterBootFinishTask implements LegoTask {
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
        StringBuilder sb = StringBuilderCache.get();
        sb.append("registerJsbToLiveAnnie start, timeMillis=");
        sb.append(System.currentTimeMillis());
        C524400Kah.LIZJ(StringBuilderCache.release(sb));
        JSBridgeService.INSTANCE.registerExternalMethodFactory(new BaseJSBridgeMethodFactory() { // from class: X.0O30
            public final String LIZ = "EcomcsPluginManager";

            @Override // com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory
            public final String getBusinessType() {
                return this.LIZ;
            }

            @Override // com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory
            public final Map<String, BaseStatefulMethod.Provider> provideStatefulMethods(IJSBridgeManager manager) {
                Intrinsics.checkNotNullParameter(manager, "manager");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("registerJsbToLiveAnnie#registerExternalMethodFactory, timeMillis=");
                sb2.append(System.currentTimeMillis());
                C524400Kah.LIZJ(StringBuilderCache.release(sb2));
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("eccsPluginInstallState", new BaseStatefulMethod.Provider() { // from class: X.0O31
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C0O32();
                    }
                });
                return linkedHashMap;
            }
        });
    }
}
