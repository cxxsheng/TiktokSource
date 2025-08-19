package io.reactivex.android.schedulers;

import X.C1637550sbe;
import android.os.Looper;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.Scheduler;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.concurrent.Callable;

/* loaded from: classes27.dex */
public final class AndroidSchedulers {
    public static final Scheduler MAIN_THREAD;

    public AndroidSchedulers() {
        throw new AssertionError("No instances.");
    }

    public static Scheduler mainThread() {
        Scheduler scheduler = MAIN_THREAD;
        if (scheduler != null) {
            return scheduler;
        }
        throw new NullPointerException("scheduler == null");
    }

    static {
        try {
            Scheduler scheduler = (Scheduler) new Callable<Scheduler>() { // from class: X.0sbc
                @Override // java.util.concurrent.Callable
                public final Scheduler call() {
                    return C783610Uho.LIZ;
                }
            }.call();
            if (scheduler != null) {
                MAIN_THREAD = scheduler;
                return;
            }
            throw new NullPointerException("Scheduler Callable returned null");
        } catch (Throwable th) {
            throw ExceptionHelper.wrapOrThrow(th);
        }
    }

    public static Scheduler from(Looper looper) {
        return from(looper, false);
    }

    public static Scheduler from(Looper looper, boolean z) {
        if (looper != null) {
            TransmitHandler transmitHandler = new TransmitHandler(looper);
            QmiHandler.setName2(transmitHandler, "AndroidSchedulers_from");
            return new C1637550sbe(transmitHandler, z);
        }
        throw new NullPointerException("looper == null");
    }
}
