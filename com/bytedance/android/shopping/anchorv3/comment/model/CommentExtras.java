package com.bytedance.android.shopping.anchorv3.comment.model;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class CommentExtras implements Serializable {
    public final String commentMonitorName;
    public final String commentScene;

    public final CommentExtras copy(String str, String str2) {
        return new CommentExtras(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommentExtras)) {
            return false;
        }
        CommentExtras commentExtras = (CommentExtras) obj;
        return Intrinsics.areEqual(this.commentMonitorName, commentExtras.commentMonitorName) && Intrinsics.areEqual(this.commentScene, commentExtras.commentScene);
    }

    public int hashCode() {
        String str = this.commentMonitorName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.commentScene;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentExtras(commentMonitorName=");
        sb.append(this.commentMonitorName);
        sb.append(", commentScene=");
        sb.append(this.commentScene);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCommentMonitorName() {
        return this.commentMonitorName;
    }

    public final String getCommentScene() {
        return this.commentScene;
    }

    public CommentExtras() {
        this(null, null);
    }

    public CommentExtras(String str, String str2) {
        this.commentMonitorName = str;
        this.commentScene = str2;
    }
}
