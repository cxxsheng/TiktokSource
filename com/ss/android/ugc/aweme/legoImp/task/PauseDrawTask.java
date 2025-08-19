package com.ss.android.ugc.aweme.legoImp.task;

import X.C687102fS;
import X.C688602fh;
import X.RunnableC687202fT;
import android.app.Application;
import android.content.Context;
import com.ss.android.ugc.aweme.ab.PauseDrawAB;
import com.ss.android.ugc.aweme.ab.PauseDrawBackgroundWhiteList;
import com.ss.android.ugc.aweme.ab.PauseDrawForegroundWhiteList;
import com.ss.android.ugc.aweme.ab.PauseRenderthreadDrawAB;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.Collections;
import java.util.HashMap;
import java.util.Set;
import kotlin.Lazy;

/* loaded from: classes.dex */
public final class PauseDrawTask implements LegoTask {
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
        return WorkType.IDLE;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        boolean z;
        boolean z2;
        boolean z3;
        if (PauseDrawAB.LIZ() > 0) {
            RunnableC687202fT runnableC687202fT = new RunnableC687202fT();
            Lazy lazy = PauseRenderthreadDrawAB.LIZ;
            boolean z4 = true;
            if ((((Number) lazy.getValue()).intValue() & 1) == 1) {
                z = true;
            } else {
                z = false;
            }
            if ((((Number) lazy.getValue()).intValue() & 2) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            runnableC687202fT.k = z;
            runnableC687202fT.l = z2;
            if ((PauseDrawAB.LIZ() & LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP) != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if ((PauseDrawAB.LIZ() & 131072) == 0) {
                z4 = false;
            }
            C688602fh.LJIILJJIL = z3;
            C688602fh.LJIILL = z4;
            int iLIZ = PauseDrawAB.LIZ() & 65535;
            Set<String> setEmptySet = (Set) PauseDrawBackgroundWhiteList.LIZIZ.getValue();
            PauseDrawForegroundWhiteList.LIZ.getClass();
            C687102fS[] c687102fSArr = (C687102fS[]) PauseDrawForegroundWhiteList.LIZJ.getValue();
            if (context != null) {
                C688602fh.LIZ();
                runnableC687202fT.f = iLIZ;
                Context applicationContext = context.getApplicationContext();
                if (applicationContext instanceof Application) {
                    ((Application) applicationContext).registerActivityLifecycleCallbacks(runnableC687202fT);
                }
                if (setEmptySet == null) {
                    setEmptySet = Collections.emptySet();
                }
                runnableC687202fT.f1147m = setEmptySet;
                runnableC687202fT.n = new HashMap(c687102fSArr.length);
                for (C687102fS c687102fS : c687102fSArr) {
                    runnableC687202fT.n.put(c687102fS.LIZ(), c687102fS);
                }
            }
        }
    }
}
