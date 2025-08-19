package com.ss.android.ugc.aweme.search.ecommerce.api.middlepage;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes20.dex */
public final class EcMiddlePageLegacyData {

    @SerializedName("is_finish")
    public String LIZ;

    @SerializedName("newer_request")
    public JsonObject LIZIZ;

    @SerializedName("newer_response")
    public JsonObject LIZJ;

    @SerializedName("newer_performance")
    public JsonObject LIZLLL;

    public final JsonObject getNewerPerformance() {
        return this.LIZLLL;
    }

    public final void setFinish(String str) {
        this.LIZ = str;
    }

    public final void setNewerPerformance(JsonObject jsonObject) {
        this.LIZLLL = jsonObject;
    }

    public final void setNewerRequest(JsonObject jsonObject) {
        this.LIZIZ = jsonObject;
    }

    public final void setNewerResponse(JsonObject jsonObject) {
        this.LIZJ = jsonObject;
    }
}
