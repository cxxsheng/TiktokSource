package com.bytedance.bdp.appbase.service.protocol.file.entity;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class GetFileInfoEntity$FileInfo {
    public final long createTime;
    public final String digest;
    public final String path;
    public final long size;

    public final String component1() {
        return this.path;
    }

    public final long component2() {
        return this.createTime;
    }

    public final long component3() {
        return this.size;
    }

    public final String component4() {
        return this.digest;
    }

    public final GetFileInfoEntity$FileInfo copy(String path, long j, long j2, String str) {
        Intrinsics.checkNotNullParameter(path, "path");
        return new GetFileInfoEntity$FileInfo(path, j, j2, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetFileInfoEntity$FileInfo)) {
            return false;
        }
        GetFileInfoEntity$FileInfo getFileInfoEntity$FileInfo = (GetFileInfoEntity$FileInfo) obj;
        return Intrinsics.areEqual(this.path, getFileInfoEntity$FileInfo.path) && this.createTime == getFileInfoEntity$FileInfo.createTime && this.size == getFileInfoEntity$FileInfo.size && Intrinsics.areEqual(this.digest, getFileInfoEntity$FileInfo.digest);
    }

    public int hashCode() {
        int iHashCode = this.path.hashCode() * 31;
        long j = this.createTime;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.size;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        String str = this.digest;
        return i2 + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FileInfo(path='");
        sb.append(this.path);
        sb.append("', createTime=");
        sb.append(this.createTime);
        sb.append(", size=");
        sb.append(this.size);
        sb.append(", digest=");
        sb.append(this.digest);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public GetFileInfoEntity$FileInfo(String path, long j, long j2, String str) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.path = path;
        this.createTime = j;
        this.size = j2;
        this.digest = str;
    }
}
