package com.ss.android.ugc.aweme.ml.ab;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes36.dex */
public class SmartPlaytimePredictConfig {

    @SerializedName("disable")
    public boolean disable;

    @SerializedName("services")
    public JsonObject services;

    public final boolean getDisable() {
        return this.disable;
    }

    public final JsonObject getServices() {
        return this.services;
    }

    public String toString() {
        return super.toString();
    }

    public final void setDisable(boolean z) {
        this.disable = z;
    }

    public final void setServices(JsonObject jsonObject) {
        this.services = jsonObject;
    }
}
