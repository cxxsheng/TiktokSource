package com.bytedance.android.window.shop.innerflow.repo;

import X.C0NU3;
import com.bytedance.android.window.shop.innerflow.entity.dto.ECShopInnerFlowCartInfoDTO;
import com.bytedance.android.window.shop.innerflow.entity.dto.ECShopInnerFlowDTO;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public interface ECWindowInnerFlowApi {
    public static final C0NU3 LIZ = C0NU3.LIZ;

    @GET("/window/innerflow/header/")
    Object getInnerFlowCartInfo(Continuation<? super ECShopInnerFlowCartInfoDTO> continuation);

    @GET("/window/innerflow/component/")
    Observable<ECWindowInnerFlowComponentDTO> getInnerFlowComponent(@Query("sec_author_id") String str, @Query("component_type") int i, @Query("pass_through_api") String str2);

    @GET("/window/innerflow/")
    Object getInnerFlowData(@Query("sec_author_id") String str, @Query("inner_flow_type") int i, @Query("custom_ids") String str2, @Query("promotion_id") String str3, @Query("filter_promotion_ids") String str4, @Query("cursor") long j, @Query("size") Integer num, @Query("pass_through_api") String str5, @Query("sort_type") Long l, @Query("sort") Integer num2, Continuation<? super ECShopInnerFlowDTO> continuation);
}
