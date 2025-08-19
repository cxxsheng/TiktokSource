package com.bytedance.android.shopping.store.home.entity;

import com.bytedance.android.ec.model.ECUrlModel;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class ServiceEntryInfo implements Serializable {

    @SerializedName("service_entry_icon")
    public ECUrlModel icon;

    @SerializedName("service_entry_schema")
    public String schema;

    public final ECUrlModel getIcon() {
        return this.icon;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final void setIcon(ECUrlModel eCUrlModel) {
        this.icon = eCUrlModel;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }
}
