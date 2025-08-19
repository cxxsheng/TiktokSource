package com.ss.android.ugc.aweme.discover.model.commodity.select;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class WordInfo implements Serializable {

    @SerializedName("impr_id")
    public String imprId;

    @SerializedName("query_id")
    public String queryId;

    public final String getImprId() {
        return this.imprId;
    }

    public final String getQueryId() {
        return this.queryId;
    }

    public final void setImprId(String str) {
        this.imprId = str;
    }

    public final void setQueryId(String str) {
        this.queryId = str;
    }
}
