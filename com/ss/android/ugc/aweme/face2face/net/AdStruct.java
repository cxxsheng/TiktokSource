package com.ss.android.ugc.aweme.face2face.net;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes40.dex */
public class AdStruct implements Serializable {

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
    public List<UrlModel> picUrlList;

    public String getAdDesc() {
        return this.adDesc;
    }

    public String getAdName() {
        return this.adName;
    }

    public String getBackgroundColor() {
        return this.backgroundColor;
    }

    public int getCouponStatus() {
        return this.couponStatus;
    }

    public String getCouponText() {
        return this.couponText;
    }

    public String getEmojiSwitch() {
        return this.emojiSwitch;
    }

    public String getEmojiUrl() {
        return this.emojiUrl;
    }

    public long getId() {
        return this.id;
    }

    public String getJumpUrl() {
        return this.jumpUrl;
    }

    public List<UrlModel> getPicUrlList() {
        return this.picUrlList;
    }

    public boolean isHighLevel() {
        return this.isHighLevel;
    }

    public void setAdDesc(String str) {
        this.adDesc = str;
    }

    public AdStruct setAdName(String str) {
        this.adName = str;
        return this;
    }

    public void setBackgroundColor(String str) {
        this.backgroundColor = str;
    }

    public void setCouponStatus(int i) {
        this.couponStatus = i;
    }

    public void setCouponText(String str) {
        this.couponText = str;
    }

    public void setEmojiSwitch(String str) {
        this.emojiSwitch = str;
    }

    public void setEmojiUrl(String str) {
        this.emojiUrl = str;
    }

    public AdStruct setHighLevel(boolean z) {
        this.isHighLevel = z;
        return this;
    }

    public AdStruct setId(long j) {
        this.id = j;
        return this;
    }

    public AdStruct setJumpUrl(String str) {
        this.jumpUrl = str;
        return this;
    }

    public AdStruct setPicUrlList(List<UrlModel> list) {
        this.picUrlList = list;
        return this;
    }
}
