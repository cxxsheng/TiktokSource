package com.ss.android.ugc.aweme.multitab.net;

import io.reactivex.Single;
import java.util.Map;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Url;

/* loaded from: classes45.dex */
public interface MultiTabRequestApi {
    @GET
    Single<Map<String, Object>> getMultiTabInitData(@Url String str);

    @POST
    Single<Map<String, Object>> postMultiTabInitData(@Url String str, @Body Object obj);
}
