package com.ss.android.ugc.aweme.im.service.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes31.dex */
public final class Extra implements Serializable {

    @SerializedName("follow_days")
    public String followDays;

    @SerializedName("follow_type")
    public String followType;

    @SerializedName("join_status")
    public Integer joinStatus;

    @SerializedName("sec_shop_id")
    public String secShopId;

    @SerializedName("subscribe_level")
    public Integer subscribeLevel;

    public final String getFollowDays() {
        return this.followDays;
    }

    public final String getFollowType() {
        return this.followType;
    }

    public final Integer getJoinStatus() {
        return this.joinStatus;
    }

    public final String getSecShopId() {
        return this.secShopId;
    }

    public final Integer getSubscribeLevel() {
        return this.subscribeLevel;
    }

    public final void setFollowDays(String str) {
        this.followDays = str;
    }

    public final void setFollowType(String str) {
        this.followType = str;
    }

    public final void setJoinStatus(Integer num) {
        this.joinStatus = num;
    }

    public final void setSecShopId(String str) {
        this.secShopId = str;
    }

    public final void setSubscribeLevel(Integer num) {
        this.subscribeLevel = num;
    }
}
