package com.ss.android.ugc.aweme.discover.api;

import bolts.Task;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestWordResponse;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes20.dex */
public interface PoiToastApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<PoiToastApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(136));
    }

    @GET("/api/suggest_words/")
    Task<SuggestWordResponse> getPoiToastInfo(@Query("business_id") String str, @Query("penetrate_params") String str2);
}
