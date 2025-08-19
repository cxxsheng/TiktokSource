package com.bytedance.android.xr.xrsdk_api.model;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XrGameInfoNotify {
    public final String data;
    public final long type;

    public final String getData() {
        return this.data;
    }

    public final long getType() {
        return this.type;
    }

    public XrGameInfoNotify(long j, String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.type = j;
        this.data = data;
    }
}
