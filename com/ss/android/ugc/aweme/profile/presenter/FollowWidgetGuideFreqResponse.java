package com.ss.android.ugc.aweme.profile.presenter;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.io.Serializable;

/* loaded from: classes19.dex */
public final class FollowWidgetGuideFreqResponse implements Serializable {

    @SerializedName("can_show")
    public final Boolean canShow;

    @SerializedName(MiPushCommandMessage.KEY_REASON)
    public final String reason;

    @SerializedName("status_code")
    public final int statusCode;

    @SerializedName("status_msg")
    public final String statusMsg;

    public final Boolean getCanShow() {
        return this.canShow;
    }

    public final String getReason() {
        return this.reason;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }
}
