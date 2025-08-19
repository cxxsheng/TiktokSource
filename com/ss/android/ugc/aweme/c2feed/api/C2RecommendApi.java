package com.ss.android.ugc.aweme.c2feed.api;

import X.C1290650ja8;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.ExtraInfo;
import com.bytedance.retrofit2.http.Header;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Priority;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.retrofit2.http.Streaming;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public interface C2RecommendApi {
    public static final Companion LIZ = Companion.LIZ;

    @POST("/aweme/v2/fall/feed/")
    @Priority(3)
    @Streaming
    Call<C1290650ja8> fetchC2RecommendListChunk(@Header("x-nx-chunk") String str, @Header("Use-Fall-Stream") Boolean bool, @Header("Use-Fall-Stream-Mini") Boolean bool2, @Query("type") Integer num, @Query("max_cursor") Long l, @Query("min_cursor") Long l2, @Query("count") Integer num2, @Query("feed_style") Integer num3, @Query("aweme_id") String str2, @Query("volume") Double d, @Query("pull_type") Integer num4, @Query("address_book_access") Integer num5, @Query("gps_access") Integer num6, @Query("screen_type") Integer num7, @Query("recent_items") String str3, @Header("Cookie") String str4, @Query("mock_info") String str5, @Query("is_preload") Boolean bool3, @Query("feed_type") int i, @Query("latest_clicked_ids") String str6, @Query("enter_from_aweme_id") String str7, @Query("inner_latest_finished_ids") String str8, @Query("last_2h_dislike_ids") String str9, @Query("is_last_feed_clicked") Boolean bool4, @Query("inner_req_index") Integer num8, @Query("inner_latest_item_num") Integer num9, @Query("use_cache_type") int i2, @Query("is_outer_first_req") Boolean bool5, @Query("video_cover_shrink") String str10, @Query("refresh_type") Integer num10, @Query("cache_item_ids") String str11, @Query("need_related_gid") String str12, @Body JsonObject jsonObject, @QueryMap HashMap<String, Object> map, @ExtraInfo Object obj);

    @POST("/aweme/v2/fall/feed/")
    @Priority(3)
    Call<FeedItemList> fetchC2RecommendListPost(@Query("type") Integer num, @Query("max_cursor") Long l, @Query("min_cursor") Long l2, @Query("count") Integer num2, @Query("feed_style") Integer num3, @Query("aweme_id") String str, @Query("volume") Double d, @Query("pull_type") Integer num4, @Query("address_book_access") Integer num5, @Query("gps_access") Integer num6, @Query("screen_type") Integer num7, @Query("recent_items") String str2, @Header("Cookie") String str3, @Query("mock_info") String str4, @Query("is_preload") Boolean bool, @Query("feed_type") int i, @Query("latest_clicked_ids") String str5, @Query("enter_from_aweme_id") String str6, @Query("inner_latest_finished_ids") String str7, @Query("last_2h_dislike_ids") String str8, @Query("is_last_feed_clicked") Boolean bool2, @Query("inner_req_index") Integer num8, @Query("inner_latest_item_num") Integer num9, @Query("use_cache_type") int i2, @Query("is_outer_first_req") Boolean bool3, @Query("video_cover_shrink") String str9, @Query("refresh_type") Integer num10, @Query("cache_item_ids") String str10, @Query("need_related_gid") String str11, @Body JsonObject jsonObject, @QueryMap HashMap<String, Object> map, @ExtraInfo Object obj);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<C2RecommendApi> LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS325S0000000_27.get$arr$(470));

        public static C2RecommendApi LIZ() {
            C2RecommendApi value = LIZIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "<get-feedApi>(...)");
            return value;
        }
    }
}
