package com.ss.android.ugc.aweme.feed.bottombar.provider;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.search.visualsearch.model.DeconstructEntity;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes18.dex */
public final class VideoDeconstructSearchExtra implements Serializable {

    @SerializedName("entry_type")
    public int entryType;

    @SerializedName("gs_entities")
    public List<DeconstructEntity> gsEntities;

    public final int getEntryType() {
        return this.entryType;
    }

    public final List<DeconstructEntity> getGsEntities() {
        return this.gsEntities;
    }

    public final void setEntryType(int i) {
        this.entryType = i;
    }

    public final void setGsEntities(List<DeconstructEntity> list) {
        this.gsEntities = list;
    }
}
