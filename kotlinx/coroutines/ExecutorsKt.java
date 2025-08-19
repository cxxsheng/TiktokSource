package kotlinx.coroutines;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* loaded from: classes6.dex */
public final class ExecutorsKt {
    public static final ExecutorCoroutineDispatcher from(ExecutorService executorService) {
        return new ExecutorCoroutineDispatcherImpl(executorService);
    }

    public static final Executor asExecutor(CoroutineDispatcher coroutineDispatcher) {
        ExecutorCoroutineDispatcher executorCoroutineDispatcher;
        Executor executor;
        if (!(coroutineDispatcher instanceof ExecutorCoroutineDispatcher) || (executorCoroutineDispatcher = (ExecutorCoroutineDispatcher) coroutineDispatcher) == null || (executor = executorCoroutineDispatcher.getExecutor()) == null) {
            return new DispatcherExecutor(coroutineDispatcher);
        }
        return executor;
    }

    public static final CoroutineDispatcher from(Executor executor) {
        DispatcherExecutor dispatcherExecutor;
        CoroutineDispatcher coroutineDispatcher;
        if (!(executor instanceof DispatcherExecutor) || (dispatcherExecutor = (DispatcherExecutor) executor) == null || (coroutineDispatcher = dispatcherExecutor.dispatcher) == null) {
            return new ExecutorCoroutineDispatcherImpl(executor);
        }
        return coroutineDispatcher;
    }
}
