package com.dragon.reader.lib.datalevel.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class BookResult extends Result {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BookResult)) {
            return false;
        }
        BookResult bookResult = (BookResult) obj;
        return Intrinsics.areEqual(this.LIZ, bookResult.LIZ) && Intrinsics.areEqual(this.LIZIZ, bookResult.LIZIZ) && Intrinsics.areEqual(this.LIZJ, bookResult.LIZJ) && Intrinsics.areEqual(this.LIZLLL, bookResult.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.LIZLLL;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BookResult(bookId='");
        sb.append(this.LIZ);
        sb.append("', bookName='");
        sb.append(this.LIZIZ);
        sb.append("', bookCoverUrl='");
        sb.append(this.LIZJ);
        sb.append("', authorName='");
        sb.append(this.LIZLLL);
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    public BookResult(String str, String str2, String str3, String str4) {
        super(true);
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
    }
}
