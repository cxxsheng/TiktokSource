package com.ss.android.ugc.aweme.mate.repo;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.QueryMap;
import io.reactivex.Observable;
import java.util.Map;
import kotlin.coroutines.Continuation;

/* loaded from: classes33.dex */
public interface IMateReportApi {
    @GET("/aweme/v1/mate/report/rate/")
    Observable<MateReportResponse> report(@QueryMap Map<String, String> map);

    @GET("/aweme/v1/mate/report/rate/")
    Object reportSuspend(@QueryMap Map<String, String> map, Continuation<? super MateReportResponse> continuation);
}
