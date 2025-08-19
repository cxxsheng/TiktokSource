package com.ss.android.ugc.aweme.discover.commodity.api.v3;

import X.C1183420gnB;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes20.dex */
public final class FeedSection implements Serializable {
    public static final C1183420gnB Companion = new Object() { // from class: X.0gnB
    };

    @SerializedName("items")
    public List<SearchAggregateCommodity> items;

    @SerializedName("section_id")
    public String sectionId;

    public final List<SearchAggregateCommodity> getItems() {
        return this.items;
    }

    public final String getSectionId() {
        return this.sectionId;
    }

    public final void setItems(List<SearchAggregateCommodity> list) {
        this.items = list;
    }

    public final void setSectionId(String str) {
        this.sectionId = str;
    }
}
