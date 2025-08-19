package com.ss.android.ugc.aweme.im.face2face.group.api;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes40.dex */
public final class AdStruct implements Serializable {

    @SerializedName("ad_desc")
    public String adDesc;

    @SerializedName("ad_name")
    public String adName;

    @SerializedName("background_color")
    public String backgroundColor;

    @SerializedName("coupon_status")
    public int couponStatus;

    @SerializedName("coupon_txt")
    public String couponText;

    @SerializedName("emoji_switch")
    public String emojiSwitch;

    @SerializedName("emoji_url")
    public String emojiUrl;

    @SerializedName("ad_id")
    public long id;

    @SerializedName("is_high_level")
    public boolean isHighLevel;

    @SerializedName("jump_url")
    public String jumpUrl;

    @SerializedName("pic_url")
    public List<? extends UrlModel> picUrlList;

    public final String getAdDesc() {
        return this.adDesc;
    }

    public final String getAdName() {
        return this.adName;
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final int getCouponStatus() {
        return this.couponStatus;
    }

    public final String getCouponText() {
        return this.couponText;
    }

    public final String getEmojiSwitch() {
        return this.emojiSwitch;
    }

    public final String getEmojiUrl() {
        return this.emojiUrl;
    }

    public final long getId() {
        return this.id;
    }

    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    public final List<UrlModel> getPicUrlList() {
        return this.picUrlList;
    }

    public final boolean isHighLevel() {
        return this.isHighLevel;
    }

    public final void setAdDesc(String str) {
        this.adDesc = str;
    }

    public final AdStruct setAdName(String str) {
        this.adName = str;
        return this;
    }

    public final void setBackgroundColor(String str) {
        this.backgroundColor = str;
    }

    public final void setCouponStatus(int i) {
        this.couponStatus = i;
    }

    public final void setCouponText(String str) {
        this.couponText = str;
    }

    public final void setEmojiSwitch(String str) {
        this.emojiSwitch = str;
    }

    public final void setEmojiUrl(String str) {
        this.emojiUrl = str;
    }

    public final AdStruct setHighLevel(boolean z) {
        this.isHighLevel = z;
        return this;
    }

    public final AdStruct setId(long j) {
        this.id = j;
        return this;
    }

    public final AdStruct setJumpUrl(String str) {
        this.jumpUrl = str;
        return this;
    }

    public final AdStruct setPicUrlList(List<? extends UrlModel> list) {
        this.picUrlList = list;
        return this;
    }
}
