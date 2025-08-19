package com.ss.android.ugc.aweme.legoImp.task.memory.watcher;

import X.C13BA;
import X.C20272014Dr;
import X.InterfaceC20272114Ds;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.legoImp.task.memory.watcher.GcWatcherTask;
import com.ss.android.ugc.aweme.legoImp.task.memory.watcher.MemoryWatcher;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class GcWatcherTask implements LegoTask {
    public static final Lazy<ExecutorService> e = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(587));
    public volatile long c;
    public final String a = "GcWatcherTask";
    public final AtomicLong b = new AtomicLong(0);
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(366));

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

    public final void LIZ() {
        C20272014Dr c20272014Dr = (C20272014Dr) GcWatcherTaskAB.LIZIZ.getValue();
        if (c20272014Dr != null && c20272014Dr.LIZLLL()) {
            new WeakReference(new Object() { // from class: X.14Do
                public final void finalize() {
                    this.LIZ.LIZ();
                    this.LIZ.b.incrementAndGet();
                    ALog.d(this.LIZ.a, "do full gc");
                    GcWatcherTask gcWatcherTask = this.LIZ;
                    gcWatcherTask.getClass();
                    GcWatcherTask.e.getValue().execute(new RunnableC20271814Dp(gcWatcherTask));
                }
            });
        } else {
            new SoftReference(new Object() { // from class: X.14Do
                public final void finalize() {
                    this.LIZ.LIZ();
                    this.LIZ.b.incrementAndGet();
                    ALog.d(this.LIZ.a, "do full gc");
                    GcWatcherTask gcWatcherTask = this.LIZ;
                    gcWatcherTask.getClass();
                    GcWatcherTask.e.getValue().execute(new RunnableC20271814Dp(gcWatcherTask));
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        C20272014Dr c20272014Dr;
        LinkedList<Double> linkedList = MemoryWatcher.LIZ;
        MemoryWatcher.LJI = new C13BA() { // from class: X.13B9
            @Override // X.C13BA
            public final void LIZ(MemoryWatcher.LoadLevel level) {
                Intrinsics.checkNotNullParameter(level, "level");
                C1268490j0O.LIZ.getClass();
                AbstractC1268480j0N abstractC1268480j0NLIZIZ = C1268490j0O.LIZIZ("MemoryStateScenario");
                if ((abstractC1268480j0NLIZIZ instanceof C1276570jDQ) && abstractC1268480j0NLIZIZ != null) {
                    String strName = level.name();
                    Map<String, ? extends Object> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("old_level", MemoryWatcher.LJ.name()), TuplesKt.to("level", level.name()));
                    abstractC1268480j0NLIZIZ.LJJJIL().LJ("on_java_memory_level", mapMapOf);
                    abstractC1268480j0NLIZIZ.LJJJIL().LJFF(strName, "java_memory_level");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onJavaMemoryLevel");
                    sb.append(strName);
                    abstractC1268480j0NLIZIZ.onEvent("MemoryStateScenario", 0, StringBuilderCache.release(sb), mapMapOf);
                }
            }

            @Override // X.C13BA
            public final void LIZIZ(MemoryWatcher.LoadLevel level) {
                Intrinsics.checkNotNullParameter(level, "level");
                C1268490j0O.LIZ.getClass();
                AbstractC1268480j0N abstractC1268480j0NLIZIZ = C1268490j0O.LIZIZ("MemoryStateScenario");
                if ((abstractC1268480j0NLIZIZ instanceof C1276570jDQ) && abstractC1268480j0NLIZIZ != null) {
                    String strName = level.name();
                    Map<String, ? extends Object> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("old_level", MemoryWatcher.LJFF.name()), TuplesKt.to("level", level.name()));
                    abstractC1268480j0NLIZIZ.LJJJIL().LJ("on_native_memory_level", mapMapOf);
                    abstractC1268480j0NLIZIZ.LJJJIL().LJFF(strName, "native_memory_level");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onNativeMemoryLevel");
                    sb.append(strName);
                    abstractC1268480j0NLIZIZ.onEvent("MemoryStateScenario", 0, StringBuilderCache.release(sb), mapMapOf);
                }
            }
        };
        if (context != null && (c20272014Dr = (C20272014Dr) GcWatcherTaskAB.LIZIZ.getValue()) != null && c20272014Dr.LIZ()) {
            LIZ();
            if (c20272014Dr.LIZIZ() > 0) {
                final long jLIZIZ = c20272014Dr.LIZIZ();
                if (jLIZIZ >= 60000) {
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "GcWatcherTask_periodicDetectionFreeMemoryIfNeed_handler");
                    final TransmitHandler transmitHandler2 = transmitHandler;
                    transmitHandler2.postDelayed(new Runnable() { // from class: X.14Dq
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            GcWatcherTask gcWatcherTask = this.a;
                            gcWatcherTask.getClass();
                            GcWatcherTask.e.getValue().execute(new RunnableC20271814Dp(gcWatcherTask));
                            transmitHandler2.postDelayed(this, jLIZIZ);
                        }
                    }, jLIZIZ);
                }
            }
            Iterator it = ((ArrayList) this.d.getValue()).iterator();
            while (it.hasNext()) {
                ((InterfaceC20272114Ds) it.next()).init(context);
            }
        }
    }
}
