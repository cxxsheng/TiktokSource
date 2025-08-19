package com.bytedance.ies.ugc.aweme.dito.exception;

import X.InterfaceC1913570zmq;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class NetworkClientErrorThrowable extends DitoNetworkException {
    public final int code;
    public final InterfaceC1913570zmq type;

    @Override // com.bytedance.ies.ugc.aweme.dito.exception.DitoNetworkException
    public int getCode() {
        return this.code;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.exception.DitoException
    public InterfaceC1913570zmq getType() {
        return this.type;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetworkClientErrorThrowable(int i, String str, InterfaceC1913570zmq type) {
        super(i, str, null);
        Intrinsics.checkNotNullParameter(type, "type");
        this.code = i;
        this.type = type;
    }
}
