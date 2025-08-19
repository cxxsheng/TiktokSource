package com.ss.android.ugc.aweme.collection;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.profile.model.NovelListCollectionResponse;
import com.ss.android.ugc.aweme.requestcombine.model.BaseCombineMode;

/* loaded from: classes.dex */
public final class NovelCombineModel extends BaseCombineMode {

    @SerializedName("body")
    public NovelListCollectionResponse novelList;

    public final NovelListCollectionResponse getNovelList() {
        return this.novelList;
    }

    public NovelCombineModel() {
        this(null);
    }

    public final void setNovelList(NovelListCollectionResponse novelListCollectionResponse) {
        this.novelList = novelListCollectionResponse;
    }

    public NovelCombineModel(NovelListCollectionResponse novelListCollectionResponse) {
        this.novelList = novelListCollectionResponse;
    }
}
