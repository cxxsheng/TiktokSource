package com.ss.android.ugc.aweme.jarvis.settings.deliver;

import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.MaxLength;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes.dex */
public interface IAnrReportApi {
    @FormUrlEncoded
    @POST("/trace/api/v1/anr")
    Observable<String> reportAnrTrace(@Field("json") String str, @MaxLength int i);
}
