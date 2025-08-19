package com.ss.android.ugc.aweme.bizmodule.guide.bubble.shortbubble;

import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import retrofit2.http.GET;
import retrofit2.http.Path;
import retrofit2.http.Query;

/* loaded from: classes17.dex */
public final class DoubleCheckAPI {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(387));

    public interface RetrofitApi {
        @GET("{url}")
        Observable<DoubleCheckResponse> doubleCheckData(@Path("url") String str, @Query("event_type") Integer num, @Query("scene_type") Integer num2, @Query("param") String str2);
    }
}
