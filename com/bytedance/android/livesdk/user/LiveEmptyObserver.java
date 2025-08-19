package com.bytedance.android.livesdk.user;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.network.CustomApiServerException;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observer;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;

/* loaded from: classes34.dex */
public class LiveEmptyObserver<T> implements Observer<T>, SingleObserver<T> {
    @Override // io.reactivex.Observer
    public void onComplete() {
    }

    @Override // io.reactivex.Observer
    public void onNext(T t2) {
    }

    @Override // io.reactivex.Observer
    public void onSubscribe(Disposable disposable) {
    }

    public void onSuccess(T t2) {
    }

    @Override // io.reactivex.Observer
    public void onError(Throwable th) {
        ALogger.e("LiveEmptyObserver", th);
        if (th instanceof CustomApiServerException) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ApiServerException thrown, url: ");
            sb.append(((CustomApiServerException) th).getUrl());
            ALogger.e("LiveEmptyObserver", StringBuilderCache.release(sb));
        }
    }
}
