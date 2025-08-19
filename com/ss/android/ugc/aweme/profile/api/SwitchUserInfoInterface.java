package com.ss.android.ugc.aweme.profile.api;

import X.C20980083r;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes13.dex */
public interface SwitchUserInfoInterface {
    @GET("/aweme/v1/switch/user/info/")
    Observable<C20980083r> switchUserInfo(@Query("sec_user_ids") String str, @Query("source") String str2);
}
