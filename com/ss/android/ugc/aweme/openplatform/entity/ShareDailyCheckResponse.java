package com.ss.android.ugc.aweme.openplatform.entity;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes5.dex */
public final class ShareDailyCheckResponse {

    @SerializedName("app_id_is_visible")
    public final boolean appIdVisible;

    @SerializedName("status_code")
    public final int statusCode = -1;

    @SerializedName("status_msg")
    public final String statusMsg;

    @SerializedName("url_can_share")
    public final boolean urlCanShare;

    public final boolean getAppIdVisible() {
        return this.appIdVisible;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public final boolean getUrlCanShare() {
        return this.urlCanShare;
    }
}
