package com.ss.android.ugc.aweme.collection;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.collection.data.SeriesListCollectionResponse;
import com.ss.android.ugc.aweme.requestcombine.model.BaseCombineMode;

/* loaded from: classes.dex */
public final class PlayletCombineModel extends BaseCombineMode {

    @SerializedName("body")
    public SeriesListCollectionResponse seriesList;

    public final SeriesListCollectionResponse getSeriesList() {
        return this.seriesList;
    }

    public final void setSeriesList(SeriesListCollectionResponse seriesListCollectionResponse) {
        this.seriesList = seriesListCollectionResponse;
    }

    public PlayletCombineModel(SeriesListCollectionResponse seriesListCollectionResponse) {
        this.seriesList = seriesListCollectionResponse;
    }
}
