package com.ss.bytertc.engine.type;

/* loaded from: classes49.dex */
public enum LocalProxyType {
    SOCKS5(1),
    HTTP_TUNNEL(2);

    public int value;

    public int value() {
        return this.value;
    }

    public static LocalProxyType fromId(int i) {
        for (LocalProxyType localProxyType : values()) {
            if (localProxyType.value() == i) {
                return localProxyType;
            }
        }
        return null;
    }

    LocalProxyType(int i) {
        this.value = i;
    }
}
