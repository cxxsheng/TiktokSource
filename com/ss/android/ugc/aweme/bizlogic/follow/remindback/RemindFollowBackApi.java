package com.ss.android.ugc.aweme.bizlogic.follow.remindback;

import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes33.dex */
public interface RemindFollowBackApi {
    @GET("/aweme/v1/familiar/remind/follow/")
    Observable<BaseResponse> remind(@Query("to_user_id") String str, @Query("postscript") String str2, @Query("from") int i, @Query("from_pre") int i2);
}
