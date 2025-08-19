package com.ss.android.ugc.aweme.collection.data;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.List;

/* loaded from: classes.dex */
public class SeriesListCollectionResponse extends BaseResponse {

    @SerializedName("series_infos")
    public List<SeriesStructV2> a;

    @SerializedName("cursor")
    public int b;

    @SerializedName("has_more")
    public int c;

    public final List<SeriesStructV2> LJJLIIIJLJLI() {
        return this.a;
    }
}
