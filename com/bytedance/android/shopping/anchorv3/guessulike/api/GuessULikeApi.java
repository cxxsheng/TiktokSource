package com.bytedance.android.shopping.anchorv3.guessulike.api;

import X.C325040Chv;
import com.bytedance.android.shopping.anchorv3.guessulike.model.GuessULikeResponseDTO;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes53.dex */
public interface GuessULikeApi {
    public static final C325040Chv LIZ = C325040Chv.LIZ;

    @GET("https://ecom.snssdk.com/aweme/v2/commerce/common/favorite/feed")
    Observable<GuessULikeResponseDTO> fetchRecommendData(@Query("product_id") String str, @Query("count") int i, @Query("page_num") int i2, @Query("page_name") String str2, @Query("cursor") int i3, @Query("feedbacks") String str3, @Query("filters") String str4, @Query("enter_from") String str5, @Query("internal_feed_ab") Integer num, @Query("meta_param") String str6, @Query("product_is_invalid") boolean z, @Query("use_new_price") Integer num2, @Query("width") Integer num3, @Query("height") Integer num4, @Query("author_id") String str7, @Query("shop_id") String str8, @Query("item_id") String str9, @Query("ecom_scene_id") String str10, @Query("force_insert_type_list") String str11, @Query("pdp_session_id") String str12);
}
