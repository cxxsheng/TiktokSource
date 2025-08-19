package com.ss.android.ugc.aweme.profile.tab2.collect_tab.comment.api;

import X.C374910EgA;
import X.C374930EgC;
import com.bytedance.retrofit2.http.Query;
import kotlin.coroutines.Continuation;
import retrofit2.http.GET;

/* loaded from: classes54.dex */
public interface ProfileCollectUserInfoApi {
    public static final C374930EgC LIZ = C374930EgC.LIZ;

    @GET("/aweme/v1/collect/user/list/")
    Object getAwemeCollectInfoData(@Query("item_id") String str, @Query("item_type") int i, @Query("max_cursor") long j, @Query("min_cursor") long j2, @Query("count") int i2, @Query("insert_ids") String str2, Continuation<? super C374910EgA> continuation);
}
