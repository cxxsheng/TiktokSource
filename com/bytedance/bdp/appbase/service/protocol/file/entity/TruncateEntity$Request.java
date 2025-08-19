package com.bytedance.bdp.appbase.service.protocol.file.entity;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class TruncateEntity$Request {
    public final String filePath;
    public final long length;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TruncateEntity$Request)) {
            return false;
        }
        TruncateEntity$Request truncateEntity$Request = (TruncateEntity$Request) obj;
        return Intrinsics.areEqual(this.filePath, truncateEntity$Request.filePath) && this.length == truncateEntity$Request.length;
    }

    public final int hashCode() {
        int iHashCode = this.filePath.hashCode() * 31;
        long j = this.length;
        return iHashCode + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Request(filePath='");
        sb.append(this.filePath);
        sb.append("', length='");
        sb.append(this.length);
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    public TruncateEntity$Request(String filePath, long j) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        this.filePath = filePath;
        this.length = j;
    }
}
