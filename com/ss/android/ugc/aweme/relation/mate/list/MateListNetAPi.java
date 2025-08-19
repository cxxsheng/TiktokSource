package com.ss.android.ugc.aweme.relation.mate.list;

import io.reactivex.Observable;
import java.util.Map;
import retrofit2.http.GET;
import retrofit2.http.QueryMap;

/* loaded from: classes54.dex */
public interface MateListNetAPi {
    @GET("/aweme/v1/mate/list/")
    Observable<MateListResponse> getMateList(@QueryMap Map<String, Object> map);
}
