package com.bytedance.android.lotus.network;

import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.http.Priority;
import com.ss.android.ugc.aweme.base.api.ModelChecker;
import com.ss.android.ugc.aweme.detail.model.BatchDetailList;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.FieldMap;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.HeaderMap;
import retrofit2.http.POST;
import retrofit2.http.Path;

/* loaded from: classes20.dex */
public final class LotusApi {
    public static final String LIZ;
    public static final Lazy LIZIZ;
    public static final AwemeApi LIZJ;

    public interface AwemeApi {
        @FormUrlEncoded
        @POST("{param}")
        @Priority(3)
        Task<BatchDetailList> buildTask(@Path(encoded = true, value = "param") String str, @FieldMap Map<String, String> map, @HeaderMap Map<String, String> map2);
    }

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(AppContextManager.getApiHost().API_HOST_I_SNSSDK);
        LIZ = StringBuilderCache.release(sb);
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(9));
        LIZIZ = lazy;
        Object value = lazy.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        LIZJ = (AwemeApi) ((IRetrofit) value).create(AwemeApi.class);
    }

    public static Task LIZ(String path, Map paramMap, Map headerMap) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(paramMap, "paramMap");
        Intrinsics.checkNotNullParameter(headerMap, "headerMap");
        try {
            return LIZJ.buildTask(path, paramMap, headerMap);
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.lot3.n.lot13", "bureta", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw ModelChecker.getCompatibleException(e);
        }
    }
}
