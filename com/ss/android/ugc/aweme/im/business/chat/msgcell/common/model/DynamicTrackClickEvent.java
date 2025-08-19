package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class DynamicTrackClickEvent {

    @SerializedName("event_name")
    public final String eventName;

    @SerializedName("params")
    public final Map<String, Map<String, String>> params;

    public final DynamicTrackClickEvent copy(String str, Map<String, ? extends Map<String, String>> map) {
        return new DynamicTrackClickEvent(str, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DynamicTrackClickEvent)) {
            return false;
        }
        DynamicTrackClickEvent dynamicTrackClickEvent = (DynamicTrackClickEvent) obj;
        return Intrinsics.areEqual(this.eventName, dynamicTrackClickEvent.eventName) && Intrinsics.areEqual(this.params, dynamicTrackClickEvent.params);
    }

    public int hashCode() {
        String str = this.eventName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Map<String, Map<String, String>> map = this.params;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DynamicTrackClickEvent(eventName=");
        sb.append(this.eventName);
        sb.append(", params=");
        sb.append(this.params);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getEventName() {
        return this.eventName;
    }

    public final Map<String, Map<String, String>> getParams() {
        return this.params;
    }

    public DynamicTrackClickEvent() {
        this(null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DynamicTrackClickEvent(String str, Map<String, ? extends Map<String, String>> map) {
        this.eventName = str;
        this.params = map;
    }
}
