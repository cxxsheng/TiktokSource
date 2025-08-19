package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class DynamicTrackShowEvent {

    @SerializedName("event_name")
    public final String eventName;

    @SerializedName("params")
    public final Map<String, String> params;

    public final DynamicTrackShowEvent copy(String str, Map<String, String> map) {
        return new DynamicTrackShowEvent(str, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DynamicTrackShowEvent)) {
            return false;
        }
        DynamicTrackShowEvent dynamicTrackShowEvent = (DynamicTrackShowEvent) obj;
        return Intrinsics.areEqual(this.eventName, dynamicTrackShowEvent.eventName) && Intrinsics.areEqual(this.params, dynamicTrackShowEvent.params);
    }

    public int hashCode() {
        String str = this.eventName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Map<String, String> map = this.params;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DynamicTrackShowEvent(eventName=");
        sb.append(this.eventName);
        sb.append(", params=");
        sb.append(this.params);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getEventName() {
        return this.eventName;
    }

    public final Map<String, String> getParams() {
        return this.params;
    }

    public DynamicTrackShowEvent() {
        this(null, null);
    }

    public DynamicTrackShowEvent(String str, Map<String, String> map) {
        this.eventName = str;
        this.params = map;
    }
}
