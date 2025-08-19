package io.reactivex.internal.operators.completable;

import X.InterfaceC1629260sOH;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Completable;
import io.reactivex.CompletableSource;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes27.dex */
public final class CompletableSubscribeOn extends Completable {
    public final CompletableSource a;
    public final Scheduler b;

    public static final class SubscribeOnObserver extends AtomicReference<Disposable> implements InterfaceC1629260sOH, Disposable, Runnable {
        public static final long serialVersionUID = 7000911171163930287L;
        public CallbackRunnable _d_p;
        public final InterfaceC1629260sOH downstream;
        public final CompletableSource source;
        public final SequentialDisposable task = new SequentialDisposable();

        @Override // X.InterfaceC1629260sOH
        public void onComplete() {
            this.downstream.onComplete();
        }

        @Override // java.lang.Runnable
        public void run() {
            this.source.subscribe(this);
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

        @Override // X.InterfaceC1629260sOH
        public void onSubscribe(Disposable disposable) {
            DisposableHelper.setOnce(this, disposable);
        }

        @Override // X.InterfaceC1629260sOH
        public void onError(Throwable th) {
            this.downstream.onError(th);
        }

        public SubscribeOnObserver(InterfaceC1629260sOH interfaceC1629260sOH, CompletableSource completableSource) {
            this.downstream = interfaceC1629260sOH;
            this.source = completableSource;
        }
    }

    @Override // io.reactivex.Completable
    public final void subscribeActual(InterfaceC1629260sOH interfaceC1629260sOH) {
        SubscribeOnObserver subscribeOnObserver = new SubscribeOnObserver(interfaceC1629260sOH, this.a);
        interfaceC1629260sOH.onSubscribe(subscribeOnObserver);
        subscribeOnObserver.task.replace(this.b.scheduleDirect(subscribeOnObserver));
    }

    public CompletableSubscribeOn(CompletableSource completableSource, Scheduler scheduler) {
        this.a = completableSource;
        this.b = scheduler;
    }
}
