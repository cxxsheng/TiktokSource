package com.ss.android.ugc.aweme.task.tribute.api;

import X.C1139710feg;
import com.bytedance.retrofit2.http.Header;
import com.ss.android.ugc.aweme.task.tribute.bean.PayTributeAckData;
import com.ss.android.ugc.aweme.task.tribute.bean.PayTributeTaskConfData;
import com.ss.android.ugc.aweme.task.tribute.bean.PayTributeTokenData;
import io.reactivex.Observable;
import okhttp3.RequestBody;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* loaded from: classes19.dex */
public interface IPayTributeRequest {
    @POST("/luckycat/crossover/v1/general_get_timer_task_conf/")
    Observable<C1139710feg<PayTributeTaskConfData>> getTimerTaskConf(@Body RequestBody requestBody, @Header("x-tt-request-tag") String str);

    @POST("/luckycat/crossover/v1/general_get_time_token/")
    Observable<C1139710feg<PayTributeTokenData>> getTimerTaskToken(@Body RequestBody requestBody, @Header("x-tt-request-tag") String str);

    @POST("/luckycat/crossover/v1/general_ack_time/")
    Observable<C1139710feg<PayTributeAckData>> reportAckTime(@Body RequestBody requestBody);
}
