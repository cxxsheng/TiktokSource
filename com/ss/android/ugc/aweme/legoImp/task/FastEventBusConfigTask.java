package com.ss.android.ugc.aweme.legoImp.task;

import X.C1257580iin;
import X.C1257590iio;
import X.C434601fp;
import Y.AComparatorS80S0000000_27;
import Y.AConsumerS185S0000000_27;
import Y.AConsumerS6S0010000_27;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.experiment.FastEventBusExperiment;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.legoImp.task.FastEventBusConfigTask;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitScheduledThreadPoolExecutor;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;

/* loaded from: classes21.dex */
public class FastEventBusConfigTask implements LegoTask {
    public static final Map<String, PriorityQueue<C1257580iin>> a = new HashMap();
    public static final AComparatorS80S0000000_27 b = new AComparatorS80S0000000_27(23);
    public static final TransmitScheduledThreadPoolExecutor c;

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
        return WorkType.BACKGROUND;
    }

    static {
        TransmitScheduledThreadPoolExecutor transmitScheduledThreadPoolExecutor = new TransmitScheduledThreadPoolExecutor(1);
        c = transmitScheduledThreadPoolExecutor;
        transmitScheduledThreadPoolExecutor.setMaximumPoolSize(1);
        transmitScheduledThreadPoolExecutor.setThreadFactory(new ThreadFactory() { // from class: X.0iil
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                Map<String, PriorityQueue<C1257580iin>> map = FastEventBusConfigTask.a;
                return new TransmitThread(runnable, "Eventbus_Preload");
            }
        });
        transmitScheduledThreadPoolExecutor.setKeepAliveTime(300L, TimeUnit.SECONDS);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(transmitScheduledThreadPoolExecutor, true);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        Lazy lazy = FastEventBusExperiment.LIZLLL;
        if (!((Boolean) lazy.getValue()).booleanValue() && !((Boolean) FastEventBusExperiment.LJ.getValue()).booleanValue()) {
            return;
        }
        boolean zBooleanValue = ((Boolean) lazy.getValue()).booleanValue();
        for (C1257580iin c1257580iin : C434601fp.LIZ) {
            String strLIZJ = c1257580iin.LIZJ();
            HashMap map = (HashMap) a;
            PriorityQueue priorityQueue = (PriorityQueue) map.get(strLIZJ);
            if (priorityQueue == null) {
                priorityQueue = new PriorityQueue(5, b);
                map.put(strLIZJ, priorityQueue);
            }
            priorityQueue.add(c1257580iin);
        }
        C1257590iio.LIZ.subscribe(new AConsumerS6S0010000_27(zBooleanValue, 3), new AConsumerS185S0000000_27(6));
        C1257590iio.LIZ("cold_boot_bg_task");
        ((Application) context).registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: X.0iim
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityDestroyed(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityPaused(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStopped(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityResumed(Activity activity) {
                String simpleName = activity.getClass().getSimpleName();
                if (simpleName.equalsIgnoreCase("MainActivity")) {
                    C1257590iio.LIZ("main_resume");
                } else {
                    if (!simpleName.equalsIgnoreCase("DetailActivity")) {
                        return;
                    }
                    C1257590iio.LIZ("detail_resume");
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStarted(Activity activity) {
                String simpleName = activity.getClass().getSimpleName();
                if (simpleName.equalsIgnoreCase("MainActivity")) {
                    C1257590iio.LIZ("main_start");
                } else {
                    if (!simpleName.equalsIgnoreCase("DetailActivity")) {
                        return;
                    }
                    C1257590iio.LIZ("detail_start");
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityCreated(Activity activity, Bundle bundle) {
                String simpleName = activity.getClass().getSimpleName();
                if (simpleName.equalsIgnoreCase("MainActivity")) {
                    C1257590iio.LIZ("main_create");
                } else {
                    if (!simpleName.equalsIgnoreCase("DetailActivity")) {
                        return;
                    }
                    C1257590iio.LIZ("detail_create");
                }
            }
        });
    }
}
