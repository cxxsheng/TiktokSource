package com.ss.android.ugc.aweme.ai.repo;

import bolts.Task;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.HeaderMap;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Priority;
import com.bytedance.retrofit2.http.Streaming;
import com.bytedance.retrofit2.mime.TypedInput;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.ECSearchCommodityResponse;
import io.reactivex.Observable;
import java.util.Map;
import retrofit2.http.FieldMap;

/* loaded from: classes20.dex */
public interface IAiSearchAPi {
    @FormUrlEncoded
    @POST("/ecom/search/ai/goods_search_stream")
    @Priority(3)
    @Streaming
    Task<TypedInput> searchAiSseDataTask(@FieldMap Map<String, Object> map);

    @FormUrlEncoded
    @POST("/ecom/search/ai/goods_search")
    Observable<ECSearchCommodityResponse> searchObservableV3(@FieldMap Map<String, Object> map, @HeaderMap Map<String, String> map2);
}
