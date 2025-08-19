package com.bytedance.locallife.aweme.groupon.container.impl.model;

import X.C973750bL0;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Extra;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes17.dex */
public final class NearbyC2HomepageDitoResponse {

    @SerializedName("dito_data")
    public final C973750bL0 ditoPage;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final Extra logExtra;

    @SerializedName("log_pb")
    public final LogPbBean logPb;

    @SerializedName("status_code")
    public final int statusCode;

    @SerializedName("error_code")
    public final int errorCode = -1;

    @SerializedName("error_msg")
    public final String errorMsg = "";

    @SerializedName("status_msg")
    public final String statusMsg = "";

    public final C973750bL0 getDitoPage() {
        return this.ditoPage;
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public final Extra getLogExtra() {
        return this.logExtra;
    }

    public final LogPbBean getLogPb() {
        return this.logPb;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }
}
