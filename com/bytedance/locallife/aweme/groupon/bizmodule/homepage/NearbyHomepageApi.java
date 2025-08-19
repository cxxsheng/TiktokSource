package com.bytedance.locallife.aweme.groupon.bizmodule.homepage;

import com.bytedance.locallife.aweme.groupon.container.impl.model.GrouponNodeRefreshResponse;
import com.bytedance.locallife.aweme.groupon.container.impl.model.NearbyC2HomepageDitoResponse;
import com.bytedance.locallife.aweme.groupon.container.impl.model.NearbyC2PartlyRefreshResponse;
import io.reactivex.Observable;
import java.util.Map;
import retrofit2.http.FieldMap;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.HeaderMap;
import retrofit2.http.POST;
import retrofit2.http.QueryMap;

/* loaded from: classes17.dex */
public interface NearbyHomepageApi {
    @FormUrlEncoded
    @POST(" /aweme/v2/life/mall/node/refresh/")
    Observable<GrouponNodeRefreshResponse> nodeRefresh(@FieldMap Map<String, Object> map);

    @FormUrlEncoded
    @POST("/aweme/v1/life/mall/feed/update/")
    Observable<NearbyC2PartlyRefreshResponse> partlyRefresh(@FieldMap Map<String, Object> map);

    @FormUrlEncoded
    @POST("/aweme/v2/life/mall/homepage/")
    Observable<NearbyC2HomepageDitoResponse> refreshHomepage(@FieldMap Map<String, Object> map, @HeaderMap Map<String, String> map2, @QueryMap Map<String, String> map3);
}
