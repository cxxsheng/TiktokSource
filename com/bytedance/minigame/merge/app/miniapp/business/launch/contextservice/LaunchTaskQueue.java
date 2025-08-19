package com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice;

import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.minigame.merge.miniapp.report.TimeLogger;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class LaunchTaskQueue {
    public final String TAG;
    public final BdpAppContext mAppContext;
    public final HashMap<String, List<DependLaunchTask>> mDependencyTaskMap;
    public final HashSet<String> mDoneTags;
    public final ReentrantLock mLock;

    public final BdpAppContext getMAppContext() {
        return this.mAppContext;
    }

    public LaunchTaskQueue(BdpAppContext mAppContext) {
        Intrinsics.checkNotNullParameter(mAppContext, "mAppContext");
        this.mAppContext = mAppContext;
        this.TAG = "LaunchTaskQueue";
        this.mDoneTags = new HashSet<>();
        this.mDependencyTaskMap = new HashMap<>();
        this.mLock = new ReentrantLock();
    }

    private final int addDependencies(DependLaunchTask dependLaunchTask) {
        this.mLock.lock();
        try {
            int i = 0;
            for (String str : dependLaunchTask.getDependencies()) {
                if (!this.mDoneTags.contains(str)) {
                    List<DependLaunchTask> arrayList = this.mDependencyTaskMap.get(str);
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                    }
                    arrayList.add(dependLaunchTask);
                    this.mDependencyTaskMap.put(str, arrayList);
                    i++;
                }
            }
            dependLaunchTask.getCounter().compareAndSet(0, i);
            return i;
        } finally {
            this.mLock.unlock();
        }
    }

    public final void postRun(final DependLaunchTask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        TimeLogger timeLogger = (TimeLogger) this.mAppContext.getService(TimeLogger.class);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.TAG);
        sb.append("_postRun_");
        sb.append(task.getTag());
        timeLogger.logTimeDuration(StringBuilderCache.release(sb));
        if (addDependencies(task) == 0) {
            BdpTask.Builder builder = new BdpTask.Builder();
            builder.onOWN();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("LaunchTaskQueue task=");
            sb2.append(task);
            builder.trace(StringBuilderCache.release(sb2));
            builder.runnable(new Runnable() { // from class: com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchTaskQueue.postRun.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    LaunchTaskQueue.this.runTaskImmediately(task);
                }
            });
            builder.start();
        }
    }

    public final void runTaskImmediately(DependLaunchTask dependLaunchTask) {
        TimeLogger timeLogger = (TimeLogger) this.mAppContext.getService(TimeLogger.class);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.TAG);
        sb.append("_runTask: ");
        sb.append(dependLaunchTask);
        timeLogger.logTimeDuration(StringBuilderCache.release(sb));
        dependLaunchTask.run();
        TimeLogger timeLogger2 = (TimeLogger) this.mAppContext.getService(TimeLogger.class);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.TAG);
        sb2.append("_runTaskFinish: ");
        sb2.append(dependLaunchTask);
        timeLogger2.logTimeDuration(StringBuilderCache.release(sb2));
        markTaskDone(dependLaunchTask.getTag());
    }

    public final void markTaskDone(String doneTag) {
        Intrinsics.checkNotNullParameter(doneTag, "doneTag");
        ArrayList arrayList = new ArrayList();
        this.mLock.lock();
        try {
            this.mDoneTags.add(doneTag);
            List<DependLaunchTask> list = this.mDependencyTaskMap.get(doneTag);
            if (list != null) {
                Iterator<DependLaunchTask> it = list.iterator();
                while (it != null) {
                    if (!it.hasNext()) {
                        break;
                    }
                    DependLaunchTask next = it.next();
                    if (next.getCounter().decrementAndGet() == 0) {
                        it.remove();
                        Condition condition = next.getCondition();
                        if (condition != null) {
                            condition.signalAll();
                            next.setCondition(null);
                        } else {
                            arrayList.add(next);
                        }
                    }
                }
            }
            this.mLock.unlock();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                final DependLaunchTask dependLaunchTask = (DependLaunchTask) it2.next();
                BdpTask.Builder builder = new BdpTask.Builder();
                builder.onOWN();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("LaunchTaskQueue task=");
                sb.append(dependLaunchTask);
                builder.trace(StringBuilderCache.release(sb));
                builder.runnable(new Runnable() { // from class: com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchTaskQueue$markTaskDone$1$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.this$0.runTaskImmediately(dependLaunchTask);
                    }
                });
                builder.start();
            }
        } catch (Throwable th) {
            this.mLock.unlock();
            throw th;
        }
    }

    public final void waitRun(DependLaunchTask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        TimeLogger timeLogger = (TimeLogger) this.mAppContext.getService(TimeLogger.class);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.TAG);
        sb.append("_waitRun_");
        sb.append(task.getTag());
        sb.append(' ');
        sb.append(ThreadMethodProxy.currentThread());
        timeLogger.logTimeDuration(StringBuilderCache.release(sb));
        if (addDependencies(task) != 0) {
            this.mLock.lock();
            while (true) {
                try {
                    if (task.getCondition() == null) {
                        task.setCondition(this.mLock.newCondition());
                    }
                    Condition condition = task.getCondition();
                    if (condition != null) {
                        condition.await(5000L, TimeUnit.MILLISECONDS);
                    }
                    if (task.getCounter().get() == 0) {
                        break;
                    }
                    TimeLogger timeLogger2 = (TimeLogger) this.mAppContext.getService(TimeLogger.class);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(this.TAG);
                    sb2.append("_waitRun_timeout_");
                    sb2.append(task);
                    timeLogger2.logError(StringBuilderCache.release(sb2));
                } finally {
                    this.mLock.unlock();
                }
            }
        }
        runTaskImmediately(task);
    }
}
