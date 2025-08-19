package com.ss.android.ugc.aweme.network;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;

/* loaded from: classes.dex */
public interface FilterTabFromSearchApi {
    @GET("/api/suggest_words/")
    Call<String> getSearchWordsAsFilterTab(@Query("business_id") String str, @Query("from_group_id") String str2);
}
