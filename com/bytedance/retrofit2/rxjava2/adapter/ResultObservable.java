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
public final class ResultObservable<T> extends Observable<Result<T>> {
    public final Observable<SsResponse<T>> upstream;

    public static class ResultObserver<R> implements Observer<SsResponse<R>> {
        public final Observer<? super Result<R>> observer;

        @Override // io.reactivex.Observer
        public void onComplete() {
            this.observer.onComplete();
        }

        public ResultObserver(Observer<? super Result<R>> observer) {
            this.observer = observer;
        }

        @Override // io.reactivex.Observer
        public void onSubscribe(Disposable disposable) {
            this.observer.onSubscribe(disposable);
        }

        @Override // io.reactivex.Observer
        public void onNext(SsResponse<R> ssResponse) {
            this.observer.onNext(Result.response(ssResponse));
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) throws Throwable {
            try {
                this.observer.onNext(Result.error(th));
                this.observer.onComplete();
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.ret.rxjava2.ada.res33", "oer", "java/lang/Throwable", ProfileManager.VERSION);
                try {
                    this.observer.onError(th2);
                } catch (Throwable th3) {
                    CatcherTrace.reportThrowable(th3, "c.b.ret.rxjava2.ada.res33", "oer", "java/lang/Throwable", ProfileManager.VERSION);
                    C19882812k3.LIZ(th3);
                    RxJavaPlugins.LIZJ(new CompositeException(th2, th3));
                }
            }
        }
    }

    public ResultObservable(Observable<SsResponse<T>> observable) {
        this.upstream = observable;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(Observer<? super Result<T>> observer) {
        this.upstream.subscribe(new ResultObserver(observer));
    }
}
