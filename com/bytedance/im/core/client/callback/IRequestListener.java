package com.bytedance.im.core.client.callback;

import com.bytedance.im.core.model.IMError;

/* loaded from: classes54.dex */
public interface IRequestListener<T> {

    public static class Stub<T> implements IRequestListener<T> {
        @Override // com.bytedance.im.core.client.callback.IRequestListener
        public void onFailure(IMError iMError) {
        }

        @Override // com.bytedance.im.core.client.callback.IRequestListener
        public void onSuccess(T t2) {
        }
    }

    void onFailure(IMError iMError);

    void onSuccess(T t2);
}
