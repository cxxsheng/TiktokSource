package com.ss.android.ugc.aweme.marketing.impl.model;

import X.C08EH;
import X.C1112900exR;
import X.C367201Nz;
import X.C383701Ui;
import X.C969700bET;
import com.bytedance.android.ug.legacy.api.desktopguide.SceneStrategyData;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Header;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes19.dex */
public interface ShopWidgetInfoApi {
    @POST("/marketing/reach/widget/apply_coin")
    Observable<C367201Nz> applyCoin();

    @GET("/growth/marketing_express/mobile_widget")
    Observable<C383701Ui> getEcomMobileWidgetResponse(@Query("session") String str, @Query("install_time") Long l, @Query("install_channel") String str2);

    @GET("/marketing/reach/widget")
    Observable<C969700bET> getEcomMobileWidgetResponseV2(@Query("widget_config_key") String str, @Query("session") String str2, @Query("install_time") Long l, @Query("install_channel") String str3, @Query("last_click_time") String str4);

    @POST("/marketing/reach/widget")
    Observable<C969700bET> getEcomMobileWidgetResponseV2POST(@Body C1112900exR c1112900exR);

    @GET("/growth/marketing_express/mobileWidgetInstallGuide")
    Observable<C08EH> getWidgetGuideResponse();

    @FormUrlEncoded
    @POST("/marketing/reach/widget/desktop_component")
    Observable<SceneStrategyData> requestSceneStrategyConfig(@Header("x-tt-request-tag") String str, @Field("business_id") String str2, @Field("data") String str3, @Query("brand_sys_version") int i);
}
