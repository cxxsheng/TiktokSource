package com.ss.android.ugc.aweme.enterprise.shop.api;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.enterprise.shop.model.ShopBackgroundInfo;
import kotlinx.coroutines.Deferred;

/* loaded from: classes2.dex */
public interface EnterpriseShopApi {
    @GET("/aweme/leads/profile/shop/background/get/")
    Deferred<ShopBackgroundInfo> getShopBackground(@Query("sec_own_uid") String str);
}
