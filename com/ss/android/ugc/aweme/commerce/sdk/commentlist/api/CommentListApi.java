package com.ss.android.ugc.aweme.commerce.sdk.commentlist.api;

import X.C1047040dFD;
import com.bytedance.android.ec.model.response.PromotionCommentActionDTO;
import com.bytedance.android.ec.model.response.PromotionCommentsDTO;
import com.bytedance.retrofit2.http.ExtraInfo;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.comment.model.BaseCommentResponse;
import com.ss.android.ugc.aweme.comment.model.CommentItemList;
import io.reactivex.Observable;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes18.dex */
public interface CommentListApi {
    public static final C1047040dFD LIZ = C1047040dFD.LIZ;

    @FormUrlEncoded
    @POST("https://aweme.snssdk.com/aweme/v1/comment/delete/")
    Observable<BaseCommentResponse> deleteComment(@Field("cid") String str, @Field("channel_id") int i);

    @GET("https://aweme.snssdk.com/aweme/v2/shop/promotion/comments/")
    Observable<PromotionCommentsDTO> getCommentList(@Query("product_id") long j, @Query("cursor") long j2, @Query("count") long j3, @Query("stat_id") long j4, @Query("kol_id") long j5, @Query("from_kol_id") String str, @Query("from_scene") String str2, @Query("insert_ids") String str3, @Query("top_comment_ids") String str4, @Query("need_aweme_reply") Integer num, @Query("anchor_comment_extra") String str5);

    @GET("https://aweme.snssdk.com/aweme/v2/comment/list/")
    Observable<CommentItemList> loadMoreComments(@retrofit2.http.Query("aweme_id") String str, @retrofit2.http.Query("cursor") long j, @retrofit2.http.Query("count") int i, @retrofit2.http.Query("insert_ids") String str2, @retrofit2.http.Query("address_book_access") Integer num, @retrofit2.http.Query("gps_access") Integer num2, @retrofit2.http.Query("forward_page_type") int i2, @retrofit2.http.Query("ad_creative_id") Long l, @retrofit2.http.Query("channel_id") int i3, @retrofit2.http.Query("city") String str3, @retrofit2.http.Query("hotsoon_filtered_count") int i4, @retrofit2.http.Query("hotsoon_has_more") int i5, @retrofit2.http.Query("follower_count") Integer num3, @retrofit2.http.Query("is_familiar") Integer num4, @retrofit2.http.Query("page_source") int i6, @retrofit2.http.Query("user_avatar_shrink") String str4, @retrofit2.http.Query("aweme_author") String str5, @retrofit2.http.Query("item_type") int i7, @ExtraInfo Object obj, @retrofit2.http.Query("comment_aggregation") int i8, @retrofit2.http.Query("top_query_word") String str6, @retrofit2.http.Query("is_preload") int i9, @retrofit2.http.Query("favorite_comment_timestamp") Long l2, @retrofit2.http.Query("group_id") Long l3, @retrofit2.http.Query("service_id") Integer num5, @retrofit2.http.Query("comment_scene") Integer num6, @retrofit2.http.Query("is_24_story") Integer num7, @retrofit2.http.Query("aweme_type") Integer num8);

    @GET("https://aweme.snssdk.com/aweme/v2/shop/promotion/comment/action/")
    Observable<PromotionCommentActionDTO> syncCommentAction(@Query("comment_id") long j, @Query("action") long j2);
}
