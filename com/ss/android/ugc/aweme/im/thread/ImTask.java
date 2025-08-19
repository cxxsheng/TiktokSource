package com.ss.android.ugc.aweme.im.thread;

import X.C1753510vcg;
import X.C1894860zIf;
import X.InterfaceC1237800iCt;
import android.os.HandlerThread;
import android.os.Looper;
import bolts.Task;
import com.aweme.im.platform.host.basic.performance.wrapper.TriggerTypeStub;
import com.aweme.im.platform.host.basic.performance.wrapper.WorkTypeStub;
import com.bytedance.im.core.utils.IImHandler;
import com.bytedance.im.core.utils.TraceLogParams;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ImTask {
    public static final ImTask INSTANCE = new ImTask();
    public static final Lazy worker$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(433));
    public static final Lazy workerHandler$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(730));

    private final IImHandler getWorkerHandler() {
        return (IImHandler) workerHandler$delegate.getValue();
    }

    public final Looper getWorkLooper() {
        Looper looper = getWorker().getLooper();
        Intrinsics.checkNotNullExpressionValue(looper, "getLooper(...)");
        return looper;
    }

    public final HandlerThread getWorker() {
        return (HandlerThread) worker$delegate.getValue();
    }

    public final void postWorkHandler(Runnable block) {
        Intrinsics.checkNotNullParameter(block, "block");
        IImHandler workerHandler = getWorkerHandler();
        if (workerHandler != null) {
            workerHandler.post(block);
        }
    }

    public final void removeWorkHandler(Runnable block) {
        Intrinsics.checkNotNullParameter(block, "block");
        IImHandler workerHandler = getWorkerHandler();
        if (workerHandler != null) {
            workerHandler.removeCallbacks(block);
        }
    }

    @JvmStatic
    public static final void postWorkHandlerDelay(Runnable block, long j) {
        Intrinsics.checkNotNullParameter(block, "block");
        IImHandler workerHandler = INSTANCE.getWorkerHandler();
        if (workerHandler != null) {
            workerHandler.postDelayed(block, j);
        }
    }

    @JvmStatic
    public static final <TResult> Task<TResult> callInBackground(final String taskName, final Callable<TResult> callable) {
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        Intrinsics.checkNotNullParameter(callable, "callable");
        TraceLogParams.LIZLLL.getClass();
        final TraceLogParams traceLogParams = (TraceLogParams) TraceLogParams.Companion.LIZ().get();
        Task<TResult> taskCall = Task.call(new Callable() { // from class: com.ss.android.ugc.aweme.im.thread.ImTask$callInBackground$callableWrapper$1
            /* JADX WARN: Type inference failed for: r0v2, types: [TResult, java.lang.Object] */
            @Override // java.util.concurrent.Callable
            public final TResult call() {
                if (traceLogParams != null) {
                    TraceLogParams.LIZLLL.getClass();
                    TraceLogParams.Companion.LIZ().set(traceLogParams);
                }
                return C1753510vcg.LIZ(taskName, new ALambdaS872S0100000_41(callable, 188));
            }
        }, ImThreadManager.LIZ());
        Intrinsics.checkNotNullExpressionValue(taskCall, "call(...)");
        return taskCall;
    }

    @JvmStatic
    public static final <TResult> Task<TResult> callInBackgroundHighPriority(final String taskName, final Callable<TResult> callable) {
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        Intrinsics.checkNotNullParameter(callable, "callable");
        TraceLogParams.LIZLLL.getClass();
        final TraceLogParams traceLogParams = (TraceLogParams) TraceLogParams.Companion.LIZ().get();
        Callable callable2 = new Callable() { // from class: com.ss.android.ugc.aweme.im.thread.ImTask$callInBackgroundHighPriority$callableWrapper$1
            /* JADX WARN: Type inference failed for: r0v3, types: [TResult, java.lang.Object] */
            @Override // java.util.concurrent.Callable
            public final TResult call() {
                TraceLogParams.LIZLLL.getClass();
                TraceLogParams.Companion.LIZ().set(traceLogParams);
                return C1753510vcg.LIZ(taskName, new ALambdaS872S0100000_41(callable, BuildConfig.VERSION_CODE));
            }
        };
        ImThreadManager imThreadManager = ImThreadManager.LIZ;
        Task<TResult> taskCall = Task.call(callable2, ImThreadManager.LIZJ());
        Intrinsics.checkNotNullExpressionValue(taskCall, "call(...)");
        return taskCall;
    }

    @JvmStatic
    public static final void postTaskAfterBootFinish(final String taskName, final Function0<?> function0) {
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        TraceLogParams.LIZLLL.getClass();
        final TraceLogParams traceLogParams = (TraceLogParams) TraceLogParams.Companion.LIZ().get();
        PlatformAbility.LIZIZ.getLego().LJI(new InterfaceC1237800iCt() { // from class: X.14cz
            @Override // X.InterfaceC1237800iCt
            public final TriggerTypeStub triggerType() {
                return TriggerTypeStub.TASK_BOOT_FINISH;
            }

            @Override // X.InterfaceC1237800iCt
            public final WorkTypeStub type() {
                return WorkTypeStub.BOOT_FINISH;
            }

            @Override // X.InterfaceC1237800iCt
            public final int targetProcess() {
                C1748310vUI.LIZ();
                return 233832311;
            }

            @Override // X.InterfaceC1237800iCt
            public final void run() {
                if (traceLogParams != null) {
                    TraceLogParams.LIZLLL.getClass();
                    TraceLogParams.Companion.LIZ().set(traceLogParams);
                }
                C1753510vcg.LIZ(taskName, new ALambdaS858S0100000_27((Function0) function0, BalanceExecutionNormalLow.ID));
            }
        });
    }

    @JvmStatic
    public static final <TResult> Task<TResult> callInBackground(final String taskName, final Callable<TResult> callable, C1894860zIf c1894860zIf) {
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        Intrinsics.checkNotNullParameter(callable, "callable");
        TraceLogParams.LIZLLL.getClass();
        final TraceLogParams traceLogParams = (TraceLogParams) TraceLogParams.Companion.LIZ().get();
        Task<TResult> taskCall = Task.call(new Callable() { // from class: com.ss.android.ugc.aweme.im.thread.ImTask$callInBackground$callableWrapper$2
            /* JADX WARN: Type inference failed for: r0v3, types: [TResult, java.lang.Object] */
            @Override // java.util.concurrent.Callable
            public final TResult call() {
                TraceLogParams.LIZLLL.getClass();
                TraceLogParams.Companion.LIZ().set(traceLogParams);
                return C1753510vcg.LIZ(taskName, new ALambdaS872S0100000_41(callable, 189));
            }
        }, ImThreadManager.LIZ(), c1894860zIf);
        Intrinsics.checkNotNullExpressionValue(taskCall, "call(...)");
        return taskCall;
    }
}
