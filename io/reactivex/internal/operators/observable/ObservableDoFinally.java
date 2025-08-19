package io.reactivex.internal.operators.observable;

import X.C19882812k3;
import X.InterfaceC1630060sPZ;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.BasicIntQueueDisposable;
import io.reactivex.plugins.RxJavaPlugins;

/* loaded from: classes27.dex */
public final class ObservableDoFinally<T> extends AbstractObservableWithUpstream<T, T> {
    public final Action a;

    public static final class DoFinallyObserver<T> extends BasicIntQueueDisposable<T> implements Observer<T> {
        public static final long serialVersionUID = 4109457741734051389L;
        public final Observer<? super T> downstream;
        public final Action onFinally;
        public InterfaceC1630060sPZ<T> qd;
        public boolean syncFused;
        public Disposable upstream;

        @Override // io.reactivex.internal.observers.BasicIntQueueDisposable, X.InterfaceC1630070sPa
        public void clear() {
            this.qd.clear();
        }

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.upstream.isDisposed();
        }

        @Override // io.reactivex.internal.observers.BasicIntQueueDisposable, X.InterfaceC1630070sPa
        public boolean isEmpty() {
            return this.qd.isEmpty();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() throws Throwable {
            this.upstream.dispose();
            runFinally();
        }

        @Override // io.reactivex.Observer
        public void onComplete() throws Throwable {
            this.downstream.onComplete();
            runFinally();
        }

        @Override // io.reactivex.internal.observers.BasicIntQueueDisposable, X.InterfaceC1630070sPa
        public T poll() throws Throwable {
            T tPoll = this.qd.poll();
            if (tPoll == null && this.syncFused) {
                runFinally();
            }
            return tPoll;
        }

        public void runFinally() throws Throwable {
            if (compareAndSet(0, 1)) {
                try {
                    this.onFinally.run();
                } catch (Throwable th) {
                    C19882812k3.LIZ(th);
                    RxJavaPlugins.LIZJ(th);
                }
            }
        }

        @Override // io.reactivex.Observer
        public void onNext(T t2) {
            this.downstream.onNext(t2);
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) throws Throwable {
            this.downstream.onError(th);
            runFinally();
        }

        @Override // io.reactivex.Observer
        public void onSubscribe(Disposable disposable) {
            if (DisposableHelper.validate(this.upstream, disposable)) {
                this.upstream = disposable;
                if (disposable instanceof InterfaceC1630060sPZ) {
                    this.qd = (InterfaceC1630060sPZ) disposable;
                }
                this.downstream.onSubscribe(this);
            }
        }

        @Override // io.reactivex.internal.observers.BasicIntQueueDisposable, X.InterfaceC1632100sSr
        public int requestFusion(int i) {
            InterfaceC1630060sPZ<T> interfaceC1630060sPZ = this.qd;
            boolean z = false;
            if (interfaceC1630060sPZ == null || (i & 4) != 0) {
                return 0;
            }
            int iRequestFusion = interfaceC1630060sPZ.requestFusion(i);
            if (iRequestFusion != 0) {
                if (iRequestFusion == 1) {
                    z = true;
                }
                this.syncFused = z;
            }
            return iRequestFusion;
        }

        public DoFinallyObserver(Observer<? super T> observer, Action action) {
            this.downstream = observer;
            this.onFinally = action;
        }
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        this.source.subscribe(new DoFinallyObserver(observer, this.a));
    }

    public ObservableDoFinally(ObservableSource<T> observableSource, Action action) {
        super(observableSource);
        this.a = action;
    }
}
