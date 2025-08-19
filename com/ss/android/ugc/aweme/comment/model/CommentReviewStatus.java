package com.ss.android.ugc.aweme.comment.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes.dex */
public final class CommentReviewStatus {

    @SerializedName("is_comment_accelerating")
    public boolean accelerating;

    @SerializedName("can_accelerate_review")
    public boolean canAccelerate;

    @SerializedName("safe_count_enable")
    public boolean isSafeCount;

    @SerializedName("is_comment_accelerate_open")
    public boolean openAccelerate;

    @SerializedName("review_text")
    public String reviewText = "";

    @SerializedName("accelerate_text")
    public String accelerateText = "";
}
