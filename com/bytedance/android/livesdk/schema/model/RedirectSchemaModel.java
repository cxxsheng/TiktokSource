package com.bytedance.android.livesdk.schema.model;

import com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes25.dex */
public final class RedirectSchemaModel extends BaseSchemaModel {

    @SerializedName("decode_query_value")
    public final String decodeQueryValue;

    @SerializedName("default_schema")
    public final String defaultSchema;

    @SerializedName("entry")
    public final String entry;

    @SerializedName("scheme_query")
    public final String schemeQuery;

    @SerializedName("url_query")
    public final String urlQuery;

    @Override // com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel
    public String getSchemaHost() {
        return "webcast_redirect";
    }

    public final String getDecodeQueryValue() {
        return this.decodeQueryValue;
    }

    public final String getDefaultSchema() {
        return this.defaultSchema;
    }

    public final String getEntry() {
        return this.entry;
    }

    public final String getSchemeQuery() {
        return this.schemeQuery;
    }

    public final String getUrlQuery() {
        return this.urlQuery;
    }

    public RedirectSchemaModel() {
        this(null, null, null, null, null);
    }

    public RedirectSchemaModel(String str, String str2, String str3, String str4, String str5) {
        this.entry = str;
        this.defaultSchema = str2;
        this.schemeQuery = str3;
        this.urlQuery = str4;
        this.decodeQueryValue = str5;
    }
}
