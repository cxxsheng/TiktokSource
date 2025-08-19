package com.ss.android.ugc.aweme.bizmodule.c2feed.feed.api;

import com.bytedance.locallife.aweme.groupon.basic.interceptor.NearbyDualFeedNetRetryInterceptor;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.LiveCardInfoRequest;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.LiveCardInfoResponse;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.scene.Scene;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.api.NearbyFeedItemList;
import io.reactivex.Observable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes17.dex */
public final class NearbyDualFeedApi {
    public static final NearbyDualFeedNetRetryInterceptor LIZ = new NearbyDualFeedNetRetryInterceptor();
    public static final Lazy<RetrofitApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(316));

    public interface RetrofitApi {
        @GET("/aweme/v1/nearby/feed_in/")
        ListenableFuture<NearbyFeedItemList> fetchGuessLikeFeedForInner(@Query("pull_type") int i, @Query("source") int i2, @Query(Scene.SCENE_SERVICE) String str, @Query("location_permission") int i3, @Query("out_item_info") String str2, @Query("load_brush") int i4, @Query("groupon_session_id") String str3, @Query("enter_from") String str4, @Query("enter_method") String str5, @QueryMap Map<String, Object> map);

        @GET("/aweme/v1/nearby/aweme/detail/")
        ListenableFuture<NearbyFeedItemList> fetchGuessLikeInnerDetail(@Query("aweme_ids") String str, @Query("location_permission") int i, @Query("source") Integer num, @Query(Scene.SCENE_SERVICE) String str2, @Query("detail_request_message") String str3, @QueryMap Map<String, Object> map);

        @GET("/aweme/v1/nearby/feed_dual/")
        Observable<NearbyFeedItemList> fetchNearbyFeed(@Query("source") int i, @Query("location_permission") int i2, @Query("first_pull_scene") int i3, @Query("pull_type") int i4, @Query("local_cache_aweme_ids") String str, @Query("feed_origin_gid_info") String str2, @Query("city") String str3, @Query("districts_code") String str4, @Query("roam_city_name") String str5, @Query("roam_city_code") String str6, @Query("guide_param") String str7, @Query("load_brush") int i5, @Query("tab_name") String str8, @Query("nearby_app_session") String str9, @Query("video_cover_shrink") String str10, @Query("user_avatar_shrink") String str11, @Query("switch_pull_type") int i6, @Query("feed_feature_channel") String str12, @Query("no_derated") int i7, @Query("using_cache") int i8, @Query("feed_debug_insert_list") String str13, @Query("life_mall_track_params") String str14, @Query("float_info") String str15);

        @GET("/aweme/v1/nearby/feed_in/")
        ListenableFuture<NearbyFeedItemList> fetchNearbyFeedForInner(@Query("pull_type") int i, @Query("source") int i2, @Query("location_permission") int i3, @Query("out_item_info") String str, @Query("city") String str2, @Query("roam_city_name") String str3, @Query("roam_city_code") String str4, @Query("ecom_page_name") String str5, @Query("feed_origin_gid_info") String str6, @Query("feed_feature_channel") String str7, @Query("page_type") int i4, @Query("groupon_session_id") String str8, @Query("enter_from") String str9, @Query("feed_debug_insert_list") String str10, @Query("enter_method") String str11, @Query("feed_tab_id") Integer num);

        @GET("/aweme/v1/nearby/feed_cache/")
        Observable<NearbyFeedItemList> fetchNearbyFeedForInnerCache(@Query("source") int i, @Query("location_permission") int i2, @Query("city") String str, @Query("roam_city_name") String str2, @Query("roam_city_code") String str3);

        @GET("/aweme/v1/nearby/aweme/detail/")
        ListenableFuture<NearbyFeedItemList> fetchNearbyInnerDetail(@Query("aweme_ids") String str, @Query("location_permission") int i, @Query("source") Integer num, @Query("page_type") Integer num2);

        @POST("/aweme/v1/life/mall/feed/live_card/")
        Observable<LiveCardInfoResponse> getLiveCardInfo(@Query("location_permission") int i, @Body LiveCardInfoRequest liveCardInfoRequest);
    }
}
