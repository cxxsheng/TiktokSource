package com.ss.android.ugc.aweme.goldbooster.api;

import X.C1139710feg;
import X.C1143210fkK;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Header;
import com.bytedance.retrofit2.http.Path;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes19.dex */
public interface IActivityPopupApi {
    @GET("/luckycat/aweme/{version}/popup/activity_popup")
    Observable<C1139710feg<C1143210fkK>> getActivityPopup(@Path("version") String str, @Query("enter_from") String str2, @Header("x-tt-request-tag") String str3);
}
