package com.bytedance.android.xr.xrsdk_api.model;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class ItemSharing {
    public final String item_data;
    public final long version;

    public final String getItem_data() {
        return this.item_data;
    }

    public final long getVersion() {
        return this.version;
    }

    public ItemSharing(String item_data, long j) {
        Intrinsics.checkNotNullParameter(item_data, "item_data");
        this.item_data = item_data;
        this.version = j;
    }
}
