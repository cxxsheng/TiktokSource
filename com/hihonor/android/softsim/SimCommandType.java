package com.hihonor.android.softsim;

/* loaded from: classes.dex */
public enum SimCommandType {
    ATR_DATA,
    APDU_REQUEST,
    APDU_DATA,
    INVALID_TYPE;

    public int getValue() {
        throw new RuntimeException("Stub!");
    }

    public static SimCommandType getSimCommandType(int i) {
        throw new RuntimeException("Stub!");
    }
}
