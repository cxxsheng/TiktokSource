package com.ss.android.ugc.aweme.playlet.payment.api;

import X.C1700780uFd;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes28.dex */
public interface IPlayletChargeItemsApi {
    public static final C1700780uFd LIZ = C1700780uFd.LIZ;

    @GET("/aweme/v1/series/charge/items/")
    Observable<PlayletChargeItemsResponse> getPlayletChargeItems(@Query("series_id") String str);
}
