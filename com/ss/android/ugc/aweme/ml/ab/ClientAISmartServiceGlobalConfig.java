package com.ss.android.ugc.aweme.ml.ab;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes36.dex */
public final class ClientAISmartServiceGlobalConfig {

    @SerializedName("disable_auto_init_services")
    public JsonObject disableAutoInitServices;

    public final JsonObject getDisableAutoInitServices() {
        return this.disableAutoInitServices;
    }

    public final void setDisableAutoInitServices(JsonObject jsonObject) {
        this.disableAutoInitServices = jsonObject;
    }
}
