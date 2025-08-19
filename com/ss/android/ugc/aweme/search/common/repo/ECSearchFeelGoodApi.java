package com.ss.android.ugc.aweme.search.common.repo;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import okhttp3.RequestBody;
import retrofit2.http.Body;
import retrofit2.http.HeaderMap;
import retrofit2.http.POST;

/* loaded from: classes20.dex */
public interface ECSearchFeelGoodApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<ECSearchFeelGoodApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(672));
    }

    @POST("/athena/survey/platform/task/show/")
    ListenableFuture<Object> surveyShow(@HeaderMap Map<String, String> map, @Body RequestBody requestBody);
}
