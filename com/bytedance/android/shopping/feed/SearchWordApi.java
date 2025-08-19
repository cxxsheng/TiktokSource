package com.bytedance.android.shopping.feed;

import X.C0DSO;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes53.dex */
public interface SearchWordApi {
    @GET("/api/suggest_words/")
    Observable<C0DSO> getSuggestWord(@Query("business_id") String str, @Query("pd") String str2, @Query("from_group_id") String str3);
}
