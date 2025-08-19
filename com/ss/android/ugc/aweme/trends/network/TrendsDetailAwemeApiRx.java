package com.ss.android.ugc.aweme.trends.network;

import X.C1334730kjE;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.QueryMap;
import io.reactivex.Observable;
import java.util.Map;

/* loaded from: classes22.dex */
public interface TrendsDetailAwemeApiRx {
    public static final C1334730kjE LIZ = C1334730kjE.LIZ;

    @GET("/aweme/v1/trends/aweme/")
    Observable<TrendsAwemeList> queryTrendsAwemeList(@QueryMap Map<String, Object> map);
}
