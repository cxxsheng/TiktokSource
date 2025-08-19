package com.ss.android.ugc.aweme.legoImp.task.mainProcessTask;

import X.C1672760tWR;
import X.C19852212f7;
import X.InterfaceC1672800tWV;
import android.content.Context;
import android.os.Handler;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.kiwi.extension.QConfig;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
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

/* loaded from: classes35.dex */
public final class QInitTask implements LegoTask {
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
        return WorkType.MAIN;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        QConfig qConfigLJIIJJI;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(QConfig.class, false);
        if (serviceFromMap != null) {
            qConfigLJIIJJI = (QConfig) serviceFromMap;
        } else {
            qConfigLJIIJJI = QConfigImpl.LJIIJJI();
        }
        Intrinsics.checkNotNullExpressionValue(qConfigLJIIJJI, "getService(...)");
        C1672760tWR.LIZJ = qConfigLJIIJJI;
        C1672760tWR.LIZ = qConfigLJIIJJI.channel();
        if (qConfigLJIIJJI.LIZIZ() != null) {
            QExecutor qExecutor = QExecutor.INSTANCE;
            Handler handler = qConfigLJIIJJI.LIZIZ();
            Intrinsics.checkNotNull(handler);
            qExecutor.getClass();
            Intrinsics.checkNotNullParameter(handler, "handler");
            QExecutor.LIZ = handler;
        }
        C1672760tWR.LIZIZ = qConfigLJIIJJI.LJFF();
        Handler handlerLIZIZ = qConfigLJIIJJI.LIZIZ();
        Intrinsics.checkNotNull(handlerLIZIZ);
        Intrinsics.checkNotNullExpressionValue(handlerLIZIZ.getLooper(), "getLooper(...)");
        InterfaceC1672800tWV interfaceC1672800tWVLIZIZ = C1672760tWR.LIZIZ();
        Intrinsics.checkNotNull(interfaceC1672800tWVLIZIZ);
        interfaceC1672800tWVLIZIZ.openMonitor();
        qConfigLJIIJJI.LIZJ();
        int iLJIIIIZZ = qConfigLJIIJJI.LJIIIIZZ();
        if (1 <= iLJIIIIZZ && iLJIIIIZZ < 17) {
            C19852212f7.LIZ = Long.valueOf(iLJIIIIZZ * 1000000);
        }
        C1672760tWR.LIZLLL = Boolean.valueOf(qConfigLJIIJJI.LJII());
        C1672760tWR.LJ = Boolean.valueOf(qConfigLJIIJJI.LIZ());
    }
}
