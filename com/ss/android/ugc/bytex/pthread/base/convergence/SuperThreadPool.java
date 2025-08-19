package com.ss.android.ugc.bytex.pthread.base.convergence;

import com.ss.android.ugc.bytex.pthread.base.convergence.executor.DefaultThreadPoolExecutor;
import com.ss.android.ugc.bytex.pthread.base.convergence.executor.IThreadNameTransformer;
import com.ss.android.ugc.bytex.pthread.base.convergence.external.IRunnableScheduler;
import com.ss.android.ugc.bytex.pthread.base.convergence.external.IThreadMonitor;
import com.ss.android.ugc.bytex.pthread.base.convergence.external.IThreadWorker;
import com.ss.android.ugc.bytex.pthread.base.convergence.external.ThreadLifecycleObserver;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.IRunnableWrapperCreator;
import com.ss.android.ugc.bytex.pthread.base.convergence.scheduler.DirectScheduler;
import com.ss.android.ugc.bytex.pthread.base.convergence.scheduler.PriorityRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.scheduler.Scheduler;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadAsyncTask;
import java.util.concurrent.Executor;
import kotlin.Deprecated;
import kotlin.ReplaceWith;

/* loaded from: classes21.dex */
public final class SuperThreadPool {
    public static boolean enableDelayedWorkQueueProxy;
    public static boolean enableHandlerThreadReuse;
    public static boolean enableLog;
    public static boolean enableThreadGroupOpt;
    public static boolean enableThreadToStringOpt;
    public static volatile int mEnable;
    public static IRunnableScheduler runnableScheduler;
    public static ThreadLifecycleObserver threadLifecycleObserver;
    public static volatile IThreadMonitor threadMonitor;
    public static IThreadNameTransformer threadNameTransformer;
    public static volatile IRunnableWrapperCreator wrapperCreator;
    public static final SuperThreadPool INSTANCE = new SuperThreadPool();
    public static boolean enableBlockFetchTask = true;
    public static boolean allowAllCoreThreadTimeOut = true;
    public static boolean enablePriority = true;
    public static long scheduledThreadPoolMaxKeepAliveTime = 1000;
    public static volatile Scheduler scheduler = new DirectScheduler(new DefaultThreadPoolExecutor());

    @Deprecated(message = "recommend use execute(worker: PriorityRunnable, type: Int)")
    public final void execute(IThreadWorker iThreadWorker) {
        scheduler.scheduling(0, iThreadWorker);
    }

    public final void execute(PriorityRunnable priorityRunnable, int i) {
        scheduler.scheduling(i, priorityRunnable);
    }

    public final boolean getAllowAllCoreThreadTimeOut() {
        return allowAllCoreThreadTimeOut;
    }

    public final boolean getEnableBlockFetchTask() {
        return enableBlockFetchTask;
    }

    public final boolean getEnableDelayedWorkQueueProxy() {
        return enableDelayedWorkQueueProxy;
    }

    public final boolean getEnableHandlerThreadReuse() {
        return enableHandlerThreadReuse;
    }

    public final boolean getEnableLog() {
        return enableLog;
    }

    public final boolean getEnablePriority() {
        return enablePriority;
    }

    public final boolean getEnableThreadGroupOpt() {
        return enableThreadGroupOpt;
    }

    public final boolean getEnableThreadToStringOpt() {
        return enableThreadToStringOpt;
    }

    public final IRunnableScheduler getRunnableScheduler() {
        return runnableScheduler;
    }

    public final long getScheduledThreadPoolMaxKeepAliveTime() {
        return scheduledThreadPoolMaxKeepAliveTime;
    }

    public final ThreadLifecycleObserver getThreadLifecycleObserver() {
        return threadLifecycleObserver;
    }

    public final IThreadMonitor getThreadMonitor() {
        return threadMonitor;
    }

    public final IThreadNameTransformer getThreadNameTransformer() {
        return threadNameTransformer;
    }

    public final IRunnableWrapperCreator getWrapperCreator() {
        return wrapperCreator;
    }

    public final boolean isEnable(int i) {
        return (mEnable & i) == i;
    }

    public final void setAllowAllCoreThreadTimeOut(boolean z) {
        allowAllCoreThreadTimeOut = z;
    }

    public final void setEnableBlockFetchTask(boolean z) {
        enableBlockFetchTask = z;
    }

    public final void setEnableDelayedWorkQueueProxy(boolean z) {
        enableDelayedWorkQueueProxy = z;
    }

    public final void setEnableHandlerThreadReuse(boolean z) {
        enableHandlerThreadReuse = z;
    }

    public final void setEnableLog(boolean z) {
        enableLog = z;
    }

    public final void setEnablePriority(boolean z) {
        enablePriority = z;
    }

    public final void setEnableThreadGroupOpt(boolean z) {
        enableThreadGroupOpt = z;
    }

    public final void setEnableThreadToStringOpt(boolean z) {
        enableThreadToStringOpt = z;
    }

    public final void setEnableType(int i) {
        mEnable = i;
    }

    @Deprecated(message = "recommend use setScheduler", replaceWith = @ReplaceWith(expression = "setScheduler", imports = {}))
    public final void setExecutor(Executor executor) {
        setScheduler(new DirectScheduler(executor));
    }

    public final void setMaxAsyncTaskThreadCount(int i) {
        PthreadAsyncTask.setMaxAsyncTaskThreadCount(i);
    }

    public final void setRunnableScheduler(IRunnableScheduler iRunnableScheduler) {
        runnableScheduler = iRunnableScheduler;
    }

    public final void setScheduledThreadPoolMaxKeepAliveTime(long j) {
        scheduledThreadPoolMaxKeepAliveTime = j;
    }

    public final void setScheduler(Scheduler scheduler2) {
        scheduler = scheduler2;
    }

    public final void setThreadLifecycleObserver(ThreadLifecycleObserver threadLifecycleObserver2) {
        threadLifecycleObserver = threadLifecycleObserver2;
    }

    public final void setThreadMonitor(IThreadMonitor iThreadMonitor) {
        threadMonitor = iThreadMonitor;
    }

    public final void setThreadNameTransformer(IThreadNameTransformer iThreadNameTransformer) {
        threadNameTransformer = iThreadNameTransformer;
    }

    public final void setWrapperCreator(IRunnableWrapperCreator iRunnableWrapperCreator) {
        wrapperCreator = iRunnableWrapperCreator;
    }
}
