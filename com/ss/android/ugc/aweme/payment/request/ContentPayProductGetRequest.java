package com.ss.android.ugc.aweme.payment.request;

import X.C1692550u2M;
import X.C1692590u2Q;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.live.response.Response;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Url;

/* loaded from: classes28.dex */
public interface ContentPayProductGetRequest {
    public static final C1692590u2Q LIZ = C1692590u2Q.LIZ;

    @GET
    Observable<Response<C1692550u2M>> getContentPayProduct(@Url String str, @Query("current_episode") long j, @Query("mix_id") String str2, @Query("product_id") String str3, @Query("product_biz") int i, @Query("sku_id") String str4, @Query("enter_from") String str5);
}
