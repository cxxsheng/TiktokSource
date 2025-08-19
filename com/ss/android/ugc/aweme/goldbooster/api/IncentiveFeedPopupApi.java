package com.ss.android.ugc.aweme.goldbooster.api;

import X.C1139710feg;
import X.C963110b3q;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.QueryMap;
import io.reactivex.Observable;
import java.util.Map;

/* loaded from: classes19.dex */
public interface IncentiveFeedPopupApi {
    @GET("/douyin/incentive/feed/popup/get/")
    Observable<C1139710feg<C963110b3q>> getIncentivePopup(@Query("invite_status") Integer num, @Query("enter_from") String str, @Query("lost_user") Integer num2, @Query("need_luck_draw") Integer num3, @Query("luckydog_token") String str2);

    @POST("/douyin/incentive/feed/popup/report/")
    Observable<C1139710feg<C963110b3q>> postIncentivePopup(@QueryMap Map<String, String> map);
}
