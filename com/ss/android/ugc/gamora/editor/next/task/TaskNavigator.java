package com.ss.android.ugc.gamora.editor.next.task;

import X.C0TJ1;
import X.C0TJ4;
import X.C0TJ6;
import X.C0TJ7;
import X.C0TJ9;
import X.C1G59;
import Y.ACallableS113S0200000_18;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Executor;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS32S0200100_18;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class TaskNavigator {
    public final C0TJ4 LIZ;
    public final String LIZIZ;
    public final ArrayList<C0TJ9<?>> LIZJ;
    public final TaskNavigator$_taskLifecycle$1 LIZLLL;

    public final synchronized void LIZIZ(ArrayList<C0TJ9<?>> arrayList) {
        Executor executorLIZ;
        Iterator<C0TJ9<?>> it = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            C0TJ9<?> next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            C0TJ9<?> c0tj9 = next;
            int i = C0TJ1.LIZ[c0tj9.LIZIZ.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    executorLIZ = NextStepSchedules.LIZ();
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                executorLIZ = NextStepSchedules.LIZ;
            }
            c0tj9.LIZ(executorLIZ);
        }
        Iterator<C0TJ9<?>> it2 = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            C0TJ9<?> next2 = it2.next();
            Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
            C0TJ9<?> c0tj92 = next2;
            c0tj92.getClass();
            try {
                c0tj92.LIZLLL.get();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.nex.ta.tas44", "g", "java/lang/Exception", ProfileManager.VERSION);
                C0TJ6 c0tj6 = c0tj92.LJII;
                if (c0tj6 != null) {
                    c0tj6.LIZIZ(c0tj92, e);
                }
                throw new IllegalStateException(e);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [com.ss.android.ugc.gamora.editor.next.task.TaskNavigator$_taskLifecycle$1] */
    public TaskNavigator(C0TJ4 callback, String scene) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = callback;
        this.LIZIZ = scene;
        this.LIZJ = new ArrayList<>();
        this.LIZLLL = new C0TJ6() { // from class: com.ss.android.ugc.gamora.editor.next.task.TaskNavigator$_taskLifecycle$1
            @Override // X.C0TJ6
            public final void LIZ(C0TJ9<?> task) {
                Intrinsics.checkNotNullParameter(task, "task");
                C0TJ7 c0tj7 = C0TJ7.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("task:");
                sb.append(task.LIZ);
                sb.append(", start");
                C1G59.LJIILIIL(c0tj7, StringBuilderCache.release(sb));
            }

            @Override // X.C0TJ6
            public final void LIZIZ(C0TJ9<?> task, Throwable error) {
                Intrinsics.checkNotNullParameter(task, "task");
                Intrinsics.checkNotNullParameter(error, "error");
                C0TJ7 c0tj7 = C0TJ7.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("task:");
                sb.append(task.LIZ);
                sb.append(", error");
                C1G59.LJIIIIZZ(c0tj7, StringBuilderCache.release(sb), error);
                CreativeMonitorExperiment.LJII("task_navigator_pref_single_task", new ALambdaS491S0200000_18((C0TJ9) task, (C0TJ9<?>) this.LIZ, (TaskNavigator) 283));
            }

            @Override // X.C0TJ6
            public final void LIZJ(C0TJ9<?> task, long j) {
                Intrinsics.checkNotNullParameter(task, "task");
                C0TJ7 c0tj7 = C0TJ7.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("task:");
                sb.append(task.LIZ);
                sb.append(", duration:");
                sb.append(j);
                C1G59.LJIILIIL(c0tj7, StringBuilderCache.release(sb));
                CreativeMonitorExperiment.LJII("task_navigator_pref_single_task", new ALambdaS32S0200100_18((C0TJ9) task, (C0TJ9<?>) j, (long) this.LIZ, (TaskNavigator) 9));
            }
        };
    }

    public final <I, O> C0TJ9<O> LIZ(String taskTag, ScheduleType schedule, C0TJ9<I> dependTask, Function1<? super I, ? extends O> continueWhile) {
        Intrinsics.checkNotNullParameter(taskTag, "taskTag");
        Intrinsics.checkNotNullParameter(schedule, "schedule");
        Intrinsics.checkNotNullParameter(dependTask, "dependTask");
        Intrinsics.checkNotNullParameter(continueWhile, "continueWhile");
        C0TJ9<O> c0tj9 = new C0TJ9<>(taskTag, schedule, new ACallableS113S0200000_18(dependTask, continueWhile, 11), dependTask);
        TaskNavigator$_taskLifecycle$1 lifecycle = this.LIZLLL;
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        c0tj9.LJII = lifecycle;
        this.LIZJ.add(c0tj9);
        return c0tj9;
    }
}
