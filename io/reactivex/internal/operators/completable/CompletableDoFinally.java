package io.reactivex.internal.operators.completable;

import X.C19882812k3;
import X.InterfaceC1629260sOH;
import io.reactivex.Completable;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes27.dex */
public final class CompletableDoFinally extends Completable {
    public final CompletableSource a;
    public final Action b;

    public static final class DoFinallyObserver extends AtomicInteger implements InterfaceC1629260sOH, Disposable {
        public static final long serialVersionUID = 4109457741734051389L;
        public final InterfaceC1629260sOH downstream;
        public final Action onFinally;
        public Disposable upstream;

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.upstream.isDisposed();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() throws Throwable {
            this.upstream.dispose();
            runFinally();
        }

        @Override // X.InterfaceC1629260sOH
        public void onComplete() throws Throwable {
            this.downstream.onComplete();
            runFinally();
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

        @Override // X.InterfaceC1629260sOH
        public void onError(Throwable th) throws Throwable {
            this.downstream.onError(th);
            runFinally();
        }

        @Override // X.InterfaceC1629260sOH
        public void onSubscribe(Disposable disposable) {
            if (DisposableHelper.validate(this.upstream, disposable)) {
                this.upstream = disposable;
                this.downstream.onSubscribe(this);
            }
        }

        public DoFinallyObserver(InterfaceC1629260sOH interfaceC1629260sOH, Action action) {
            this.downstream = interfaceC1629260sOH;
            this.onFinally = action;
        }
    }

    @Override // io.reactivex.Completable
    public final void subscribeActual(InterfaceC1629260sOH interfaceC1629260sOH) {
        this.a.subscribe(new DoFinallyObserver(interfaceC1629260sOH, this.b));
    }

    public CompletableDoFinally(CompletableSource completableSource, Action action) {
        this.a = completableSource;
        this.b = action;
    }
}
