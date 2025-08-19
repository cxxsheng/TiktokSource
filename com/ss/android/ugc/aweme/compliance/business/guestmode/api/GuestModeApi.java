package com.ss.android.ugc.aweme.compliance.business.guestmode.api;

import X.C1105290elA;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.Header;
import com.bytedance.retrofit2.http.POST;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;

/* loaded from: classes19.dex */
public interface GuestModeApi {
    public static final C1105290elA LIZ = C1105290elA.LIZ;

    @FormUrlEncoded
    @POST("/aweme/v1/privacy-policy-statistics/report/")
    Observable<BaseResponse> reportGuestModeStatistics(@Header("x-tt-request-tag") String str, @Field("action_type") int i);
}
