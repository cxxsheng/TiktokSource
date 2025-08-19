package com.ss.android.ugc.aweme.marketing.impl.iconwidget.coupon;

import X.C2034707rK;
import X.C364601Mz;
import X.C405490FoO;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.scene.Scene;
import io.reactivex.Observable;

/* loaded from: classes45.dex */
public interface ShopIconCouponPopupApi {
    @POST("/marketing/reach/widget/check_show_prize")
    Observable<Object> check(@Body C2034707rK c2034707rK);

    @GET("/growth/marketing_express/data_view")
    Observable<C364601Mz> getCouponPreviewResponseData(@Query(Scene.SCENE_SERVICE) int i, @Query("resource_slot") String str);

    @POST("/marketing/reach/widget/report_show_prize")
    Observable<Object> notifyServe(@Body C405490FoO c405490FoO);
}
