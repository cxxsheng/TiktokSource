package com.bytedance.live.vs;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.QueryMap;
import com.ss.android.ugc.aweme.live.response.Response;
import io.reactivex.Observable;
import java.util.Map;

/* loaded from: classes51.dex */
public interface VSPVApi {
    @GET("/webcast/show/episode/pv/")
    Observable<Response<Object>> reportPV(@QueryMap Map<String, String> map);
}
