package com.bytedance.bdp.appbase.service.protocol.file.entity;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class ProtocolToAbsPathEntity$Result {
    public final String absPath;
    public final ResultType type;

    public final ResultType component1() {
        return this.type;
    }

    public final String component2() {
        return this.absPath;
    }

    public final ProtocolToAbsPathEntity$Result copy(ResultType type, String absPath) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(absPath, "absPath");
        return new ProtocolToAbsPathEntity$Result(type, absPath);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProtocolToAbsPathEntity$Result)) {
            return false;
        }
        ProtocolToAbsPathEntity$Result protocolToAbsPathEntity$Result = (ProtocolToAbsPathEntity$Result) obj;
        return this.type == protocolToAbsPathEntity$Result.type && Intrinsics.areEqual(this.absPath, protocolToAbsPathEntity$Result.absPath);
    }

    public int hashCode() {
        return (this.type.hashCode() * 31) + this.absPath.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProtocolToAbsPathEntity.Result(type=");
        sb.append(this.type);
        sb.append(", absPath='");
        sb.append(this.absPath);
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    public ProtocolToAbsPathEntity$Result(ResultType type, String absPath) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(absPath, "absPath");
        this.type = type;
        this.absPath = absPath;
    }
}
