package com.ss.android.ugc.aweme.ai.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class AiInputBoxModel implements Serializable {

    @SerializedName("schema")
    public String schema;

    public final String getSchema() {
        return this.schema;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }
}
