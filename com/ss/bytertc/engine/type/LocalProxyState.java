package com.ss.bytertc.engine.type;

/* loaded from: classes8.dex */
public enum LocalProxyState {
    INITED(0),
    CONNECTED(1),
    ERROR(2);

    public int value;

    public int value() {
        return this.value;
    }

    public static LocalProxyState fromId(int i) {
        for (LocalProxyState localProxyState : values()) {
            if (localProxyState.value() == i) {
                return localProxyState;
            }
        }
        return null;
    }

    LocalProxyState(int i) {
        this.value = i;
    }
}
