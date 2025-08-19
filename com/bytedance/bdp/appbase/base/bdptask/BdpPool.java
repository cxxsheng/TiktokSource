package com.bytedance.bdp.appbase.base.bdptask;

import X.C1C0E;
import Y.ACallableS437S0100000_51;
import android.os.Looper;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.info.BdpAppInfoUtil;
import com.bytedance.bdp.appbase.base.monitor.BdpExceptionMonitor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.AFLambdaS345S0000000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class BdpPool {
    public static final BdpPool INSTANCE = new BdpPool();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(186));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(31));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(30));
    public static boolean LIZLLL = true;

    @JvmStatic
    public static final void disableTriggerMainTask() {
        LIZLLL = false;
    }

    @JvmStatic
    public static final void preStartPoolThreads() {
        getImpl().preStartPoolThreads();
    }

    @JvmStatic
    public static final BdpTask curThreadTask() {
        return getImpl().getThreadTask();
    }

    @JvmStatic
    public static final ExecutorService getCpuExecutor() {
        return (ExecutorService) LIZJ.getValue();
    }

    @JvmStatic
    public static final ExecutorService getIOExecutor() {
        return (C1C0E) LIZIZ.getValue();
    }

    public static final BdpPoolService getImpl() {
        return (BdpPoolService) LIZ.getValue();
    }

    @JvmStatic
    public static final Thread.UncaughtExceptionHandler getUncaughtExceptionHandler() {
        return getImpl().getUncaughtExceptionHandler();
    }

    @JvmStatic
    public static final boolean isOnLogic() {
        return Intrinsics.areEqual("Bdp-Logic", ThreadMethodProxy.currentThread().getName());
    }

    @JvmStatic
    public static final boolean isOnMain() {
        return Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper());
    }

    @JvmStatic
    public static final boolean isOnCPUPool() {
        BdpTask.TaskType taskType;
        BdpTask threadTask = getImpl().getThreadTask();
        if (threadTask != null) {
            taskType = threadTask.taskType;
        } else {
            taskType = null;
        }
        if (taskType == BdpTask.TaskType.CPU) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean isOnIOPool() {
        BdpTask.TaskType taskType;
        BdpTask threadTask = getImpl().getThreadTask();
        if (threadTask != null) {
            taskType = threadTask.taskType;
        } else {
            taskType = null;
        }
        if (taskType == BdpTask.TaskType.IO) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean isOnOWNPool() {
        BdpTask.TaskType taskType;
        BdpTask threadTask = getImpl().getThreadTask();
        if (threadTask != null) {
            taskType = threadTask.taskType;
        } else {
            taskType = null;
        }
        if (taskType == BdpTask.TaskType.OWN) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final void triggerMainTask() {
        if (LIZLLL && isOnMain()) {
            getImpl().triggerMainTask();
        }
    }

    static {
        final Thread.UncaughtExceptionHandler uncaughtExceptionHandler = getUncaughtExceptionHandler();
        setUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: X.0Iou
            @Override // java.lang.Thread.UncaughtExceptionHandler
            public final void uncaughtException(Thread thread, Throwable th) {
                BdpExceptionMonitor.reportCustomException(null, null, "threadpool-exception", th);
                if (Intrinsics.areEqual("local_test", BdpAppInfoUtil.getInstance().getChannel())) {
                    uncaughtExceptionHandler.uncaughtException(thread, th);
                }
            }
        });
    }

    @JvmStatic
    public static final void setTaskExecuteStatusListener(TaskExecuteStatusListener taskExecuteStatusListener) {
        getImpl().setTaskExecuteStatusListener(taskExecuteStatusListener);
    }

    public final void updateLifecycle$bdp_infrastructure_release(int i) {
        getImpl().updateLifecycle(i);
    }

    @JvmStatic
    public static final <T> void cancelAll(ArrayList<Future<T>> futures) {
        Intrinsics.checkNotNullParameter(futures, "futures");
        getImpl().cancelAll(futures);
    }

    @JvmStatic
    public static final void cancelGroup(GroupConfig group) {
        Intrinsics.checkNotNullParameter(group, "group");
        cancelGroup(group, true);
    }

    @JvmStatic
    public static final void cancelRunnable(Runnable runnable) {
        cancelRunnable(runnable, true);
    }

    @JvmStatic
    public static final void directRun(final Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        directRun("", new Callable() { // from class: X.01cf
            @Override // java.util.concurrent.Callable
            public final Object call() {
                runnable.run();
                return Unit.INSTANCE;
            }
        });
    }

    @JvmStatic
    public static final int getMaxConcurrentAndReset(BdpTask.TaskType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return getImpl().getMaxConcurrentAndReset(type);
    }

    @JvmStatic
    public static final PoolStatus getPoolStatus(BdpTask.TaskType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return getImpl().getPoolStatus(type);
    }

    @JvmStatic
    public static final int postLogic(Runnable r) {
        Intrinsics.checkNotNullParameter(r, "r");
        return postLogic(0L, r);
    }

    @JvmStatic
    public static final void setUncaughtExceptionHandler(Thread.UncaughtExceptionHandler handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        getImpl().setUncaughtExceptionHandler(handler);
    }

    @JvmStatic
    public static final void cancelTask(int i) {
        cancelTask(i, true);
    }

    @JvmStatic
    public static final int execute(Runnable r) {
        Intrinsics.checkNotNullParameter(r, "r");
        return execute(BdpTask.TaskType.CPU, r);
    }

    @JvmStatic
    public static final void executeQuickly(final Function0<Unit> task) {
        Intrinsics.checkNotNullParameter(task, "task");
        execute(new BdpTask(BdpTask.TaskType.CPU, 0L, true, new Runnable() { // from class: X.0Ja2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                task.invoke();
            }
        }));
    }

    @JvmStatic
    public static final Object futureGet(int i) {
        return getImpl().futureGet(i);
    }

    @JvmStatic
    public static final void postIOQuickly(final Function0<Unit> task) {
        Intrinsics.checkNotNullParameter(task, "task");
        execute(new BdpTask(BdpTask.TaskType.IO, 0L, true, new Runnable() { // from class: X.0Ja3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                task.invoke();
            }
        }));
    }

    @JvmStatic
    public static final void postLogicQuickly(final Function0<Unit> task) {
        Intrinsics.checkNotNullParameter(task, "task");
        execute(new BdpTask(BdpTask.TaskType.LOGIC, 0L, true, new Runnable() { // from class: X.0Ja5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                task.invoke();
            }
        }));
    }

    @JvmStatic
    public static final int postMain(Runnable r) {
        Intrinsics.checkNotNullParameter(r, "r");
        return postMain(0L, r);
    }

    @JvmStatic
    public static final int runOnAsyncIfMain(Runnable r) {
        Intrinsics.checkNotNullParameter(r, "r");
        return runOnAsyncIfMain(BdpTask.TaskType.CPU, r);
    }

    @JvmStatic
    public static final int runOnMain(final Function0<Unit> r) {
        Intrinsics.checkNotNullParameter(r, "r");
        if (isOnMain()) {
            directRun("", new Callable() { // from class: X.01lQ
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    r.invoke();
                    return Unit.INSTANCE;
                }
            });
            return 0;
        }
        return postMain(0L, r);
    }

    @JvmStatic
    public static final int execute(Function0<Unit> r) {
        Intrinsics.checkNotNullParameter(r, "r");
        return execute(BdpTask.TaskType.CPU, r);
    }

    @JvmStatic
    public static final void executeQuickly(Runnable task) {
        Intrinsics.checkNotNullParameter(task, "task");
        execute(new BdpTask(BdpTask.TaskType.CPU, 0L, true, task));
    }

    @JvmStatic
    public static final void postIOQuickly(Runnable task) {
        Intrinsics.checkNotNullParameter(task, "task");
        execute(new BdpTask(BdpTask.TaskType.IO, 0L, true, task));
    }

    @JvmStatic
    public static final void postLogicQuickly(Runnable task) {
        Intrinsics.checkNotNullParameter(task, "task");
        execute(new BdpTask(BdpTask.TaskType.LOGIC, 0L, true, task));
    }

    @JvmStatic
    public static final int postMain(Function0<Unit> r) {
        Intrinsics.checkNotNullParameter(r, "r");
        return postMain(0L, r);
    }

    @JvmStatic
    public static final int runOnAsyncIfMain(Function0<Unit> r) {
        Intrinsics.checkNotNullParameter(r, "r");
        return runOnAsyncIfMain(BdpTask.TaskType.CPU, r);
    }

    @JvmStatic
    public static final int runOnMain(Runnable r) {
        Intrinsics.checkNotNullParameter(r, "r");
        if (isOnMain()) {
            directRun(r);
            return 0;
        }
        return postMain(0L, r);
    }

    @JvmStatic
    public static final void runOnMainQuickly(final Function0<Unit> r) {
        Intrinsics.checkNotNullParameter(r, "r");
        if (isOnMain()) {
            directRun("", new Callable() { // from class: X.01lS
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    r.invoke();
                    return Unit.INSTANCE;
                }
            });
        } else {
            execute(new BdpTask(BdpTask.TaskType.MAIN, 0L, true, new Runnable() { // from class: X.0JaA
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    r.invoke();
                }
            }));
        }
    }

    @JvmStatic
    public static final void runOnMainQuickly(final Runnable r) {
        Intrinsics.checkNotNullParameter(r, "r");
        if (isOnMain()) {
            directRun("", new Callable() { // from class: X.01cg
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    r.run();
                    return Unit.INSTANCE;
                }
            });
        } else {
            execute(new BdpTask(BdpTask.TaskType.MAIN, 0L, true, r));
        }
    }

    @JvmStatic
    public static final int execute(BdpTask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (BdpTrace.getTraceList$bdp_infrastructure_release() == null) {
            return ((Number) directRun("BdpPool.execute", new ACallableS437S0100000_51(task, 0))).intValue();
        }
        return getImpl().execute(task);
    }

    @JvmStatic
    public static final void cancelRunnable(Runnable runnable, boolean z) {
        getImpl().cancelRunnable(runnable, z);
    }

    @JvmStatic
    public static final void cancelTask(int i, boolean z) {
        getImpl().cancelTask(i, z);
    }

    @JvmStatic
    public static final void cancelTask(BdpTask task, boolean z) {
        Intrinsics.checkNotNullParameter(task, "task");
        getImpl().cancelTask(task, z);
    }

    @JvmStatic
    public static final void cancelGroup(GroupConfig group, boolean z) {
        Intrinsics.checkNotNullParameter(group, "group");
        getImpl().cancelGroup(group, z);
    }

    @JvmStatic
    public static final <V> V directRun(String trace, Callable<V> callable) {
        Intrinsics.checkNotNullParameter(trace, "trace");
        Intrinsics.checkNotNullParameter(callable, "callable");
        return (V) directRun(trace, null, callable);
    }

    @JvmStatic
    public static final int postLogic(long j, Runnable r) {
        Intrinsics.checkNotNullParameter(r, "r");
        return execute(new BdpTask(BdpTask.TaskType.LOGIC, j, false, r));
    }

    @JvmStatic
    public static final int urgentRunOnMain(Runnable r, String trace) {
        Intrinsics.checkNotNullParameter(r, "r");
        Intrinsics.checkNotNullParameter(trace, "trace");
        if (isOnMain()) {
            directRun(r);
            return 0;
        }
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.runnable(r);
        builder.trace(trace);
        builder.onMainUrgent();
        builder.nonCancel();
        return execute(builder.build());
    }

    @JvmStatic
    public static final int postLogic(long j, final Function0<Unit> r) {
        Intrinsics.checkNotNullParameter(r, "r");
        return execute(new BdpTask(BdpTask.TaskType.LOGIC, j, false, new Runnable() { // from class: X.0Ja4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                r.invoke();
            }
        }));
    }

    @JvmStatic
    public static final int runOnMain(LifecycleOwner lifecycleOwner, Runnable r) {
        Intrinsics.checkNotNullParameter(r, "r");
        if (isOnMain()) {
            directRun(r);
            return 0;
        }
        return postMain(lifecycleOwner, 0L, r);
    }

    @JvmStatic
    public static final int postMain(long j, Runnable r) {
        Intrinsics.checkNotNullParameter(r, "r");
        return execute(new BdpTask(BdpTask.TaskType.MAIN, j, false, r));
    }

    @JvmStatic
    public static final int runOnAsyncIfMain(BdpTask.TaskType taskType, Runnable r) {
        Intrinsics.checkNotNullParameter(r, "r");
        if (isOnMain()) {
            if (taskType == null) {
                taskType = BdpTask.TaskType.CPU;
            }
            return execute(taskType, r);
        }
        directRun(r);
        return 0;
    }

    @JvmStatic
    public static final int runOnMain(LifecycleOwner lifecycleOwner, final Function0<Unit> r) {
        Intrinsics.checkNotNullParameter(r, "r");
        if (isOnMain()) {
            directRun("", new Callable() { // from class: X.01lR
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    r.invoke();
                    return Unit.INSTANCE;
                }
            });
            return 0;
        }
        return postMain(lifecycleOwner, 0L, new Runnable() { // from class: X.0Ja9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                r.invoke();
            }
        });
    }

    @JvmStatic
    public static final int execute(BdpTask.TaskType taskType, Runnable r) {
        BdpTask.TaskType taskType2 = taskType;
        Intrinsics.checkNotNullParameter(r, "r");
        if (taskType2 == null) {
            taskType2 = BdpTask.TaskType.CPU;
        }
        return execute(new BdpTask(taskType2, 0L, false, r));
    }

    @JvmStatic
    public static final int postMain(long j, final Function0<Unit> r) {
        Intrinsics.checkNotNullParameter(r, "r");
        return execute(new BdpTask(BdpTask.TaskType.MAIN, j, false, new Runnable() { // from class: X.0Ja6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                r.invoke();
            }
        }));
    }

    @JvmStatic
    public static final int runOnAsyncIfMain(BdpTask.TaskType taskType, final Function0<Unit> r) {
        Intrinsics.checkNotNullParameter(r, "r");
        if (isOnMain()) {
            if (taskType == null) {
                taskType = BdpTask.TaskType.CPU;
            }
            return execute(taskType, r);
        }
        directRun("", new Callable() { // from class: X.01lP
            @Override // java.util.concurrent.Callable
            public final Object call() {
                r.invoke();
                return Unit.INSTANCE;
            }
        });
        return 0;
    }

    @JvmStatic
    public static final int execute(BdpTask.TaskType taskType, final Function0<Unit> r) {
        BdpTask.TaskType taskType2 = taskType;
        Intrinsics.checkNotNullParameter(r, "r");
        if (taskType2 == null) {
            taskType2 = BdpTask.TaskType.CPU;
        }
        return execute(new BdpTask(taskType2, 0L, false, new Runnable() { // from class: X.0Ja0
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                r.invoke();
            }
        }));
    }

    @JvmStatic
    public static final int execute(LifecycleOwner lifecycleOwner, BdpTask.TaskType taskType, final Function0<Unit> r) {
        Intrinsics.checkNotNullParameter(r, "r");
        return execute(lifecycleOwner, taskType, new Runnable() { // from class: X.0Ja1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                r.invoke();
            }
        });
    }

    @JvmStatic
    public static final Object futureGet(int i, long j, TimeUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        return getImpl().futureGet(i, j, unit);
    }

    @JvmStatic
    public static final int postMain(LifecycleOwner lifecycleOwner, long j, final Function0<Unit> r) {
        Intrinsics.checkNotNullParameter(r, "r");
        return postMain(lifecycleOwner, j, new Runnable() { // from class: X.0Ja7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                r.invoke();
            }
        });
    }

    @JvmStatic
    public static final int runOnAsyncIfMain(LifecycleOwner lifecycleOwner, BdpTask.TaskType taskType, final Function0<Unit> r) {
        Intrinsics.checkNotNullParameter(r, "r");
        return runOnAsyncIfMain(lifecycleOwner, taskType, new Runnable() { // from class: X.0Ja8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                r.invoke();
            }
        });
    }

    @JvmStatic
    public static final int postLogic(LifecycleOwner lifecycleOwner, long j, Runnable r) {
        Intrinsics.checkNotNullParameter(r, "r");
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.runnable(r);
        builder.delayed(j, TimeUnit.MILLISECONDS);
        builder.lifecycleOnlyDestroy(lifecycleOwner);
        builder.onLogic();
        return execute(builder.build());
    }

    @JvmStatic
    public static final int execute(LifecycleOwner lifecycleOwner, BdpTask.TaskType taskType, Runnable r) {
        Intrinsics.checkNotNullParameter(r, "r");
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.runnable(r);
        if (taskType == null) {
            taskType = BdpTask.TaskType.CPU;
        }
        builder.taskType(taskType);
        builder.lifecycleOnlyDestroy(lifecycleOwner);
        return execute(builder.build());
    }

    @JvmStatic
    public static final int postMain(LifecycleOwner lifecycleOwner, long j, Runnable r) {
        Intrinsics.checkNotNullParameter(r, "r");
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.runnable(r);
        builder.delayed(j, TimeUnit.MILLISECONDS);
        builder.lifecycleOnlyDestroy(lifecycleOwner);
        builder.onMain();
        return execute(builder.build());
    }

    @JvmStatic
    public static final int runOnAsyncIfMain(LifecycleOwner lifecycleOwner, BdpTask.TaskType taskType, Runnable r) {
        Intrinsics.checkNotNullParameter(r, "r");
        if (isOnMain()) {
            BdpTask.Builder builder = new BdpTask.Builder();
            if (taskType == null) {
                taskType = BdpTask.TaskType.CPU;
            }
            builder.taskType(taskType);
            builder.runnable(r);
            builder.lifecycleOnlyDestroy(lifecycleOwner);
            return execute(builder.build());
        }
        directRun(r);
        return 0;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0060  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <V> V directRun(java.lang.String r13, java.util.LinkedList<com.bytedance.bdp.appbase.base.bdptask.TracePoint> r14, java.util.concurrent.Callable<V> r15) throws java.lang.Exception {
        /*
            java.lang.String r0 = "trace"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            java.lang.String r0 = "callable"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            boolean r0 = com.bytedance.bdp.appbase.base.bdptask.BdpTrace.ENABLE
            if (r0 != 0) goto L19
            triggerMainTask()
            java.lang.Object r0 = r15.call()
            triggerMainTask()
            return r0
        L19:
            triggerMainTask()
            int r0 = r13.length()
            r12 = 0
            r4 = 1
            if (r0 <= 0) goto L65
            r0 = 1
        L25:
            if (r0 == 0) goto L62
            long r10 = java.lang.System.currentTimeMillis()
        L2b:
            java.util.LinkedList r6 = com.bytedance.bdp.appbase.base.bdptask.BdpTrace.getTraceList$bdp_infrastructure_release()
            java.lang.String r8 = ""
            if (r14 == 0) goto L60
            int r0 = r14.size()
            if (r0 <= 0) goto L60
            java.lang.Object r2 = r14.getFirst()
            com.bytedance.bdp.appbase.base.bdptask.TracePoint r2 = (com.bytedance.bdp.appbase.base.bdptask.TracePoint) r2
            int r1 = r2.event
            r0 = 3
            if (r1 != r0) goto L60
            java.lang.String r3 = r2.getEventKey()
        L48:
            if (r6 == 0) goto L55
            if (r14 != 0) goto L55
            r7 = r6
        L4d:
            r5 = 4
            java.lang.String r9 = ") "
            java.lang.String r1 = "FIN("
            if (r14 == 0) goto L6a
            goto L67
        L55:
            java.util.LinkedList r7 = new java.util.LinkedList
            r7.<init>()
            java.lang.ThreadLocal<java.util.LinkedList<com.bytedance.bdp.appbase.base.bdptask.TracePoint>> r0 = X.C2270171Dme.LIZIZ
            r0.set(r7)
            goto L4d
        L60:
            r3 = r8
            goto L48
        L62:
            r10 = 0
            goto L2b
        L65:
            r0 = 0
            goto L25
        L67:
            com.bytedance.bdp.appbase.base.bdptask.BdpTrace.insertTraceListLast(r14)     // Catch: java.lang.Throwable -> Lb8
        L6a:
            com.bytedance.bdp.appbase.base.bdptask.TracePoint r2 = new com.bytedance.bdp.appbase.base.bdptask.TracePoint     // Catch: java.lang.Throwable -> Lb8
            r2.<init>(r13, r3, r4)     // Catch: java.lang.Throwable -> Lb8
            X.C2270171Dme.LIZJ(r2)     // Catch: java.lang.Throwable -> Lb8
            int r0 = r13.length()     // Catch: java.lang.Throwable -> Lb8
            if (r0 <= 0) goto L7a
            r0 = 1
            goto L7b
        L7a:
            r0 = 0
        L7b:
            if (r0 == 0) goto L80
            X.C2270171Dme.LIZ(r7, r2)     // Catch: java.lang.Throwable -> Lb8
        L80:
            java.lang.Object r4 = r15.call()     // Catch: java.lang.Throwable -> Lb8
            int r0 = r13.length()
            if (r0 <= 0) goto L8b
            r12 = 1
        L8b:
            if (r12 == 0) goto Lac
            com.bytedance.bdp.appbase.base.bdptask.TracePoint r3 = new com.bytedance.bdp.appbase.base.bdptask.TracePoint
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r1)
            long r0 = java.lang.System.currentTimeMillis()
            long r0 = r0 - r10
            r2.append(r0)
            r2.append(r9)
            r2.append(r13)
            java.lang.String r0 = r2.toString()
            r3.<init>(r0, r8, r5)
            X.C2270171Dme.LIZ(r7, r3)
        Lac:
            X.C2270171Dme.LIZLLL()
            java.lang.ThreadLocal<java.util.LinkedList<com.bytedance.bdp.appbase.base.bdptask.TracePoint>> r0 = X.C2270171Dme.LIZIZ
            r0.set(r6)
            triggerMainTask()
            return r4
        Lb8:
            r4 = move-exception
            int r0 = r13.length()
            if (r0 <= 0) goto Lc0
            r12 = 1
        Lc0:
            if (r12 == 0) goto Le1
            com.bytedance.bdp.appbase.base.bdptask.TracePoint r3 = new com.bytedance.bdp.appbase.base.bdptask.TracePoint
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r1)
            long r0 = java.lang.System.currentTimeMillis()
            long r0 = r0 - r10
            r2.append(r0)
            r2.append(r9)
            r2.append(r13)
            java.lang.String r0 = r2.toString()
            r3.<init>(r0, r8, r5)
            X.C2270171Dme.LIZ(r7, r3)
        Le1:
            X.C2270171Dme.LIZLLL()
            java.lang.ThreadLocal<java.util.LinkedList<com.bytedance.bdp.appbase.base.bdptask.TracePoint>> r0 = X.C2270171Dme.LIZIZ
            r0.set(r6)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.appbase.base.bdptask.BdpPool.directRun(java.lang.String, java.util.LinkedList, java.util.concurrent.Callable):java.lang.Object");
    }
}
