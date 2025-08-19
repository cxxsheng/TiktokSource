package com.bytedance.ies.xbridge.event;

import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class Event implements Comparable<Event> {
    public String containerID;
    public final String eventName;
    public boolean isBroadcast;
    public boolean isLocal;
    public Map<String, ? extends Object> mapParams;
    public final XReadableMap params;
    public String targetContainerID;
    public final long timestamp;

    public final Event copy(String eventName, long j, XReadableMap xReadableMap) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        return new Event(eventName, j, xReadableMap);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Event)) {
            return false;
        }
        Event event = (Event) obj;
        return Intrinsics.areEqual(this.eventName, event.eventName) && this.timestamp == event.timestamp && Intrinsics.areEqual(this.params, event.params);
    }

    public int hashCode() {
        int iHashCode = this.eventName.hashCode() * 31;
        long j = this.timestamp;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        XReadableMap xReadableMap = this.params;
        return i + (xReadableMap == null ? 0 : xReadableMap.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Event(eventName=");
        sb.append(this.eventName);
        sb.append(", timestamp=");
        sb.append(this.timestamp);
        sb.append(", params=");
        sb.append(this.params);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getContainerID() {
        return this.containerID;
    }

    public final String getEventName() {
        return this.eventName;
    }

    public final Map<String, Object> getMapParams() {
        return this.mapParams;
    }

    public final XReadableMap getParams() {
        return this.params;
    }

    public final String getTargetContainerID() {
        return this.targetContainerID;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final boolean isBroadcast() {
        return this.isBroadcast;
    }

    public final boolean isLocal() {
        return this.isLocal;
    }

    public final void setBroadcast(boolean z) {
        this.isBroadcast = z;
    }

    public final void setLocal(boolean z) {
        this.isLocal = z;
    }

    public final void setMapParams(Map<String, ? extends Object> map) {
        this.mapParams = map;
    }

    public final void setTargetContainerID(String str) {
        this.targetContainerID = str;
    }

    public final void setContainerID(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.containerID = str;
    }

    @Override // java.lang.Comparable
    public int compareTo(Event other) {
        Intrinsics.checkNotNullParameter(other, "other");
        long j = this.timestamp;
        if (j != other.timestamp) {
            return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(j), Long.valueOf(other.timestamp));
        }
        return -1;
    }

    public Event(String eventName, long j, XReadableMap xReadableMap) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.eventName = eventName;
        this.timestamp = j;
        this.params = xReadableMap;
        this.containerID = "";
    }
}
