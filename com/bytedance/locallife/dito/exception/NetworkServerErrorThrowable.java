package com.bytedance.locallife.dito.exception;

import X.InterfaceC1913580zmr;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class NetworkServerErrorThrowable extends DitoNetworkException {
    public final int code;
    public final InterfaceC1913580zmr type;

    @Override // com.bytedance.locallife.dito.exception.DitoNetworkException
    public int getCode() {
        return this.code;
    }

    @Override // com.bytedance.locallife.dito.exception.DitoException
    public InterfaceC1913580zmr getType() {
        return this.type;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetworkServerErrorThrowable(int i, String str, InterfaceC1913580zmr type) {
        super(i, str, null);
        Intrinsics.checkNotNullParameter(type, "type");
        this.code = i;
        this.type = type;
    }
}
