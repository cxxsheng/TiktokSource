package com.ss.android.ugc.aweme.search.preload;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes15.dex */
public final class SearchForecastDataResponse extends BaseResponse {

    @SerializedName("preload_config")
    public List<SearchPreloadForecastModel> a;

    public final List<SearchPreloadForecastModel> getPreloadConfig() {
        return this.a;
    }
}
