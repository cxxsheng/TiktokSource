package com.ss.android.ugc.aweme.lvideo.theater.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes40.dex */
public final class LynxInfo {

    @SerializedName("height")
    public final Integer height;

    @SerializedName("lynx_schema")
    public final String lynxSchema;

    @SerializedName(alternate = {"rawdata"}, value = "raw_data")
    public String rawData;

    @SerializedName("schema_type")
    public final int schemaType;

    public final Integer getHeight() {
        return this.height;
    }

    public final String getLynxSchema() {
        return this.lynxSchema;
    }

    public final String getRawData() {
        return this.rawData;
    }

    public final int getSchemaType() {
        return this.schemaType;
    }

    public final void setRawData(String str) {
        this.rawData = str;
    }
}
