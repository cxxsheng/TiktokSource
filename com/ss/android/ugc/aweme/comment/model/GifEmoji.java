package com.ss.android.ugc.aweme.comment.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.io.Serializable;

/* loaded from: classes44.dex */
public class GifEmoji implements Serializable {

    @SerializedName("animate_type")
    public String animateType;

    @SerializedName("id")
    public String id;

    @SerializedName("image_id")
    public Long imageId;
    public LogPbBean logPb;

    @SerializedName("origin")
    public UrlModel origin;

    @SerializedName("stcker_type")
    public int stickerType;

    @SerializedName("thumbnail")
    public UrlModel thumbnail;

    public String getAnimateType() {
        return this.animateType;
    }

    public String getId() {
        return this.id;
    }

    public Long getImageId() {
        return this.imageId;
    }

    public LogPbBean getLogPb() {
        return this.logPb;
    }

    public UrlModel getOrigin() {
        return this.origin;
    }

    public int getStickerType() {
        return this.stickerType;
    }

    public UrlModel getThumbnail() {
        return this.thumbnail;
    }

    public void setAnimateType(String str) {
        this.animateType = str;
    }

    public void setId(String str) {
        this.id = str;
    }

    public void setImageId(Long l) {
        this.imageId = l;
    }

    public void setLogPb(LogPbBean logPbBean) {
        this.logPb = logPbBean;
    }

    public void setOrigin(UrlModel urlModel) {
        this.origin = urlModel;
    }

    public void setStickerType(int i) {
        this.stickerType = i;
    }

    public void setThumbnail(UrlModel urlModel) {
        this.thumbnail = urlModel;
    }
}
