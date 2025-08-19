package com.ss.android.ugc.nimbleworker.task;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.android.ugc.nimbleworker.core.task.CacheWrapper;

/* loaded from: classes21.dex */
public class RunnableTrickRunnableWrapper extends RunnableTrickBaseWrapper implements Wrapper {
    public CallbackRunnable _d_p;
    public final Runnable runnable;

    @Override // com.ss.android.ugc.nimbleworker.task.RunnableTrickBaseWrapper, com.ss.android.ugc.nimbleworker.core.task.CacheWrapper, com.ss.android.ugc.nimbleworker.Task
    public /* bridge */ /* synthetic */ int getPriority() {
        return super.getPriority();
    }

    @Override // com.ss.android.ugc.nimbleworker.task.RunnableTrickBaseWrapper, com.ss.android.ugc.nimbleworker.core.task.CacheWrapper
    public /* bridge */ /* synthetic */ Condition getTaskCondition() {
        return super.getTaskCondition();
    }

    @Override // com.ss.android.ugc.nimbleworker.task.RunnableTrickBaseWrapper, com.ss.android.ugc.nimbleworker.core.task.CacheWrapper
    public /* bridge */ /* synthetic */ ResourceType getTaskResourceType() {
        return super.getTaskResourceType();
    }

    @Override // com.ss.android.ugc.nimbleworker.task.RunnableTrickBaseWrapper, com.ss.android.ugc.nimbleworker.core.task.CacheWrapper
    public /* bridge */ /* synthetic */ ScheduleType getTaskScheduleType() {
        return super.getTaskScheduleType();
    }

    @Override // com.ss.android.ugc.nimbleworker.task.RunnableTrickBaseWrapper, com.ss.android.ugc.nimbleworker.Task
    public /* bridge */ /* synthetic */ Worker getWorker() {
        super.getWorker();
        return this;
    }

    @Override // com.ss.android.ugc.nimbleworker.task.RunnableTrickBaseWrapper, com.ss.android.ugc.nimbleworker.Task
    public /* bridge */ /* synthetic */ String key() {
        return super.key();
    }

    @Override // com.ss.android.ugc.nimbleworker.Worker
    public Worker.Result doWork() {
        this.runnable.run();
        return Worker.Result.success();
    }

    @Override // com.ss.android.ugc.nimbleworker.task.Wrapper
    public Object getOrigin() {
        Runnable runnable = this.runnable;
        if (runnable instanceof Wrapper) {
            return ((Wrapper) runnable).getOrigin();
        }
        return runnable;
    }

    public int hashCode() {
        return getOrigin().hashCode();
    }

    @Override // com.ss.android.ugc.nimbleworker.task.Delegate
    public String getDelegatedName() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.runnable.getClass().getName());
        sb.append("@");
        sb.append(this.runnable.hashCode());
        return StringBuilderCache.release(sb);
    }

    public boolean equals(Object obj) {
        if (obj instanceof Wrapper) {
            if (getOrigin() == ((Wrapper) obj).getOrigin()) {
                return true;
            }
            return false;
        }
        if (getOrigin() == obj) {
            return true;
        }
        return false;
    }

    public RunnableTrickRunnableWrapper(String str, Runnable runnable) {
        super(str);
        this.runnable = runnable;
    }

    public static CacheWrapper get(String str, Runnable runnable) {
        if (runnable instanceof Comparable) {
            return new RunnableTrickRunnableComparable(str, runnable);
        }
        return new RunnableTrickRunnableWrapper(str, runnable);
    }
}
