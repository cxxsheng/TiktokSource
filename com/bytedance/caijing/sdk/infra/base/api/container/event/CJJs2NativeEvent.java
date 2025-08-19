package com.bytedance.caijing.sdk.infra.base.api.container.event;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class CJJs2NativeEvent {
    public final String eventName;
    public final JSONObject params;

    public final CJJs2NativeEvent copy(String eventName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        return new CJJs2NativeEvent(eventName, jSONObject);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CJJs2NativeEvent)) {
            return false;
        }
        CJJs2NativeEvent cJJs2NativeEvent = (CJJs2NativeEvent) obj;
        return Intrinsics.areEqual(this.eventName, cJJs2NativeEvent.eventName) && Intrinsics.areEqual(this.params, cJJs2NativeEvent.params);
    }

    public int hashCode() {
        int iHashCode = this.eventName.hashCode() * 31;
        JSONObject jSONObject = this.params;
        return iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CJJs2NativeEvent(eventName=");
        sb.append(this.eventName);
        sb.append(", params=");
        sb.append(this.params);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getEventName() {
        return this.eventName;
    }

    public final JSONObject getParams() {
        return this.params;
    }

    public CJJs2NativeEvent(String eventName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.eventName = eventName;
        this.params = jSONObject;
    }
}
