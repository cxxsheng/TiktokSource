package com.bytedance.locallife.dito.exception;

import X.InterfaceC1913580zmr;
import com.bytedance.locallife.dito.log.error.API_REQUEST_OTHER_ERROR;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class NetworkUndefineErrorException extends DitoNetworkException {
    public final InterfaceC1913580zmr type;

    @Override // com.bytedance.locallife.dito.exception.DitoException
    public InterfaceC1913580zmr getType() {
        return this.type;
    }

    public NetworkUndefineErrorException() {
        this(null, API_REQUEST_OTHER_ERROR.LIZ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetworkUndefineErrorException(String str, InterfaceC1913580zmr type) {
        super(-10000000, str, null);
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
    }
}
