package com.ss.android.ugc.aweme.fe.method.feeds.api;

import X.C1215970hdg;
import com.ss.android.ugc.aweme.fe.method.feeds.pojo.FeedsResponse;
import io.reactivex.Observable;
import java.util.Map;
import retrofit2.http.GET;
import retrofit2.http.QueryMap;
import retrofit2.http.Url;

/* loaded from: classes20.dex */
public interface IDynamicApi {
    public static final C1215970hdg LIZ = C1215970hdg.LIZ;

    @GET
    Observable<FeedsResponse> loadVideos(@Url String str, @QueryMap Map<String, String> map);
}
