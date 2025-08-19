package com.bytedance.ies.xbridge.event;

import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class Js2NativeEvent {
    public final String eventName;
    public final XReadableMap params;

    public final Js2NativeEvent copy(String eventName, XReadableMap xReadableMap) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        return new Js2NativeEvent(eventName, xReadableMap);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Js2NativeEvent)) {
            return false;
        }
        Js2NativeEvent js2NativeEvent = (Js2NativeEvent) obj;
        return Intrinsics.areEqual(this.eventName, js2NativeEvent.eventName) && Intrinsics.areEqual(this.params, js2NativeEvent.params);
    }

    public int hashCode() {
        int iHashCode = this.eventName.hashCode() * 31;
        XReadableMap xReadableMap = this.params;
        return iHashCode + (xReadableMap == null ? 0 : xReadableMap.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Js2NativeEvent(eventName=");
        sb.append(this.eventName);
        sb.append(", params=");
        sb.append(this.params);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getEventName() {
        return this.eventName;
    }

    public final XReadableMap getParams() {
        return this.params;
    }

    public Js2NativeEvent(String eventName, XReadableMap xReadableMap) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.eventName = eventName;
        this.params = xReadableMap;
    }
}
