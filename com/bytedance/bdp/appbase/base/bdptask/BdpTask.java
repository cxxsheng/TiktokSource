package com.bytedance.bdp.appbase.base.bdptask;

import X.C1HBQ;
import X.C1HBW;
import X.C1HBX;
import X.C1HBY;
import X.C2270171Dme;
import X.C2357751HBa;
import X.C2357771HBc;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.bytedance.bdp.appbase.base.bdptask.TaskLifecycle;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.ALambdaS576S0200000_51;
import kotlin.jvm.internal.ALambdaS649S0200000_51;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class BdpTask {
    public static final Companion Companion = new Companion();
    public static final AtomicInteger LIZJ = new AtomicInteger(0);
    public Stage LIZ;
    public final Lazy LIZIZ;
    public long createTimeUs;
    public final String debugTag;
    public final long delayMillis;
    public long delayTimeUs;
    public long finishTimeUs;
    public C1HBW<?> futureTask;
    public final GroupConfig group;
    public final boolean isDefTaskType;
    public boolean isDefTrace;
    public final TaskLifecycle lifecycle;
    public final boolean mainUrgent;
    public final boolean nonCancel;
    public final int priority;
    public final Priority priorityLevel;
    public final boolean queueHead;
    public long queueTimeUs;
    public long runTimeUs;
    public final Runnable runnable;
    public final Function1<Stage, Unit> stageListener;
    public long submitTimeUs;
    public SubmitType submitType;
    public final boolean syncSubmit;
    public final int taskId;
    public final TaskType taskType;
    public final String trace;
    public final boolean tryCatch;

    public enum Stage {
        CREATE,
        DELAY,
        DELAY_FIN,
        QUEUE,
        EXECUTE,
        CANCEL,
        FINISH
    }

    public enum TaskType {
        IO,
        CPU,
        OWN,
        LOGIC,
        MAIN
    }

    @Deprecated(message = "改用优先等级")
    public static /* synthetic */ void getPriority$annotations() {
    }

    @JvmStatic
    public static final GroupConfig produceGroup() {
        return Companion.produceGroup();
    }

    @JvmStatic
    public static final GroupConfig produceGroup(int i) {
        return Companion.produceGroup(i);
    }

    public static final class Builder {
        public final C1HBX LIZ;

        public final Builder nonCancel() {
            this.LIZ.LJIILJJIL = true;
            return this;
        }

        public final Builder onCPU() {
            taskType(TaskType.CPU);
            return this;
        }

        public final Builder onIO() {
            taskType(TaskType.IO);
            return this;
        }

        public final Builder onLogic() {
            taskType(TaskType.LOGIC);
            return this;
        }

        public final Builder onMain() {
            taskType(TaskType.MAIN);
            return this;
        }

        public final Builder onOWN() {
            taskType(TaskType.OWN);
            return this;
        }

        public final Builder syncSubmit() {
            this.LIZ.LJIILL = true;
            return this;
        }

        public Builder() {
            this.LIZ = new C1HBX();
        }

        public final Builder head() {
            head(true);
            return this;
        }

        public final Builder onMainUrgent() {
            onMain();
            this.LIZ.LJII = true;
            return this;
        }

        public final int start() {
            return build().start();
        }

        public final Builder tryCatch() {
            this.LIZ.LJFF = true;
            return this;
        }

        public final BdpTask build() {
            C1HBX c1hbx = this.LIZ;
            if (c1hbx.LJ && c1hbx.LJI == TaskType.MAIN && c1hbx.LIZ == Integer.MIN_VALUE) {
                onMainUrgent();
            }
            return new BdpTask(this.LIZ, null);
        }

        public final Builder delayedMillis(long j) {
            delayed(j, TimeUnit.MILLISECONDS);
            return this;
        }

        public final Builder group(GroupConfig groupConfig) {
            this.LIZ.LJIIIZ = groupConfig;
            return this;
        }

        public final Builder head(boolean z) {
            this.LIZ.LJ = z;
            return this;
        }

        public final Builder lifecycle(TaskLifecycle taskLifecycle) {
            this.LIZ.LJIILLIIL = taskLifecycle;
            return this;
        }

        public final Builder stageListener(Function1<? super Stage, Unit> function1) {
            this.LIZ.LJIIZILJ = function1;
            return this;
        }

        public final Builder taskId(int i) {
            this.LIZ.LJIIJ = i;
            return this;
        }

        public final Builder tryCatch(boolean z) {
            this.LIZ.LJFF = z;
            return this;
        }

        public final Builder debugTag(String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            this.LIZ.LJIILIIL = name;
            return this;
        }

        public final Builder taskType(TaskType taskType) {
            Intrinsics.checkNotNullParameter(taskType, "taskType");
            C1HBX c1hbx = this.LIZ;
            c1hbx.LJIIIIZZ = false;
            c1hbx.LJI = taskType;
            c1hbx.LJII = false;
            return this;
        }

        public final Builder trace(String str) {
            C1HBX c1hbx = this.LIZ;
            if (str == null) {
                str = "";
            }
            c1hbx.LJIIJJI = str;
            return this;
        }

        public final Builder lifecycle(LifecycleOwner lifecycleOwner) {
            TaskLifecycle taskLifecycle;
            C1HBX c1hbx = this.LIZ;
            if (lifecycleOwner != null) {
                taskLifecycle = new TaskLifecycle();
                taskLifecycle.with(lifecycleOwner);
            } else {
                taskLifecycle = null;
            }
            c1hbx.LJIILLIIL = taskLifecycle;
            return this;
        }

        public final Builder lifecycleOnlyDestroy(LifecycleOwner lifecycleOwner) {
            TaskLifecycle taskLifecycle;
            C1HBX c1hbx = this.LIZ;
            if (lifecycleOwner != null) {
                taskLifecycle = new TaskLifecycle();
                taskLifecycle.with(lifecycleOwner);
                C2357771HBc c2357771HBc = new TaskLifecycle.Event() { // from class: X.1HBc
                };
                taskLifecycle.pause(c2357771HBc);
                taskLifecycle.start(c2357771HBc);
            } else {
                taskLifecycle = null;
            }
            c1hbx.LJIILLIIL = taskLifecycle;
            return this;
        }

        public final Builder runnable(final Function0<Unit> r) {
            Intrinsics.checkNotNullParameter(r, "r");
            runnable(new Runnable() { // from class: X.0JaB
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    r.invoke();
                }
            });
            C1HBX c1hbx = this.LIZ;
            Class<?> cls = r.getClass();
            Boolean bool = C2270171Dme.LIZ;
            c1hbx.LJIIL = cls.getName();
            return this;
        }

        @Deprecated(message = "使用优先等级", replaceWith = @ReplaceWith(expression = "BdpTask.Priority", imports = {}))
        public final Builder priority(int i) {
            C1HBX c1hbx = this.LIZ;
            c1hbx.LIZ = i;
            if (i < -1) {
                c1hbx.LIZIZ = Priority.V_HIGH;
                return this;
            }
            if (i == -1) {
                c1hbx.LIZIZ = Priority.HIGH;
                return this;
            }
            if (i == 0) {
                c1hbx.LIZIZ = Priority.MEDIUM;
                return this;
            }
            if (i == 1) {
                c1hbx.LIZIZ = Priority.LOW;
                return this;
            }
            c1hbx.LIZIZ = Priority.V_LOW;
            return this;
        }

        public final Builder runnable(Runnable runnable) {
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            C1HBX c1hbx = this.LIZ;
            c1hbx.LIZJ = runnable;
            Class<?> cls = runnable.getClass();
            Boolean bool = C2270171Dme.LIZ;
            c1hbx.LJIIL = cls.getName();
            return this;
        }

        public Builder(BdpTask task) {
            Intrinsics.checkNotNullParameter(task, "task");
            C1HBX c1hbx = new C1HBX();
            this.LIZ = c1hbx;
            c1hbx.LIZIZ = task.priorityLevel;
            c1hbx.LIZ = task.priority;
            c1hbx.LIZJ = task.runnable;
            c1hbx.LIZLLL = task.delayMillis;
            c1hbx.LJ = task.queueHead;
            c1hbx.LJFF = task.tryCatch;
            c1hbx.LJI = task.taskType;
            c1hbx.LJII = task.mainUrgent;
            c1hbx.LJIIIIZZ = task.isDefTaskType;
            c1hbx.LJIIIZ = task.group;
            c1hbx.LJIILIIL = task.debugTag;
            c1hbx.LJIILJJIL = task.nonCancel;
            c1hbx.LJIILL = task.syncSubmit;
            if (task.isDefTrace) {
                c1hbx.LJIIL = task.trace;
            } else {
                c1hbx.LJIIJJI = task.trace;
            }
            c1hbx.LJIIZILJ = task.stageListener;
            TaskLifecycle taskLifecycle = task.lifecycle;
            if (taskLifecycle != null) {
                c1hbx.LJIILLIIL = taskLifecycle.copy();
            }
        }

        public final Builder priority(Priority priority) {
            Intrinsics.checkNotNullParameter(priority, "priority");
            C1HBX c1hbx = this.LIZ;
            c1hbx.LIZIZ = priority;
            int i = C1HBY.LIZ[priority.ordinal()];
            int i2 = 1;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                i2 = 2;
                            } else {
                                throw new NoWhenBranchMatchedException();
                            }
                        }
                    } else {
                        i2 = 0;
                    }
                } else {
                    i2 = -1;
                }
            } else {
                i2 = -2;
            }
            c1hbx.LIZ = i2;
            return this;
        }

        public final Builder delayed(long j, TimeUnit timeUnit) {
            Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
            if (j >= 0) {
                this.LIZ.LIZLLL = timeUnit.toMillis(j);
                return this;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("time < 0: ");
            sb.append(j);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
    }

    public final Stage getTaskStage() {
        Stage stage;
        synchronized (this) {
            stage = this.LIZ;
        }
        return stage;
    }

    public final Builder newBuilder() {
        return new Builder(this);
    }

    public final int start() {
        return BdpPool.execute(this);
    }

    /* loaded from: classes4.dex */
    public static final class Companion {
        @JvmStatic
        public final GroupConfig produceGroup() {
            return new GroupConfig(UserPublishActiveness.INVALID_VALUE);
        }

        @JvmStatic
        public final GroupConfig produceGroup(int i) {
            return new GroupConfig(i);
        }
    }

    public final LinkedList<TracePoint> getTracePoints$bdp_infrastructure_release() {
        return (LinkedList) this.LIZIZ.getValue();
    }

    public final boolean nonCancel() {
        if (this.nonCancel && this.lifecycle == null && this.group == null && this.delayMillis == 0) {
            return true;
        }
        return false;
    }

    public final boolean syncSubmit() {
        if (!this.syncSubmit) {
            TaskType taskType = this.taskType;
            if (taskType != TaskType.MAIN || this.delayMillis != 0) {
                if (taskType == TaskType.LOGIC && this.delayMillis == 0) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return true;
    }

    public final Long[] getElapsedTimeDurationUs() {
        long jMax;
        Long[] lArr = new Long[3];
        int i = 0;
        do {
            if (i != 0) {
                if (i != 1) {
                    jMax = Math.max(0L, this.finishTimeUs - this.runTimeUs);
                } else {
                    jMax = Math.max(0L, (this.delayTimeUs - this.createTimeUs) + (this.runTimeUs - this.queueTimeUs));
                }
            } else {
                jMax = Math.max(0L, this.submitTimeUs - this.createTimeUs);
            }
            lArr[i] = Long.valueOf(jMax);
            i++;
        } while (i < 3);
        return lArr;
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [X.1HBa] */
    public final boolean setTaskStage$bdp_infrastructure_release(Stage taskStage) {
        LifecycleRegistry lifecycleRegistry;
        Intrinsics.checkNotNullParameter(taskStage, "taskStage");
        synchronized (this) {
            if (taskStage.compareTo(this.LIZ) <= 0) {
                return false;
            }
            this.LIZ = taskStage;
            int i = C1HBQ.LIZ[taskStage.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            this.finishTimeUs = System.nanoTime() / 1000;
                        }
                    } else {
                        this.runTimeUs = System.nanoTime() / 1000;
                    }
                } else {
                    this.queueTimeUs = System.nanoTime() / 1000;
                }
            } else {
                this.delayTimeUs = System.nanoTime() / 1000;
            }
            String str = this.debugTag;
            if (str != null && str.length() != 0 && DebugUtil.DEBUGLOG) {
                String str2 = this.debugTag;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("BdpTask taskId:");
                sb.append(this.taskId);
                sb.append(" stage changed:");
                sb.append(taskStage.name());
                BdpLogger.d(str2, StringBuilderCache.release(sb));
            }
            final TaskLifecycle taskLifecycle = this.lifecycle;
            if (taskLifecycle != null) {
                if (taskStage == Stage.DELAY) {
                    taskLifecycle.stateChanged = new ALambdaS649S0200000_51(this, (BdpTask) taskLifecycle.stateChanged, (Function3<? super TaskLifecycle.LifecycleEvent, ? super TaskLifecycle.State, ? super TaskLifecycle.State, Unit>) 1);
                    taskLifecycle.LJFF = true;
                    WeakReference<LifecycleRegistry> weakReference = taskLifecycle.LJI;
                    if (weakReference != null && (lifecycleRegistry = weakReference.get()) != null) {
                        ?? r2 = new ILifecycleObserver() { // from class: X.1HBa
                            @Override // com.bytedance.bdp.appbase.base.bdptask.ILifecycleObserver
                            public final void stateChanged(LifecycleOwner source, Lifecycle.Event event) {
                                Intrinsics.checkNotNullParameter(source, "source");
                                Intrinsics.checkNotNullParameter(event, "event");
                                TaskLifecycle taskLifecycle2 = taskLifecycle;
                                Lifecycle.State currentState = source.getLifecycle().getCurrentState();
                                taskLifecycle2.getClass();
                                taskLifecycle.LJ(TaskLifecycle.LJII(currentState), false);
                            }
                        };
                        taskLifecycle.LJII = r2;
                        BdpPool.runOnMainQuickly(new ALambdaS576S0200000_51(lifecycleRegistry, (C2357751HBa) r2, 39));
                    }
                    taskLifecycle.LIZIZ(true);
                } else if (taskStage == Stage.FINISH) {
                    taskLifecycle.LIZJ();
                }
            }
            Function1<Stage, Unit> function1 = this.stageListener;
            if (function1 != null) {
                function1.invoke(taskStage);
            }
            if (taskStage != this.LIZ) {
                return false;
            }
            return true;
        }
    }

    public BdpTask(C1HBX c1hbx, DefaultConstructorMarker defaultConstructorMarker) {
        this.LIZ = Stage.CREATE;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS347S0000000_49.get$arr$(48));
        this.submitType = SubmitType.Sync;
        this.priority = c1hbx.LIZ;
        this.priorityLevel = c1hbx.LIZIZ;
        this.runnable = c1hbx.LIZJ;
        this.delayMillis = c1hbx.LIZLLL;
        this.queueHead = c1hbx.LJ;
        this.tryCatch = c1hbx.LJFF;
        this.taskType = c1hbx.LJI;
        this.mainUrgent = c1hbx.LJII;
        this.isDefTaskType = c1hbx.LJIIIIZZ;
        this.group = c1hbx.LJIIIZ;
        this.lifecycle = c1hbx.LJIILLIIL;
        this.stageListener = c1hbx.LJIIZILJ;
        this.debugTag = c1hbx.LJIILIIL;
        this.nonCancel = c1hbx.LJIILJJIL;
        this.syncSubmit = c1hbx.LJIILL;
        int i = c1hbx.LJIIJ;
        this.taskId = i == 0 ? LIZJ.incrementAndGet() : i;
        String str = c1hbx.LJIIJJI;
        if (str == null) {
            this.trace = c1hbx.LJIIL;
            this.isDefTrace = true;
        } else {
            this.trace = str;
            this.isDefTrace = false;
        }
    }

    public enum Priority {
        V_LOW(2),
        LOW(1),
        MEDIUM(0),
        HIGH(-1),
        V_HIGH(-2);

        public final int level;

        Priority(int i) {
            this.level = i;
        }
    }

    public BdpTask(TaskType taskType, long j, boolean z, Runnable runnable) {
        Intrinsics.checkNotNullParameter(taskType, "taskType");
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        this.LIZ = Stage.CREATE;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS347S0000000_49.get$arr$(48));
        this.submitType = SubmitType.Sync;
        this.priority = 0;
        this.priorityLevel = Priority.MEDIUM;
        this.runnable = runnable;
        this.delayMillis = j;
        this.queueHead = false;
        this.tryCatch = false;
        this.taskType = taskType;
        this.mainUrgent = false;
        this.isDefTaskType = false;
        this.group = null;
        this.lifecycle = null;
        this.stageListener = null;
        this.debugTag = null;
        this.nonCancel = z;
        this.syncSubmit = false;
        this.taskId = LIZJ.incrementAndGet();
        this.trace = null;
        this.isDefTrace = true;
    }
}
