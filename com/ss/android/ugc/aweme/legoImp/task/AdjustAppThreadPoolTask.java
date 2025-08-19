package com.ss.android.ugc.aweme.legoImp.task;

import X.C1237890iD2;
import X.C1251880iZb;
import X.C1251980iZl;
import X.ExecutorC1251970iZk;
import android.content.Context;
import bytekn.foundation.logger.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.AppThreadExecutor;
import com.ss.android.ugc.aweme.experiment.BootCloseAllDemand;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.PageCreatePrestartThreadExp;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.thread.PrestartThreadLifecycleListener;
import com.ss.android.ugc.aweme.thread.SuperThreadPoolMonitor;
import com.ss.android.ugc.bytex.pthread.base.convergence.executor.IAdaptiveController;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.Set;
import kotlin.jvm.internal.ALambdaS911S0100000_27;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes21.dex */
public final class AdjustAppThreadPoolTask implements LegoTask {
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
        return WorkType.BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        IAdaptiveController iAdaptiveController;
        int maximumPoolSize;
        ExecutorC1251970iZk executorC1251970iZk;
        SuperThreadPoolMonitor.LIZJ();
        C1251880iZb.LIZ();
        if (((Boolean) BootCloseAllDemand.LIZ.getValue()).booleanValue()) {
            GsonReflectExperiment.INSTANCE.setAllDemandEnable(false);
        }
        if (AdjustAppThreadPoolExp.LIZ() > 0) {
            int iLIZ = AdjustAppThreadPoolExp.LIZ() % 1000;
            int iLIZ2 = (AdjustAppThreadPoolExp.LIZ() / 1000) % 1000;
            long jLIZ = (AdjustAppThreadPoolExp.LIZ() / 1000) / 1000;
            Log log = Log.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("corePoolSize: ");
            sb.append(iLIZ);
            sb.append(" maxPoolSize: ");
            sb.append(iLIZ2);
            sb.append(" interval: ");
            sb.append(jLIZ);
            log.d("AdjustAppThreadPool", StringBuilderCache.release(sb));
            int iIntValue = ((Number) AdjustBufferSize.LIZ.getValue()).intValue();
            if (iIntValue > 0 && (executorC1251970iZk = AppThreadExecutor.o) != null) {
                executorC1251970iZk.f.setCorePoolSize(iIntValue);
                executorC1251970iZk.f.setMaximumPoolSize(iIntValue);
            }
            C1251980iZl.LIZ(iLIZ);
            AppThreadExecutor appThreadExecutor = AppThreadExecutor.f8358m;
            if (appThreadExecutor != null) {
                Set<String> set = C1237890iD2.LIZ;
                ExecutorC1251970iZk executorC1251970iZk2 = AppThreadExecutor.o;
                if (executorC1251970iZk2 != null) {
                    maximumPoolSize = executorC1251970iZk2.f.getMaximumPoolSize();
                } else {
                    maximumPoolSize = 0;
                }
                try {
                    appThreadExecutor.d.setMaximumPoolSize(RangesKt___RangesKt.coerceAtLeast((int) (C1237890iD2.LIZJ * (iLIZ2 - maximumPoolSize)), 1));
                } catch (IllegalArgumentException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.app91", "semaxpoosi", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                }
            }
            IAdaptiveController iAdaptiveController2 = AppThreadExecutor.n;
            if (iAdaptiveController2 != null) {
                iAdaptiveController2.updateAdaptiveRange(iLIZ, iLIZ2);
            }
            if (jLIZ > 0 && (iAdaptiveController = AppThreadExecutor.n) != null) {
                iAdaptiveController.updateAdaptiveInterval(jLIZ);
            }
            if (PageCreatePrestartThreadExp.LIZ() > 0) {
                PrestartThreadLifecycleListener.a.LIZ(AppThreadExecutor.n, new ALambdaS911S0100000_27(this, 52));
            }
        }
    }
}
