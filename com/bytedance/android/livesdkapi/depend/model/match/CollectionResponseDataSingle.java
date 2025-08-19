package com.bytedance.android.livesdkapi.depend.model.match;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes51.dex */
public final class CollectionResponseDataSingle {

    @SerializedName("collection_item")
    public CollectionItem collectionItem;

    public final CollectionItem getCollectionItem() {
        return this.collectionItem;
    }

    public final void setCollectionItem(CollectionItem collectionItem) {
        this.collectionItem = collectionItem;
    }
}
