package com.ss.android.ugc.aweme.payment.adcharge;

import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.playlet.api.CampaignAdExtra;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes21.dex */
public final class ADChargeAPI {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1328));

    /* loaded from: classes28.dex */
    public interface API {
        @FormUrlEncoded
        @POST("/webcast/paid/get_send_award_config/")
        Object getAdChargeConfig(@Field("spu_id") String str, @Field("sku_id") String str2, @Field("ad_watch_count") int i, @Field("content_id") String str3, @Field("timestamp") long j, @Field("certificate") String str4, @Field("ad_from_biz_type") String str5, @Field(Scene.SCENE_SERVICE) String str6, @Field("from_entry") String str7, @Field("source") String str8, @Field("current_source") String str9, @Field("pre_current_episode") long j2, @Field("is_related_bar") int i2, @Field("campaign_ad_extra") CampaignAdExtra campaignAdExtra, @Field("continue_broadcast_episode") long j3, @Field("is_free_watch_btn") int i3, @Field("strategy_type") int i4, Continuation<? super GetSendAwardConfigResponse> continuation);

        @GET("/webcast/paid/playlet_detail_guide")
        Observable<PlayletDetailGuideResponse> getPlayletDetailGuide(@Query("series_id") String str, @Query("content_id") String str2, @Query("current_episode") long j, @Query("source") String str3, @Query("pre_current_episode") long j2, @Query("is_related_bar") int i, @Query("campaign_ad_extra") CampaignAdExtra campaignAdExtra, @Query("continue_broadcast_episode") long j3, @Query("is_free_watch_btn") int i2);

        @FormUrlEncoded
        @POST("/webcast/paid/report_ad_viewing/")
        Object reportAdViewing(@Field("timestamp") long j, @Field("creator_id") String str, @Field("spu_id") String str2, @Field("sku_id") String str3, @Field("current_content_id") String str4, @Field("current_parent_content_id") String str5, @Field("biz_type") int i, @Field("rit_id") int i2, @Field("ad_from") String str6, @Field("enter_from") String str7, @Field("previous_page") String str8, @Field("log_extra") String str9, Continuation<? super BaseResponse> continuation);

        @FormUrlEncoded
        @POST("/webcast/paid/send_award/")
        Object requestSendAward(@Field("send_award_configs") String str, @Field("ad_create_id") String str2, @Field(MiPushMessage.KEY_EXTRA) String str3, @Field("ad_from_biz_type") String str4, @Field("content_id") String str5, @Field("ad_watch_count") int i, @Field("current_episode_rank") int i2, @Field("parent_content_id") String str6, @Field("from_entry") String str7, @Field("campaign_ad_extra") CampaignAdExtra campaignAdExtra, @Field("page") int i3, Continuation<? super SendAwardResponse> continuation);
    }
}
