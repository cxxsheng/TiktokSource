package com.bytedance.android.shopping.api.ligo.api.event;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public abstract class LigoEvent {
    public final String LIZ;

    public final String getEventName() {
        return this.LIZ;
    }

    public LigoEvent(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.LIZ = eventName;
    }
}
