package com.ss.android.ugc.aweme.pineapple;

import io.reactivex.Observable;
import java.util.Map;
import retrofit2.http.GET;
import retrofit2.http.QueryMap;

/* loaded from: classes33.dex */
public interface RPApi {
    @GET("/aweme/v1/social/rp/recv/status/")
    Observable<RPStatusResp> queryPacketStatus(@QueryMap Map<String, String> map);
}
