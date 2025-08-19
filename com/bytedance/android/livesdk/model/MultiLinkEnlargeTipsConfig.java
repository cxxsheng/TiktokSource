package com.bytedance.android.livesdk.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes52.dex */
public final class MultiLinkEnlargeTipsConfig {

    @SerializedName("first_show_timestamp")
    public long firstShowTimestamp;

    @SerializedName("has_clicked")
    public boolean hasClicked;

    public final long getFirstShowTimestamp() {
        return this.firstShowTimestamp;
    }

    public final boolean getHasClicked() {
        return this.hasClicked;
    }

    public final void setFirstShowTimestamp(long j) {
        this.firstShowTimestamp = j;
    }

    public final void setHasClicked(boolean z) {
        this.hasClicked = z;
    }
}
