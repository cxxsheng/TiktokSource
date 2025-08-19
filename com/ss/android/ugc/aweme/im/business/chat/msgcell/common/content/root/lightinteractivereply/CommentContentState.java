package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.lightinteractivereply;

import X.C05I4;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class CommentContentState extends C05I4 {
    public final String comment;
    public final Boolean isSender;

    public final CommentContentState copy(String str, Boolean bool) {
        return new CommentContentState(str, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommentContentState)) {
            return false;
        }
        CommentContentState commentContentState = (CommentContentState) obj;
        return Intrinsics.areEqual(this.comment, commentContentState.comment) && Intrinsics.areEqual(this.isSender, commentContentState.isSender);
    }

    public int hashCode() {
        String str = this.comment;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.isSender;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentContentState(comment=");
        sb.append(this.comment);
        sb.append(", isSender=");
        sb.append(this.isSender);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getComment() {
        return this.comment;
    }

    public final Boolean isSender() {
        return this.isSender;
    }

    public CommentContentState() {
        this(null, null);
    }

    public CommentContentState(String str, Boolean bool) {
        this.comment = str;
        this.isSender = bool;
    }
}
