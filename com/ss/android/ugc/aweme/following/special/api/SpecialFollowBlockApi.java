package com.ss.android.ugc.aweme.following.special.api;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;

/* loaded from: classes52.dex */
public interface SpecialFollowBlockApi {
    @GET("/aweme/v1/user/special/follow/recommend/block/")
    Observable<BaseResponse> blockUser(@Query("user_id") String str, @Query("sec_user_id") String str2);
}
