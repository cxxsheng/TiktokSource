package io.reactivex.internal.operators.completable;

import X.C19882812k3;
import X.InterfaceC1629260sOH;
import io.reactivex.Completable;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes27.dex */
public final class CompletableResumeNext extends Completable {
    public final CompletableSource a;
    public final Function<? super Throwable, ? extends CompletableSource> b;

    public static final class ResumeNextObserver extends AtomicReference<Disposable> implements InterfaceC1629260sOH, Disposable {
        public static final long serialVersionUID = 5018523762564524046L;
        public final InterfaceC1629260sOH downstream;
        public final Function<? super Throwable, ? extends CompletableSource> errorMapper;
        public boolean once;

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // X.InterfaceC1629260sOH
        public void onComplete() {
            this.downstream.onComplete();
        }

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // X.InterfaceC1629260sOH
        public void onSubscribe(Disposable disposable) {
            DisposableHelper.replace(this, disposable);
        }

        @Override // X.InterfaceC1629260sOH
        public void onError(Throwable th) throws Throwable {
            if (this.once) {
                this.downstream.onError(th);
                return;
            }
            this.once = true;
            try {
                CompletableSource completableSourceApply = this.errorMapper.apply(th);
                ObjectHelper.requireNonNull(completableSourceApply, "The errorMapper returned a null CompletableSource");
                completableSourceApply.subscribe(this);
            } catch (Throwable th2) {
                C19882812k3.LIZ(th2);
                this.downstream.onError(new CompositeException(th, th2));
            }
        }

        public ResumeNextObserver(InterfaceC1629260sOH interfaceC1629260sOH, Function<? super Throwable, ? extends CompletableSource> function) {
            this.downstream = interfaceC1629260sOH;
            this.errorMapper = function;
        }
    }

    @Override // io.reactivex.Completable
    public final void subscribeActual(InterfaceC1629260sOH interfaceC1629260sOH) {
        ResumeNextObserver resumeNextObserver = new ResumeNextObserver(interfaceC1629260sOH, this.b);
        interfaceC1629260sOH.onSubscribe(resumeNextObserver);
        this.a.subscribe(resumeNextObserver);
    }

    public CompletableResumeNext(CompletableSource completableSource, Function<? super Throwable, ? extends CompletableSource> function) {
        this.a = completableSource;
        this.b = function;
    }
}
