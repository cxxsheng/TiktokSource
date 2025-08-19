package com.ss.android.ugc.aweme.wavepublish.infini.autotest;

import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.Headers;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;
import retrofit2.http.Field;

/* loaded from: classes5.dex */
public interface InfiniCreationAutoTestChecker$SchemaCaseApi {
    @FormUrlEncoded
    @Headers({"authorization: eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9"})
    @POST("/api/open/testcase/createOrUpdate")
    Observable<InfiniCreationAutoTestChecker$FinishAutoTestResult> finishAutoTest(@Field("id") long j, @Field("status") int i, @Field("error_msg") String str);
}
