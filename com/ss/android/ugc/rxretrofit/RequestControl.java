package com.ss.android.ugc.rxretrofit;

/* loaded from: classes31.dex */
public final class RequestControl {
    public final String LIZ;
    public final ControlType LIZIZ;

    public enum ControlType {
        CancelLast,
        CancelThis
    }

    public RequestControl(String str, ControlType controlType) {
        this.LIZ = str;
        this.LIZIZ = controlType;
    }
}
