package com.ss.android.ugc.aweme.network;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.HeaderMap;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.discover.model.SearchAwemeFeedList;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

/* loaded from: classes20.dex */
public final class CastInnerSearchOpenApi {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS324S0000000_26.get$arr$(439));

    public interface Api {
        @GET("openapi/aweme/v1/general/search/single/")
        Object getGeneralSearchCastAwemes(@HeaderMap Map<String, String> map, @Query("search_id") String str, @Query("cursor") int i, @Query("count") int i2, @Query("keyword") String str2, Continuation<? super SearchAwemeFeedList> continuation);

        @GET("/openapi/aweme/v1/search/item/")
        Object getVideoSearchItemCastAwemes(@HeaderMap Map<String, String> map, @Query("search_id") String str, @Query("cursor") int i, @Query("count") int i2, @Query("keyword") String str2, Continuation<? super SearchAwemeFeedList> continuation);
    }
}
