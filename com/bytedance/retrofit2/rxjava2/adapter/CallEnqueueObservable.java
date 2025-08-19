package com.bytedance.retrofit2.rxjava2.adapter;

import X.C19882812k3;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.Callback;
import com.bytedance.retrofit2.SsResponse;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.plugins.RxJavaPlugins;

/* loaded from: classes27.dex */
public final class CallEnqueueObservable<T> extends Observable<SsResponse<T>> {
    public final Call<T> originalCall;

    public static final class CallCallback<T> implements Disposable, Callback<T> {
        public final Call<?> call;
        public final Observer<? super SsResponse<T>> observer;
        public boolean terminated;

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.call.cancel();
        }

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.call.isCanceled();
        }

        public CallCallback(Call<?> call, Observer<? super SsResponse<T>> observer) {
            this.call = call;
            this.observer = observer;
        }

        @Override // com.bytedance.retrofit2.Callback
        public void onFailure(Call<T> call, Throwable th) throws Throwable {
            if (call.isCanceled()) {
                return;
            }
            try {
                this.observer.onError(th);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.ret.rxjava2.ada.cal7", "ofai1", "java/lang/Throwable", ProfileManager.VERSION);
                C19882812k3.LIZ(th2);
                RxJavaPlugins.LIZJ(new CompositeException(th, th2));
            }
        }

        @Override // com.bytedance.retrofit2.Callback
        public void onResponse(Call<T> call, SsResponse<T> ssResponse) throws Throwable {
            if (call.isCanceled()) {
                return;
            }
            try {
                this.observer.onNext(ssResponse);
                if (!call.isCanceled()) {
                    this.terminated = true;
                    this.observer.onComplete();
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ret.rxjava2.ada.cal7", "ores1", "java/lang/Throwable", ProfileManager.VERSION);
                if (this.terminated) {
                    RxJavaPlugins.LIZJ(th);
                    return;
                }
                if (call.isCanceled()) {
                    return;
                }
                try {
                    this.observer.onError(th);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.ret.rxjava2.ada.cal7", "ores1", "java/lang/Throwable", ProfileManager.VERSION);
                    C19882812k3.LIZ(th2);
                    RxJavaPlugins.LIZJ(new CompositeException(th, th2));
                }
            }
        }
    }

    public CallEnqueueObservable(Call<T> call) {
        this.originalCall = call;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(Observer<? super SsResponse<T>> observer) {
        Call<T> callM624clone = this.originalCall.m624clone();
        CallCallback callCallback = new CallCallback(callM624clone, observer);
        observer.onSubscribe(callCallback);
        callM624clone.enqueue(callCallback);
    }
}
