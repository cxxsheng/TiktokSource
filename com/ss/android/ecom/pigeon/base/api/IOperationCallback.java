package com.ss.android.ecom.pigeon.base.api;

/* loaded from: classes19.dex */
public interface IOperationCallback<T> {
    void onFail(PigeonError pigeonError);

    void onSuccess(T t2);
}
