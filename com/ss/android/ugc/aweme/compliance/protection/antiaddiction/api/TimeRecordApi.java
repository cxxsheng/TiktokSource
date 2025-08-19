package com.ss.android.ugc.aweme.compliance.protection.antiaddiction.api;

import X.C1317160kGt;
import com.ss.android.ugc.aweme.compliance_protection_common_api.common.TimeRecordResponse;
import io.reactivex.Observable;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.Header;
import retrofit2.http.POST;

/* loaded from: classes22.dex */
public interface TimeRecordApi {
    public static final C1317160kGt LIZ = C1317160kGt.LIZ;

    @FormUrlEncoded
    @POST("/aweme/v1/teen/addiction/screen/time/record/")
    Observable<TimeRecordResponse> timeRecordPost(@Header("x-tt-request-tag") String str, @Field("accumulate_time_delta") int i, @Field("single_time") int i2);
}
