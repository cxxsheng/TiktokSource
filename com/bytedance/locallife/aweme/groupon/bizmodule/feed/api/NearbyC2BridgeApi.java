package com.bytedance.locallife.aweme.groupon.bizmodule.feed.api;

import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;
import java.util.Map;
import retrofit2.http.FieldMap;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.QueryMap;
import retrofit2.http.Url;

/* loaded from: classes2.dex */
public interface NearbyC2BridgeApi {
    @GET
    Observable<BaseResponse> sendGetRequest(@Url String str, @QueryMap Map<String, Object> map);

    @FormUrlEncoded
    @POST
    Observable<BaseResponse> sendPostRequest(@Url String str, @FieldMap Map<String, Object> map, @QueryMap Map<String, Object> map2);
}
