package com.ss.android.ugc.aweme.legoImp.task;

import X.C0XNM;
import X.C0XNT;
import X.C219700mG;
import X.C219800mH;
import X.C459410HtA;
import X.C468730IJo;
import X.C709802j7;
import X.C851880XNf;
import X.C851900XNh;
import X.C851910XNi;
import android.app.Application;
import android.content.Context;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedDoctorLayoutAb;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.replay.setting.ReplayAllAttributeExp;
import com.ss.android.ugc.aweme.replay.setting.ReplayInitTiming;
import com.ss.android.ugc.aweme.replay.setting.ReplayKeyActionExp;
import com.ss.android.ugc.aweme.replay.setting.ReplayOPPODumpExp;
import com.ss.android.ugc.aweme.replay.setting.ReplayScreenRecordMaxTimeExp;
import com.ss.android.ugc.aweme.replay.setting.ReplaySdkExp;
import com.ss.android.ugc.aweme.replay.setting.ReplayThreadDumpExp;
import com.ss.android.ugc.aweme.replay.setting.ReplayTouchEventDetectExp;
import com.ss.android.ugc.aweme.replay.setting.ReplayUseNewScreenRecordDetectExp;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.AFLambdaS474S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class ReplayImmediatelyTask implements LegoTask {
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
        return WorkType.BACKGROUND;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        Application application;
        if (C709802j7.LIZIZ() && ((Boolean) ReplayInitTiming.LIZ.getValue()).booleanValue() && ReplaySdkExp.LIZ() && (context instanceof Application) && (application = (Application) context) != null) {
            AFLambdaS307S0000000_11 aFLambdaS307S0000000_11 = AFLambdaS307S0000000_11.get$arr$(431);
            ReplayImmediatelyTask$run$1$2 replayImmediatelyTask$run$1$2 = (ReplayImmediatelyTask$run$1$2) new Function2<String, Map<String, ? extends String>, Unit>() { // from class: com.ss.android.ugc.aweme.legoImp.task.ReplayImmediatelyTask$run$1$2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(String str, Map<String, ? extends String> map) {
                    String eventName = str;
                    Map<String, ? extends String> params = map;
                    Intrinsics.checkNotNullParameter(eventName, "eventName");
                    Intrinsics.checkNotNullParameter(params, "params");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, (Map<String, String>) params, "com.ss.android.ugc.aweme.legoImp.task.ReplayImmediatelyTask", "com.ss.android.ugc.aweme.legoImp.task.ReplayImmediatelyTask$run$1$2", "invoke", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
                    return Unit.INSTANCE;
                }
            };
            AFLambdaS474S0000000_12 aFLambdaS474S0000000_12 = AFLambdaS474S0000000_12.get$arr$(2);
            AFLambdaS346S0000000_48 aFLambdaS346S0000000_48 = AFLambdaS346S0000000_48.get$arr$(369);
            C0XNM c0xnm = new C0XNM(((Boolean) ReplayTouchEventDetectExp.LIZ.getValue()).booleanValue(), C219700mG.LIZ, C219800mH.LIZ, ((Boolean) ReplayAllAttributeExp.LIZ.getValue()).booleanValue(), ((Boolean) ReplayKeyActionExp.LIZ.getValue()).booleanValue(), FeedDoctorLayoutAb.LIZ(), 269);
            C851910XNi c851910XNi = new C851910XNi(((Boolean) ReplayOPPODumpExp.LIZ.getValue()).booleanValue(), new C468730IJo(((Boolean) ReplayUseNewScreenRecordDetectExp.LIZ.getValue()).booleanValue(), ((Number) ReplayScreenRecordMaxTimeExp.LIZ.getValue()).longValue(), 4), ((Boolean) ReplayThreadDumpExp.LIZ.getValue()).booleanValue(), 11);
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            int clientType = appContextManager.getClientType();
            String strTryGetDeviceId = DeviceidManager.INSTANCE.tryGetDeviceId();
            if (strTryGetDeviceId == null) {
                strTryGetDeviceId = "empty";
            }
            long updateVersionCode = appContextManager.getUpdateVersionCode();
            String channel = appContextManager.getChannel();
            AhaUtil.Companion.getClass();
            new C459410HtA();
            C851880XNf.LJ(new C851900XNh(application, aFLambdaS307S0000000_11, replayImmediatelyTask$run$1$2, aFLambdaS474S0000000_12, aFLambdaS346S0000000_48, c0xnm, c851910XNi, new C0XNT(clientType, C459410HtA.LJ(), updateVersionCode, strTryGetDeviceId, channel)));
        }
    }
}
