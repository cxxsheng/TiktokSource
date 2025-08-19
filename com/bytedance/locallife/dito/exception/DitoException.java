package com.bytedance.locallife.dito.exception;

import X.InterfaceC1913580zmr;

/* loaded from: classes32.dex */
public abstract class DitoException extends Throwable {
    public abstract InterfaceC1913580zmr getType();

    public DitoException() {
        this(null, null);
    }

    public DitoException(String str, Throwable th) {
        super(str, th);
    }
}
