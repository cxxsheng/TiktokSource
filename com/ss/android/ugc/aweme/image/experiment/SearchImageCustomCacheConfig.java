package com.ss.android.ugc.aweme.image.experiment;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes32.dex */
public final class SearchImageCustomCacheConfig {

    @SerializedName("enable")
    public boolean isEnable;

    @SerializedName("max_disk_cache")
    public int maxDiskSize = 20;

    public final int getMaxDiskSize() {
        return this.maxDiskSize;
    }

    public final boolean isEnable() {
        return this.isEnable;
    }

    public final void setEnable(boolean z) {
        this.isEnable = z;
    }

    public final void setMaxDiskSize(int i) {
        this.maxDiskSize = i;
    }
}
