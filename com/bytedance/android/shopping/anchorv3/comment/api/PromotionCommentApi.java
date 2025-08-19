package com.bytedance.android.shopping.anchorv3.comment.api;

import com.bytedance.android.ec.model.response.PostSurveyDTO;
import com.bytedance.android.ec.model.response.PromotionCommentActionDTO;
import com.bytedance.android.ec.model.response.PromotionCommentTagsDTO;
import com.bytedance.android.ec.model.response.PromotionCommentsDTO;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import java.util.List;

/* loaded from: classes38.dex */
public interface PromotionCommentApi {
    @GET("/aweme/v2/shop/promotion/comments/")
    Observable<PromotionCommentsDTO> getCommentList(@Query("product_id") long j, @Query("cursor") long j2, @Query("count") long j3, @Query("stat_id") long j4, @Query("tag_id") long j5, @Query("kol_id") long j6, @Query("from_kol_id") long j7, @Query("survey_ids") String str, @Query("filter") String str2, @Query("sku_spec_name") String str3, @Query("sort_type") Integer num, @Query("top_comment_ids") List<String> list, @Query("need_adapt_addr") Integer num2, @Query("show_order_stat") int i, @Query("is_similar_data") Integer num3, @Query(MiPushMessage.KEY_EXTRA) String str4, @Query("tag_version") long j8);

    @GET("/aweme/v2/shop/promotion/comments/page/")
    Observable<PromotionCommentTagsDTO> getCommentTags(@Query("product_id") long j, @Query("kol_id") long j2, @Query("from_kol_id") long j3, @Query("sku_spec_name") String str, @Query("stat_id") long j4, @Query(MiPushMessage.KEY_EXTRA) String str2);

    @GET("/aweme/v2/shop/promotion/comments/")
    Observable<PromotionCommentsDTO> getMeaninglessCommentList(@Query("product_id") long j, @Query("cursor") long j2, @Query("count") long j3, @Query("kol_id") long j4, @Query("from_kol_id") long j5, @Query("survey_ids") String str, @Query("filter") String str2, @Query("stat_id") long j6, @Query("sku_spec_name") String str3, @Query(MiPushMessage.KEY_EXTRA) String str4, @Query("tag_version") long j7);

    @FormUrlEncoded
    @POST("/aweme/v2/shop/promotion/comments_survey/post/")
    Observable<PostSurveyDTO> postSurvey(@Field("survey_id") String str, @Field("user_id") String str2, @Field("product_id") String str3, @Field("status") int i, @Field(MiPushMessage.KEY_CONTENT) String str4, @Field("event_type") int i2);

    @FormUrlEncoded
    @POST("/aweme/v2/shop/promotion/comments_survey/post/")
    Observable<PostSurveyDTO> postSurveyV2(@Field("survey_id") String str, @Field("survey_scene") int i, @Field("option_code") int i2, @Field("sub_option_code_list") String str2, @Field(MiPushMessage.KEY_CONTENT) String str3, @Field("ecom_group_type") String str4, @Field("source_method") String str5, @Field("carrier_source") String str6, @Field("store_type") String str7);

    @GET("/aweme/v2/shop/promotion/comment/action/")
    Observable<PromotionCommentActionDTO> syncCommentAction(@Query("comment_id") long j, @Query("action") long j2);
}
