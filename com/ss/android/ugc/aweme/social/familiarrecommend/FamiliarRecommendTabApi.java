package com.ss.android.ugc.aweme.social.familiarrecommend;

import X.C374880Eg7;
import com.bytedance.retrofit2.http.MaxLength;
import kotlin.coroutines.Continuation;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes54.dex */
public interface FamiliarRecommendTabApi {
    @GET("/aweme/v1/familiar/recommend/feed/")
    Object queryList(@MaxLength int i, @Query("sec_user_id") String str, @Query("max_cursor") long j, @Query("count") int i2, @Query("from") int i3, Continuation<? super C374880Eg7> continuation);
}
