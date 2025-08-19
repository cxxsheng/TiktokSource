package com.ss.android.ugc.aweme.activitytab.data;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes47.dex */
public final class ExtraInfo implements Serializable {

    @SerializedName("activity_schema")
    public String activitySchema = "";

    public final String getActivitySchema() {
        return this.activitySchema;
    }

    public final void setActivitySchema(String str) {
        this.activitySchema = str;
    }
}
