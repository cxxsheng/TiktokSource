package com.bytedance.android.shopping.mall.preload;

import X.C614170NwC;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.QueryMap;
import io.reactivex.Observable;
import java.util.Map;

/* loaded from: classes7.dex */
public interface DistributionApi {
    public static final C614170NwC LIZ = C614170NwC.LIZ;

    @GET("/api/distribution/abtest")
    Observable<DistributionResp> fetch(@QueryMap Map<String, Object> map);
}
