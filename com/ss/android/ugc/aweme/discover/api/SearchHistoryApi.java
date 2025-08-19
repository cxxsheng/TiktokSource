package com.ss.android.ugc.aweme.discover.api;

import bolts.Task;
import com.ss.android.ugc.aweme.discover.model.history.SearchHistoryDeleteBody;
import com.ss.android.ugc.aweme.discover.model.history.SearchHistoryPushBody;
import com.ss.android.ugc.aweme.discover.model.history.SearchHistoryResponse;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes20.dex */
public interface SearchHistoryApi {
    public static final Companion LIZ = Companion.LIZ;

    @POST("/aweme/v1/search/history_words_delete/")
    Task<SearchHistoryResponse> deleteSearchHistory(@Body SearchHistoryDeleteBody searchHistoryDeleteBody);

    @GET("/aweme/v1/search/history_words_get/")
    Task<SearchHistoryResponse> fetchSearchHistory(@Query("search_history_scene") String str);

    @POST("/aweme/v1/search/history_words_record/")
    Task<SearchHistoryResponse> pushSearchHistory(@Body SearchHistoryPushBody searchHistoryPushBody);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<SearchHistoryApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(145));

        public static SearchHistoryApi LIZ() {
            SearchHistoryApi value = LIZIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return value;
        }
    }
}
