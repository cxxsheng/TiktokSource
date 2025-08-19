package com.ss.android.ugc.aweme.commerce.sdk.commentlist.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import java.io.Serializable;

/* loaded from: classes18.dex */
public final class ProductCommentParams implements Serializable {

    @SerializedName("anchor_comment_extra")
    public String anchorCommentExtra;
    public String authorId;
    public String awemeId;
    public long commentCount;
    public String enterFrom;
    public String productId;
    public VideoCommentPageParam videoCommentPageParam;

    public final String getAnchorCommentExtra() {
        return this.anchorCommentExtra;
    }

    public final String getAuthorId() {
        return this.authorId;
    }

    public final String getAwemeId() {
        return this.awemeId;
    }

    public final long getCommentCount() {
        return this.commentCount;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final VideoCommentPageParam getVideoCommentPageParam() {
        return this.videoCommentPageParam;
    }

    public ProductCommentParams() {
        this("", "", "", 0L, "", "", null);
    }

    public final void setAnchorCommentExtra(String str) {
        this.anchorCommentExtra = str;
    }

    public final void setAuthorId(String str) {
        this.authorId = str;
    }

    public final void setAwemeId(String str) {
        this.awemeId = str;
    }

    public final void setCommentCount(long j) {
        this.commentCount = j;
    }

    public final void setEnterFrom(String str) {
        this.enterFrom = str;
    }

    public final void setProductId(String str) {
        this.productId = str;
    }

    public final void setVideoCommentPageParam(VideoCommentPageParam videoCommentPageParam) {
        this.videoCommentPageParam = videoCommentPageParam;
    }

    public ProductCommentParams(String str, String str2, String str3, long j, String str4, String str5, VideoCommentPageParam videoCommentPageParam) {
        this.awemeId = str;
        this.authorId = str2;
        this.productId = str3;
        this.commentCount = j;
        this.enterFrom = str4;
        this.anchorCommentExtra = str5;
        this.videoCommentPageParam = videoCommentPageParam;
    }
}
