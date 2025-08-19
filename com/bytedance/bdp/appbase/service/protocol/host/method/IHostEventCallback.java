package com.bytedance.bdp.appbase.service.protocol.host.method;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class IHostEventCallback {
    public final String eventName;

    public abstract void onEventCallback(JSONObject jSONObject);

    public final String getEventName() {
        return this.eventName;
    }

    public IHostEventCallback(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.eventName = eventName;
    }
}
