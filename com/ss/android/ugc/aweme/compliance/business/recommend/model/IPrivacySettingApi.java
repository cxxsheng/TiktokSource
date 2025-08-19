package com.ss.android.ugc.aweme.compliance.business.recommend.model;

import X.C0FPH;
import X.C18NX;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Header;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes54.dex */
public interface IPrivacySettingApi {
    public static final C0FPH LIZ = C0FPH.LIZ;

    @FormUrlEncoded
    @POST("/privacy/setting/change")
    Observable<C18NX> postPrivacySetting(@Header("x-tt-request-tag") String str, @Field("setting_type") int i, @Field("setting_value") String str2);

    @GET("/privacy/setting/query")
    Observable<C18NX> queryPrivacySetting(@Query("setting_type") int i);
}
