package com.ss.android.ugc.aweme.hotspot.xtab.cache.api;

import X.C01W0;
import X.C1022500cbd;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;
import java.util.List;

/* loaded from: classes17.dex */
public interface HotSpotAwemeCheckApi {
    public static final C1022500cbd LIZ = C1022500cbd.LIZ;

    @GET("/aweme/v1/hotspot/check/channel/cache/")
    Observable<C01W0> check(@Query("aweme_ids") List<Long> list);
}
