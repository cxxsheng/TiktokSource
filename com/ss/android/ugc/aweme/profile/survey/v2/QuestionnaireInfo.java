package com.ss.android.ugc.aweme.profile.survey.v2;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes2.dex */
public final class QuestionnaireInfo implements Serializable {

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra;

    @SerializedName("fe_data")
    public String feData;

    @SerializedName("schema")
    public String schema;

    public final String getExtra() {
        return this.extra;
    }

    public final String getFeData() {
        return this.feData;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final void setExtra(String str) {
        this.extra = str;
    }

    public final void setFeData(String str) {
        this.feData = str;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }
}
