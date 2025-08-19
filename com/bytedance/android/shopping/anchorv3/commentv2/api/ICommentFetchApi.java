package com.bytedance.android.shopping.anchorv3.commentv2.api;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import java.util.List;

/* loaded from: classes38.dex */
public interface ICommentFetchApi {
    @GET("/comment/v2/shop/promotion/comments/v2")
    Observable<CommentResponse> fetchProductCommentData(@Query("product_id") long j, @Query("cursor") long j2, @Query("count") long j3, @Query("stat_id") long j4, @Query("tag_id") long j5, @Query("kol_id") long j6, @Query("from_scene") String str, @Query("from_kol_id") long j7, @Query("sku_spec_name") List<String> list, @Query("filter") String str2, @Query("sort_type") Integer num, @Query("is_similar_data") Integer num2, @Query("top_comment_ids") List<String> list2, @Query("show_order_stat") int i, @Query("need_adapt_addr") Integer num3, @Query("need_page") int i2, @Query("context_info") String str3, @Query(MiPushMessage.KEY_EXTRA) String str4, @Query("tag_version") long j8, @Query("previous_page") String str5);

    @GET("/comment/v2/shop/promotion/shop_comments/v2")
    Observable<CommentResponse> fetchShopCommentData(@Query("shop_id") long j, @Query("product_id") long j2, @Query("cursor") long j3, @Query("count") long j4, @Query("stat_id") long j5, @Query("tag_id") long j6, @Query("sort_type") Integer num, @Query("filter") String str, @Query("need_adapt_addr") Integer num2, @Query("need_page") int i, @Query("context_info") String str2, @Query(MiPushMessage.KEY_EXTRA) String str3, @Query("tag_version") long j7, @Query("previous_page") String str4);
}
