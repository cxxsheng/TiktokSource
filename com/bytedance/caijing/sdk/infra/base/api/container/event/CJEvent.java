package com.bytedance.caijing.sdk.infra.base.api.container.event;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class CJEvent {
    public final String eventName;
    public final JSONObject params;
    public final long timestamp;

    public final String getEventName() {
        return this.eventName;
    }

    public final JSONObject getParams() {
        return this.params;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public CJEvent(String eventName, JSONObject params, long j) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        this.eventName = eventName;
        this.params = params;
        this.timestamp = j;
    }
}
