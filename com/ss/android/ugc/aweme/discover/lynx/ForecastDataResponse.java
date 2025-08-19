package com.ss.android.ugc.aweme.discover.lynx;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import java.util.List;

/* loaded from: classes12.dex */
public final class ForecastDataResponse extends BaseResponse {

    @SerializedName("data")
    public List<? extends SearchMixFeed> a;
}
