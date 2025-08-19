package com.bytedance.retrofit2.rxjava2.adapter;

import X.C19882812k3;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.plugins.RxJavaPlugins;

/* loaded from: classes27.dex */
public final class BodyObservable<T> extends Observable<T> {
    public final Observable<SsResponse<T>> upstream;

    public static class BodyObserver<R> implements Observer<SsResponse<R>> {
        public final Observer<? super R> observer;
        public boolean terminated;

        @Override // io.reactivex.Observer
        public void onComplete() {
            if (!this.terminated) {
                this.observer.onComplete();
            }
        }

        public BodyObserver(Observer<? super R> observer) {
            this.observer = observer;
        }

        @Override // io.reactivex.Observer
        public void onSubscribe(Disposable disposable) {
            this.observer.onSubscribe(disposable);
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            if (!this.terminated) {
                this.observer.onError(th);
                return;
            }
            AssertionError assertionError = new AssertionError("This should never happen! Report as a bug with the full stacktrace.");
            assertionError.initCause(th);
            RxJavaPlugins.LIZJ(assertionError);
        }

        @Override // io.reactivex.Observer
        public void onNext(SsResponse<R> ssResponse) throws Throwable {
            if (ssResponse.isSuccessful()) {
                this.observer.onNext(ssResponse.body());
                return;
            }
            this.terminated = true;
            HttpException httpException = new HttpException(ssResponse);
            try {
                this.observer.onError(httpException);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ret.rxjava2.ada.bod2", "onex", "java/lang/Throwable", ProfileManager.VERSION);
                C19882812k3.LIZ(th);
                RxJavaPlugins.LIZJ(new CompositeException(httpException, th));
            }
        }
    }

    public BodyObservable(Observable<SsResponse<T>> observable) {
        this.upstream = observable;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(Observer<? super T> observer) {
        this.upstream.subscribe(new BodyObserver(observer));
    }
}
