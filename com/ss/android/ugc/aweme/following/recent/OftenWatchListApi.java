package com.ss.android.ugc.aweme.following.recent;

import X.C414690G7s;
import bolts.Task;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;

/* loaded from: classes2.dex */
public interface OftenWatchListApi {
    public static final C414690G7s LIZ = C414690G7s.LIZ;

    @GET("/aweme/v1/often_watch/user/items/")
    Task<OftenWatchUserAwemeResponse> getOftenWatchUserItems(@Query("source_type") int i, @Query("to_uid") String str, @Query("sec_to_uid") String str2);
}
