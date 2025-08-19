package com.ss.android.ugc.aweme.search.common.repo;

import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityAggregateResponse;
import io.reactivex.Observable;
import java.util.Map;
import retrofit2.http.FieldMap;
import retrofit2.http.HeaderMap;

/* loaded from: classes20.dex */
public interface ISearchAPi {
    @FormUrlEncoded
    @POST("aweme/v2/ecom/common/search/")
    Observable<SearchCommodityAggregateResponse> searchObservable(@FieldMap Map<String, Object> map, @HeaderMap Map<String, String> map2);
}
