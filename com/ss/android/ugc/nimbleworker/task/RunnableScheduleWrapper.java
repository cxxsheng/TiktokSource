package com.ss.android.ugc.nimbleworker.task;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.android.ugc.nimbleworker.core.task.CacheWrapper;

/* loaded from: classes21.dex */
public class RunnableScheduleWrapper extends CacheWrapper implements Worker, Wrapper {
    public CallbackRunnable _d_p;
    public final String delegateName;
    public final Object origin;
    public final ResourceType resourceType;
    public final Runnable runnable;
    public final ScheduleType scheduleType;
    public final long startNanoTime;

    @Override // com.ss.android.ugc.nimbleworker.core.task.CacheWrapper
    public Condition getTaskCondition() {
        return null;
    }

    @Override // com.ss.android.ugc.nimbleworker.Task
    public Worker getWorker() {
        return this;
    }

    @Override // com.ss.android.ugc.nimbleworker.Task
    public String key() {
        return "";
    }

    @Override // com.ss.android.ugc.nimbleworker.core.task.CacheWrapper, com.ss.android.ugc.nimbleworker.core.DelayTime
    public long getStartNanoTime() {
        return this.startNanoTime;
    }

    @Override // com.ss.android.ugc.nimbleworker.core.task.CacheWrapper
    public ResourceType getTaskResourceType() {
        return this.resourceType;
    }

    @Override // com.ss.android.ugc.nimbleworker.core.task.CacheWrapper
    public ScheduleType getTaskScheduleType() {
        return this.scheduleType;
    }

    @Override // com.ss.android.ugc.nimbleworker.Worker
    public Worker.Result doWork() {
        this.runnable.run();
        return Worker.Result.success();
    }

    @Override // com.ss.android.ugc.nimbleworker.task.Wrapper
    public Object getOrigin() {
        Object obj = this.origin;
        if (obj instanceof Wrapper) {
            return ((Wrapper) obj).getOrigin();
        }
        return obj;
    }

    public int hashCode() {
        return getOrigin().hashCode();
    }

    @Override // com.ss.android.ugc.nimbleworker.task.Delegate
    public String getDelegatedName() {
        String str = this.delegateName;
        if (str != null) {
            return str;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.origin.getClass().getName());
        sb.append("@");
        sb.append(this.origin.hashCode());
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

    public static CacheWrapper get(Runnable runnable, ScheduleType scheduleType, ResourceType resourceType) {
        return get(null, runnable, scheduleType, resourceType, 0L);
    }

    public static CacheWrapper get(String str, Runnable runnable, ScheduleType scheduleType, ResourceType resourceType, long j) {
        return get(str, runnable, scheduleType, resourceType, j, runnable);
    }

    public RunnableScheduleWrapper(String str, Runnable runnable, ScheduleType scheduleType, ResourceType resourceType, long j, Object obj) {
        this.delegateName = str;
        this.runnable = runnable;
        this.scheduleType = scheduleType;
        this.resourceType = resourceType;
        this.startNanoTime = j;
        this.origin = obj;
    }

    public static CacheWrapper get(String str, Runnable runnable, ScheduleType scheduleType, ResourceType resourceType, long j, Object obj) {
        if (obj instanceof Comparable) {
            return new RunnableScheduleComparable(str, runnable, scheduleType, resourceType, j, obj);
        }
        return new RunnableScheduleWrapper(str, runnable, scheduleType, resourceType, j, obj);
    }
}
