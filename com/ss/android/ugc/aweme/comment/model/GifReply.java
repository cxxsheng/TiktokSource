package com.ss.android.ugc.aweme.comment.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.shop.Author;
import java.io.Serializable;

/* loaded from: classes29.dex */
public final class GifReply implements Serializable {

    @SerializedName("animate_type")
    public String animateType;

    @SerializedName("animate_url")
    public UrlModel animateUrl;

    @SerializedName("author")
    public Author author;

    @SerializedName("display_name")
    public String displayName;

    @SerializedName("height")
    public int height;

    @SerializedName("id")
    public Long id;

    @SerializedName("static_type")
    public String staticType;

    @SerializedName("static_url")
    public UrlModel staticUrl;

    @SerializedName("sticker_type")
    public Integer stickerType;

    @SerializedName("thumbnail")
    public UrlModel thumbnail;

    @SerializedName("width")
    public int width;

    public final String getAnimateType() {
        return this.animateType;
    }

    public final UrlModel getAnimateUrl() {
        return this.animateUrl;
    }

    public final Author getAuthor() {
        return this.author;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final int getHeight() {
        return this.height;
    }

    public final Long getId() {
        return this.id;
    }

    public final String getStaticType() {
        return this.staticType;
    }

    public final UrlModel getStaticUrl() {
        return this.staticUrl;
    }

    public final Integer getStickerType() {
        return this.stickerType;
    }

    public final UrlModel getThumbnail() {
        return this.thumbnail;
    }

    public final int getWidth() {
        return this.width;
    }

    public final void setAnimateType(String str) {
        this.animateType = str;
    }

    public final void setAnimateUrl(UrlModel urlModel) {
        this.animateUrl = urlModel;
    }

    public final void setAuthor(Author author) {
        this.author = author;
    }

    public final void setDisplayName(String str) {
        this.displayName = str;
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setId(Long l) {
        this.id = l;
    }

    public final void setStaticType(String str) {
        this.staticType = str;
    }

    public final void setStaticUrl(UrlModel urlModel) {
        this.staticUrl = urlModel;
    }

    public final void setStickerType(Integer num) {
        this.stickerType = num;
    }

    public final void setThumbnail(UrlModel urlModel) {
        this.thumbnail = urlModel;
    }

    public final void setWidth(int i) {
        this.width = i;
    }
}
