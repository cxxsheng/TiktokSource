package com.ss.android.ugc.aweme.search.common.repo;

import X.C1181960gkp;
import X.C1196470h8E;
import X.C365601Nj;
import X.C439101gY;
import X.C898510Z6o;
import bolts.Task;
import com.bytedance.android.chunkstreamprediction.network.ChunkDataStream;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Priority;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityAggregateResponse;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.ECSearchCommodityResponse;
import com.ss.android.ugc.aweme.discover.tab.SearchCommodityTabResponse;
import com.ss.android.ugc.aweme.search.vos.model.VosInitResponse;
import io.reactivex.Observable;
import java.util.Map;
import org.json.JSONArray;
import retrofit2.http.Field;
import retrofit2.http.FieldMap;
import retrofit2.http.HeaderMap;
import retrofit2.http.Streaming;

/* loaded from: classes20.dex */
public interface IMallSearchAPi {
    @FormUrlEncoded
    @Streaming
    @POST("https://search.ecombdapi.com/aweme/v2/shop/search/aggregate/shopping/stream/")
    @Priority(3)
    Task<ChunkDataStream<SearchCommodityAggregateResponse>> chunkSearchTask(@FieldMap Map<String, Object> map, @HeaderMap Map<String, String> map2);

    @FormUrlEncoded
    @Streaming
    @POST("https://ecom.ecombdapi.com/aweme/v3/shop/search/aggregate/shopping/stream/")
    @Priority(3)
    Task<ChunkDataStream<ECSearchCommodityResponse>> chunkSearchTaskV3(@FieldMap Map<String, Object> map, @HeaderMap Map<String, String> map2);

    @FormUrlEncoded
    @POST("https://ecom5-normal-lq.ecombdapi.com/aweme/v2/ecom/search/general/inner/realtimepush/")
    Observable<C439101gY> generalSearchInnerInsertObservable(@FieldMap Map<String, Object> map, @HeaderMap Map<String, String> map2);

    @GET("https://search.ecombdapi.com/aweme/v1/ecom/search/feelgood_survey/")
    Observable<C1196470h8E> getSurveyInfoFromEcommerce(@Query("search_id") String str, @Query("search_type") String str2, @Query("search_channel") String str3, @Query("enter_from") String str4);

    @GET("/aweme/v1/search/voice_sug/")
    Observable<VosInitResponse> getVoiceSearchInitParamsObservable(@Query("biz_type") String str);

    @FormUrlEncoded
    @POST("https://search.ecombdapi.com/aweme/v2/ecom/search/order/center/tab/")
    Observable<SearchCommodityTabResponse> searchCommodityTabListObservable(@Field("enter_from") String str, @Field("search_source") String str2, @Field("order_center_tab_type") String str3, @Field("instant_address") String str4, @Field("query") String str5, @Field("device_score") Float f, @Field("exit_guide_id_list") JSONArray jSONArray, @Field("is_tab_filter") Integer num);

    @FormUrlEncoded
    @POST("https://ec.snssdk.com/aftersale/ecom_tool_collapsible")
    Observable<C1181960gkp> searchEcomToolObservable(@FieldMap Map<String, Object> map);

    @FormUrlEncoded
    @POST("https://ecom.snssdk.com/aweme/v2/ecom/search/data/report/")
    Observable<C365601Nj> searchFeelGoodEntranceReport(@FieldMap Map<String, String> map);

    @FormUrlEncoded
    @POST("/aweme/v2/shop/search/aggregate/shopping/")
    Observable<SearchCommodityAggregateResponse> searchObservable(@FieldMap Map<String, Object> map, @HeaderMap Map<String, String> map2);

    @FormUrlEncoded
    @POST("https://ecom.ecombdapi.com/aweme/v3/shop/search/aggregate/shopping/")
    Observable<ECSearchCommodityResponse> searchObservableV3(@FieldMap Map<String, Object> map, @HeaderMap Map<String, String> map2);

    @FormUrlEncoded
    @POST("/aweme/v2/search/store/")
    Observable<C898510Z6o> searchShopObservable(@FieldMap Map<String, Object> map, @HeaderMap Map<String, String> map2);

    @FormUrlEncoded
    @POST("/aweme/v2/shop/search/aggregate/shopping/")
    Task<SearchCommodityAggregateResponse> searchTask(@FieldMap Map<String, Object> map, @HeaderMap Map<String, String> map2);

    @FormUrlEncoded
    @POST("https://ecom.ecombdapi.com/aweme/v3/shop/search/aggregate/shopping/")
    Task<ECSearchCommodityResponse> searchTaskV3(@FieldMap Map<String, Object> map, @HeaderMap Map<String, String> map2);
}
