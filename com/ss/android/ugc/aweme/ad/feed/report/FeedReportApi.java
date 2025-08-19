package com.ss.android.ugc.aweme.ad.feed.report;

import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public interface FeedReportApi {
    @FormUrlEncoded
    @POST("/api/ad/v1/report/feedback/")
    Observable<JSONObject> report(@Field("origin") String str, @Field("data") JSONObject jSONObject);
}
