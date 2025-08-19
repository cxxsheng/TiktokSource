package com.ss.android.ugc.aweme.trends.network;

import X.C1334780kjJ;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.QueryMap;
import io.reactivex.Observable;
import java.util.Map;

/* loaded from: classes22.dex */
public interface TrendsDetailApiRx {
    public static final C1334780kjJ LIZ = C1334780kjJ.LIZ;

    @GET("/aweme/v1/trends/detail/")
    Observable<TrendsDetail> queryTrendsDetail(@QueryMap Map<String, Object> map);
}
