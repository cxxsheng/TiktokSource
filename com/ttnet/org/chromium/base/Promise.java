package com.ttnet.org.chromium.base;

import X.C446180HUv;
import android.os.Handler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ttnet.org.chromium.base.Callback;
import com.ttnet.org.chromium.base.Promise;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;

/* loaded from: classes3.dex */
public class Promise<T> {
    public static final /* synthetic */ boolean $assertionsDisabled = false;
    public final Handler mHandler;
    public Exception mRejectReason;
    public T mResult;
    public int mState;
    public boolean mThrowingRejectionHandler;
    public final List<Callback<T>> mFulfillCallbacks = new LinkedList();
    public final List<Callback<Exception>> mRejectCallbacks = new LinkedList();
    public final Thread mThread = ThreadMethodProxy.currentThread();

    public interface AsyncFunction<A, RT> extends Function<A, Promise<RT>> {
    }

    private void checkThread() {
    }

    public T getResult() {
        return this.mResult;
    }

    public void reject() {
        reject(null);
    }

    public static <T> Promise<T> rejected() {
        Promise<T> promise = new Promise<>();
        promise.reject();
        return promise;
    }

    public boolean isFulfilled() {
        checkThread();
        if (this.mState == 1) {
            return true;
        }
        return false;
    }

    public boolean isRejected() {
        checkThread();
        if (this.mState == 2) {
            return true;
        }
        return false;
    }

    public Promise() {
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "Promise_<init>_mHandler");
        this.mHandler = transmitHandler;
    }

    public static /* synthetic */ void lambda$then$0(Exception exc) {
        throw new UnhandledRejectionException("Promise was rejected without a rejection handler.", exc);
    }

    public void except(Callback<Exception> callback) {
        checkThread();
        exceptInner(callback);
    }

    public static <T> Promise<T> fulfilled(T t2) {
        Promise<T> promise = new Promise<>();
        promise.fulfill(t2);
        return promise;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void exceptInner(Callback<Exception> callback) {
        int i = this.mState;
        if (i == 2) {
            postCallbackToLooper(callback, this.mRejectReason);
        } else {
            if (i != 0) {
                return;
            }
            this.mRejectCallbacks.add(callback);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void thenInner(Callback<T> callback) {
        int i = this.mState;
        if (i == 1) {
            postCallbackToLooper(callback, this.mResult);
        } else {
            if (i != 0) {
                return;
            }
            this.mFulfillCallbacks.add(callback);
        }
    }

    public void then(Callback<T> callback) {
        checkThread();
        if (this.mThrowingRejectionHandler) {
            thenInner(callback);
        } else {
            then(callback, new Callback() { // from class: X.0HUw
                @Override // com.ttnet.org.chromium.base.Callback
                public final /* synthetic */ Runnable bind(Object obj) {
                    return Callback.CC.$default$bind(this, obj);
                }

                @Override // com.ttnet.org.chromium.base.Callback
                public final void onResult(Object obj) {
                    Promise.lambda$then$0((Exception) obj);
                }
            });
            this.mThrowingRejectionHandler = true;
        }
    }

    public void fulfill(T t2) {
        checkThread();
        this.mState = 1;
        this.mResult = t2;
        Iterator<Callback<T>> it = this.mFulfillCallbacks.iterator();
        while (it.hasNext()) {
            postCallbackToLooper(it.next(), t2);
        }
        this.mFulfillCallbacks.clear();
    }

    public void reject(Exception exc) {
        checkThread();
        this.mState = 2;
        this.mRejectReason = exc;
        Iterator<Callback<Exception>> it = this.mRejectCallbacks.iterator();
        while (it.hasNext()) {
            postCallbackToLooper((Callback) it.next(), exc);
        }
        this.mRejectCallbacks.clear();
    }

    public <RT> Promise<RT> then(final AsyncFunction<T, RT> asyncFunction) {
        checkThread();
        final Promise<RT> promise = new Promise<>();
        thenInner(new Callback() { // from class: X.0HUu
            @Override // com.ttnet.org.chromium.base.Callback
            public final /* synthetic */ Runnable bind(Object obj) {
                return Callback.CC.$default$bind(this, obj);
            }

            @Override // com.ttnet.org.chromium.base.Callback
            public final void onResult(Object obj) {
                Promise.lambda$then$2(asyncFunction, promise, obj);
            }
        });
        exceptInner(new C446180HUv(promise));
        return promise;
    }

    public <RT> Promise<RT> then(final Function<T, RT> function) {
        checkThread();
        final Promise<RT> promise = new Promise<>();
        thenInner(new Callback() { // from class: X.0HUx
            @Override // com.ttnet.org.chromium.base.Callback
            public final /* synthetic */ Runnable bind(Object obj) {
                return Callback.CC.$default$bind(this, obj);
            }

            @Override // com.ttnet.org.chromium.base.Callback
            public final void onResult(Object obj) {
                Promise.lambda$then$1(this.a, function, obj);
            }
        });
        exceptInner(new C446180HUv(promise));
        return promise;
    }

    public static class UnhandledRejectionException extends RuntimeException {
        public UnhandledRejectionException(String str, Throwable th) {
            super(str, th);
        }
    }

    private <S> void postCallbackToLooper(Callback<S> callback, S s) {
        this.mHandler.post(callback.bind(s));
    }

    public void then(Callback<T> callback, Callback<Exception> callback2) {
        checkThread();
        thenInner(callback);
        exceptInner(callback2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void lambda$then$1(Promise promise, Function function, Object obj) {
        try {
            promise.fulfill(function.apply(obj));
        } catch (Exception e) {
            promise.reject(e);
        }
    }

    public static /* synthetic */ void lambda$then$2(AsyncFunction asyncFunction, final Promise promise, Object obj) {
        try {
            Promise promiseApply = asyncFunction.apply(obj);
            Objects.requireNonNull(promise);
            promiseApply.then(new Callback() { // from class: X.0HUy
                @Override // com.ttnet.org.chromium.base.Callback
                public final /* synthetic */ Runnable bind(Object obj2) {
                    return Callback.CC.$default$bind(this, obj2);
                }

                @Override // com.ttnet.org.chromium.base.Callback
                public final void onResult(Object obj2) {
                    this.a.fulfill(obj2);
                }
            }, new C446180HUv(promise));
        } catch (Exception e) {
            promise.reject(e);
        }
    }
}
