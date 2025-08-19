package com.bytedance.android.livesdkapi.depend.model.match;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes27.dex */
public final class CollectionResponseData {

    @SerializedName("collection_items")
    public List<CollectionItem> collectionItems;

    public final List<CollectionItem> getCollectionItems() {
        return this.collectionItems;
    }

    public final void setCollectionItems(List<CollectionItem> list) {
        this.collectionItems = list;
    }
}
