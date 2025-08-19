package com.ss.android.ugc.aweme.comment.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentTitleStruct implements ICommentItem, Serializable {
    public transient CommentRoot<?> a;
    public String id;
    public int viewType;

    public final CommentTitleStruct copy(CommentRoot<?> commentRoot) {
        return new CommentTitleStruct(commentRoot);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof CommentTitleStruct) && Intrinsics.areEqual(this.a, ((CommentTitleStruct) obj).a);
    }

    public int hashCode() {
        CommentRoot<?> commentRoot = this.a;
        if (commentRoot == null) {
            return 0;
        }
        return commentRoot.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentTitleStruct(commentRoot=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final CommentRoot<?> getCommentRoot() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.comment.api.ICommentItem
    public String getId() {
        return this.id;
    }

    @Override // com.ss.android.ugc.aweme.comment.api.ICommentItem
    public int getViewType() {
        return this.viewType;
    }

    public CommentTitleStruct() {
        this(null);
    }

    public final void setCommentRoot(CommentRoot<?> commentRoot) {
        this.a = commentRoot;
    }

    public void setViewType(int i) {
        this.viewType = i;
    }

    public void setId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.id = str;
    }

    public CommentTitleStruct(CommentRoot<?> commentRoot) {
        this.a = commentRoot;
        this.viewType = 223;
        this.id = "";
    }
}
