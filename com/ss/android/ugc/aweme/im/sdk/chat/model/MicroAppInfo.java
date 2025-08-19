package com.ss.android.ugc.aweme.im.sdk.chat.model;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Serializable;

/* loaded from: classes6.dex */
public final class MicroAppInfo implements Serializable {

    @SerializedName(Constants.APP_ID)
    public String appId;

    @SerializedName("schema")
    public String schema;

    public final String getAppId() {
        return this.appId;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final void setAppId(String str) {
        this.appId = str;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }
}
