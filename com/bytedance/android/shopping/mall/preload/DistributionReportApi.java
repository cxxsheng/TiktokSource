package com.bytedance.android.shopping.mall.preload;

import X.C614180NwD;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.QueryMap;
import io.reactivex.Observable;
import java.util.Map;

/* loaded from: classes7.dex */
public interface DistributionReportApi {
    public static final C614180NwD LIZ = C614180NwD.LIZ;

    @GET("/aweme/token/report")
    Observable<DistributionResp> fetch(@QueryMap Map<String, Object> map);
}
