package com.ss.android.ugc.aweme.im.sdk.chat.setting;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Serializable;

/* loaded from: classes6.dex */
public final class AITemplateJumpConfig implements Serializable {

    @SerializedName(Constants.APP_ID)
    public String appId;

    @SerializedName("redirect_schema")
    public String redirectSchema;

    public final String getAppId() {
        return this.appId;
    }

    public final String getRedirectSchema() {
        return this.redirectSchema;
    }

    public final void setAppId(String str) {
        this.appId = str;
    }

    public final void setRedirectSchema(String str) {
        this.redirectSchema = str;
    }
}
