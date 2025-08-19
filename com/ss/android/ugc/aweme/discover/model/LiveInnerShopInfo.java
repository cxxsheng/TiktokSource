package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class LiveInnerShopInfo implements Serializable {

    @SerializedName("avatar_url")
    public String avatarUrl;

    @SerializedName("flagship_tag")
    public TagInfo flagshipTag;

    @SerializedName("is_flagship")
    public Boolean isFlagship;

    @SerializedName("jump_schema")
    public String jumpSchema;

    @SerializedName("score")
    public String score;

    @SerializedName("score_tag")
    public TagInfo scoreTag;

    @SerializedName("shop_id")
    public String shopId;

    @SerializedName("shop_name")
    public String shopName;

    @SerializedName("xzg_tag")
    public TagInfo xzgTag;

    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    public final TagInfo getFlagshipTag() {
        return this.flagshipTag;
    }

    public final String getJumpSchema() {
        return this.jumpSchema;
    }

    public final String getScore() {
        return this.score;
    }

    public final TagInfo getScoreTag() {
        return this.scoreTag;
    }

    public final String getShopId() {
        return this.shopId;
    }

    public final String getShopName() {
        return this.shopName;
    }

    public final TagInfo getXzgTag() {
        return this.xzgTag;
    }

    public final Boolean isFlagship() {
        return this.isFlagship;
    }

    public final void setAvatarUrl(String str) {
        this.avatarUrl = str;
    }

    public final void setFlagship(Boolean bool) {
        this.isFlagship = bool;
    }

    public final void setFlagshipTag(TagInfo tagInfo) {
        this.flagshipTag = tagInfo;
    }

    public final void setJumpSchema(String str) {
        this.jumpSchema = str;
    }

    public final void setScore(String str) {
        this.score = str;
    }

    public final void setScoreTag(TagInfo tagInfo) {
        this.scoreTag = tagInfo;
    }

    public final void setShopId(String str) {
        this.shopId = str;
    }

    public final void setShopName(String str) {
        this.shopName = str;
    }

    public final void setXzgTag(TagInfo tagInfo) {
        this.xzgTag = tagInfo;
    }
}
