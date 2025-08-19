package com.tt.miniapp.process.bdpipc.listener;

/* loaded from: classes.dex */
public interface IpcListener<T> {
    void onConnectError();

    void onResponse(T t2);
}
