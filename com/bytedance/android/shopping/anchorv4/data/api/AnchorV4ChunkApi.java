package com.bytedance.android.shopping.anchorv4.data.api;

import com.bytedance.android.chunkstreamprediction.network.ChunkDataStream;
import com.bytedance.android.shopping.anchorv4.dto.PackResponseDTO;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.Headers;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Streaming;
import com.bytedance.retrofit2.http.Url;
import io.reactivex.Observable;
import java.util.List;
import java.util.Map;

/* loaded from: classes53.dex */
public interface AnchorV4ChunkApi {
    @FormUrlEncoded
    @Headers({"X-nx-chunk:1.0"})
    @POST
    @Streaming
    Observable<ChunkDataStream<PackResponseDTO>> fetchPackChunk(@Url String str, @Field("schema_v2") String str2);

    @FormUrlEncoded
    @Headers({"X-nx-chunk:1.0"})
    @POST
    @Streaming
    Observable<ChunkDataStream<PackResponseDTO>> fetchPackChunk(@Url String str, @Field("user_id") String str2, @Field("sec_user_id") String str3, @Field("author_id") String str4, @Field("author_open_id") String str5, @Field("sec_author_id") String str6, @Field("promotion_ids") List<String> list, @Field("item_id") String str7, @Field("enter_from") String str8, @Field("meta_param") String str9, @Field("width") Integer num, @Field("height") Integer num2, @Field("rank_id") String str10, @Field("internal_feed_ab") Integer num3, @Field("source_type") String str11, @Field("qianchuan_ab") String str12, @Field("use_new_price") Integer num4, @Field("cps_track") String str13, @Field("user_addr_id") String str14, @Field("marketing_channel") String str15, @Field("gps_on") Integer num5, @Field("product_id") String str16, @Field("creative_id") String str17, @Field("promotion_id") String str18, @Field("bff_type") int i, @Field("ui_params") String str19, @FieldMap Map<String, String> map, @FieldMap Map<String, String> map2, @Field("same_product_scene") Integer num6, @Field("is_preload_req") Boolean bool, @Field("slice_sdk_version") String str20, @Field("channel_id") String str21, @Field("channel_type") Integer num7, @Field("biz_campaign_type") String str22, @Field("full_resp") Boolean bool2, @Field("ngroup_buy_token") String str23, @Field("ecom_sdk_version") String str24);
}
