package com.ss.android.ugc.aweme.ml.feature.portrait.urgency;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes36.dex */
public final class UrgencyPortraitConfig {

    @SerializedName("enable")
    public boolean enable;

    @SerializedName("enable_worm")
    public boolean enableWorm;

    @SerializedName("events")
    public JsonObject events;

    public final boolean getEnable() {
        return this.enable;
    }

    public final boolean getEnableWorm() {
        return this.enableWorm;
    }

    public final JsonObject getEvents() {
        return this.events;
    }

    public String toString() {
        return super.toString();
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setEnableWorm(boolean z) {
        this.enableWorm = z;
    }

    public final void setEvents(JsonObject jsonObject) {
        this.events = jsonObject;
    }
}
