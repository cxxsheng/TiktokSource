package com.hihonor.android.softsim;

/* loaded from: classes.dex */
public enum ConnectStatusType {
    CONNECT_CLIENT,
    DISCONNECT_CLIENT,
    CLIENT_CONNECTED,
    CLIENT_DISCONNECTED,
    CLIENT_CARD_REMOVED,
    INVALID_TYPE;

    public int getValue() {
        throw new RuntimeException("Stub!");
    }

    public static ConnectStatusType getConnectStatusType(int i) {
        throw new RuntimeException("Stub!");
    }
}
