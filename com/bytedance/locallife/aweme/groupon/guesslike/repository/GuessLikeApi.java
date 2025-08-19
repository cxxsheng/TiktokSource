package com.bytedance.locallife.aweme.groupon.guesslike.repository;

import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeDitoResponse;
import io.reactivex.Observable;
import java.util.Map;
import retrofit2.http.FieldMap;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;
import retrofit2.http.QueryMap;

/* loaded from: classes17.dex */
public interface GuessLikeApi {
    @FormUrlEncoded
    @POST("/aweme/v1/life/mall/recommend/feed")
    Observable<GuessLikeDitoResponse> fetchData(@FieldMap Map<String, Object> map, @QueryMap Map<String, String> map2);
}
