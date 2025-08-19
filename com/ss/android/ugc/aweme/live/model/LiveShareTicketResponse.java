package com.ss.android.ugc.aweme.live.model;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes16.dex */
public final class LiveShareTicketResponse {

    @SerializedName("data")
    public JsonObject data;

    public final JsonObject getData() {
        return this.data;
    }

    public final void setData(JsonObject jsonObject) {
        this.data = jsonObject;
    }
}
