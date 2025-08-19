package com.ss.android.ugc.aweme.teen.detailfeed.api;

import X.C1314940kDJ;
import X.C782770UgS;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.teen.detailfeed.model.AwemeV1AwemeDeleteResponse;
import com.ss.android.ugc.aweme.teen.detailfeed.model.TeenDetailAwemeResponse;
import io.reactivex.Observable;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Deferred;

/* loaded from: classes22.dex */
public final class TeenDetailApi {
    public static final TeenDetailRetrofitApi LIZ;

    /* loaded from: classes6.dex */
    public interface TeenDetailRetrofitApi {
        @POST("/aweme/v1/aweme/delete/")
        Deferred<AwemeV1AwemeDeleteResponse> deleteAweme(@Query("aweme_id") String str, @Query("is_soft_delete") int i);

        @GET("/aweme/v1/minor/multi/item/info/")
        Observable<TeenDetailAwemeResponse> getAwemeList(@Query("aweme_ids") String str);
    }

    static {
        C1314940kDJ c1314940kDJ = C1314940kDJ.LIZIZ;
        String API_URL_PREFIX = C782770UgS.LIZ;
        Intrinsics.checkNotNullExpressionValue(API_URL_PREFIX, "API_URL_PREFIX");
        Object objCreate = c1314940kDJ.create(API_URL_PREFIX).create(TeenDetailRetrofitApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        LIZ = (TeenDetailRetrofitApi) objCreate;
    }
}
