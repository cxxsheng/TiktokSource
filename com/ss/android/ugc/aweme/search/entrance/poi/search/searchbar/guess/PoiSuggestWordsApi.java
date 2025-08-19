package com.ss.android.ugc.aweme.search.entrance.poi.search.searchbar.guess;

import bolts.Task;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestWordResponse;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes20.dex */
public interface PoiSuggestWordsApi {
    public static final Companion LIZ = Companion.LIZ;

    @GET("/api/suggest_words/")
    Task<SuggestWordResponse> getPoiSearchBarSuggestWords(@Query("business_id") String str, @Query("pd") String str2, @Query("count") Integer num, @Query("penetrate_params") String str3, @Query("from_group_id") String str4);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<PoiSuggestWordsApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(745));

        public static PoiSuggestWordsApi LIZ() {
            PoiSuggestWordsApi value = LIZIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return value;
        }
    }
}
