package com.bytedance.android.shopping.verify.api;

import X.C01OC;
import X.C429801f3;
import X.C5668022t;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;

/* loaded from: classes.dex */
public interface AuthApi {
    public static final C5668022t LIZ = C5668022t.LIZ;

    @GET("/aweme/v1/commerce/order/saveUserAuth/")
    Observable<C01OC> authorizeSmallShop(@Query("user_id") String str, @Query(Constants.APP_ID) String str2, @Query("auth_flag") Long l);

    @GET("/aweme/v1/commerce/order/getUserAuth/")
    Observable<C429801f3> getAuthStatus(@Query("user_id") String str, @Query(Constants.APP_ID) String str2);
}
