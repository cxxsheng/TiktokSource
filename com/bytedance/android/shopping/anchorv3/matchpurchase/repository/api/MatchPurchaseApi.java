package com.bytedance.android.shopping.anchorv3.matchpurchase.repository.api;

import X.C342860DPl;
import com.bytedance.android.shopping.anchorv3.matchpurchase.repository.dto.MatchPurchaseDynamicResponseDTO;
import com.bytedance.android.shopping.anchorv3.matchpurchase.repository.dto.MatchPurchaseResponseDTO;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes53.dex */
public interface MatchPurchaseApi {
    public static final C342860DPl LIZ = C342860DPl.LIZ;

    @GET("https://ecom.snssdk.com/v1/item/detail/combination/page")
    Observable<MatchPurchaseResponseDTO> getMatchPurchaseInfo(@Query("combination_ids") String str, @Query("kol_id") String str2, @Query("enter_from") String str3, @Query("meta_params") String str4, @Query("cps_track") String str5, @Query("marketing_channel") String str6, @Query("combination_promotion_list") String str7, @Query("product_id") String str8, @Query("promotion_id") String str9, @Query("request_additions") String str10);

    @GET("https://ecom.snssdk.com/v1/item/detail/combination/page/dynamic")
    Observable<MatchPurchaseDynamicResponseDTO> getMatchPurchaseInfoDynamic(@Query("combination_id") String str, @Query("kol_id") String str2, @Query("enter_from") String str3, @Query("meta_params") String str4, @Query("cps_track") String str5, @Query("marketing_channel") String str6, @Query("selected_skus") String str7, @Query("product_id") String str8, @Query("promotion_id") String str9, @Query("request_additions") String str10, @Query("combination_promotion_list") String str11);
}
