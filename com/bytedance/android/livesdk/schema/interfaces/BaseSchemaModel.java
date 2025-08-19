package com.bytedance.android.livesdk.schema.interfaces;

import android.net.Uri;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes52.dex */
public abstract class BaseSchemaModel {

    @SerializedName("schema")
    public String schema;
    public Uri uri;

    public abstract String getSchemaHost();

    public String subSchemaHost() {
        return "";
    }

    public final String getSchema() {
        return this.schema;
    }

    public final Uri getUri() {
        return this.uri;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setUri(Uri uri) {
        this.uri = uri;
    }
}
