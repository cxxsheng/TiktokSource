package com.bytedance.ies.ugc.aweme.dito.exception;

import X.InterfaceC1913570zmq;

/* loaded from: classes32.dex */
public abstract class DitoException extends Throwable {
    public abstract InterfaceC1913570zmq getType();

    public DitoException() {
        this(null, null);
    }

    public DitoException(String str, Throwable th) {
        super(str, th);
    }
}
