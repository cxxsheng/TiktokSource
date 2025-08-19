package com.bytedance.bdp.appbase.service.protocol.file.entity;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class UnzipEntity$Request {
    public final String targetPath;
    public final String zipFilePath;

    public final String component1() {
        return this.zipFilePath;
    }

    public final String component2() {
        return this.targetPath;
    }

    public final UnzipEntity$Request copy(String zipFilePath, String targetPath) {
        Intrinsics.checkNotNullParameter(zipFilePath, "zipFilePath");
        Intrinsics.checkNotNullParameter(targetPath, "targetPath");
        return new UnzipEntity$Request(zipFilePath, targetPath);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UnzipEntity$Request)) {
            return false;
        }
        UnzipEntity$Request unzipEntity$Request = (UnzipEntity$Request) obj;
        return Intrinsics.areEqual(this.zipFilePath, unzipEntity$Request.zipFilePath) && Intrinsics.areEqual(this.targetPath, unzipEntity$Request.targetPath);
    }

    public int hashCode() {
        return (this.zipFilePath.hashCode() * 31) + this.targetPath.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Request(zipFilePath='");
        sb.append(this.zipFilePath);
        sb.append("', targetPath='");
        sb.append(this.targetPath);
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    public UnzipEntity$Request(String zipFilePath, String targetPath) {
        Intrinsics.checkNotNullParameter(zipFilePath, "zipFilePath");
        Intrinsics.checkNotNullParameter(targetPath, "targetPath");
        this.zipFilePath = zipFilePath;
        this.targetPath = targetPath;
    }
}
