package com.ss.android.ugc.aweme.payment.api;

import X.C608602Iv;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.playlet.api.CampaignAdExtra;
import com.ss.ttm.player.MediaPlayer;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.POST;

/* loaded from: classes42.dex */
public final class PaymentADChargeAPI {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE));

    /* loaded from: classes28.dex */
    public interface API {
        @FormUrlEncoded
        @POST("/webcast/paid/get_send_award_config/")
        Observable<GetSendAwardConfigResponse> getAdChargeConfig(@Field("spu_id") String str, @Field("sku_id") String str2, @Field("ad_watch_count") int i, @Field("content_id") String str3, @Field("timestamp") long j, @Field("certificate") String str4, @Field("ad_from_biz_type") String str5, @Field("source") String str6, @Field("current_source") String str7, @Field("previous_page") String str8, @Field("pre_current_episode") long j2, @Field("is_related_bar") int i2, @Field("campaign_ad_extra") CampaignAdExtra campaignAdExtra, @Field("continue_broadcast_episode") long j3, @Field("is_free_watch_btn") int i3, @Field("strategy_type") int i4, @Field("parent_content_id") String str9, @Field("ent_paid_ug_param") String str10, @Field("biz_type") int i5, @Field("advertise_param") String str11);

        @FormUrlEncoded
        @POST("/webcast/paid/get_send_award_config_list/")
        Observable<GetSendAwardConfigResponseV2> getAdChargeConfigV2(@Field("spu_id") String str, @Field("sku_id") String str2, @Field("content_id") String str3, @Field("timestamp") long j, @Field("certificate") String str4, @Field("ad_from_biz_type") String str5, @Field("strategy_type") int i, @Field("cursor") long j2, @Field("ad_watch_count") int i2, @Field("pre_current_episode") long j3, @Field("is_related_bar") int i3, @Field("continue_broadcast_episode") long j4, @Field("is_free_watch_btn") int i4, @Field("source") String str6, @Field("current_source") String str7, @Field("previous_page") String str8, @Field("campaign_ad_extra") CampaignAdExtra campaignAdExtra, @Field("parent_content_id") String str9, @Field("ent_paid_ug_param") String str10, @Field("biz_type") int i5, @Field("advertise_param") String str11);

        @FormUrlEncoded
        @POST("/webcast/paid/get_product_right/")
        Observable<C608602Iv> getProductRight(@Field("spu_id") String str, @Field("biz") int i, @Field("field_type") int i2, @Field("field_ids") String str2, @Field("sub_ids") String str3);

        @FormUrlEncoded
        @POST("/webcast/paid/report_ad_viewing/")
        Observable<BaseResponse> reportAdViewing(@Field("timestamp") long j, @Field("creator_id") String str, @Field("spu_id") String str2, @Field("sku_id") String str3, @Field("current_content_id") String str4, @Field("current_parent_content_id") String str5, @Field("biz_type") int i, @Field("rit_id") int i2, @Field("ad_from") String str6, @Field("enter_from") String str7, @Field("previous_page") String str8, @Field("log_extra") String str9);

        @FormUrlEncoded
        @POST("/webcast/paid/report_watch_time/")
        Observable<BaseResponse> reportWatchTime(@Field("spu_id") String str, @Field("sku_id") String str2, @Field("episode_rank") String str3, @Field("biz_type") int i, @Field("duration") long j, @Field("start_time") long j2, @Field("end_time") long j3);

        @FormUrlEncoded
        @POST("/webcast/paid/send_award/")
        Observable<SendAwardResponse> requestSendAward(@Field("send_award_configs") String str, @Field("ad_create_id") String str2, @Field(MiPushMessage.KEY_EXTRA) String str3, @Field("ad_from_biz_type") String str4, @Field("content_id") String str5, @Field("ad_watch_count") int i, @Field("current_episode_rank") int i2, @Field("parent_content_id") String str6, @Field("biz_type") int i3, @Field("from_entry") String str7, @Field("strategy_type") int i4, @Field("campaign_ad_extra") CampaignAdExtra campaignAdExtra, @Field("page") int i5, @Field("record_id") String str8, @Field("ent_paid_ug_param") String str9, @Field("advertise_param") String str10);
    }

    public static API LIZ() {
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (API) value;
    }
}
