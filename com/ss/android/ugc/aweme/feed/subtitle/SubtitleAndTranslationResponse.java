package com.ss.android.ugc.aweme.feed.subtitle;

import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.ClaInfo;

/* loaded from: classes28.dex */
public final class SubtitleAndTranslationResponse {

    @SerializedName("cla_info")
    public final ClaInfo claInfo;

    @SerializedName("status_code")
    public final int statusCode;

    @SerializedName("status_msg")
    public final String statusMsg;

    public final ClaInfo getClaInfo() {
        return this.claInfo;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }
}
