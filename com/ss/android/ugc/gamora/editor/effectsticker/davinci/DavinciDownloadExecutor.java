package com.ss.android.ugc.gamora.editor.effectsticker.davinci;

import android.util.LongSparseArray;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.editor.effectsticker.davinci.DavinciDownloadExecutor;
import com.ss.ugc.android.davinciresource.jni.AndroidExecutor;
import com.ss.ugc.android.davinciresource.jni.Runnable;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;

/* loaded from: classes50.dex */
public final class DavinciDownloadExecutor extends AndroidExecutor {
    public final AtomicLong LIZ = new AtomicLong(0);
    public final LongSparseArray<Runnable> LIZIZ = new LongSparseArray<>();
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(675));

    public final ScheduledExecutorService LIZ() {
        return (ScheduledExecutorService) this.LIZJ.getValue();
    }

    @Override // com.ss.ugc.android.davinciresource.jni.AndroidExecutor
    public final void cancelById(long j) {
        synchronized (LIZ()) {
            this.LIZIZ.remove(j);
        }
    }

    @Override // com.ss.ugc.android.davinciresource.jni.AndroidExecutor
    public final long commit(String str, Runnable runnable) {
        final long jIncrementAndGet = this.LIZ.incrementAndGet();
        synchronized (LIZ()) {
            this.LIZIZ.put(jIncrementAndGet, runnable);
        }
        LIZ().submit(new Runnable() { // from class: X.1IjC
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Runnable runnable2;
                ScheduledExecutorService scheduledExecutorServiceLIZ = this.a.LIZ();
                DavinciDownloadExecutor davinciDownloadExecutor = this.a;
                long j = jIncrementAndGet;
                synchronized (scheduledExecutorServiceLIZ) {
                    runnable2 = davinciDownloadExecutor.LIZIZ.get(j);
                    davinciDownloadExecutor.LIZIZ.remove(j);
                }
                Runnable runnable3 = runnable2;
                if (runnable3 != null) {
                    runnable3.run();
                }
            }
        });
        return jIncrementAndGet;
    }

    @Override // com.ss.ugc.android.davinciresource.jni.AndroidExecutor
    public final long postDelayed(Runnable runnable, long j) {
        final long jIncrementAndGet = this.LIZ.incrementAndGet();
        synchronized (LIZ()) {
            this.LIZIZ.put(jIncrementAndGet, runnable);
        }
        LIZ().schedule(new Runnable() { // from class: X.1IjD
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Runnable runnable2;
                ScheduledExecutorService scheduledExecutorServiceLIZ = this.a.LIZ();
                DavinciDownloadExecutor davinciDownloadExecutor = this.a;
                long j2 = jIncrementAndGet;
                synchronized (scheduledExecutorServiceLIZ) {
                    runnable2 = davinciDownloadExecutor.LIZIZ.get(j2);
                    davinciDownloadExecutor.LIZIZ.remove(j2);
                }
                Runnable runnable3 = runnable2;
                if (runnable3 != null) {
                    runnable3.run();
                }
            }
        }, j, TimeUnit.MILLISECONDS);
        return jIncrementAndGet;
    }
}
