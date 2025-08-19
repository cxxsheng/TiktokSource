package com.ss.android.ugc.aweme.discover.commodity.api.v3;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes20.dex */
public final class AiSearchGradientBackgroundConfig implements Serializable {

    @SerializedName("colors")
    public List<String> colors;

    @SerializedName("locations")
    public List<Float> locations;

    public final List<String> getColors() {
        return this.colors;
    }

    public final List<Float> getLocations() {
        return this.locations;
    }

    public final void setColors(List<String> list) {
        this.colors = list;
    }

    public final void setLocations(List<Float> list) {
        this.locations = list;
    }
}
