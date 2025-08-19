package com.ss.edgeai.remote;

import com.ss.edgeai.remote.Response;

/* loaded from: classes47.dex */
public interface IRemoteService {

    public interface ResponseCallback<T> {
        void onError(Throwable th);

        void onSuccess(T t2);
    }

    void getConfig(ResponseCallback<Response.Config> responseCallback);

    void getModelList(String str, ResponseCallback<Response.ModelList> responseCallback);
}
