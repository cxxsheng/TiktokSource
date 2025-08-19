package com.bytedance.ies.ugc.aweme.photos.detail.flow.event;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PinchStableViewEvent {
    public final String LIZ;
    public final String LIZIZ;

    public PinchStableViewEvent(String id, String state) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(state, "state");
        this.LIZ = id;
        this.LIZIZ = state;
    }
}
