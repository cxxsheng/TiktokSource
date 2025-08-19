package com.ss.android.ugc.aweme.luckycat;

import X.C412360FzT;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes2.dex */
public interface LuckycatRewardAgainApi$RealApi {
    @GET("/luckycat/aweme/v1/task/excitation_ad/one_more/detail")
    Observable<Object> getRewardInfo(@Query("task_key") String str, @Query("rit") String str2, @Query("creator_id") String str3, @Query("one_more_round") Integer num);

    @POST("/luckycat/aweme/v1/task/done/excitation_ad/one_more")
    Observable<Object> postReward(@Body C412360FzT c412360FzT);
}
