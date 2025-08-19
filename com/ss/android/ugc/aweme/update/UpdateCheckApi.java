package com.ss.android.ugc.aweme.update;

import X.C103K;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Query;

/* loaded from: classes35.dex */
public interface UpdateCheckApi {
    public static final C103K LIZ = C103K.LIZ;

    @GET("/check_version/v7/")
    Observable<UpdateInfoModel> getUpdateInfoV7(@Header("x-tt-request-tag") String str, @Query("cpu_abi") String str2, @Query("md5") String str3, @Query("diff_sdk_version") String str4, @Query("call_type") int i);
}
