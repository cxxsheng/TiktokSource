package com.bytedance.bdp.appbase.base.bdptask;

import X.BlockingQueueC2357841HBj;
import X.C1HBP;
import X.C1HBR;
import X.C1HBW;
import X.C2270171Dme;
import X.C2357821HBh;
import X.C2357831HBi;
import X.HandlerC2357901HBp;
import android.os.Handler;
import android.os.Message;
import android.util.SparseArray;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.bdptask.TaskLifecycle;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.serviceapi.defaults.thread.BdpThreadService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.LinkedTransferQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class BdpPoolImpl {
    public static final C2357821HBh LIZIZ;
    public static final C2357831HBi LJIILIIL;
    public static volatile TaskExecuteStatusListener LJIILJJIL;
    public static final Object LIZ = new Object();
    public static final AtomicBoolean LIZJ = new AtomicBoolean(false);
    public static final AtomicInteger LIZLLL = new AtomicInteger(0);
    public static final AtomicBoolean LJ = new AtomicBoolean(false);
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(30));
    public static volatile Thread.UncaughtExceptionHandler LJI = new Thread.UncaughtExceptionHandler() { // from class: X.1HBV
        @Override // java.lang.Thread.UncaughtExceptionHandler
        public final void uncaughtException(Thread thread, Throwable e) throws Throwable {
            Intrinsics.checkNotNullExpressionValue(e, "e");
            throw e;
        }
    };
    public static final LinkedTransferQueue<BdpTask> LJII = new LinkedTransferQueue<>();
    public static final LinkedTransferQueue<BdpTask> LJIIIIZZ = new LinkedTransferQueue<>();
    public static final AtomicInteger LJIIIZ = new AtomicInteger(0);
    public static final SparseArray<BdpTask> LJIIJ = new SparseArray<>(64);
    public static final HashMap<Object, Set<Integer>> LJIIJJI = new HashMap<>();
    public static final ReentrantLock LJIIL = new ReentrantLock();

    public static Handler LIZLLL() {
        return (Handler) LJFF.getValue();
    }

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        int iMax = Math.max(16, iAvailableProcessors * 6);
        C2357831HBi c2357831HBi = new C2357831HBi();
        LJIILIIL = c2357831HBi;
        LIZIZ = new C2357821HBh(iAvailableProcessors, iMax, c2357831HBi);
    }

    public static Object LJ(BdpTask bdpTask) {
        Runnable runnable = bdpTask.runnable;
        if (runnable != null) {
            return runnable;
        }
        throw new NullPointerException("task.runnable() == null && task.taskRunnable() == null");
    }

    public static BdpTask LJFF(int i) {
        ReentrantLock reentrantLock = LJIIL;
        reentrantLock.lock();
        try {
            BdpTask bdpTask = LJIIJ.get(i);
            reentrantLock.unlock();
            return bdpTask;
        } catch (Throwable th) {
            LJIIL.unlock();
            throw th;
        }
    }

    public static void LJIIJJI(BdpTask bdpTask) {
        GroupConfig groupConfig = bdpTask.group;
        if (groupConfig != null) {
            groupConfig.LIZLLL.lock();
            try {
                groupConfig.LIZJ.remove(bdpTask.futureTask);
            } finally {
                groupConfig.LIZLLL.unlock();
            }
        }
    }

    public static void LIZ(BdpTask bdpTask) {
        if (BdpTrace.ENABLE) {
            LinkedList<TracePoint> linkedList = C2270171Dme.LIZIZ.get();
            LinkedList<TracePoint> tracePoints$bdp_infrastructure_release = bdpTask.getTracePoints$bdp_infrastructure_release();
            tracePoints$bdp_infrastructure_release.clear();
            if (linkedList != null) {
                tracePoints$bdp_infrastructure_release.addAll(linkedList);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(bdpTask.taskType);
                sb.append(' ');
                sb.append(bdpTask.trace);
                C2270171Dme.LIZIZ(tracePoints$bdp_infrastructure_release, new TracePoint(StringBuilderCache.release(sb), "", 3));
            }
        }
    }

    public static List LJI(Object obj) {
        ArrayList arrayList;
        ReentrantLock reentrantLock = LJIIL;
        reentrantLock.lock();
        try {
            Set<Integer> set = LJIIJJI.get(obj);
            if (set != null) {
                arrayList = new ArrayList(set);
            } else {
                arrayList = null;
            }
            reentrantLock.unlock();
            return arrayList;
        } catch (Throwable th) {
            LJIIL.unlock();
            throw th;
        }
    }

    public static void LJII(BdpTask bdpTask) {
        TaskLifecycle taskLifecycle = bdpTask.lifecycle;
        if (taskLifecycle != null && !Intrinsics.areEqual(taskLifecycle.getCurState(), TaskLifecycle.State.Start.INSTANCE)) {
            LJIILIIL(bdpTask);
        } else {
            if (!bdpTask.setTaskStage$bdp_infrastructure_release(BdpTask.Stage.QUEUE)) {
                return;
            }
            LJIIJ(bdpTask);
        }
    }

    public static void LJIIJ(BdpTask bdpTask) {
        BdpTask bdpTaskLIZ;
        if (bdpTask.futureTask == null) {
            Runnable runnable = bdpTask.runnable;
            if (runnable != null) {
                new C1HBW(runnable, bdpTask);
            } else {
                throw new NullPointerException("task.runnable() == null && task.taskRunnable() == null");
            }
        }
        GroupConfig groupConfig = bdpTask.group;
        if (groupConfig == null) {
            bdpTaskLIZ = bdpTask;
        } else {
            groupConfig.LIZLLL.lock();
            try {
                C1HBW<?> c1hbw = bdpTask.futureTask;
                if (c1hbw != null) {
                    groupConfig.LIZJ.offer(c1hbw);
                    groupConfig.LIZLLL.unlock();
                    bdpTaskLIZ = groupConfig.LIZ();
                    if (bdpTaskLIZ == null) {
                        bdpTask.queueTimeUs = 0L;
                        return;
                    }
                } else {
                    throw new NullPointerException("task.runnable() == null && task.taskRunnable() == null");
                }
            } catch (Throwable th) {
                groupConfig.LIZLLL.unlock();
                throw th;
            }
        }
        LJIIIIZZ(bdpTaskLIZ);
    }

    public static void LJIIL(BdpTask bdpTask) {
        AtomicInteger atomicInteger = LIZLLL;
        atomicInteger.incrementAndGet();
        try {
            if (bdpTask.runnable == null || bdpTask.getTaskStage() != BdpTask.Stage.CREATE) {
                bdpTask.setTaskStage$bdp_infrastructure_release(BdpTask.Stage.CANCEL);
                bdpTask.setTaskStage$bdp_infrastructure_release(BdpTask.Stage.FINISH);
                atomicInteger.decrementAndGet();
                return;
            }
            if (!bdpTask.nonCancel()) {
                LJIIIZ(bdpTask.taskId, bdpTask);
            }
            if (!bdpTask.setTaskStage$bdp_infrastructure_release(BdpTask.Stage.DELAY)) {
                atomicInteger.decrementAndGet();
                return;
            }
            if (bdpTask.delayMillis > 0) {
                Message messageObtainMessage = LIZLLL().obtainMessage(1, bdpTask);
                Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "mDelayHandler.obtainMessage(DELAY_CODE, task)");
                LIZLLL().sendMessageDelayed(messageObtainMessage, bdpTask.delayMillis);
            } else if (bdpTask.setTaskStage$bdp_infrastructure_release(BdpTask.Stage.DELAY_FIN)) {
                LJII(bdpTask);
            }
            atomicInteger.decrementAndGet();
        } catch (Throwable th) {
            LIZLLL.decrementAndGet();
            throw th;
        }
    }

    public static void LJIILIIL(BdpTask bdpTask) {
        BdpTask bdpTaskLJFF;
        TaskLifecycle taskLifecycle = bdpTask.lifecycle;
        if (taskLifecycle != null) {
            TaskLifecycle.State curState = taskLifecycle.getCurState();
            if (Intrinsics.areEqual(curState, TaskLifecycle.State.Start.INSTANCE)) {
                int i = C1HBR.LIZ[bdpTask.getTaskStage().ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        LJIIJ(bdpTask);
                        return;
                    }
                    return;
                }
                LJII(bdpTask);
                return;
            }
            if (Intrinsics.areEqual(curState, TaskLifecycle.State.Pause.INSTANCE)) {
                synchronized (LIZ) {
                    if (bdpTask.getTaskStage() == BdpTask.Stage.QUEUE && (bdpTaskLJFF = LJFF(bdpTask.taskId)) != null) {
                        C1HBW<?> c1hbw = bdpTaskLJFF.futureTask;
                        if (c1hbw != null) {
                            LIZIZ.LJII(c1hbw);
                        }
                        LJIIJJI(bdpTask);
                    }
                }
                return;
            }
            if (!Intrinsics.areEqual(curState, TaskLifecycle.State.Destroy.INSTANCE)) {
                return;
            }
            LIZIZ(bdpTask.taskId, true);
        }
    }

    public static void LJIIIIZZ(BdpTask bdpTask) {
        if (bdpTask.queueTimeUs == 0) {
            bdpTask.queueTimeUs = System.nanoTime() / 1000;
        }
        C1HBW<?> c1hbw = bdpTask.futureTask;
        if (c1hbw != null) {
            final C2357821HBh c2357821HBh = LIZIZ;
            c2357821HBh.getClass();
            BdpTask.TaskType taskType = c1hbw.a.taskType;
            boolean z = true;
            if (taskType == BdpTask.TaskType.LOGIC) {
                c2357821HBh.LJI.add(c1hbw);
                HandlerC2357901HBp handlerC2357901HBp = c2357821HBh.LIZ;
                if (handlerC2357901HBp == null) {
                    synchronized (c2357821HBh.LIZIZ) {
                        handlerC2357901HBp = c2357821HBh.LIZ;
                        if (handlerC2357901HBp == null) {
                            try {
                                c2357821HBh.LIZ = c2357821HBh.LIZLLL();
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.bd.app.ba.bdp14.bdp53", "glog3han", "java/lang/Throwable", ProfileManager.VERSION);
                                try {
                                    System.gc();
                                    Thread.sleep(500L);
                                    c2357821HBh.LIZ = c2357821HBh.LIZLLL();
                                } catch (Throwable th2) {
                                    CatcherTrace.reportThrowable(th2, "c.b.bd.app.ba.bdp14.bdp53", "glog3han", "java/lang/Throwable", ProfileManager.VERSION);
                                }
                            }
                            handlerC2357901HBp = c2357821HBh.LIZ;
                            if (handlerC2357901HBp == null) {
                                BdpLogger.e("Bdp-Logic", "logic thread create failed!");
                                return;
                            }
                        }
                    }
                }
                handlerC2357901HBp.sendMessage(handlerC2357901HBp.obtainMessage(0, c1hbw.a.trace));
                return;
            }
            if (taskType == BdpTask.TaskType.MAIN) {
                c2357821HBh.LJII.add(c1hbw);
                if (c1hbw.a.queueHead) {
                    AsyncStackHandler.sendMessageAtFrontOfQueue(c2357821HBh.LJ(), c2357821HBh.LJ().obtainMessage(0, c1hbw.a.trace));
                    return;
                } else {
                    c2357821HBh.LJ().sendMessage(c2357821HBh.LJ().obtainMessage(0, c1hbw.a.trace));
                    return;
                }
            }
            c2357821HBh.LJI().add(c1hbw);
            final BdpTask.TaskType taskType2 = c1hbw.a.taskType;
            int i = C1HBP.LIZ[taskType2.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    boolean zHasIdleCPUThread = c2357821HBh.LJFF().hasIdleCPUThread();
                    BdpThreadService bdpThreadServiceLJFF = c2357821HBh.LJFF();
                    final BdpTask.TaskType taskType3 = BdpTask.TaskType.CPU;
                    bdpThreadServiceLJFF.executeCPU(new Runnable(c2357821HBh, taskType2, taskType3) { // from class: X.1HBk
                        public CallbackRunnable _d_p;
                        public final BdpTask.TaskType a;
                        public final /* synthetic */ C2357821HBh b;

                        /* JADX WARN: Removed duplicated region for block: B:44:0x0064 A[SYNTHETIC] */
                        @Override // java.lang.Runnable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void run() {
                            /*
                                Method dump skipped, instructions count: 393
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.RunnableC2357851HBk.run():void");
                        }

                        {
                            Intrinsics.checkNotNullParameter(taskType2, "reqType");
                            Intrinsics.checkNotNullParameter(taskType3, "poolType");
                            this.a = taskType3;
                        }
                    });
                    if (!zHasIdleCPUThread && c2357821HBh.LJFF().hasIdleIOThread()) {
                        BdpThreadService bdpThreadServiceLJFF2 = c2357821HBh.LJFF();
                        final BdpTask.TaskType taskType4 = BdpTask.TaskType.IO;
                        bdpThreadServiceLJFF2.executeIO(new Runnable(c2357821HBh, taskType2, taskType4) { // from class: X.1HBk
                            public CallbackRunnable _d_p;
                            public final BdpTask.TaskType a;
                            public final /* synthetic */ C2357821HBh b;

                            @Override // java.lang.Runnable
                            public final void run() {
                                /*
                                    Method dump skipped, instructions count: 393
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC2357851HBk.run():void");
                            }

                            {
                                Intrinsics.checkNotNullParameter(taskType2, "reqType");
                                Intrinsics.checkNotNullParameter(taskType4, "poolType");
                                this.a = taskType4;
                            }
                        });
                        return;
                    }
                    return;
                }
                if (c2357821HBh.LJIIJ.getPoolSize() <= c2357821HBh.LJIIJ.getActiveCount()) {
                    z = false;
                }
                TransmitThreadPoolExecutor transmitThreadPoolExecutor = c2357821HBh.LJIIJ;
                final BdpTask.TaskType taskType5 = BdpTask.TaskType.OWN;
                transmitThreadPoolExecutor.execute(new Runnable(c2357821HBh, taskType2, taskType5) { // from class: X.1HBk
                    public CallbackRunnable _d_p;
                    public final BdpTask.TaskType a;
                    public final /* synthetic */ C2357821HBh b;

                    @Override // java.lang.Runnable
                    public final void run() {
                        /*
                            Method dump skipped, instructions count: 393
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.RunnableC2357851HBk.run():void");
                    }

                    {
                        Intrinsics.checkNotNullParameter(taskType2, "reqType");
                        Intrinsics.checkNotNullParameter(taskType5, "poolType");
                        this.a = taskType5;
                    }
                });
                if (!z && c2357821HBh.LJFF().hasIdleIOThread()) {
                    BdpThreadService bdpThreadServiceLJFF3 = c2357821HBh.LJFF();
                    final BdpTask.TaskType taskType6 = BdpTask.TaskType.IO;
                    bdpThreadServiceLJFF3.executeIO(new Runnable(c2357821HBh, taskType2, taskType6) { // from class: X.1HBk
                        public CallbackRunnable _d_p;
                        public final BdpTask.TaskType a;
                        public final /* synthetic */ C2357821HBh b;

                        @Override // java.lang.Runnable
                        public final void run() {
                            /*
                                Method dump skipped, instructions count: 393
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.RunnableC2357851HBk.run():void");
                        }

                        {
                            Intrinsics.checkNotNullParameter(taskType2, "reqType");
                            Intrinsics.checkNotNullParameter(taskType6, "poolType");
                            this.a = taskType6;
                        }
                    });
                    return;
                }
                return;
            }
            BlockingQueueC2357841HBj<C1HBW<?>> blockingQueueC2357841HBjLJI = c2357821HBh.LJI();
            if (blockingQueueC2357841HBjLJI.LIZ(taskType2).get() < blockingQueueC2357841HBjLJI.a.LIZ(taskType2)) {
                BdpThreadService bdpThreadServiceLJFF4 = c2357821HBh.LJFF();
                final BdpTask.TaskType taskType7 = BdpTask.TaskType.IO;
                bdpThreadServiceLJFF4.executeIO(new Runnable(c2357821HBh, taskType2, taskType7) { // from class: X.1HBk
                    public CallbackRunnable _d_p;
                    public final BdpTask.TaskType a;
                    public final /* synthetic */ C2357821HBh b;

                    @Override // java.lang.Runnable
                    public final void run() {
                        /*
                            Method dump skipped, instructions count: 393
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.RunnableC2357851HBk.run():void");
                    }

                    {
                        Intrinsics.checkNotNullParameter(taskType2, "reqType");
                        Intrinsics.checkNotNullParameter(taskType7, "poolType");
                        this.a = taskType7;
                    }
                });
                return;
            }
            return;
        }
        throw new NullPointerException("task.futureTask can not be null");
    }

    public static void LIZIZ(int i, boolean z) {
        BdpTask bdpTask = LIZIZ.LIZJ.get();
        if (bdpTask != null && bdpTask.taskId == i) {
            return;
        }
        BdpTask bdpTaskLJFF = LJFF(i);
        if (bdpTaskLJFF != null) {
            LIZJ(bdpTaskLJFF, z);
            return;
        }
        Message messageObtainMessage = LIZLLL().obtainMessage(3, TuplesKt.to(Integer.valueOf(i), Boolean.valueOf(z)));
        Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "mDelayHandler.obtainMess…to mayInterruptIfRunning)");
        LIZLLL().sendMessage(messageObtainMessage);
    }

    public static void LJIIIZ(int i, BdpTask bdpTask) {
        ReentrantLock reentrantLock = LJIIL;
        reentrantLock.lock();
        try {
            HashMap<Object, Set<Integer>> map = LJIIJJI;
            Set<Integer> hashSet = map.get(LJ(bdpTask));
            if (hashSet == null) {
                hashSet = new HashSet<>();
                map.put(LJ(bdpTask), hashSet);
            }
            hashSet.add(Integer.valueOf(i));
            LJIIJ.put(i, bdpTask);
            reentrantLock.unlock();
        } catch (Throwable th) {
            LJIIL.unlock();
            throw th;
        }
    }

    public static void LIZJ(BdpTask task, boolean z) {
        BdpTask.Stage taskStage;
        Intrinsics.checkNotNullParameter(task, "task");
        C2357821HBh c2357821HBh = LIZIZ;
        if (Intrinsics.areEqual(c2357821HBh.LIZJ.get(), task)) {
            return;
        }
        QmiHandler.removeCallbacksAndMessages2(LIZLLL(), task);
        synchronized (task) {
            taskStage = task.getTaskStage();
            task.setTaskStage$bdp_infrastructure_release(BdpTask.Stage.CANCEL);
        }
        C1HBW<?> c1hbw = task.futureTask;
        if (c1hbw != null) {
            c1hbw.cancel(z);
            c2357821HBh.LJII(c1hbw);
        }
        if (taskStage.compareTo(BdpTask.Stage.EXECUTE) < 0) {
            if (taskStage == BdpTask.Stage.QUEUE) {
                LJIIJJI(task);
            }
            LJIILIIL.LIZIZ(task);
        }
    }
}
