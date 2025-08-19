package io.reactivex.internal.operators.maybe;

import X.AbstractC1629590sOo;
import X.InterfaceC1629370sOS;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.MaybeSource;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes27.dex */
public final class MaybeDelay<T> extends AbstractC1629590sOo<T, T> {
    public final long b;
    public final TimeUnit c;
    public final Scheduler d;

    public static final class DelayMaybeObserver<T> extends AtomicReference<Disposable> implements InterfaceC1629370sOS<T>, Disposable, Runnable {
        public static final long serialVersionUID = 5566860102500855068L;
        public CallbackRunnable _d_p;
        public final long delay;
        public final InterfaceC1629370sOS<? super T> downstream;
        public Throwable error;
        public final Scheduler scheduler;
        public final TimeUnit unit;
        public T value;

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // X.InterfaceC1629370sOS
        public void onComplete() {
            schedule();
        }

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        public void schedule() {
            DisposableHelper.replace(this, this.scheduler.scheduleDirect(this, this.delay, this.unit));
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable th = this.error;
            if (th != null) {
                this.downstream.onError(th);
                return;
            }
            T t2 = this.value;
            if (t2 != null) {
                this.downstream.onSuccess(t2);
            } else {
                this.downstream.onComplete();
            }
        }

        @Override // X.InterfaceC1629370sOS
        public void onError(Throwable th) {
            this.error = th;
            schedule();
        }

        @Override // X.InterfaceC1629370sOS
        public void onSuccess(T t2) {
            this.value = t2;
            schedule();
        }

        @Override // X.InterfaceC1629370sOS
        public void onSubscribe(Disposable disposable) {
            if (DisposableHelper.setOnce(this, disposable)) {
                this.downstream.onSubscribe(this);
            }
        }

        public DelayMaybeObserver(InterfaceC1629370sOS<? super T> interfaceC1629370sOS, long j, TimeUnit timeUnit, Scheduler scheduler) {
            this.downstream = interfaceC1629370sOS;
            this.delay = j;
            this.unit = timeUnit;
            this.scheduler = scheduler;
        }
    }

    @Override // io.reactivex.Maybe
    public final void LJIILJJIL(InterfaceC1629370sOS<? super T> interfaceC1629370sOS) {
        this.a.LIZLLL(new DelayMaybeObserver(interfaceC1629370sOS, this.b, this.c, this.d));
    }

    public MaybeDelay(MaybeSource<T> maybeSource, long j, TimeUnit timeUnit, Scheduler scheduler) {
        super(maybeSource);
        this.b = j;
        this.c = timeUnit;
        this.d = scheduler;
    }
}
