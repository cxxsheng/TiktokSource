package com.bytedance.bdp.appbase.service.protocol.file.entity;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class CopyFileEntity$Request {
    public final String destPath;
    public final String srcPath;

    public final String component1() {
        return this.srcPath;
    }

    public final String component2() {
        return this.destPath;
    }

    public final CopyFileEntity$Request copy(String srcPath, String destPath) {
        Intrinsics.checkNotNullParameter(srcPath, "srcPath");
        Intrinsics.checkNotNullParameter(destPath, "destPath");
        return new CopyFileEntity$Request(srcPath, destPath);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CopyFileEntity$Request)) {
            return false;
        }
        CopyFileEntity$Request copyFileEntity$Request = (CopyFileEntity$Request) obj;
        return Intrinsics.areEqual(this.srcPath, copyFileEntity$Request.srcPath) && Intrinsics.areEqual(this.destPath, copyFileEntity$Request.destPath);
    }

    public int hashCode() {
        return (this.srcPath.hashCode() * 31) + this.destPath.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CopyFileEntity.Request(srcPath='");
        sb.append(this.srcPath);
        sb.append("', destPath='");
        sb.append(this.destPath);
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    public CopyFileEntity$Request(String srcPath, String destPath) {
        Intrinsics.checkNotNullParameter(srcPath, "srcPath");
        Intrinsics.checkNotNullParameter(destPath, "destPath");
        this.srcPath = srcPath;
        this.destPath = destPath;
    }
}
