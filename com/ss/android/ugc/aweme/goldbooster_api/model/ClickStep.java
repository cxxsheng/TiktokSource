package com.ss.android.ugc.aweme.goldbooster_api.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes.dex */
public final class ClickStep {

    @SerializedName("action")
    public final String action;

    @SerializedName("schema")
    public final String schema;

    public final String getAction() {
        return this.action;
    }

    public final String getSchema() {
        return this.schema;
    }

    public ClickStep() {
        this(null, null);
    }

    public ClickStep(String str, String str2) {
        this.action = str;
        this.schema = str2;
    }
}
