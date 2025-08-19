package com.bytedance.minigame.merge.app.minigame.live.ipc.binder;

/* loaded from: classes.dex */
public interface GameLiveIpcCallback<T> {
    void onConnectError();

    void onResponse(T t2);
}
