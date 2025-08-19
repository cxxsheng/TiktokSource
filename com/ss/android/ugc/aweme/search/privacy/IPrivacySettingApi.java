package com.ss.android.ugc.aweme.search.privacy;

import X.C0FRV;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Header;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes54.dex */
public interface IPrivacySettingApi {
    public static final C0FRV LIZ = C0FRV.LIZ;

    @FormUrlEncoded
    @POST("/privacy/setting/change")
    Observable<QueryPrivacySettingResponse> postPrivacySetting(@Header("x-tt-request-tag") String str, @Field("setting_type") int i, @Field("setting_value") String str2);

    @GET("/privacy/setting/query")
    Observable<QueryPrivacySettingResponse> queryPrivacySetting(@Query("setting_type") int i);
}
