package com.ss.android.ugc.aweme.search.components.absettings;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class FilterItemPreloadConfig implements Serializable {

    @SerializedName("commodity")
    public TabFilterItemPreloadConfig commodity;

    @SerializedName("poi")
    public TabFilterItemPreloadConfig poi;

    public final TabFilterItemPreloadConfig getCommodity() {
        return this.commodity;
    }

    public final TabFilterItemPreloadConfig getPoi() {
        return this.poi;
    }

    public final void setCommodity(TabFilterItemPreloadConfig tabFilterItemPreloadConfig) {
        this.commodity = tabFilterItemPreloadConfig;
    }

    public final void setPoi(TabFilterItemPreloadConfig tabFilterItemPreloadConfig) {
        this.poi = tabFilterItemPreloadConfig;
    }
}
