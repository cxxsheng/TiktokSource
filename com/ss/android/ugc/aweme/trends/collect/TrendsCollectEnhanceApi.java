package com.ss.android.ugc.aweme.trends.collect;

import X.C1334810kjM;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.QueryMap;
import io.reactivex.Observable;
import java.util.Map;

/* loaded from: classes22.dex */
public interface TrendsCollectEnhanceApi {
    public static final C1334810kjM LIZ = C1334810kjM.LIZ;

    @GET("/aweme/v1/flashmob/collect/all/")
    Observable<TrendsCollectEnhanceResponse> addCollect(@QueryMap Map<String, String> map);
}
