package com.bytedance.bdp.appbase.service.protocol.file.entity;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class GetFileInfoEntity$Request {
    public final String digestAlgorithm;
    public final String filePath;
    public final GetFileInfoEntity$FileType fileType;

    public final String component1() {
        return this.filePath;
    }

    public final GetFileInfoEntity$FileType component2() {
        return this.fileType;
    }

    public final String component3() {
        return this.digestAlgorithm;
    }

    public final GetFileInfoEntity$Request copy(String filePath, GetFileInfoEntity$FileType fileType, String str) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(fileType, "fileType");
        return new GetFileInfoEntity$Request(filePath, fileType, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetFileInfoEntity$Request)) {
            return false;
        }
        GetFileInfoEntity$Request getFileInfoEntity$Request = (GetFileInfoEntity$Request) obj;
        return Intrinsics.areEqual(this.filePath, getFileInfoEntity$Request.filePath) && this.fileType == getFileInfoEntity$Request.fileType && Intrinsics.areEqual(this.digestAlgorithm, getFileInfoEntity$Request.digestAlgorithm);
    }

    public int hashCode() {
        int iHashCode = ((this.filePath.hashCode() * 31) + this.fileType.hashCode()) * 31;
        String str = this.digestAlgorithm;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GetFileInfoEntity.Request(filePath='");
        sb.append(this.filePath);
        sb.append("', fileType=");
        sb.append(this.fileType);
        sb.append(", digestAlgorithm=");
        sb.append(this.digestAlgorithm);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public GetFileInfoEntity$Request(String filePath, GetFileInfoEntity$FileType fileType, String str) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(fileType, "fileType");
        this.filePath = filePath;
        this.fileType = fileType;
        this.digestAlgorithm = str;
    }
}
