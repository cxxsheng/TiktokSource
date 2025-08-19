package com.ss.android.ugc.aweme.specialplus;

import X.C1FSE;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Query;

/* loaded from: classes47.dex */
public interface ISpecialPlusResourceApi {
    public static final C1FSE LIZ = C1FSE.LIZ;

    @GET("aweme/v1/familiar/story/modal/config/")
    Observable<SpecialPlusResource> fetchSpecialPlusResource(@Header("x-tt-request-tag") String str, @Query("effect_sdk_version") String str2, @Query(Constants.EXTRA_KEY_APP_VERSION) String str3, @Query("source") int i);
}
