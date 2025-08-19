package com.ss.android.ugc.aweme.comment.param;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentDeleteData {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommentDeleteData)) {
            return false;
        }
        CommentDeleteData commentDeleteData = (CommentDeleteData) obj;
        return Intrinsics.areEqual(this.LIZ, commentDeleteData.LIZ) && Intrinsics.areEqual(this.LIZIZ, commentDeleteData.LIZIZ) && Intrinsics.areEqual(this.LIZJ, commentDeleteData.LIZJ) && Intrinsics.areEqual(this.LIZLLL, commentDeleteData.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentDeleteData(cmtDeleteNotSelfCid=");
        sb.append(this.LIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZIZ);
        sb.append(", enterMethod=");
        sb.append(this.LIZJ);
        sb.append(", groupId=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public CommentDeleteData() {
        this(null, null, null, null);
    }

    public CommentDeleteData(String str, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
    }
}
