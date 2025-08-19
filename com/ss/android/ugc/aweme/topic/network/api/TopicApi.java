package com.ss.android.ugc.aweme.topic.network.api;

import X.C898510Z6o;
import bolts.Task;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.QueryMap;
import com.ss.android.ugc.aweme.app.api.Api;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class TopicApi {
    public static final String LIZ;
    public static final Lazy LIZIZ;

    /* loaded from: classes15.dex */
    public interface RealApi {
        @GET("/aweme/v1/challenge/container/aweme/")
        Task<C898510Z6o> getTabContainerData(@QueryMap Map<String, String> map);

        @GET("/aweme/v1/challenge/container/detail/")
        Object loadHeaderContainer(@QueryMap Map<String, String> map, Continuation<? super C898510Z6o> continuation);

        @GET("/aweme/v1/challenge/container/aweme/")
        Object loadTabContainer(@QueryMap Map<String, String> map, Continuation<? super C898510Z6o> continuation);
    }

    static {
        String API_URL_PREFIX_SI = Api.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(API_URL_PREFIX_SI, "API_URL_PREFIX_SI");
        LIZ = API_URL_PREFIX_SI;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(657));
    }
}
