package com.ss.android.ugc.aweme.im.service.model.mango;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.HashMap;

/* loaded from: classes31.dex */
public final class MangoShareOutInfo implements Serializable {

    @SerializedName("activity_id")
    public String activityId;

    @SerializedName("activity_type")
    public String activityType;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public HashMap<String, String> ext;

    @SerializedName("schema")
    public String schema;

    public final String getActivityId() {
        return this.activityId;
    }

    public final String getActivityType() {
        return this.activityType;
    }

    public final HashMap<String, String> getExt() {
        return this.ext;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final void setActivityId(String str) {
        this.activityId = str;
    }

    public final void setActivityType(String str) {
        this.activityType = str;
    }

    public final void setExt(HashMap<String, String> map) {
        this.ext = map;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }
}
