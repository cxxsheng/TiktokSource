package com.ss.android.ugc.aweme.flashmob.detail;

import X.C1302020jsT;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.detail.model.BatchDetailList;
import io.reactivex.Observable;
import kotlinx.coroutines.Deferred;

/* loaded from: classes22.dex */
public interface FlashMobDetailApi {
    public static final C1302020jsT LIZ = C1302020jsT.LIZ;

    @FormUrlEncoded
    @POST("/aweme/v1/flashmob/collect/add/")
    Observable<BaseResponse> addCollect(@Field("flash_mob_id") String str, @Field("flash_mob_title") String str2, @Field("trends_id") String str3, @Field("music_id") String str4, @Field("ug_id") Long l, @Field("original_material") String str5, @Field("original_item_id") String str6, @Field("major_ug_id") Long l2, @Field("minor_ug_id") Long l3, @Field("collect_material") String str7, @Field("collect_valid") Integer num);

    @GET("/aweme/v1/flashmob/status/")
    Observable<FlashMobCollectResponse> checkCollectStatus(@Query("flash_mob_id") String str);

    @FormUrlEncoded
    @POST("/aweme/v1/flashmob/collect/delete/")
    Observable<BaseResponse> deleteCollect(@Field("flash_mob_id") String str, @Field("trends_id") String str2, @Field("music_id") String str3, @Field("ug_id") Long l, @Field("major_ug_id") Long l2, @Field("minor_ug_id") Long l3);

    @GET("/aweme/v1/multi/aweme/detail/")
    Observable<BatchDetailList> getAwemeByIds(@Query("aweme_ids") String str, @Query("request_source") int i);

    @GET("/aweme/v1/flashmob/aweme/")
    Observable<FlashMobDetailResponse> getFlashMobDetail(@Query("flash_mob_id") String str, @Query("aweme_id") String str2, @Query("enter_from") String str3, @Query("cursor") long j, @Query("count") int i, @Query("need_challenge_tag") int i2, @Query("is_pre_load") int i3, @Query("source") int i4, @Query("need_collect_status") boolean z);

    @GET("/aweme/v1/flashmob/aweme/")
    Deferred<FlashMobDetailResponse> getFlashMobDetailData(@Query("flash_mob_id") String str, @Query("cursor") long j, @Query("count") int i, @Query("need_challenge_tag") int i2, @Query("is_pre_load") int i3);
}
