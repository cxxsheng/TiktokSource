package com.ss.android.ugc.aweme.profile.panda;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes45.dex */
public final class AnnouncementSubscribeResponse {

    @SerializedName("code")
    public Integer code = 0;

    @SerializedName("message")
    public String message;

    public final Integer getCode() {
        return this.code;
    }

    public final String getMessage() {
        return this.message;
    }

    public final void setCode(Integer num) {
        this.code = num;
    }

    public final void setMessage(String str) {
        this.message = str;
    }
}
