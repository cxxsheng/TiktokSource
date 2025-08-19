package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class GsJumpLink implements Serializable {

    @SerializedName("schema")
    public final String schema;

    @SerializedName("text")
    public final String text;

    public final String getSchema() {
        return this.schema;
    }

    public final String getText() {
        return this.text;
    }

    public GsJumpLink() {
        this(null, null);
    }

    public GsJumpLink(String str, String str2) {
        this.schema = str;
        this.text = str2;
    }
}
