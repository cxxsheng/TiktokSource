package com.ss.android.ugc.aweme.search.visualsearch.fragment;

import X.C1189950gxi;
import bolts.Task;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestWordResponse;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes20.dex */
public interface VisualSuggestWordsApi {
    public static final C1189950gxi LIZ = C1189950gxi.LIZ;

    @GET("/api/suggest_words/")
    Task<SuggestWordResponse> getSuggestWords(@Query("business_id") String str, @Query("from_group_id") String str2, @Query("pd") String str3, @Query("category_name") String str4);
}
