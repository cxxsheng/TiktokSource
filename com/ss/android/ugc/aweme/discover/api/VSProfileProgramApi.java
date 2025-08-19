package com.ss.android.ugc.aweme.discover.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.model.ShowLatestWatchResponse;
import com.ss.android.ugc.aweme.live.Live;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import io.reactivex.Observable;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes16.dex */
public interface VSProfileProgramApi {
    public static final Companion LIZ = Companion.LIZ;

    @GET("/webcast/show/latest_watch/info/")
    Observable<ShowLatestWatchResponse> queryWatchInfo(@Query("user_id") String str, @Query("sec_user_id") String str2);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final VSProfileProgramApi LIZIZ;

        static {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("https://");
            LiveOuterService.LLLLLLIL().LLL().getClass();
            sb.append(Live.getLiveDomain());
            String host = StringBuilderCache.release(sb);
            AFLambdaS380S0000000_22 aFLambdaS380S0000000_22 = AFLambdaS380S0000000_22.get$arr$(146);
            Intrinsics.checkNotNullParameter(host, "host");
            Object objCreate = SearchComponentApi.LIZ(host, aFLambdaS380S0000000_22, false).create(VSProfileProgramApi.class);
            Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
            LIZIZ = (VSProfileProgramApi) objCreate;
        }
    }
}
