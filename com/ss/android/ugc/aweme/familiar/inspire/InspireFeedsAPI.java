package com.ss.android.ugc.aweme.familiar.inspire;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.QueryMap;
import io.reactivex.Observable;
import java.util.Map;

/* loaded from: classes2.dex */
public interface InspireFeedsAPI {
    @GET("aweme/v1/inspiration/feed/")
    Observable<InspireFeedsResponse> loadVideos(@QueryMap Map<String, String> map);
}
