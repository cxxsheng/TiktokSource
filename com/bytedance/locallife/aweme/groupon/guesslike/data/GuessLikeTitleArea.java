package com.bytedance.locallife.aweme.groupon.guesslike.data;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class GuessLikeTitleArea {

    @SerializedName("items")
    public List<GuessLikeMixedLayoutItem> items;

    @SerializedName("padding")
    public List<Integer> padding = CollectionsKt__CollectionsKt.emptyList();

    public final List<GuessLikeMixedLayoutItem> getItems() {
        return this.items;
    }

    public final List<Integer> getPadding() {
        return this.padding;
    }

    public final void setItems(List<GuessLikeMixedLayoutItem> list) {
        this.items = list;
    }

    public final void setPadding(List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.padding = list;
    }
}
