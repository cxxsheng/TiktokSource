package com.ss.android.ugc.aweme.legoImp.task;

import X.C1257250iiG;
import X.C1257260iiH;
import X.C1257270iiI;
import X.C1257280iiJ;
import X.C1257290iiK;
import X.C1257300iiL;
import X.C433501fe;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.awemepaas_adapt.DefaultLauncherCommonFlavorService;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;

/* loaded from: classes21.dex */
public class LogLargeObjectOptTask implements LegoTask {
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
        return 233832311;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return DefaultLauncherCommonFlavorService.LJ().LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        try {
            if (C1257280iiJ.LIZIZ == null) {
                ABManager aBManager = ABManager.getInstance();
                C1257300iiL c1257300iiL = C1257280iiJ.LIZ;
                C1257280iiJ.LIZIZ = (C1257300iiL) aBManager.getValueSafely(true, "AppLogLargeObjectReportAB", 31744, C1257300iiL.class, c1257300iiL);
                if (C1257280iiJ.LIZIZ == null) {
                    C1257280iiJ.LIZIZ = c1257300iiL;
                }
            }
            if (C1257250iiG.LIZIZ == null) {
                ABManager aBManager2 = ABManager.getInstance();
                C1257270iiI c1257270iiI = C1257250iiG.LIZ;
                C1257250iiG.LIZIZ = (C1257270iiI) aBManager2.getValueSafely(true, "AppLogLargeObjectOptAB", 31744, C1257270iiI.class, c1257270iiI);
                if (C1257250iiG.LIZIZ == null) {
                    C1257250iiG.LIZIZ = c1257270iiI;
                }
            }
            C433501fe.LIZ();
            if (C1257260iiH.LIZIZ == null) {
                ABManager aBManager3 = ABManager.getInstance();
                C1257290iiK c1257290iiK = C1257260iiH.LIZ;
                C1257290iiK c1257290iiK2 = (C1257290iiK) aBManager3.getValueSafely(true, "ALogLargeObjectOptAB", 31744, C1257290iiK.class, c1257290iiK);
                C1257260iiH.LIZIZ = c1257290iiK2;
                if (c1257290iiK2 == null) {
                    C1257260iiH.LIZIZ = c1257290iiK;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.log33", "ru", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
