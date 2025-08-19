package com.ss.android.ugc.aweme.goldbooster.api;

import X.C1139710feg;
import X.C1141870fiA;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Header;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.QueryMap;
import io.reactivex.Observable;
import java.util.HashMap;

/* loaded from: classes19.dex */
public interface ILuckDrawRequest {
    @GET("/luckycat/aweme/v1/task/luck_draw")
    Observable<C1139710feg<C1141870fiA>> getLuckDraw(@Query("enter_from") String str, @Query("launch_method") String str2, @Query("is_first_coldstart") int i, @Query("lost_user") int i2, @Header("x-tt-request-tag") String str3);

    @GET("/luckycat/aweme/v1/task/luck_draw")
    Observable<C1139710feg<C1141870fiA>> getLuckDraw(@Query("enter_from") String str, @Query("launch_method") String str2, @Query("is_first_coldstart") int i, @Header("x-tt-request-tag") String str3);

    @GET("/luckycat/aweme/v1/task/luck_draw")
    Observable<C1139710feg<C1141870fiA>> getLuckDraw(@QueryMap HashMap<String, String> map, @Header("x-tt-request-tag") String str);
}
