package com.ss.android.ugc.aweme.album.importpipeline.core;

import X.C0UAS;
import X.C1879660yu9;
import X.C1880290yvA;
import android.util.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS45S0200100_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class TaskInstrumentation {
    public final String LIZ;
    public long LIZIZ;
    public long LIZJ;
    public TaskState LIZLLL;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class TaskState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ TaskState[] $VALUES;
        public static final TaskState CANCELLATION;
        public static final TaskState FAILURE;
        public static final TaskState NOT_STARTED;
        public static final TaskState STARTED;
        public static final TaskState SUCCESS;

        public static EnumEntries<TaskState> getEntries() {
            return $ENTRIES;
        }

        public static TaskState[] values() {
            return (TaskState[]) $VALUES.clone();
        }

        static {
            TaskState taskState = new TaskState("NOT_STARTED", 0);
            NOT_STARTED = taskState;
            TaskState taskState2 = new TaskState("STARTED", 1);
            STARTED = taskState2;
            TaskState taskState3 = new TaskState("SUCCESS", 2);
            SUCCESS = taskState3;
            TaskState taskState4 = new TaskState("FAILURE", 3);
            FAILURE = taskState4;
            TaskState taskState5 = new TaskState("CANCELLATION", 4);
            CANCELLATION = taskState5;
            TaskState[] taskStateArr = {taskState, taskState2, taskState3, taskState4, taskState5};
            $VALUES = taskStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(taskStateArr);
        }

        public static TaskState valueOf(String str) {
            return (TaskState) Enum.valueOf(TaskState.class, str);
        }

        public TaskState(String str, int i) {
        }
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tag:'");
        sb.append(this.LIZ);
        sb.append("', \tmStartTime=");
        sb.append(this.LIZIZ);
        sb.append(", \tmFinishTime=");
        sb.append(this.LIZJ);
        sb.append(", \ttaskState=");
        sb.append(this.LIZLLL);
        sb.append(" \ttaskElapsed=");
        sb.append(this.LIZJ - this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public TaskInstrumentation(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LIZ = tag;
        this.LIZLLL = TaskState.NOT_STARTED;
    }

    public final void LIZ(C1880290yvA taskContext) {
        Intrinsics.checkNotNullParameter(taskContext, "taskContext");
        if (this.LIZLLL != TaskState.STARTED) {
            return;
        }
        this.LIZLLL = TaskState.CANCELLATION;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.LIZJ = jCurrentTimeMillis;
        long j = jCurrentTimeMillis - this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(" : task cancelled after ");
        sb.append(j);
        sb.append(" ms, path:");
        sb.append(taskContext.LIZ.LIZ);
        sb.append(" thread:");
        sb.append(ThreadMethodProxy.currentThread().getName());
        C1879660yu9.LIZIZ("TaskInstrumentation", StringBuilderCache.release(sb));
    }

    public final void LIZJ(C1880290yvA taskContext) {
        Intrinsics.checkNotNullParameter(taskContext, "taskContext");
        this.LIZIZ = System.currentTimeMillis();
        this.LIZJ = 0L;
        this.LIZLLL = TaskState.STARTED;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(" : task started..., path:");
        sb.append(taskContext.LIZ.LIZ);
        sb.append(" thread:");
        sb.append(ThreadMethodProxy.currentThread().getName());
        C1879660yu9.LIZIZ("TaskInstrumentation", StringBuilderCache.release(sb));
    }

    public final void LIZLLL(C1880290yvA taskContext) {
        Intrinsics.checkNotNullParameter(taskContext, "taskContext");
        if (this.LIZLLL != TaskState.STARTED) {
            return;
        }
        this.LIZLLL = TaskState.SUCCESS;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.LIZJ = jCurrentTimeMillis;
        long j = jCurrentTimeMillis - this.LIZIZ;
        CreativeMonitorExperiment.LJII("tarot_task_duration", new ALambdaS45S0200100_37(j, this, taskContext, 0));
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(" : task success after ");
        sb.append(j);
        sb.append(" ms, path:");
        sb.append(taskContext.LIZ.LIZ);
        sb.append(" thread:");
        sb.append(ThreadMethodProxy.currentThread().getName());
        C1879660yu9.LIZIZ("TaskInstrumentation", StringBuilderCache.release(sb));
    }

    public final void LIZIZ(final C1880290yvA taskContext, final Throwable throwable) {
        Intrinsics.checkNotNullParameter(taskContext, "taskContext");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        if (this.LIZLLL != TaskState.STARTED) {
            return;
        }
        this.LIZLLL = TaskState.FAILURE;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.LIZJ = jCurrentTimeMillis;
        final long j = jCurrentTimeMillis - this.LIZIZ;
        CreativeMonitorExperiment.LJII("tarot_task_duration", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.album.importpipeline.core.TaskInstrumentation$onFailure$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("duration", j);
                creativeMobEvent.appendParam("name", this.LIZ);
                creativeMobEvent.appendParam("status", "failed");
                creativeMobEvent.appendParam("message", Log.getStackTraceString(throwable));
                creativeMobEvent.appendParam("mediaType", taskContext.LIZ.LIZIZ);
                return Unit.INSTANCE;
            }
        });
        ToolsLogUtil.e(C0UAS.LIZIZ, "TaskInstrumentation", throwable);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(" : task failed after ");
        sb.append(j);
        sb.append(" ms ");
        sb.append(throwable);
        sb.append(", path:");
        sb.append(taskContext.LIZ.LIZ);
        sb.append(" thread:");
        sb.append(ThreadMethodProxy.currentThread().getName());
        C1879660yu9.LIZIZ("TaskInstrumentation", StringBuilderCache.release(sb));
    }
}
