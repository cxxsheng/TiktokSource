package com.bytedance.common.wschannel.heartbeat;

import android.os.Handler;
import com.bytedance.common.wschannel.heartbeat.model.IHeartBeatMeta;

/* loaded from: classes49.dex */
public abstract class BaseHeartBeatPolicy<T extends IHeartBeatMeta> implements IHeartBeatPolicy {
    public T mMeta;

    public abstract void init(HeartBeatReactListener heartBeatReactListener, Handler handler);

    public BaseHeartBeatPolicy(T t2) {
        this.mMeta = t2;
    }
}
