package com.ss.android.ugc.aweme.services.social.closefriends;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes30.dex */
public final class MomentPublishExtra {

    @SerializedName("shoot_way")
    public String shootWay = "";

    @SerializedName("relation_tag")
    public int relationTag = -1;

    @SerializedName("enter_from")
    public String enterFrom = "";

    @SerializedName("enter_method")
    public String enterMethod = "";

    @SerializedName("shoot_enter_from")
    public String shootEnterFrom = "";

    @SerializedName("shoot_enter_method")
    public String shootEnterMethod = "";

    @SerializedName("shoot_previous_page")
    public String shootPreviousPage = "";

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final int getRelationTag() {
        return this.relationTag;
    }

    public final String getShootEnterFrom() {
        return this.shootEnterFrom;
    }

    public final String getShootEnterMethod() {
        return this.shootEnterMethod;
    }

    public final String getShootPreviousPage() {
        return this.shootPreviousPage;
    }

    public final String getShootWay() {
        return this.shootWay;
    }

    public final void setEnterFrom(String str) {
        this.enterFrom = str;
    }

    public final void setEnterMethod(String str) {
        this.enterMethod = str;
    }

    public final void setRelationTag(int i) {
        this.relationTag = i;
    }

    public final void setShootEnterFrom(String str) {
        this.shootEnterFrom = str;
    }

    public final void setShootEnterMethod(String str) {
        this.shootEnterMethod = str;
    }

    public final void setShootPreviousPage(String str) {
        this.shootPreviousPage = str;
    }

    public final void setShootWay(String str) {
        this.shootWay = str;
    }
}
