package com.ss.android.ugc.aweme.miniapp.anchor.response.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes22.dex */
public final class IdolInfo implements Serializable {

    @SerializedName("anchor_id")
    public String id;

    @SerializedName("schema")
    public String schema = "";

    public final String getId() {
        return this.id;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }
}
