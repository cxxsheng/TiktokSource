package com.bytedance.bdp.bdpbase.ipc;

/* loaded from: classes48.dex */
public interface Interceptor {

    public interface Chain {
        Response proceed(Request request);

        Request request();
    }

    Response intercept(Chain chain);
}
