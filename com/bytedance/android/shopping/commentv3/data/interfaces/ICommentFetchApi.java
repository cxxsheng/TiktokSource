package com.bytedance.android.shopping.commentv3.data.interfaces;

import X.C15SY;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.retrofit2.http.Url;
import io.reactivex.Observable;
import java.util.List;
import java.util.Map;

/* loaded from: classes38.dex */
public interface ICommentFetchApi {
    public static final C15SY LIZ = C15SY.LIZ;

    @GET
    Observable<String> fetchGet(@Url String str, @QueryMap Map<String, Object> map);

    @POST
    Observable<String> fetchPost(@Url String str, @QueryMap Map<String, Object> map);

    @GET("/comment/v2/shop/promotion/comments/v2")
    Observable<CommentResponse> fetchProductComment(@QueryMap Map<String, Object> map, @Query("sku_spec_name") List<String> list, @Query("top_comment_ids") List<String> list2);

    @GET("/comment/v2/shop/promotion/shop_comments/v2")
    Observable<CommentResponse> fetchShopComment(@QueryMap Map<String, Object> map);
}
