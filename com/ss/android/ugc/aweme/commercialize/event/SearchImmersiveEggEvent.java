package com.ss.android.ugc.aweme.commercialize.event;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class SearchImmersiveEggEvent {
    public final String LIZ;
    public final String LIZIZ;

    public final String getData() {
        return this.LIZIZ;
    }

    public final String getEventName() {
        return this.LIZ;
    }

    public SearchImmersiveEggEvent(String eventName, String data) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = eventName;
        this.LIZIZ = data;
    }
}
