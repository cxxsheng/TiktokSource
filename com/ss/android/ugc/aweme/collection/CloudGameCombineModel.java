package com.ss.android.ugc.aweme.collection;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.profile.model.CloudGameListCollectionResponse;
import com.ss.android.ugc.aweme.requestcombine.model.BaseCombineMode;

/* loaded from: classes.dex */
public final class CloudGameCombineModel extends BaseCombineMode {

    @SerializedName("body")
    public CloudGameListCollectionResponse cloudGameList;

    public final CloudGameListCollectionResponse getCloudGameList() {
        return this.cloudGameList;
    }

    public CloudGameCombineModel() {
        this(null);
    }

    public final void setCloudGameList(CloudGameListCollectionResponse cloudGameListCollectionResponse) {
        this.cloudGameList = cloudGameListCollectionResponse;
    }

    public CloudGameCombineModel(CloudGameListCollectionResponse cloudGameListCollectionResponse) {
        this.cloudGameList = cloudGameListCollectionResponse;
    }
}
