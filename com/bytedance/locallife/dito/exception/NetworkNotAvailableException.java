package com.bytedance.locallife.dito.exception;

import X.InterfaceC1913580zmr;
import com.bytedance.locallife.dito.log.error.API_REQUEST_NETWORK_NOT_AVAILABLE_ERROR;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class NetworkNotAvailableException extends DitoNetworkException {
    public final InterfaceC1913580zmr type;

    @Override // com.bytedance.locallife.dito.exception.DitoException
    public InterfaceC1913580zmr getType() {
        return this.type;
    }

    public NetworkNotAvailableException() {
        this(null, API_REQUEST_NETWORK_NOT_AVAILABLE_ERROR.LIZ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetworkNotAvailableException(String str, InterfaceC1913580zmr type) {
        super(-10000000, str, null);
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
    }
}
