package com.ss.android.ugc.aweme.search.common.paycard;

import com.bytedance.retrofit2.Call;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes20.dex */
public interface SearchCardApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<SearchCardApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(670));
    }

    @GET("/ecom/search/suggest_query/")
    Call<String> getSearchCardData(@Query("business_id") String str, @Query("from_group_id") String str2, @Query("cluster") String str3, @Query("penetrate_params") String str4);
}
