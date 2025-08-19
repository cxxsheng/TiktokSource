package com.ss.android.ugc.aweme.feed.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.comment.model.Comment;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class InteractiveInfo implements Serializable {

    @SerializedName("comment_cursor")
    public final Long commentCursor;

    @SerializedName("comment_has_more")
    public final Boolean commentHasMore;

    @SerializedName("comment_list")
    public final List<Comment> commentList;

    @SerializedName("digg_list")
    public final List<DiggInfo> diggList;

    public final InteractiveInfo copy(List<DiggInfo> list, List<Comment> list2, Boolean bool, Long l) {
        return new InteractiveInfo(list, list2, bool, l);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InteractiveInfo)) {
            return false;
        }
        InteractiveInfo interactiveInfo = (InteractiveInfo) obj;
        return Intrinsics.areEqual(this.diggList, interactiveInfo.diggList) && Intrinsics.areEqual(this.commentList, interactiveInfo.commentList) && Intrinsics.areEqual(this.commentHasMore, interactiveInfo.commentHasMore) && Intrinsics.areEqual(this.commentCursor, interactiveInfo.commentCursor);
    }

    public int hashCode() {
        List<DiggInfo> list = this.diggList;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<Comment> list2 = this.commentList;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        Boolean bool = this.commentHasMore;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Long l = this.commentCursor;
        return iHashCode3 + (l != null ? l.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InteractiveInfo(diggList=");
        sb.append(this.diggList);
        sb.append(", commentList=");
        sb.append(this.commentList);
        sb.append(", commentHasMore=");
        sb.append(this.commentHasMore);
        sb.append(", commentCursor=");
        sb.append(this.commentCursor);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long getCommentCursor() {
        return this.commentCursor;
    }

    public final Boolean getCommentHasMore() {
        return this.commentHasMore;
    }

    public final List<Comment> getCommentList() {
        return this.commentList;
    }

    public final List<DiggInfo> getDiggList() {
        return this.diggList;
    }

    public InteractiveInfo() {
        this(null, null, null, null);
    }

    public InteractiveInfo(List<DiggInfo> list, List<Comment> list2, Boolean bool, Long l) {
        this.diggList = list;
        this.commentList = list2;
        this.commentHasMore = bool;
        this.commentCursor = l;
    }
}
