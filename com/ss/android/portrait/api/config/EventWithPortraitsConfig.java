package com.ss.android.portrait.api.config;

import X.C19908812oF;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes36.dex */
public class EventWithPortraitsConfig {

    @SerializedName("config")
    public JsonObject config;

    @SerializedName("enable")
    public boolean enable;

    @SerializedName("events")
    public List<EventWithPortraitsOneItem> events;

    public final JsonObject getConfig() {
        return this.config;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final List<EventWithPortraitsOneItem> getEvents() {
        return this.events;
    }

    public String toString() {
        if (C19908812oF.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("EventWithPortraitsConfig(enable=");
            sb.append(this.enable);
            sb.append(", config=");
            sb.append(this.config);
            sb.append(", events=");
            sb.append(this.events);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }
        return super.toString();
    }

    public final void setConfig(JsonObject jsonObject) {
        this.config = jsonObject;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setEvents(List<EventWithPortraitsOneItem> list) {
        this.events = list;
    }
}
