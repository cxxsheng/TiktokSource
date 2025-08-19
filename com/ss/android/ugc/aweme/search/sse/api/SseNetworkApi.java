package com.ss.android.ugc.aweme.search.sse.api;

import bolts.Task;
import com.bytedance.retrofit2.http.Priority;
import com.bytedance.retrofit2.http.Streaming;
import com.bytedance.retrofit2.mime.TypedInput;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import retrofit2.http.FieldMap;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;
import retrofit2.http.Path;

/* loaded from: classes20.dex */
public interface SseNetworkApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<SseNetworkApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(810));
    }

    @FormUrlEncoded
    @POST("{param}")
    @Priority(3)
    @Streaming
    Task<TypedInput> searchSseDataTask(@Path(encoded = true, value = "param") String str, @FieldMap Map<String, String> map);
}
