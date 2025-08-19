package com.bytedance.bdp.appbase.service.protocol.file.entity;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class MkDirEntity$Request {
    public final String dirPath;
    public final boolean recursive;

    public final String component1() {
        return this.dirPath;
    }

    public final boolean component2() {
        return this.recursive;
    }

    public final MkDirEntity$Request copy(String dirPath, boolean z) {
        Intrinsics.checkNotNullParameter(dirPath, "dirPath");
        return new MkDirEntity$Request(dirPath, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MkDirEntity$Request)) {
            return false;
        }
        MkDirEntity$Request mkDirEntity$Request = (MkDirEntity$Request) obj;
        return Intrinsics.areEqual(this.dirPath, mkDirEntity$Request.dirPath) && this.recursive == mkDirEntity$Request.recursive;
    }

    public int hashCode() {
        return (this.dirPath.hashCode() * 31) + (this.recursive ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MkDirEntity.Request(dirPath='");
        sb.append(this.dirPath);
        sb.append("', recursive=");
        sb.append(this.recursive);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public MkDirEntity$Request(String dirPath, boolean z) {
        Intrinsics.checkNotNullParameter(dirPath, "dirPath");
        this.dirPath = dirPath;
        this.recursive = z;
    }
}
