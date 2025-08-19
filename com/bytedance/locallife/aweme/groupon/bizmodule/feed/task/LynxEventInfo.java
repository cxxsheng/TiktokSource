package com.bytedance.locallife.aweme.groupon.bizmodule.feed.task;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class LynxEventInfo {

    @SerializedName("event_data")
    public JsonObject eventData;

    @SerializedName("event_name")
    public String eventName;

    public final LynxEventInfo copy(String str, JsonObject jsonObject) {
        return new LynxEventInfo(str, jsonObject);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LynxEventInfo)) {
            return false;
        }
        LynxEventInfo lynxEventInfo = (LynxEventInfo) obj;
        return Intrinsics.areEqual(this.eventName, lynxEventInfo.eventName) && Intrinsics.areEqual(this.eventData, lynxEventInfo.eventData);
    }

    public int hashCode() {
        String str = this.eventName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        JsonObject jsonObject = this.eventData;
        return iHashCode + (jsonObject != null ? jsonObject.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxEventInfo(eventName=");
        sb.append(this.eventName);
        sb.append(", eventData=");
        sb.append(this.eventData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final JsonObject getEventData() {
        return this.eventData;
    }

    public final String getEventName() {
        return this.eventName;
    }

    public LynxEventInfo() {
        this(null, null);
    }

    public final void setEventData(JsonObject jsonObject) {
        this.eventData = jsonObject;
    }

    public final void setEventName(String str) {
        this.eventName = str;
    }

    public LynxEventInfo(String str, JsonObject jsonObject) {
        this.eventName = str;
        this.eventData = jsonObject;
    }
}
