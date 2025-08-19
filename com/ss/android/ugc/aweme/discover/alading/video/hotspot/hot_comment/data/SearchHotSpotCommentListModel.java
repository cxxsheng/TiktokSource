package com.ss.android.ugc.aweme.discover.alading.video.hotspot.hot_comment.data;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.comment.model.Comment;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes2.dex */
public final class SearchHotSpotCommentListModel extends BaseResponse implements Serializable {

    @SerializedName("comment_list")
    public List<? extends Comment> commentList;

    @SerializedName("has_more")
    public Boolean hasMore = Boolean.FALSE;

    public final List<Comment> getCommentList() {
        return this.commentList;
    }

    public final Boolean getHasMore() {
        return this.hasMore;
    }

    public final void setCommentList(List<? extends Comment> list) {
        this.commentList = list;
    }

    public final void setHasMore(Boolean bool) {
        this.hasMore = bool;
    }
}
