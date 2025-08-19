package io.reactivex.internal.operators.maybe;

import X.AbstractC1629590sOo;
import X.C19882812k3;
import X.InterfaceC1629370sOS;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes27.dex */
public final class MaybeDoFinally<T> extends AbstractC1629590sOo<T, T> {
    public final Action b;

    public static final class DoFinallyObserver<T> extends AtomicInteger implements InterfaceC1629370sOS<T>, Disposable {
        public static final long serialVersionUID = 4109457741734051389L;
        public final InterfaceC1629370sOS<? super T> downstream;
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

        @Override // X.InterfaceC1629370sOS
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

        @Override // X.InterfaceC1629370sOS
        public void onError(Throwable th) throws Throwable {
            this.downstream.onError(th);
            runFinally();
        }

        @Override // X.InterfaceC1629370sOS
        public void onSubscribe(Disposable disposable) {
            if (DisposableHelper.validate(this.upstream, disposable)) {
                this.upstream = disposable;
                this.downstream.onSubscribe(this);
            }
        }

        @Override // X.InterfaceC1629370sOS
        public void onSuccess(T t2) throws Throwable {
            this.downstream.onSuccess(t2);
            runFinally();
        }

        public DoFinallyObserver(InterfaceC1629370sOS<? super T> interfaceC1629370sOS, Action action) {
            this.downstream = interfaceC1629370sOS;
            this.onFinally = action;
        }
    }

    @Override // io.reactivex.Maybe
    public final void LJIILJJIL(InterfaceC1629370sOS<? super T> interfaceC1629370sOS) {
        this.a.LIZLLL(new DoFinallyObserver(interfaceC1629370sOS, this.b));
    }

    public MaybeDoFinally(MaybeSource<T> maybeSource, Action action) {
        super(maybeSource);
        this.b = action;
    }
}
