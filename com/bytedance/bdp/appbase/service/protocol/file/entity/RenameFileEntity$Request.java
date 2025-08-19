package com.bytedance.bdp.appbase.service.protocol.file.entity;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class RenameFileEntity$Request {
    public final String newPath;
    public final String oldPath;

    public final String component1() {
        return this.oldPath;
    }

    public final String component2() {
        return this.newPath;
    }

    public final RenameFileEntity$Request copy(String oldPath, String newPath) {
        Intrinsics.checkNotNullParameter(oldPath, "oldPath");
        Intrinsics.checkNotNullParameter(newPath, "newPath");
        return new RenameFileEntity$Request(oldPath, newPath);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RenameFileEntity$Request)) {
            return false;
        }
        RenameFileEntity$Request renameFileEntity$Request = (RenameFileEntity$Request) obj;
        return Intrinsics.areEqual(this.oldPath, renameFileEntity$Request.oldPath) && Intrinsics.areEqual(this.newPath, renameFileEntity$Request.newPath);
    }

    public int hashCode() {
        return (this.oldPath.hashCode() * 31) + this.newPath.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Request(oldPath='");
        sb.append(this.oldPath);
        sb.append("', newPath='");
        sb.append(this.newPath);
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    public RenameFileEntity$Request(String oldPath, String newPath) {
        Intrinsics.checkNotNullParameter(oldPath, "oldPath");
        Intrinsics.checkNotNullParameter(newPath, "newPath");
        this.oldPath = oldPath;
        this.newPath = newPath;
    }
}
