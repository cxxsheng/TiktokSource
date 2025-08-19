package com.ss.android.ugc.aweme.feed.helper;

import X.C08E3;
import com.bytedance.retrofit2.Call;
import io.reactivex.Observable;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.Header;
import retrofit2.http.POST;

/* loaded from: classes36.dex */
public interface SafetyControlApi {
    @FormUrlEncoded
    @POST("/aweme/v2/video/safety/check/")
    Observable<C08E3> requestVideoSafetyCheck(@Header("x-tt-request-tag") String str, @Field("item_ids") String str2, @Field("refer_string") String str3);

    @FormUrlEncoded
    @POST("/aweme/v2/video/safety/check/")
    Call<C08E3> requestVideoSafetyCheckCall(@Header("x-tt-request-tag") String str, @Field("item_ids") String str2, @Field("refer_string") String str3);
}
