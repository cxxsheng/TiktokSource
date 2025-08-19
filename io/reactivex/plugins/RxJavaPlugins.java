package io.reactivex.plugins;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.thread.ThreadPoolInjector;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.exceptions.OnErrorNotImplementedException;
import io.reactivex.exceptions.UndeliverableException;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class RxJavaPlugins {
    public static volatile Consumer<? super Throwable> LIZ;
    public static volatile Function<? super Scheduler, ? extends Scheduler> LIZIZ;
    public static final AtomicBoolean LIZLLL = new AtomicBoolean(false);
    public static final AtomicBoolean LIZJ = new AtomicBoolean(false);

    public static <T> Observable<T> onAssembly(Observable<T> observable) {
        return observable;
    }

    public RxJavaPlugins() {
        throw new IllegalStateException("No instances!");
    }

    public static Consumer LIZIZ() {
        AtomicBoolean atomicBoolean = LIZLLL;
        if (!atomicBoolean.get()) {
            synchronized (atomicBoolean) {
                if (atomicBoolean.compareAndSet(false, true)) {
                    Consumer<? super Throwable> errorHandler = ThreadPoolInjector.getErrorHandler();
                    Intrinsics.checkNotNullExpressionValue(errorHandler, "getErrorHandler(...)");
                    LIZ = errorHandler;
                }
            }
        }
        return LIZ;
    }

    public static void LIZLLL(Consumer<? super Throwable> consumer) {
        LIZ = consumer;
        LIZLLL.set(true);
    }

    public static Scheduler LIZ(Callable<Scheduler> callable) {
        try {
            Scheduler schedulerCall = callable.call();
            ObjectHelper.requireNonNull(schedulerCall, "Scheduler Callable result can't be null");
            return schedulerCall;
        } catch (Throwable th) {
            throw ExceptionHelper.wrapOrThrow(th);
        }
    }

    public static void LIZJ(Throwable th) {
        Consumer consumerLIZIZ = LIZIZ();
        if (th == null) {
            th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        } else if (!(th instanceof OnErrorNotImplementedException) && !(th instanceof MissingBackpressureException) && !(th instanceof IllegalStateException) && !(th instanceof NullPointerException) && !(th instanceof IllegalArgumentException) && !(th instanceof CompositeException)) {
            th = new UndeliverableException(th);
        }
        if (consumerLIZIZ != null) {
            try {
                consumerLIZIZ.accept(th);
                return;
            } catch (Throwable th2) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                Thread threadCurrentThread = ThreadMethodProxy.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th2);
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        Thread threadCurrentThread2 = ThreadMethodProxy.currentThread();
        threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
    }
}
