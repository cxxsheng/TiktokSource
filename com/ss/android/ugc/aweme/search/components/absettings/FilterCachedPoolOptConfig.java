package com.ss.android.ugc.aweme.search.components.absettings;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes50.dex */
public final class FilterCachedPoolOptConfig implements Serializable {

    @SerializedName("commodity")
    public TabFilterCachedPoolOptConfig commodity;

    @SerializedName("poi")
    public TabFilterCachedPoolOptConfig poi;

    public final TabFilterCachedPoolOptConfig getCommodity() {
        return this.commodity;
    }

    public final TabFilterCachedPoolOptConfig getPoi() {
        return this.poi;
    }

    public final void setCommodity(TabFilterCachedPoolOptConfig tabFilterCachedPoolOptConfig) {
        this.commodity = tabFilterCachedPoolOptConfig;
    }

    public final void setPoi(TabFilterCachedPoolOptConfig tabFilterCachedPoolOptConfig) {
        this.poi = tabFilterCachedPoolOptConfig;
    }
}
