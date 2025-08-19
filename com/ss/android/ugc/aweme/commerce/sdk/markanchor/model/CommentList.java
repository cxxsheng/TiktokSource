package com.ss.android.ugc.aweme.commerce.sdk.markanchor.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class CommentList implements Serializable {

    @SerializedName("comments")
    public final List<String> comments;

    @SerializedName("cursor")
    public final Long cursor;

    @SerializedName("has_more")
    public final Boolean hasMore;

    @SerializedName("total")
    public final Long total;

    public final CommentList copy(List<String> list, Long l, Long l2, Boolean bool) {
        return new CommentList(list, l, l2, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommentList)) {
            return false;
        }
        CommentList commentList = (CommentList) obj;
        return Intrinsics.areEqual(this.comments, commentList.comments) && Intrinsics.areEqual(this.total, commentList.total) && Intrinsics.areEqual(this.cursor, commentList.cursor) && Intrinsics.areEqual(this.hasMore, commentList.hasMore);
    }

    public int hashCode() {
        List<String> list = this.comments;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Long l = this.total;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.cursor;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Boolean bool = this.hasMore;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentList(comments=");
        sb.append(this.comments);
        sb.append(", total=");
        sb.append(this.total);
        sb.append(", cursor=");
        sb.append(this.cursor);
        sb.append(", hasMore=");
        sb.append(this.hasMore);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> getComments() {
        return this.comments;
    }

    public final Long getCursor() {
        return this.cursor;
    }

    public final Boolean getHasMore() {
        return this.hasMore;
    }

    public final Long getTotal() {
        return this.total;
    }

    public CommentList() {
        this(null, null, null, null);
    }

    public CommentList(List<String> list, Long l, Long l2, Boolean bool) {
        this.comments = list;
        this.total = l;
        this.cursor = l2;
        this.hasMore = bool;
    }
}
