package com.ss.android.ugc.aweme.hotspot.today;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes.dex */
public final class HotSpotExtra implements Serializable {

    @SerializedName("hotspot_xtab")
    public String hotspotXtab;

    public final String getHotspotXtab() {
        return this.hotspotXtab;
    }

    public final void setHotspotXtab(String str) {
        this.hotspotXtab = str;
    }
}
