package com.ss.android.ugc.aweme.poi.model.feed;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes54.dex */
public final class PoiServiceEntryStruct implements Serializable {

    @SerializedName("platform_name")
    public final String platformName;

    @SerializedName("platform_source")
    public final int platformSource;

    @SerializedName("schema_type")
    public final int schemaType;

    @SerializedName("url")
    public final String url;

    public final String getPlatformName() {
        return this.platformName;
    }

    public final int getPlatformSource() {
        return this.platformSource;
    }

    public final int getSchemaType() {
        return this.schemaType;
    }

    public final String getUrl() {
        return this.url;
    }

    public PoiServiceEntryStruct(int i, String str, int i2, String str2) {
        this.schemaType = i;
        this.url = str;
        this.platformSource = i2;
        this.platformName = str2;
    }
}
