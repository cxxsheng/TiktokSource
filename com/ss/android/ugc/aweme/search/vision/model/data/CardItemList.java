package com.ss.android.ugc.aweme.search.vision.model.data;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes20.dex */
public final class CardItemList implements Serializable {

    @SerializedName("card_items")
    public List<SearchAggregateCommodity> cardItems;

    public final List<SearchAggregateCommodity> getCardItems() {
        return this.cardItems;
    }

    public final void setCardItems(List<SearchAggregateCommodity> list) {
        this.cardItems = list;
    }
}
