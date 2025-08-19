package com.bytedance.android.shopping.store.home.entity;

import com.bytedance.android.ec.model.ECUrlModel;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes7.dex */
public class ToolEntryInfo implements Serializable {

    @SerializedName("entry_text")
    public final String entryText;

    @SerializedName("entry_icon")
    public final ECUrlModel icon;

    @SerializedName("entry_schema")
    public final String schema;

    public final String getEntryText() {
        return this.entryText;
    }

    public final ECUrlModel getIcon() {
        return this.icon;
    }

    public final String getSchema() {
        return this.schema;
    }
}
