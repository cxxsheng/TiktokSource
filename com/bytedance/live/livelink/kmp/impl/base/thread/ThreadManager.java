package com.bytedance.live.livelink.kmp.impl.base.thread;

import X.C0P3F;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.live.livelink.kmp.api.base.thread.CustomWorkThread;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Scheduler;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class ThreadManager implements C0P3F {
    public final TaskExecutor LIZ;
    public final TaskExecutor LIZIZ;
    public final Lazy LIZJ;
    public final List<CustomWorkThread> LIZLLL;

    public ThreadManager() {
        Scheduler schedulerSingle = Schedulers.single();
        Intrinsics.checkNotNullExpressionValue(schedulerSingle, "single()");
        this.LIZ = new TaskExecutor(schedulerSingle);
        Scheduler schedulerSingle2 = Schedulers.single();
        Intrinsics.checkNotNullExpressionValue(schedulerSingle2, "single()");
        this.LIZIZ = new TaskExecutor(schedulerSingle2);
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(219));
        this.LIZLLL = new ArrayList();
    }

    @Override // X.C0P3F
    public final CustomWorkThread LIZLLL(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        CustomWorkThread customWorkThread = new CustomWorkThread(name);
        ((ArrayList) this.LIZLLL).add(customWorkThread);
        return customWorkThread;
    }

    @Override // X.C0P3F
    public final void LJ(CustomWorkThread thread) {
        Intrinsics.checkNotNullParameter(thread, "thread");
        ((ArrayList) this.LIZLLL).remove(thread);
        thread.getClass();
        try {
            thread.LIZ.quitSafely();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.l.liv92.km.api.ba.thr2.CustomWorkThread", "rel", "java/lang/Throwable", ProfileManager.VERSION);
            thread.LIZ.quit();
        }
    }

    @Override // X.C0P3F
    public final long LIZ(long j, String taskInfo, Function0 task) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(taskInfo, "taskInfo");
        return this.LIZIZ.LIZIZ(j, taskInfo, task);
    }

    @Override // X.C0P3F
    public final long LIZIZ(long j, String taskInfo, Function0 task) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(taskInfo, "taskInfo");
        return this.LIZ.LIZIZ(j, taskInfo, task);
    }

    @Override // X.C0P3F
    public final long LIZJ(long j, String taskInfo, Function0 task) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(taskInfo, "taskInfo");
        return ((TaskExecutor) this.LIZJ.getValue()).LIZIZ(j, taskInfo, task);
    }
}
