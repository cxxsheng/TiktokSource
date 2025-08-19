package com.ss.android.ugc.aweme.search.widget.network;

import bolts.Task;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestWordResponse;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;

/* loaded from: classes19.dex */
public interface SuggestWordsApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<SuggestWordsApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(437));
    }

    @GET("/api/suggest_words/")
    Task<SuggestWordResponse> getWidgetSuggestWords(@Query("count") int i, @Query("business_id") String str, @Query("teen_mode") int i2);

    @GET("/api/suggest_words/")
    Task<SuggestWordResponse> getWidgetSuggestWords(@Query("business_id") String str, @Query("teen_mode") int i);

    @GET("/api/suggest_words/")
    Task<SuggestWordResponse> getWidgetSuggestWordsLongTerm(@Query("count") int i, @Query("business_id") String str, @Query("teen_mode") int i2, @Query("penetrate_params") String str2);

    @GET("/api/suggest_words/")
    Task<SuggestWordResponse> getWidgetSuggestWordsLongTerm(@Query("business_id") String str, @Query("teen_mode") int i, @Query("penetrate_params") String str2);
}
