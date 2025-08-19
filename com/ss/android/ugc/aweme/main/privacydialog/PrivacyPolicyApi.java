package com.ss.android.ugc.aweme.main.privacydialog;

import X.C1105330elE;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.Header;
import com.bytedance.retrofit2.http.POST;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;
import retrofit2.http.FormUrlEncoded;

/* loaded from: classes19.dex */
public interface PrivacyPolicyApi {
    public static final C1105330elE LIZ = C1105330elE.LIZ;

    @FormUrlEncoded
    @POST("/aweme/v1/privacy-policy-statistics/report/")
    Observable<BaseResponse> reportPrivacyPolicyStatistics(@Header("x-tt-request-tag") String str, @Field("action_type") int i, @Field("enter_from") String str2, @Field("vid") String str3);
}
