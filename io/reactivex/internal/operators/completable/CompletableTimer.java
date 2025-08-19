package io.reactivex.internal.operators.completable;

import X.InterfaceC1629260sOH;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Completable;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes27.dex */
public final class CompletableTimer extends Completable {
    public final long a;
    public final TimeUnit b;
    public final Scheduler c;

    public static final class TimerDisposable extends AtomicReference<Disposable> implements Disposable, Runnable {
        public static final long serialVersionUID = 3167244060586201109L;
        public CallbackRunnable _d_p;
        public final InterfaceC1629260sOH downstream;

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            this.downstream.onComplete();
        }

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        public void setFuture(Disposable disposable) {
            DisposableHelper.replace(this, disposable);
        }

        public TimerDisposable(InterfaceC1629260sOH interfaceC1629260sOH) {
            this.downstream = interfaceC1629260sOH;
        }
    }

    @Override // io.reactivex.Completable
    public final void subscribeActual(InterfaceC1629260sOH interfaceC1629260sOH) {
        TimerDisposable timerDisposable = new TimerDisposable(interfaceC1629260sOH);
        interfaceC1629260sOH.onSubscribe(timerDisposable);
        timerDisposable.setFuture(this.c.scheduleDirect(timerDisposable, this.a, this.b));
    }

    public CompletableTimer(long j, TimeUnit timeUnit, Scheduler scheduler) {
        this.a = j;
        this.b = timeUnit;
        this.c = scheduler;
    }
}
