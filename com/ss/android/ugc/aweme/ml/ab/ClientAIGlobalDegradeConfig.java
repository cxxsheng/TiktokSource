package com.ss.android.ugc.aweme.ml.ab;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class ClientAIGlobalDegradeConfig {

    @SerializedName("battery_level")
    public Integer batteryLevel;

    @SerializedName("enable")
    public boolean enable = true;

    @SerializedName("flag_level")
    public JsonObject flagLevel;

    @SerializedName("services")
    public JsonObject services;

    public final Integer getBatteryLevel() {
        return this.batteryLevel;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final JsonObject getFlagLevel() {
        return this.flagLevel;
    }

    public final JsonObject getServices() {
        return this.services;
    }

    public String toString() {
        return super.toString();
    }

    public ClientAIGlobalDegradeConfig() {
        JsonObject jsonObject = new JsonObject();
        Boolean bool = Boolean.TRUE;
        jsonObject.addProperty("4#2", bool);
        jsonObject.addProperty("5#2", bool);
        this.flagLevel = jsonObject;
    }

    public final void setBatteryLevel(Integer num) {
        this.batteryLevel = num;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setServices(JsonObject jsonObject) {
        this.services = jsonObject;
    }

    public final void setFlagLevel(JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "<set-?>");
        this.flagLevel = jsonObject;
    }

    public final String toString(String str) {
        return super.toString();
    }
}
