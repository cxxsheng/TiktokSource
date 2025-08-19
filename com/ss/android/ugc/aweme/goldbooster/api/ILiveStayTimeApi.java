package com.ss.android.ugc.aweme.goldbooster.api;

import X.C1139710feg;
import com.bytedance.retrofit2.http.Body;
import com.google.gson.JsonObject;
import io.reactivex.Observable;
import retrofit2.http.POST;

/* loaded from: classes13.dex */
public interface ILiveStayTimeApi {
    @POST("/aweme/ug/lite/fusion_content/report_watch")
    Observable<C1139710feg<Object>> report(@Body JsonObject jsonObject);
}
