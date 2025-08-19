package com.bytedance.android.shopping.buynow.data.remote;

import X.C350270DhW;
import X.C350700DiD;
import X.C353870DnK;
import X.C354090Dng;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes53.dex */
public interface ContinuePayApi {
    public static final C350700DiD LIZ = C350700DiD.LIZ;

    @POST("/order/yata/createPay")
    Observable<SsResponse<C353870DnK>> createContinuePay(@Body C354090Dng c354090Dng, @Query("b_type_new") int i, @Query("sub_b_type") int i2);

    @POST("/order/yata/getPayMethod")
    Observable<SsResponse<String>> getContinuePayQuery(@Body C350270DhW c350270DhW, @Query("b_type_new") int i, @Query("sub_b_type") int i2);
}
