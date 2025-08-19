package com.ss.android.ugc.campaign.coin.awardpendant.service;

import X.C1125790fIE;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.retrofit2.http.Header;
import com.ss.android.constants.CommonConstants;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes2.dex */
public final class TaskRemoteService {
    public static final ITaskApi LIZ = (ITaskApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(ITaskApi.class);

    /* loaded from: classes19.dex */
    public interface ITaskApi {
        @POST("/aweme/ug/incentive/luckyapi/v1/awemeug/big_luck_draw/task_done/")
        Observable<C1125790fIE> doneTask(@Header("x-tt-request-tag") String str, @Query("round_id") String str2, @Query("title_type") String str3, @Query("enter_from") String str4);

        @GET("/aweme/ug/incentive/luckyapi/v1/awemeug/big_luck_draw/video_task_info/")
        Observable<C1125790fIE> getTask(@Header("x-tt-request-tag") String str, @Query("title_type") String str2, @Query("enter_from") String str3);
    }
}
