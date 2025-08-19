package com.bytedance.bdp.appbase.service.protocol.file.entity;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class WriteFileEntity$Request {
    public boolean append;
    public final Object data;
    public final String encoding;
    public final String filePath;

    public final String component1() {
        return this.filePath;
    }

    public final Object component2() {
        return this.data;
    }

    public final String component3() {
        return this.encoding;
    }

    public final boolean component4() {
        return this.append;
    }

    public final WriteFileEntity$Request copy(String filePath, Object obj, String encoding, boolean z) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(encoding, "encoding");
        return new WriteFileEntity$Request(filePath, obj, encoding, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WriteFileEntity$Request)) {
            return false;
        }
        WriteFileEntity$Request writeFileEntity$Request = (WriteFileEntity$Request) obj;
        return Intrinsics.areEqual(this.filePath, writeFileEntity$Request.filePath) && Intrinsics.areEqual(this.data, writeFileEntity$Request.data) && Intrinsics.areEqual(this.encoding, writeFileEntity$Request.encoding) && this.append == writeFileEntity$Request.append;
    }

    public int hashCode() {
        int iHashCode = this.filePath.hashCode() * 31;
        Object obj = this.data;
        return ((((iHashCode + (obj == null ? 0 : obj.hashCode())) * 31) + this.encoding.hashCode()) * 31) + (this.append ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Request(filePath='");
        sb.append(this.filePath);
        sb.append("', data=");
        sb.append(this.data);
        sb.append(", encoding='");
        sb.append(this.encoding);
        sb.append("', append='");
        sb.append(this.append);
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    public WriteFileEntity$Request(String filePath, Object obj, String encoding, boolean z) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(encoding, "encoding");
        this.filePath = filePath;
        this.data = obj;
        this.encoding = encoding;
        this.append = z;
    }
}
