package com.bytedance.bdp.appbase.service.protocol.file.entity;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class ReadDirEntity$Request {
    public final String dirPath;

    public final String component1() {
        return this.dirPath;
    }

    public final ReadDirEntity$Request copy(String dirPath) {
        Intrinsics.checkNotNullParameter(dirPath, "dirPath");
        return new ReadDirEntity$Request(dirPath);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ReadDirEntity$Request) && Intrinsics.areEqual(this.dirPath, ((ReadDirEntity$Request) obj).dirPath);
    }

    public int hashCode() {
        return this.dirPath.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReadDirEntity.Request(dirPath='");
        sb.append(this.dirPath);
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    public ReadDirEntity$Request(String dirPath) {
        Intrinsics.checkNotNullParameter(dirPath, "dirPath");
        this.dirPath = dirPath;
    }
}
