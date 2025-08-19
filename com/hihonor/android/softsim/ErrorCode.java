package com.hihonor.android.softsim;

/* loaded from: classes.dex */
public enum ErrorCode {
    SOFTSIM_SUCCESS,
    SOFTSIM_GENERIC_ERROR,
    SOFTSIM_SERVICE_NOT_READY,
    SOFTSIM_ILLEGAL_PARAMETER;

    public int getValue() {
        throw new RuntimeException("Stub!");
    }

    public static ErrorCode getErrorCode(int i) {
        throw new RuntimeException("Stub!");
    }
}
