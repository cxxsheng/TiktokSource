package com.ss.android.ugc.aweme.feed.widget.bottomsearch;

import X.C925470a58;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestWordResponse;
import io.reactivex.Observable;

/* loaded from: classes16.dex */
public interface LiveSearchBarWordApi {
    public static final C925470a58 LIZ = C925470a58.LIZ;

    @POST("/api/suggest_words/")
    Observable<SuggestWordResponse> livePreviewSearchWord(@Query("business_id") long j, @Query("category_name") String str, @Query("from_group_id") long j2, @Query("penetrate_params") String str2, @Body JsonObject jsonObject);
}
