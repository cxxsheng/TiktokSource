package io.reactivex.internal.operators.completable;

import X.InterfaceC1629260sOH;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Completable;
import io.reactivex.CompletableSource;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes27.dex */
public final class CompletableObserveOn extends Completable {
    public final CompletableSource a;
    public final Scheduler b;

    public static final class ObserveOnCompletableObserver extends AtomicReference<Disposable> implements InterfaceC1629260sOH, Disposable, Runnable {
        public static final long serialVersionUID = 8571289934935992137L;
        public CallbackRunnable _d_p;
        public final InterfaceC1629260sOH downstream;
        public Throwable error;
        public final Scheduler scheduler;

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
            DisposableHelper.replace(this, this.scheduler.scheduleDirect(this));
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable th = this.error;
            if (th != null) {
                this.error = null;
                this.downstream.onError(th);
            } else {
                this.downstream.onComplete();
            }
        }

        @Override // X.InterfaceC1629260sOH
        public void onError(Throwable th) {
            this.error = th;
            DisposableHelper.replace(this, this.scheduler.scheduleDirect(this));
        }

        @Override // X.InterfaceC1629260sOH
        public void onSubscribe(Disposable disposable) {
            if (DisposableHelper.setOnce(this, disposable)) {
                this.downstream.onSubscribe(this);
            }
        }

        public ObserveOnCompletableObserver(InterfaceC1629260sOH interfaceC1629260sOH, Scheduler scheduler) {
            this.downstream = interfaceC1629260sOH;
            this.scheduler = scheduler;
        }
    }

    @Override // io.reactivex.Completable
    public final void subscribeActual(InterfaceC1629260sOH interfaceC1629260sOH) {
        this.a.subscribe(new ObserveOnCompletableObserver(interfaceC1629260sOH, this.b));
    }

    public CompletableObserveOn(CompletableSource completableSource, Scheduler scheduler) {
        this.a = completableSource;
        this.b = scheduler;
    }
}
