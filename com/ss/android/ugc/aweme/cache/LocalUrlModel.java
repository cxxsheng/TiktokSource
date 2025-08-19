package com.ss.android.ugc.aweme.cache;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class LocalUrlModel {
    public final long createTime;
    public final long fileSize;
    public final String id;
    public final String path;

    public final LocalUrlModel copy(String str, String str2, long j, long j2) {
        return new LocalUrlModel(str, str2, j, j2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocalUrlModel)) {
            return false;
        }
        LocalUrlModel localUrlModel = (LocalUrlModel) obj;
        return Intrinsics.areEqual(this.id, localUrlModel.id) && Intrinsics.areEqual(this.path, localUrlModel.path) && this.fileSize == localUrlModel.fileSize && this.createTime == localUrlModel.createTime;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.path;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        long j = this.fileSize;
        int i = (iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.createTime;
        return i + ((int) (j2 ^ (j2 >>> 32)));
    }

    public final long getCreateTime() {
        return this.createTime;
    }

    public final long getFileSize() {
        return this.fileSize;
    }

    public final String getId() {
        return this.id;
    }

    public final String getPath() {
        return this.path;
    }

    public LocalUrlModel() {
        this(null, null, 0L, System.currentTimeMillis());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LocalUrlModel(id=");
        sb.append(this.id);
        sb.append(", path=");
        sb.append(this.path);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public LocalUrlModel(String str, String str2, long j, long j2) {
        this.id = str;
        this.path = str2;
        this.fileSize = j;
        this.createTime = j2;
    }
}
