package com.ss.android.ugc.aweme.goldbooster.api;

import X.C1139710feg;
import X.C470870IRu;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.Header;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Path;
import com.google.gson.JsonObject;
import io.reactivex.Observable;

/* loaded from: classes19.dex */
public interface IWatchTimeReportApi {
    @POST("/luckycat/aweme/{version}/watch_time/report")
    Observable<C1139710feg<C470870IRu>> reportWatchTime(@Path("version") String str, @Body JsonObject jsonObject, @Header("x-tt-request-tag") String str2);
}
