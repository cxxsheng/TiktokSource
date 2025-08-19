package com.ss.android.ugc.aweme.openplatform.entity;

import X.C809720Vip;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes13.dex */
public final class SwitchUserInfo {
    public static final C809720Vip Companion = new C809720Vip();

    @SerializedName("avatar")
    public String avatar;

    @SerializedName("mobile")
    public final String bindPhone;

    @SerializedName("isHotsoonAcc")
    public Boolean isHotsoonAcc;

    @SerializedName("name")
    public final String name;

    @SerializedName("sec_user_id")
    public final String secUserId;

    @SerializedName("user_id")
    public String userId;

    public final String getAvatar() {
        return this.avatar;
    }

    public final String getBindPhone() {
        return this.bindPhone;
    }

    public final String getName() {
        return this.name;
    }

    public final String getSecUserId() {
        return this.secUserId;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final Boolean isHotsoonAcc() {
        return this.isHotsoonAcc;
    }

    public SwitchUserInfo() {
        this(null, null, null, null, null, null);
    }

    public final void setAvatar(String str) {
        this.avatar = str;
    }

    public final void setHotsoonAcc(Boolean bool) {
        this.isHotsoonAcc = bool;
    }

    public final void setUserId(String str) {
        this.userId = str;
    }

    public SwitchUserInfo(String str, String str2, String str3, String str4, String str5, Boolean bool) {
        this.userId = str;
        this.secUserId = str2;
        this.name = str3;
        this.bindPhone = str4;
        this.avatar = str5;
        this.isHotsoonAcc = bool;
    }
}
