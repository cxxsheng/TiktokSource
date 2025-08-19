package com.ss.android.ugc.aweme.poi.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes17.dex */
public class PoiComment extends BaseFlowFeed implements Serializable {

    @SerializedName("avatar")
    public UrlModel avatar;
    public String commentId;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;

    @SerializedName("cost")
    public double cost;

    @SerializedName("date")
    public String date;
    public boolean expand;
    public boolean hasDivider;

    @SerializedName("images")
    public List<UrlModel> imageList;

    @SerializedName("nickname")
    public String nickname;
    public String poiId;

    @SerializedName("rating")
    public double rating;

    @SerializedName("src")
    public String src;

    @SerializedName("url")
    public String url;

    @Override // com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed
    public int getFeedType() {
        return 65442;
    }

    @Override // com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed
    public void setFeedType(int i) {
    }

    public String getCommentId() {
        return this.commentId;
    }

    public List<UrlModel> getImages() {
        return this.imageList;
    }

    public String getPoiId() {
        return this.poiId;
    }

    public boolean hasDivider() {
        return this.hasDivider;
    }

    public void setCommentId(String str) {
        this.commentId = str;
    }

    public void setHasDivider(boolean z) {
        this.hasDivider = z;
    }

    public void setPoiId(String str) {
        this.poiId = str;
    }
}
