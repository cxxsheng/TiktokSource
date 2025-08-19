package com.ss.android.ugc.aweme.commerce.sdk.verify.api;

import com.ss.android.ugc.aweme.commerce.sdk.verify.dto.VerifyStatusDTO;
import io.reactivex.Observable;
import retrofit2.http.GET;

/* loaded from: classes18.dex */
public interface VerifyApi {
    @GET("https://aweme.snssdk.com/aweme/v2/commerce/user/profile/self/")
    Observable<VerifyStatusDTO> acquireCommerceProfile();
}
