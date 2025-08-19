package com.bytedance.locallife.dito.exception;

import X.C1912280zkl;

/* loaded from: classes32.dex */
public abstract class DitoNetworkException extends DitoException {
    public static final C1912280zkl Companion = new Object() { // from class: X.0zkl
    };
    public final int code;

    public int getCode() {
        return this.code;
    }

    public DitoNetworkException() {
        this(-10000000, null, null);
    }

    public DitoNetworkException(int i, String str, Throwable th) {
        super(str, th);
        this.code = i;
    }
}
