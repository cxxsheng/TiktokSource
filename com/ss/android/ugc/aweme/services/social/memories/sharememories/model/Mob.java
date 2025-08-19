package com.ss.android.ugc.aweme.services.social.memories.sharememories.model;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes5.dex */
public final class Mob implements Serializable {

    @SerializedName("activity_mob_json")
    public String activityMobJson;

    @SerializedName("activity_title")
    public String activityTitle;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String mobTitle;

    @SerializedName("enter_method")
    public String enterMethod = "";

    @SerializedName("enter_from")
    public String enterFrom = "";

    @SerializedName("shoot_enter_from")
    public String shootEnterFrom = "";

    @SerializedName("shoot_way")
    public String shootWay = "";

    public final String getActivityMobJson() {
        return this.activityMobJson;
    }

    public final String getActivityTitle() {
        return this.activityTitle;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final String getMobTitle() {
        return this.mobTitle;
    }

    public final String getShootEnterFrom() {
        return this.shootEnterFrom;
    }

    public final String getShootWay() {
        return this.shootWay;
    }

    public final void setActivityMobJson(String str) {
        this.activityMobJson = str;
    }

    public final void setActivityTitle(String str) {
        this.activityTitle = str;
    }

    public final void setEnterFrom(String str) {
        this.enterFrom = str;
    }

    public final void setEnterMethod(String str) {
        this.enterMethod = str;
    }

    public final void setMobTitle(String str) {
        this.mobTitle = str;
    }

    public final void setShootEnterFrom(String str) {
        this.shootEnterFrom = str;
    }

    public final void setShootWay(String str) {
        this.shootWay = str;
    }
}
