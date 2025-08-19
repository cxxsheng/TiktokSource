package com.bytedance.android.shopping.feed.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class GuessULikeAdData implements Serializable {

    @SerializedName("AdPackCell")
    public String adTrackCell;

    @SerializedName("id")
    public String id;

    @SerializedName("raw_data")
    public String rawData;

    public final String getAdTrackCell() {
        return this.adTrackCell;
    }

    public final String getId() {
        return this.id;
    }

    public final String getRawData() {
        return this.rawData;
    }

    public final void setAdTrackCell(String str) {
        this.adTrackCell = str;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setRawData(String str) {
        this.rawData = str;
    }
}
