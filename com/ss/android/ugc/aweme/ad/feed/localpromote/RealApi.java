package com.ss.android.ugc.aweme.ad.feed.localpromote;

import X.C432501fU;
import kotlin.coroutines.Continuation;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* loaded from: classes54.dex */
public interface RealApi {
    @POST("https://api.amemv.com/api/lamp/order/v2/account/aweme/getLocalAdsUrl")
    Object getLocalAdsUrlFlow(@Body C432501fU c432501fU, Continuation<? super LocalAdUrlResponse> continuation);
}
