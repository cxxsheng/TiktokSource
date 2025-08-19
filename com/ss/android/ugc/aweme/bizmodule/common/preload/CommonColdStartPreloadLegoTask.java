package com.ss.android.ugc.aweme.bizmodule.common.preload;

import O.O;
import X.C01KQ;
import X.C353601It;
import X.C989950bl8;
import X.C990190blW;
import X.C990210blY;
import android.content.Context;
import bytekn.foundation.logger.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.bizmodule.common.preload.IColdStartPreloadService;
import com.ss.android.ugc.aweme.bizmodule.diamond.preload.NearbyC2LynxCardPreloadManager;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class CommonColdStartPreloadLegoTask implements LegoTask {
    public static final AtomicBoolean b = new AtomicBoolean();
    public final List<IColdStartPreloadService> a;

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

    public CommonColdStartPreloadLegoTask() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(C990190blW.LIZLLL);
        arrayList.add(C989950bl8.LIZLLL);
        arrayList.add(C990210blY.LIZLLL);
        this.a = arrayList;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        Long lLIZ;
        long jLongValue;
        Integer numLIZIZ;
        int iIntValue;
        if (b.compareAndSet(false, true) && context != null) {
            List<IColdStartPreloadService> list = this.a;
            ArrayList arrayList = new ArrayList();
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                Object next = it.next();
                C353601It c353601It = C353601It.LIZ;
                String taskName = ((IColdStartPreloadService) next).name();
                c353601It.getClass();
                Intrinsics.checkNotNullParameter(taskName, "taskName");
                C01KQ c01kqLIZ = C353601It.LIZ(taskName);
                if ((c01kqLIZ != null || (c01kqLIZ = C353601It.LIZ("common")) != null) && (numLIZIZ = c01kqLIZ.LIZIZ()) != null) {
                    iIntValue = numLIZIZ.intValue();
                } else {
                    iIntValue = 0;
                }
                if ((System.currentTimeMillis() - Keva.getRepo(NearbyC2LynxCardPreloadManager.LJIIIZ).getLong(NearbyC2LynxCardPreloadManager.LJIIJ, 0L)) / 86400000 <= iIntValue) {
                    arrayList.add(next);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                final IColdStartPreloadService iColdStartPreloadService = (IColdStartPreloadService) it2.next();
                C353601It c353601It2 = C353601It.LIZ;
                String taskName2 = iColdStartPreloadService.name();
                c353601It2.getClass();
                Intrinsics.checkNotNullParameter(taskName2, "taskName");
                C01KQ c01kqLIZ2 = C353601It.LIZ(taskName2);
                if ((c01kqLIZ2 != null || (c01kqLIZ2 = C353601It.LIZ("common")) != null) && (lLIZ = c01kqLIZ2.LIZ()) != null) {
                    jLongValue = lLIZ.longValue();
                } else {
                    jLongValue = 0;
                }
                Log log = Log.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("读取了团购预加载的任务：");
                sb.append(iColdStartPreloadService.name());
                sb.append("，延迟");
                sb.append(jLongValue);
                sb.append("ms执行");
                log.d("CommonColdStartPreloadLegoTask", StringBuilderCache.release(sb));
                ThreadPoolHelper.getScheduledExecutor().schedule(new Runnable() { // from class: X.02fd
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Object objCreateFailure;
                        IColdStartPreloadService iColdStartPreloadService2 = iColdStartPreloadService;
                        try {
                            Log.INSTANCE.d("CommonColdStartPreloadLegoTask", O.C("团购预加载的任务【", iColdStartPreloadService2.name(), "】开始执行"));
                            iColdStartPreloadService2.LIZ();
                            objCreateFailure = Unit.INSTANCE;
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.com.pre1.CommonColdStartPreloadLegoTask$run$2$1$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                        if (thM1869exceptionOrNullimpl != null) {
                            Ensure.ensureNotReachHere(thM1869exceptionOrNullimpl);
                        }
                    }
                }, jLongValue, TimeUnit.MILLISECONDS);
            }
        }
    }
}
