package com.bytedance.ies.ugc.aweme.dito.exception;

import X.InterfaceC1913570zmq;
import com.bytedance.ies.ugc.aweme.dito.log.error.API_REQUEST_OTHER_ERROR;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class NetworkUndefineErrorException extends DitoNetworkException {
    public final InterfaceC1913570zmq type;

    @Override // com.bytedance.ies.ugc.aweme.dito.exception.DitoException
    public InterfaceC1913570zmq getType() {
        return this.type;
    }

    public NetworkUndefineErrorException() {
        this(null, API_REQUEST_OTHER_ERROR.LIZ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetworkUndefineErrorException(String str, InterfaceC1913570zmq type) {
        super(-10000000, str, null);
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
    }
}
