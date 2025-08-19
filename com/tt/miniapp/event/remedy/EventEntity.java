package com.tt.miniapp.event.remedy;

import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class EventEntity {
    public JSONObject eventData;
    public String eventName;
    public boolean innerHandled;
    public String uniqueKey;

    public int hashCode() {
        return (this.eventName.hashCode() * 31) + this.uniqueKey.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{eventName='");
        sb.append(this.eventName);
        sb.append('\'');
        sb.append(", eventData=");
        sb.append(this.eventData);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        EventEntity eventEntity = (EventEntity) obj;
        if (!this.eventName.equals(eventEntity.eventName)) {
            return false;
        }
        return this.uniqueKey.equals(eventEntity.uniqueKey);
    }

    public EventEntity(String str, JSONObject jSONObject, boolean z) {
        this(str, jSONObject, z, EventEntityHelper.getUniqueKey(str, jSONObject));
    }

    public EventEntity(String str, JSONObject jSONObject, boolean z, String str2) {
        this.eventName = str;
        this.eventData = jSONObject;
        this.innerHandled = z;
        this.uniqueKey = str2;
    }
}
