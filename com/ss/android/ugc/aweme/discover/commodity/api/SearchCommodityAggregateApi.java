package com.ss.android.ugc.aweme.discover.commodity.api;

import X.C0Z01;
import X.C1224170hqu;
import X.C898510Z6o;
import bolts.Task;
import com.bytedance.android.chunkstreamprediction.network.ChunkDataStream;
import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import com.bytedance.retrofit2.http.Priority;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.ECSearchCommodityResponse;
import com.ss.android.ugc.aweme.discover.tab.SearchCommodityTabResponse;
import io.reactivex.Observable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import org.json.JSONArray;
import retrofit2.http.Field;
import retrofit2.http.FieldMap;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.HeaderMap;
import retrofit2.http.POST;
import retrofit2.http.Streaming;

/* loaded from: classes15.dex */
public final class SearchCommodityAggregateApi {
    public static final Lazy<IRetrofit> LIZ;
    public static final RealApi LIZIZ;
    public static final Map<String, String> LIZJ;

    /* loaded from: classes20.dex */
    public interface RealApi {
        @FormUrlEncoded
        @POST("https://ecom.ecombdapi.com/aweme/v1/ecom/search/goods/image/config/")
        Task<C1224170hqu> photoSearchScanPendantTask(@Field("enter_from") String str, @Field("enter_from_second") String str2, @Field("search_source") String str3, @Field("search_entrance") String str4, @Field("ecom_scene_id") String str5, @Field("client_engine_extra") String str6);

        @Streaming
        @FormUrlEncoded
        @POST("https://search.ecombdapi.com/aweme/v2/shop/search/aggregate/shopping/stream/")
        @Priority(3)
        Task<ChunkDataStream<SearchCommodityAggregateResponse>> searchCommodityChunkListTask(@FieldMap Map<String, String> map, @HeaderMap Map<String, String> map2);

        @Streaming
        @FormUrlEncoded
        @POST("https://ecom.ecombdapi.com/aweme/v3/shop/search/aggregate/shopping/stream/")
        @Priority(3)
        Task<ChunkDataStream<ECSearchCommodityResponse>> searchCommodityChunkListTaskV3(@FieldMap Map<String, String> map, @HeaderMap Map<String, String> map2);

        @FormUrlEncoded
        @POST("https://ecom.ecombdapi.com/aweme/v2/ecom/search/goodscard/dislike/")
        Observable<C0Z01> searchCommodityFeedbackDislikeObservable(@Field("search_result_id") String str, @Field("search_id") String str2, @Field("doc_id") Long l, @Field("doc_type") Integer num, @Field("product_id") String str3, @Field("dislike_info_id") Integer num2);

        @FormUrlEncoded
        @POST("/aweme/v2/shop/search/aggregate/shopping/")
        Task<SearchCommodityAggregateResponse> searchCommodityListTask(@FieldMap Map<String, String> map, @HeaderMap Map<String, String> map2);

        @FormUrlEncoded
        @POST("https://ecom.ecombdapi.com/aweme/v3/shop/search/aggregate/shopping/")
        Task<ECSearchCommodityResponse> searchCommodityListTaskV3(@FieldMap Map<String, String> map, @HeaderMap Map<String, String> map2);

        @FormUrlEncoded
        @POST("https://search.ecombdapi.com/aweme/v2/ecom/search/loadmore/realtimepush/")
        Task<SearchCommodityAggregateResponse> searchCommodityRealTimePushTask(@FieldMap Map<String, String> map, @HeaderMap Map<String, String> map2);

        @FormUrlEncoded
        @POST("https://search.ecombdapi.com/aweme/v2/ecom/search/order/center/tab/")
        Observable<SearchCommodityTabResponse> searchCommodityTabListObservable(@Field("enter_from") String str, @Field("search_source") String str2, @Field("order_center_tab_type") String str3, @Field("instant_address") String str4, @Field("query") String str5, @Field("device_score") Float f, @Field("exit_guide_id_list") JSONArray jSONArray, @Field("is_tab_filter") Integer num);

        @FormUrlEncoded
        @POST("https://ecom.snssdk.com/aweme/v2/ecom/search/marketing/coin_task/read/")
        Task<SearchCommodityCoinTaskBannerResponse> searchMarketingCoinTaskBannerTask(@Field("enter_from") String str, @Field("enter_from_second") String str2, @Field("search_source") String str3, @Field("keyword") String str4);

        @FormUrlEncoded
        @POST("https://ecom.snssdk.com/aweme/v2/ecom/search/marketing/coin_task/report/")
        Task<SearchCommodityCoinTaskBannerResponse> searchMarketingCoinTaskToastTask(@Field("enter_from") String str, @Field("enter_from_second") String str2, @Field("search_source") String str3, @Field("keyword") String str4);

        @FormUrlEncoded
        @POST("aweme/v2/search/store/")
        Task<C898510Z6o> searchShopListTask(@FieldMap Map<String, String> map, @HeaderMap Map<String, String> map2);
    }

    static {
        Lazy<IRetrofit> lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(151));
        LIZ = lazy;
        LIZIZ = (RealApi) lazy.getValue().create(RealApi.class);
        LIZJ = new LinkedHashMap();
    }
}
