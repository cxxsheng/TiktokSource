package com.ss.android.ugc.aweme.comment.services;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class AwemeCommentCount {
    public final String LIZ;
    public final long LIZIZ;
    public final CommentRoot<?> LIZJ;
    public int LIZLLL;
    public int LJ;
    public String LJFF = "";

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AwemeCommentCount)) {
            return false;
        }
        AwemeCommentCount awemeCommentCount = (AwemeCommentCount) obj;
        return Intrinsics.areEqual(this.LIZ, awemeCommentCount.LIZ) && this.LIZIZ == awemeCommentCount.LIZIZ && Intrinsics.areEqual(this.LIZJ, awemeCommentCount.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.LIZIZ;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        CommentRoot<?> commentRoot = this.LIZJ;
        return i + (commentRoot != null ? commentRoot.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AwemeCommentCount(aid=");
        sb.append(this.LIZ);
        sb.append(", commentCount=");
        sb.append(this.LIZIZ);
        sb.append(", commentRoot=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final CommentRoot<?> getCommentRoot() {
        return this.LIZJ;
    }

    public AwemeCommentCount(String str, long j, CommentRoot<?> commentRoot) {
        this.LIZ = str;
        this.LIZIZ = j;
        this.LIZJ = commentRoot;
    }
}
