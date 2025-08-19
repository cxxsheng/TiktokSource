package com.ss.android.ugc.aweme.discover.commodity.api;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes17.dex */
public final class JumpToPageConfig implements Serializable {

    @SerializedName("schema")
    public String schema = "";

    @SerializedName("not_finish_result_page_schema")
    public String notFinishResultPageSchema = "";

    public final String getNotFinishResultPageSchema() {
        return this.notFinishResultPageSchema;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final void setNotFinishResultPageSchema(String str) {
        this.notFinishResultPageSchema = str;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }
}
