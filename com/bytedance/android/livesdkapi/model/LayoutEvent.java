package com.bytedance.android.livesdkapi.model;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LayoutEvent {
    public final String LIZ;

    public final String getFrom() {
        return this.LIZ;
    }

    public LayoutEvent(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        this.LIZ = from;
    }
}
