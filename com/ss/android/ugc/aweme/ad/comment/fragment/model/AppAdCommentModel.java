package com.ss.android.ugc.aweme.ad.comment.fragment.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes18.dex */
public final class AppAdCommentModel implements Serializable {

    @SerializedName("creative_ad_info")
    public AdInfo adInfo;

    @SerializedName("code")
    public long code;

    @SerializedName("feedback_list")
    public List<FeedBackModel> feedBackList;

    @SerializedName("has_more")
    public boolean hasMore;

    @SerializedName("message")
    public String message;

    @SerializedName("tag_list")
    public List<Tag> tagList;

    @SerializedName("tip")
    public String tip;

    @SerializedName("total")
    public long total;

    public final AdInfo getAdInfo() {
        return this.adInfo;
    }

    public final long getCode() {
        return this.code;
    }

    public final List<FeedBackModel> getFeedBackList() {
        return this.feedBackList;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final String getMessage() {
        return this.message;
    }

    public final List<Tag> getTagList() {
        return this.tagList;
    }

    public final String getTip() {
        return this.tip;
    }

    public final long getTotal() {
        return this.total;
    }

    public final void setAdInfo(AdInfo adInfo) {
        this.adInfo = adInfo;
    }

    public final void setCode(long j) {
        this.code = j;
    }

    public final void setFeedBackList(List<FeedBackModel> list) {
        this.feedBackList = list;
    }

    public final void setHasMore(boolean z) {
        this.hasMore = z;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setTagList(List<Tag> list) {
        this.tagList = list;
    }

    public final void setTip(String str) {
        this.tip = str;
    }

    public final void setTotal(long j) {
        this.total = j;
    }
}
