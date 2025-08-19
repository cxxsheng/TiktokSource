package io.reactivex.internal.operators.maybe;

import X.AbstractC1629590sOo;
import X.InterfaceC1629370sOS;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.MaybeSource;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes27.dex */
public final class MaybeSubscribeOn<T> extends AbstractC1629590sOo<T, T> {
    public final Scheduler b;

    public static final class SubscribeOnMaybeObserver<T> extends AtomicReference<Disposable> implements InterfaceC1629370sOS<T>, Disposable {
        public static final long serialVersionUID = 8571289934935992137L;
        public final InterfaceC1629370sOS<? super T> downstream;
        public final SequentialDisposable task = new SequentialDisposable();

        @Override // X.InterfaceC1629370sOS
        public void onComplete() {
            this.downstream.onComplete();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            DisposableHelper.dispose(this);
            this.task.dispose();
        }

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // X.InterfaceC1629370sOS
        public void onSubscribe(Disposable disposable) {
            DisposableHelper.setOnce(this, disposable);
        }

        @Override // X.InterfaceC1629370sOS
        public void onError(Throwable th) {
            this.downstream.onError(th);
        }

        @Override // X.InterfaceC1629370sOS
        public void onSuccess(T t2) {
            this.downstream.onSuccess(t2);
        }

        public SubscribeOnMaybeObserver(InterfaceC1629370sOS<? super T> interfaceC1629370sOS) {
            this.downstream = interfaceC1629370sOS;
        }
    }

    @Override // io.reactivex.Maybe
    public final void LJIILJJIL(InterfaceC1629370sOS<? super T> interfaceC1629370sOS) {
        final SubscribeOnMaybeObserver subscribeOnMaybeObserver = new SubscribeOnMaybeObserver(interfaceC1629370sOS);
        interfaceC1629370sOS.onSubscribe(subscribeOnMaybeObserver);
        SequentialDisposable sequentialDisposable = subscribeOnMaybeObserver.task;
        Scheduler scheduler = this.b;
        final MaybeSource<T> maybeSource = this.a;
        sequentialDisposable.replace(scheduler.scheduleDirect(new Runnable(subscribeOnMaybeObserver, maybeSource) { // from class: X.0sQB
            public CallbackRunnable _d_p;
            public final InterfaceC1629370sOS<? super T> a;
            public final MaybeSource<T> b;

            @Override // java.lang.Runnable
            public final void run() {
                this.b.LIZLLL(this.a);
            }

            {
                this.a = subscribeOnMaybeObserver;
                this.b = maybeSource;
            }
        }));
    }

    public MaybeSubscribeOn(MaybeSource<T> maybeSource, Scheduler scheduler) {
        super(maybeSource);
        this.b = scheduler;
    }
}
