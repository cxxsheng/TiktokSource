package com.bytedance.bdp.appbase.service.protocol.file.entity;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class ProtocolToAbsPathEntity$Request {
    public final String protocolPath;

    public final String component1() {
        return this.protocolPath;
    }

    public final ProtocolToAbsPathEntity$Request copy(String protocolPath) {
        Intrinsics.checkNotNullParameter(protocolPath, "protocolPath");
        return new ProtocolToAbsPathEntity$Request(protocolPath);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ProtocolToAbsPathEntity$Request) && Intrinsics.areEqual(this.protocolPath, ((ProtocolToAbsPathEntity$Request) obj).protocolPath);
    }

    public int hashCode() {
        return this.protocolPath.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProtocolToAbsPathEntity.Request(protocolPath='");
        sb.append(this.protocolPath);
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    public ProtocolToAbsPathEntity$Request(String protocolPath) {
        Intrinsics.checkNotNullParameter(protocolPath, "protocolPath");
        this.protocolPath = protocolPath;
    }
}
