package com.ss.android.ugc.aweme.legoImp.task.crash;

import X.C319060CVx;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes45.dex */
public interface PolarisReportApi {
    @POST("/api/polaris/onIssueEvent")
    Observable<String> onIssueEvent(@Body C319060CVx c319060CVx);
}
