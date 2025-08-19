package com.ss.android.ugc.aweme.comment.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentVideoAbstractStruct implements ICommentItem, Serializable {
    public transient CommentRoot<?> a;
    public String id;
    public int viewType;

    public final CommentVideoAbstractStruct copy(CommentRoot<?> commentRoot) {
        return new CommentVideoAbstractStruct(commentRoot);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof CommentVideoAbstractStruct) && Intrinsics.areEqual(this.a, ((CommentVideoAbstractStruct) obj).a);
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
        sb.append("CommentVideoAbstractStruct(group=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final CommentRoot<?> getGroup() {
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

    public CommentVideoAbstractStruct() {
        this(null);
    }

    public final void setGroup(CommentRoot<?> commentRoot) {
        this.a = commentRoot;
    }

    public void setViewType(int i) {
        this.viewType = i;
    }

    public void setId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.id = str;
    }

    public CommentVideoAbstractStruct(CommentRoot<?> commentRoot) {
        this.a = commentRoot;
        this.id = "";
        this.viewType = 400;
    }
}
