package com.bytedance.bdp.appbase.service.protocol.file.entity;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class ReadFileEntity$Request {
    public final String encoding;
    public final String filePath;
    public final Integer length;
    public final int position;

    public final String component1() {
        return this.filePath;
    }

    public final String component2() {
        return this.encoding;
    }

    public final int component3() {
        return this.position;
    }

    public final Integer component4() {
        return this.length;
    }

    public final ReadFileEntity$Request copy(String filePath, String str, int i, Integer num) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        return new ReadFileEntity$Request(filePath, str, i, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReadFileEntity$Request)) {
            return false;
        }
        ReadFileEntity$Request readFileEntity$Request = (ReadFileEntity$Request) obj;
        return Intrinsics.areEqual(this.filePath, readFileEntity$Request.filePath) && Intrinsics.areEqual(this.encoding, readFileEntity$Request.encoding) && this.position == readFileEntity$Request.position && Intrinsics.areEqual(this.length, readFileEntity$Request.length);
    }

    public int hashCode() {
        int iHashCode = this.filePath.hashCode() * 31;
        String str = this.encoding;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.position) * 31;
        Integer num = this.length;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Request(filePath='");
        sb.append(this.filePath);
        sb.append("', encoding='");
        sb.append(this.encoding);
        sb.append("', position='");
        sb.append(this.position);
        sb.append("', length='");
        sb.append(this.length);
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ReadFileEntity$Request(String filePath, String encoding) {
        this(filePath, encoding, 0, null);
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(encoding, "encoding");
    }

    public ReadFileEntity$Request(String filePath, String str, int i, Integer num) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        this.filePath = filePath;
        this.encoding = str;
        this.position = i;
        this.length = num;
    }
}
