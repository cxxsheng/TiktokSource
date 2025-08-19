package com.bytedance.bdp.appbase.service.protocol.file.entity;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class DeleteFileEntity$Request {
    public final String filePath;

    public final String component1() {
        return this.filePath;
    }

    public final DeleteFileEntity$Request copy(String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        return new DeleteFileEntity$Request(filePath);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DeleteFileEntity$Request) && Intrinsics.areEqual(this.filePath, ((DeleteFileEntity$Request) obj).filePath);
    }

    public int hashCode() {
        return this.filePath.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DeleteFileEntity.Request(filePath='");
        sb.append(this.filePath);
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    public DeleteFileEntity$Request(String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        this.filePath = filePath;
    }
}
