package com.bytedance.retrofit2.rxjava2.adapter;

import X.C19882812k3;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.SsResponse;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.plugins.RxJavaPlugins;

/* loaded from: classes27.dex */
public final class CallExecuteObservable<T> extends Observable<SsResponse<T>> {
    public final Call<T> originalCall;

    public static final class CallDisposable implements Disposable {
        public final Call<?> call;

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.call.cancel();
        }

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.call.isCanceled();
        }

        public CallDisposable(Call<?> call) {
            this.call = call;
        }
    }

    public CallExecuteObservable(Call<T> call) {
        this.originalCall = call;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(Observer<? super SsResponse<T>> observer) throws Throwable {
        boolean z;
        Call<T> callM624clone = this.originalCall.m624clone();
        observer.onSubscribe(new CallDisposable(callM624clone));
        try {
            SsResponse<T> ssResponseExecute = callM624clone.execute();
            if (!callM624clone.isCanceled()) {
                observer.onNext(ssResponseExecute);
            }
            if (!callM624clone.isCanceled()) {
                try {
                    observer.onComplete();
                } catch (Throwable th) {
                    th = th;
                    z = true;
                    CatcherTrace.reportThrowable(th, "c.b.ret.rxjava2.ada.cal9", "sub1act3", "java/lang/Throwable", ProfileManager.VERSION);
                    C19882812k3.LIZ(th);
                    if (z) {
                        RxJavaPlugins.LIZJ(th);
                        return;
                    }
                    if (callM624clone.isCanceled()) {
                        return;
                    }
                    try {
                        observer.onError(th);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.ret.rxjava2.ada.cal9", "sub1act3", "java/lang/Throwable", ProfileManager.VERSION);
                        C19882812k3.LIZ(th2);
                        RxJavaPlugins.LIZJ(new CompositeException(th, th2));
                    }
                }
            }
        } catch (Throwable th3) {
            th = th3;
            z = false;
        }
    }
}
