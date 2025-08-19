package com.bytedance.im.core.db.model;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class TriggerSchema {
    public final String LIZ;
    public final String LIZIZ;

    public TriggerSchema(String name, String creator) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(creator, "creator");
        this.LIZ = name;
        this.LIZIZ = creator;
    }
}
