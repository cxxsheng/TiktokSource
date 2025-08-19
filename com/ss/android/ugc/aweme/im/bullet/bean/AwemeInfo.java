package com.ss.android.ugc.aweme.im.bullet.bean;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes29.dex */
public final class AwemeInfo implements Serializable {

    @SerializedName("author_nickname")
    public String authorNickname;

    @SerializedName("author_uid")
    public String authorUid;

    @SerializedName("cover_url")
    public UrlModel coverUrl;

    @SerializedName("item_id")
    public String itemId;

    @SerializedName("share_with_timestamp")
    public Integer shareWithTime;

    public final String getAuthorNickname() {
        return this.authorNickname;
    }

    public final String getAuthorUid() {
        return this.authorUid;
    }

    public final UrlModel getCoverUrl() {
        return this.coverUrl;
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final Integer getShareWithTime() {
        return this.shareWithTime;
    }

    public final void setAuthorNickname(String str) {
        this.authorNickname = str;
    }

    public final void setAuthorUid(String str) {
        this.authorUid = str;
    }

    public final void setCoverUrl(UrlModel urlModel) {
        this.coverUrl = urlModel;
    }

    public final void setItemId(String str) {
        this.itemId = str;
    }

    public final void setShareWithTime(Integer num) {
        this.shareWithTime = num;
    }
}
