package com.ss.android.ugc.aweme.commerce.sdk.assistant.net.sug;

import X.C04YB;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

/* loaded from: classes47.dex */
public final class TipSugResponse {

    @SerializedName("status_code")
    public final int statusCode;

    @SerializedName("status_msg")
    public final String statusMsg;

    @SerializedName("sug_list")
    public final List<TipSug> sugList;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("welcome_info")
    public final List<C04YB> welcomeInfo;

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public final List<TipSug> getSugList() {
        return this.sugList;
    }

    public final String getTitle() {
        return this.title;
    }

    public final List<C04YB> getWelcomeInfo() {
        return this.welcomeInfo;
    }
}
