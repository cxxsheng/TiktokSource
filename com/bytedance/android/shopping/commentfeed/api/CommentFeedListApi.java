package com.bytedance.android.shopping.commentfeed.api;

import X.C0DX8;
import com.bytedance.android.shopping.commentfeed.model.CommentListResponse;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes53.dex */
public interface CommentFeedListApi {
    public static final C0DX8 LIZ = C0DX8.LIZ;

    @GET("https://aweme.snssdk.com/aweme/v2/shop/promotion/comments/selected_list")
    Observable<CommentListResponse> getCommentList(@Query("product_id") String str, @Query("count") long j, @Query("cursor") long j2, @Query("entrance") String str2, @Query("need_adapt_addr") int i);
}
