package io.reactivex.internal.operators.completable;

import X.InterfaceC1629260sOH;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Completable;
import io.reactivex.CompletableSource;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes27.dex */
public final class CompletableDelay extends Completable {
    public final CompletableSource a;
    public final long b;
    public final TimeUnit c;
    public final Scheduler d;
    public final boolean e;

    public static final class Delay extends AtomicReference<Disposable> implements InterfaceC1629260sOH, Runnable, Disposable {
        public static final long serialVersionUID = 465972761105851022L;
        public CallbackRunnable _d_p;
        public final long delay;
        public final boolean delayError;
        public final InterfaceC1629260sOH downstream;
        public Throwable error;
        public final Scheduler scheduler;
        public final TimeUnit unit;

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // X.InterfaceC1629260sOH
        public void onComplete() {
            DisposableHelper.replace(this, this.scheduler.scheduleDirect(this, this.delay, this.unit));
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable th = this.error;
            this.error = null;
            if (th != null) {
                this.downstream.onError(th);
            } else {
                this.downstream.onComplete();
            }
        }

        @Override // X.InterfaceC1629260sOH
        public void onSubscribe(Disposable disposable) {
            if (DisposableHelper.setOnce(this, disposable)) {
                this.downstream.onSubscribe(this);
            }
        }

        @Override // X.InterfaceC1629260sOH
        public void onError(Throwable th) {
            long j;
            this.error = th;
            Scheduler scheduler = this.scheduler;
            if (this.delayError) {
                j = this.delay;
            } else {
                j = 0;
            }
            DisposableHelper.replace(this, scheduler.scheduleDirect(this, j, this.unit));
        }

        public Delay(InterfaceC1629260sOH interfaceC1629260sOH, long j, TimeUnit timeUnit, Scheduler scheduler, boolean z) {
            this.downstream = interfaceC1629260sOH;
            this.delay = j;
            this.unit = timeUnit;
            this.scheduler = scheduler;
            this.delayError = z;
        }
    }

    @Override // io.reactivex.Completable
    public final void subscribeActual(InterfaceC1629260sOH interfaceC1629260sOH) {
        this.a.subscribe(new Delay(interfaceC1629260sOH, this.b, this.c, this.d, this.e));
    }

    public CompletableDelay(CompletableSource completableSource, long j, TimeUnit timeUnit, Scheduler scheduler, boolean z) {
        this.a = completableSource;
        this.b = j;
        this.c = timeUnit;
        this.d = scheduler;
        this.e = z;
    }
}
