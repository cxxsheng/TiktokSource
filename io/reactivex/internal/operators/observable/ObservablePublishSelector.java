package io.reactivex.internal.operators.observable;

import X.C19882812k3;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.subjects.PublishSubject;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes27.dex */
public final class ObservablePublishSelector<T, R> extends AbstractObservableWithUpstream<T, R> {
    public final Function<? super Observable<T>, ? extends ObservableSource<R>> a;

    public static final class TargetObserver<T, R> extends AtomicReference<Disposable> implements Observer<R>, Disposable {
        public static final long serialVersionUID = 854110278590336484L;
        public final Observer<? super R> downstream;
        public Disposable upstream;

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.upstream.isDisposed();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.upstream.dispose();
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            DisposableHelper.dispose(this);
            this.downstream.onComplete();
        }

        public TargetObserver(Observer<? super R> observer) {
            this.downstream = observer;
        }

        @Override // io.reactivex.Observer
        public void onNext(R r) {
            this.downstream.onNext(r);
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            DisposableHelper.dispose(this);
            this.downstream.onError(th);
        }

        @Override // io.reactivex.Observer
        public void onSubscribe(Disposable disposable) {
            if (DisposableHelper.validate(this.upstream, disposable)) {
                this.upstream = disposable;
                this.downstream.onSubscribe(this);
            }
        }
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super R> observer) throws Throwable {
        final PublishSubject publishSubjectCreate = PublishSubject.create();
        try {
            ObservableSource<R> observableSourceApply = this.a.apply(publishSubjectCreate);
            ObjectHelper.requireNonNull(observableSourceApply, "The selector returned a null ObservableSource");
            ObservableSource<R> observableSource = observableSourceApply;
            final TargetObserver targetObserver = new TargetObserver(observer);
            observableSource.subscribe(targetObserver);
            this.source.subscribe(new Observer<T>(publishSubjectCreate, targetObserver) { // from class: X.0sN0
                public final PublishSubject<T> a;
                public final AtomicReference<Disposable> b;

                @Override // io.reactivex.Observer
                public final void onComplete() {
                    this.a.onComplete();
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable th) {
                    this.a.onError(th);
                }

                @Override // io.reactivex.Observer
                public final void onNext(T t2) {
                    this.a.onNext(t2);
                }

                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable disposable) {
                    DisposableHelper.setOnce(this.b, disposable);
                }

                {
                    this.a = publishSubjectCreate;
                    this.b = targetObserver;
                }
            });
        } catch (Throwable th) {
            C19882812k3.LIZ(th);
            EmptyDisposable.error(th, observer);
        }
    }

    public ObservablePublishSelector(ObservableSource<T> observableSource, Function<? super Observable<T>, ? extends ObservableSource<R>> function) {
        super(observableSource);
        this.a = function;
    }
}
