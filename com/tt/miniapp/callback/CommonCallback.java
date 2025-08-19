package com.tt.miniapp.callback;

/* loaded from: classes4.dex */
public interface CommonCallback<T> {
    void onFail(int i, String str, Throwable th);

    void onSuccess(T t2);
}
