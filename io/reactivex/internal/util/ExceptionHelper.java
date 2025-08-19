package io.reactivex.internal.util;

import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.exceptions.CompositeException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes27.dex */
public final class ExceptionHelper {
    public static final Throwable LIZ = new Termination();

    public static final class Termination extends Throwable {
        public static final long serialVersionUID = -4649703670690200604L;

        @Override // java.lang.Throwable
        public Throwable fillInStackTrace() {
            return this;
        }

        public Termination() {
            super("No further exceptions");
        }
    }

    public ExceptionHelper() {
        throw new IllegalStateException("No instances!");
    }

    public static <T> Throwable LIZIZ(AtomicReference<Throwable> atomicReference) {
        Throwable th = atomicReference.get();
        Throwable th2 = LIZ;
        if (th != th2) {
            return atomicReference.getAndSet(th2);
        }
        return th;
    }

    public static RuntimeException wrapOrThrow(Throwable th) throws Throwable {
        if (!(th instanceof Error)) {
            if (th instanceof RuntimeException) {
                return (RuntimeException) th;
            }
            return new RuntimeException(th);
        }
        throw th;
    }

    public static <T> boolean LIZ(AtomicReference<Throwable> atomicReference, Throwable th) {
        Throwable compositeException;
        while (true) {
            Throwable th2 = atomicReference.get();
            if (th2 == LIZ) {
                return false;
            }
            if (th2 == null) {
                compositeException = th;
            } else {
                compositeException = new CompositeException(th2, th);
            }
            while (!atomicReference.compareAndSet(th2, compositeException)) {
                if (atomicReference.get() != th2) {
                    break;
                }
            }
            return true;
        }
    }

    public static String timeoutMessage(long j, TimeUnit timeUnit) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("The source did not signal an event for ");
        sb.append(j);
        sb.append(" ");
        sb.append(timeUnit.toString().toLowerCase());
        sb.append(" and has been terminated.");
        return StringBuilderCache.release(sb);
    }
}
