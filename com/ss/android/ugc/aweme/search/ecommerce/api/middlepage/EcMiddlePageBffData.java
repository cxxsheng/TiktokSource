package com.ss.android.ugc.aweme.search.ecommerce.api.middlepage;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes20.dex */
public final class EcMiddlePageBffData {

    @SerializedName("bff_request")
    public JsonObject LIZ;

    @SerializedName("bff_response")
    public JsonObject LIZIZ;

    @SerializedName("bff_performance")
    public JsonObject LIZJ;

    public final JsonObject getBffPerformance() {
        return this.LIZJ;
    }

    public final void setBffPerformance(JsonObject jsonObject) {
        this.LIZJ = jsonObject;
    }

    public final void setBffRequest(JsonObject jsonObject) {
        this.LIZ = jsonObject;
    }

    public final void setBffResponse(JsonObject jsonObject) {
        this.LIZIZ = jsonObject;
    }
}
