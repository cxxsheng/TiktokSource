package com.bytedance.android.shopping.anchorv3.comment.api;

import com.bytedance.android.ec.model.response.PromotionCommentTagsDTO;
import com.bytedance.android.ec.model.response.PromotionCommentsDTO;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;

/* loaded from: classes38.dex */
public interface ShopCommentApi {
    @GET("/aweme/v2/shop/promotion/shop_comments")
    Observable<PromotionCommentsDTO> getCommentList(@Query("shop_id") long j, @Query("product_id") long j2, @Query("cursor") long j3, @Query("count") long j4, @Query("stat_id") long j5, @Query("tag_id") long j6, @Query("sort_type") Integer num, @Query("need_adapt_addr") Integer num2, @Query("filter") String str, @Query(MiPushMessage.KEY_EXTRA) String str2, @Query("tag_version") long j7);

    @GET("/aweme/v2/shop/promotion/shop_comments/page")
    Observable<PromotionCommentTagsDTO> getCommentTags(@Query("shop_id") long j, @Query("product_id") long j2, @Query("stat_id") long j3, @Query(MiPushMessage.KEY_EXTRA) String str);

    @GET("/aweme/v2/shop/promotion/shop_comments")
    Observable<PromotionCommentsDTO> getMeaninglessCommentList(@Query("shop_id") long j, @Query("product_id") long j2, @Query("cursor") long j3, @Query("count") long j4, @Query("stat_id") long j5, @Query("filter") String str, @Query("need_adapt_addr") Integer num, @Query(MiPushMessage.KEY_EXTRA) String str2, @Query("tag_version") long j6);
}
