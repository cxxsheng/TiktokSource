package com.ss.android.ugc.aweme.collection;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes.dex */
public final class CollectionCombineModel extends BaseResponse {

    @SerializedName("data")
    public CollectionCombineDataModel data;
    public final List<String> list;

    public final CollectionCombineDataModel getData() {
        return this.data;
    }

    public final List<String> getList() {
        return this.list;
    }

    public final void setData(CollectionCombineDataModel collectionCombineDataModel) {
        this.data = collectionCombineDataModel;
    }

    public CollectionCombineModel(CollectionCombineDataModel collectionCombineDataModel, List<String> list) {
        this.data = collectionCombineDataModel;
        this.list = list;
    }
}
