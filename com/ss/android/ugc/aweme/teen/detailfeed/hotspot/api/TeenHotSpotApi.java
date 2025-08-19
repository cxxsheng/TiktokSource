package com.ss.android.ugc.aweme.teen.detailfeed.hotspot.api;

import X.C1314940kDJ;
import X.C782770UgS;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.teen.commonfeed.model.DetailHotSpotModel;
import io.reactivex.Observable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenHotSpotApi {
    public static final API LIZ;
    public static final int LIZIZ;

    public interface API {
        @GET("/aweme/v1/minor/hot/feed/")
        Observable<DetailHotSpotModel> fetchHotSpotFeed(@Query("hot_id") String str, @Query("cursor") int i, @Query("count") int i2, @Query("version") String str2, @Query("need_hotspots") boolean z);
    }

    static {
        C1314940kDJ c1314940kDJ = C1314940kDJ.LIZIZ;
        String API_URL_PREFIX = C782770UgS.LIZ;
        Intrinsics.checkNotNullExpressionValue(API_URL_PREFIX, "API_URL_PREFIX");
        LIZ = (API) c1314940kDJ.create(API_URL_PREFIX).create(API.class);
        LIZIZ = 12;
    }
}
