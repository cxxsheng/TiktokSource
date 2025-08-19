package io.reactivex.internal.operators.observable;

import X.C1632910sUA;
import X.C1633020sUL;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes27.dex */
public final class ObservableDebounceTimed<T> extends AbstractObservableWithUpstream<T, T> {
    public final long a;
    public final TimeUnit b;
    public final Scheduler c;

    public static final class DebounceEmitter<T> extends AtomicReference<Disposable> implements Runnable, Disposable {
        public static final long serialVersionUID = 6812032969491025141L;
        public CallbackRunnable _d_p;
        public final long idx;
        public final AtomicBoolean once = new AtomicBoolean();
        public final C1632910sUA<T> parent;
        public final T value;

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            if (get() == DisposableHelper.DISPOSED) {
                return true;
            }
            return false;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.once.compareAndSet(false, true)) {
                C1632910sUA<T> c1632910sUA = this.parent;
                long j = this.idx;
                T t2 = this.value;
                if (j == c1632910sUA.g) {
                    c1632910sUA.a.onNext(t2);
                    dispose();
                }
            }
        }

        public void setResource(Disposable disposable) {
            DisposableHelper.replace(this, disposable);
        }

        public DebounceEmitter(T t2, long j, C1632910sUA<T> c1632910sUA) {
            this.value = t2;
            this.idx = j;
            this.parent = c1632910sUA;
        }
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        this.source.subscribe(new C1632910sUA(new C1633020sUL(observer), this.a, this.b, this.c.createWorker()));
    }

    public ObservableDebounceTimed(long j, TimeUnit timeUnit, ObservableSource observableSource, Scheduler scheduler) {
        super(observableSource);
        this.a = j;
        this.b = timeUnit;
        this.c = scheduler;
    }
}
