package com.ss.android.ugc.nimbleworker.task;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.android.ugc.nimbleworker.core.task.CacheWrapper;

/* loaded from: classes21.dex */
public class RunnableTrickWorkerWrapper extends RunnableTrickBaseWrapper {
    public CallbackRunnable _d_p;
    public final Worker worker;

    @Override // com.ss.android.ugc.nimbleworker.Worker
    public Worker.Result doWork() {
        return this.worker.doWork();
    }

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

    @Override // com.ss.android.ugc.nimbleworker.task.Delegate
    public String getDelegatedName() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.worker.getClass().getName());
        sb.append("@");
        sb.append(this.worker.hashCode());
        return StringBuilderCache.release(sb);
    }

    public RunnableTrickWorkerWrapper(String str, Worker worker) {
        super(str);
        this.worker = worker;
    }

    public static CacheWrapper get(String str, Worker worker) {
        return new RunnableTrickWorkerWrapper(str, worker);
    }
}
