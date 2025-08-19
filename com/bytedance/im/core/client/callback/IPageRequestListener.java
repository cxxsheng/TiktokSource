package com.bytedance.im.core.client.callback;

/* loaded from: classes31.dex */
public abstract class IPageRequestListener<T> implements IRequestListener<T> {
    public abstract void onResult(T t2, long j, boolean z);

    @Override // com.bytedance.im.core.client.callback.IRequestListener
    public void onSuccess(T t2) {
    }
}
