package com.ss.android.ugc.aweme.im.sdk.privatemessagemanagement.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes18.dex */
public final class PrivateMessageManagementFunction implements Serializable {

    @SerializedName("icon_url_dark")
    public final String iconUrlDark;

    @SerializedName("icon_url_light")
    public final String iconUrlLight;

    @SerializedName("name")
    public final String name;

    @SerializedName("schema")
    public final String schema;

    @SerializedName("schema_type")
    public final Integer schemaType;

    @SerializedName("type")
    public final int type;

    public final String getIconUrlDark() {
        return this.iconUrlDark;
    }

    public final String getIconUrlLight() {
        return this.iconUrlLight;
    }

    public final String getName() {
        return this.name;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final Integer getSchemaType() {
        return this.schemaType;
    }

    public final int getType() {
        return this.type;
    }
}
