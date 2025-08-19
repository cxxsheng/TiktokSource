package com.ss.android.ugc.aweme.search.vision.result.v1.model;

import bolts.Task;
import com.bytedance.android.chunkstreamprediction.network.ChunkDataStream;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Priority;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.ECSearchCommodityResponse;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import retrofit2.http.HeaderMap;
import retrofit2.http.Multipart;
import retrofit2.http.Part;
import retrofit2.http.PartMap;
import retrofit2.http.Streaming;

/* loaded from: classes20.dex */
public interface PhotoSearchApiV1 {
    @Streaming
    @POST("https://search.ecombdapi.com/aweme/v3/ecom/search/goods/image/chunk/")
    @Priority(3)
    @Multipart
    Task<ChunkDataStream<ECSearchCommodityResponse>> photoSearchChunk(@Part("image") TypedOutput typedOutput, @Part("image_uri") String str, @Part("image_url") String str2, @Part("detection") String str3, @Part("detection_index") Integer num, @Part("search_id") String str4, @Part("previous_searchid") String str5, @Part("search_source") String str6, @Part("enter_from") String str7, @Part("cursor") int i, @Part("count") int i2, @Part("level") String str8, @Part("aweme_id") String str9, @Part("video_play_time") int i3, @Part("item_play_time") Integer num2, @Part("product_id") String str10, @Part("search_channel") String str11, @Part("sort_params") String str12, @Part("enter_from_second") String str13, @Part("room_id") String str14, @Part("author_id") String str15, @Part("shop_id") String str16, @Part("product_name") String str17, @Part("category_id") String str18, @Part("is_from_preload") Integer num3, @Part("client_engine_extra") String str19, @Part(MiPushMessage.KEY_EXTRA) String str20, @Part("bcm_chain") String str21, @Part("ecom_search_pass_through") String str22, @Part("ecom_search_all_pass_through") String str23, @Part("is_vision_suggest_mode") String str24, @PartMap Map<String, String> map, @HeaderMap Map<String, String> map2, @Part("shown_count") int i4);
}
