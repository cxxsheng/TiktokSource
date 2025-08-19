package com.bytedance.platform.aio.channel;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class RpcException extends RuntimeException {
    public final String rpcCategory;
    public final Map<String, String> rpcExtra;
    public final String rpcMessage;

    public final String getRpcCategory() {
        return this.rpcCategory;
    }

    public final Map<String, String> getRpcExtra() {
        return this.rpcExtra;
    }

    public final String getRpcMessage() {
        return this.rpcMessage;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public RpcException(String rpcCategory, String rpcMessage, Map<String, String> rpcExtra, Throwable th) {
        Intrinsics.checkNotNullParameter(rpcCategory, "rpcCategory");
        Intrinsics.checkNotNullParameter(rpcMessage, "rpcMessage");
        Intrinsics.checkNotNullParameter(rpcExtra, "rpcExtra");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("category = ");
        sb.append(rpcCategory);
        sb.append(", message = ");
        sb.append(rpcMessage);
        sb.append(", extra = ");
        sb.append(rpcExtra);
        super(StringBuilderCache.release(sb), th);
        this.rpcCategory = rpcCategory;
        this.rpcMessage = rpcMessage;
        this.rpcExtra = rpcExtra;
    }
}
