package com.ss.android.ugc.aweme.payment.trace.api;

import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.Header;
import com.bytedance.retrofit2.http.Headers;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.google.gson.internal.LinkedTreeMap;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import okhttp3.RequestBody;

/* loaded from: classes35.dex */
public final class ITraceMonitorApi {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(691));

    public interface API {
        @Headers({"Content-Type: application/octet-stream; charset=utf-8"})
        @POST("/webcast/trace/report/")
        Observable<LinkedTreeMap<String, String>> postTraceMonitor(@Query("compress_type") String str, @Body RequestBody requestBody, @Header("x-tt-request-tag") String str2);
    }
}
