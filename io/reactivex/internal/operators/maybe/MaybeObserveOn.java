package io.reactivex.internal.operators.maybe;

import X.AbstractC1629590sOo;
import X.InterfaceC1629370sOS;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.MaybeSource;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes27.dex */
public final class MaybeObserveOn<T> extends AbstractC1629590sOo<T, T> {
    public final Scheduler b;

    public static final class ObserveOnMaybeObserver<T> extends AtomicReference<Disposable> implements InterfaceC1629370sOS<T>, Disposable, Runnable {
        public static final long serialVersionUID = 8571289934935992137L;
        public CallbackRunnable _d_p;
        public final InterfaceC1629370sOS<? super T> downstream;
        public Throwable error;
        public final Scheduler scheduler;
        public T value;

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // X.InterfaceC1629370sOS
        public void onComplete() {
            DisposableHelper.replace(this, this.scheduler.scheduleDirect(this));
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable th = this.error;
            if (th != null) {
                this.error = null;
                this.downstream.onError(th);
                return;
            }
            T t2 = this.value;
            if (t2 != null) {
                this.value = null;
                this.downstream.onSuccess(t2);
            } else {
                this.downstream.onComplete();
            }
        }

        @Override // X.InterfaceC1629370sOS
        public void onError(Throwable th) {
            this.error = th;
            DisposableHelper.replace(this, this.scheduler.scheduleDirect(this));
        }

        @Override // X.InterfaceC1629370sOS
        public void onSubscribe(Disposable disposable) {
            if (DisposableHelper.setOnce(this, disposable)) {
                this.downstream.onSubscribe(this);
            }
        }

        @Override // X.InterfaceC1629370sOS
        public void onSuccess(T t2) {
            this.value = t2;
            DisposableHelper.replace(this, this.scheduler.scheduleDirect(this));
        }

        public ObserveOnMaybeObserver(InterfaceC1629370sOS<? super T> interfaceC1629370sOS, Scheduler scheduler) {
            this.downstream = interfaceC1629370sOS;
            this.scheduler = scheduler;
        }
    }

    @Override // io.reactivex.Maybe
    public final void LJIILJJIL(InterfaceC1629370sOS<? super T> interfaceC1629370sOS) {
        this.a.LIZLLL(new ObserveOnMaybeObserver(interfaceC1629370sOS, this.b));
    }

    public MaybeObserveOn(MaybeSource<T> maybeSource, Scheduler scheduler) {
        super(maybeSource);
        this.b = scheduler;
    }
}
