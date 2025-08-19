package com.bytedance.minigame.merge.appbase.cpapi.contextservice.intercept;

/* loaded from: classes4.dex */
public abstract class BaseBridgeShareContext<T> {
    public final AbsBridgeShareCallback<T> callback;
    public final String event;
    public final T params;
    public final BridgeType type;

    public AbsBridgeShareCallback<T> getCallback() {
        return this.callback;
    }

    public String getEvent() {
        return this.event;
    }

    public T getParams() {
        return this.params;
    }

    public BridgeType getType() {
        return this.type;
    }

    public BaseBridgeShareContext(BridgeType bridgeType, String str, T t2, AbsBridgeShareCallback<T> absBridgeShareCallback) {
        this.type = bridgeType;
        this.event = str;
        this.params = t2;
        this.callback = absBridgeShareCallback;
    }
}
