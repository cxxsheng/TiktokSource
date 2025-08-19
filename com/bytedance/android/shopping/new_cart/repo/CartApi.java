package com.bytedance.android.shopping.new_cart.repo;

import X.C356140Dqz;
import X.C359920Dx5;
import X.C359960Dx9;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.MaxLength;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes53.dex */
public interface CartApi {
    public static final C359920Dx5 LIZ = C359920Dx5.LIZ;

    @POST("/cart/marketingResourceSchema")
    Observable<C359960Dx9> getCouponSchema(@Body Object obj);

    @POST("cart/yata/query")
    Observable<SsResponse<String>> getQuery(@MaxLength int i, @Body C356140Dqz c356140Dqz);
}
