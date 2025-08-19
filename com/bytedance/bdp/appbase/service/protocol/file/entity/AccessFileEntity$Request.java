package com.bytedance.bdp.appbase.service.protocol.file.entity;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class AccessFileEntity$Request {
    public final String filePath;

    public final String component1() {
        return this.filePath;
    }

    public final AccessFileEntity$Request copy(String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        return new AccessFileEntity$Request(filePath);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AccessFileEntity$Request) && Intrinsics.areEqual(this.filePath, ((AccessFileEntity$Request) obj).filePath);
    }

    public int hashCode() {
        return this.filePath.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AccessFileEntity.Request(filePath='");
        sb.append(this.filePath);
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    public AccessFileEntity$Request(String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        this.filePath = filePath;
    }
}
