package com.ss.android.ugc.aweme.feed.api;

import com.bytedance.retrofit2.http.Header;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import retrofit2.http.FieldMap;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes19.dex */
public interface AwemeStatsGroupApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<AwemeStatsGroupApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(253));
    }

    @FormUrlEncoded
    @POST("/aweme/v1/aweme/stats/")
    Object commitAwemeStats(@Header("x-tt-request-tag") String str, @FieldMap Map<String, String> map, Continuation<? super AwemeStatsResponse> continuation);

    @FormUrlEncoded
    @POST("/aweme/v1/aweme/stats/")
    Object commitAwemeStats(@FieldMap Map<String, String> map, Continuation<? super AwemeStatsResponse> continuation);
}
