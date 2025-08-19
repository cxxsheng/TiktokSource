package com.ss.android.ugc.aweme.bizlogic.follow.greeting;

import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes33.dex */
public interface GreetApi {
    @GET("aweme/v1/familiar/greet/")
    Observable<BaseResponse> greet(@Query("to_user_id") String str, @Query("sec_to_user_id") String str2, @Query("greet_message") String str3, @Query("greeting_type") int i);
}
