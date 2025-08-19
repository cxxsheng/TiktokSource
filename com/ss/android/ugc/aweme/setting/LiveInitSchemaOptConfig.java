package com.ss.android.ugc.aweme.setting;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes40.dex */
public final class LiveInitSchemaOptConfig {

    @SerializedName("schema_list")
    public List<String> schemaList;

    @SerializedName("style")
    public int style;

    public final List<String> getSchemaList() {
        return this.schemaList;
    }

    public final int getStyle() {
        return this.style;
    }

    public final void setSchemaList(List<String> list) {
        this.schemaList = list;
    }

    public final void setStyle(int i) {
        this.style = i;
    }
}
