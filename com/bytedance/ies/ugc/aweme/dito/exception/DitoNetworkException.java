package com.bytedance.ies.ugc.aweme.dito.exception;

import X.C1912260zkj;

/* loaded from: classes32.dex */
public abstract class DitoNetworkException extends DitoException {
    public static final C1912260zkj Companion = new Object() { // from class: X.0zkj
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
