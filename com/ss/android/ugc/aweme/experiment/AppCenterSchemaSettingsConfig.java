package com.ss.android.ugc.aweme.experiment;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes.dex */
public final class AppCenterSchemaSettingsConfig {

    @SerializedName("switch")
    public final boolean enable;

    @SerializedName("schema")
    public final String schema;

    public final boolean getEnable() {
        return this.enable;
    }

    public final String getSchema() {
        return this.schema;
    }

    public AppCenterSchemaSettingsConfig() {
        this("", false);
    }

    public AppCenterSchemaSettingsConfig(String str, boolean z) {
        this.schema = str;
        this.enable = z;
    }
}
