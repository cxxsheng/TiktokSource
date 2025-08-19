package com.bytedance.locallife.aweme.groupon.guesslike.data;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes17.dex */
public final class GuessLikeBottomTagArea {

    @SerializedName("items")
    public List<GuessLikeMixedLayoutItem> items;

    public final List<GuessLikeMixedLayoutItem> getItems() {
        return this.items;
    }

    public final void setItems(List<GuessLikeMixedLayoutItem> list) {
        this.items = list;
    }
}
