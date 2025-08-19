package com.ss.android.ugc.aweme.following.special;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes2.dex */
public interface SpecialFollowApi {
    @GET("/aweme/v1/user/special/follow/commit/")
    Observable<SpecialFollowCommitResponse> commitSpecialFollow(@Query("user_id") String str, @Query("sec_user_id") String str2, @Query("action") int i, @Query("enter_from") String str3, @Query("entrance_position") String str4);
}
