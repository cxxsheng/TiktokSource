package com.ss.android.ugc.aweme.usercenter.internal.net;

import com.bytedance.retrofit2.Call;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.usercenter.internal.model.UCGetResponse;
import com.ss.android.ugc.aweme.usercenter.internal.model.api.GetRowsRequestParam;
import com.ss.android.ugc.aweme.usercenter.internal.model.api.GetRowsV2RequestParam;
import com.ss.android.ugc.aweme.usercenter.internal.model.api.GetRowsV2Response;
import com.ss.android.ugc.aweme.usercenter.internal.model.api.ReportParam;
import com.ss.android.ugc.aweme.usercenter.internal.model.api.ReportResponse;
import com.ss.android.ugc.aweme.usercenter.internal.model.api.ReportRowParam;
import com.ss.android.ugc.aweme.usercenter.internal.model.api.SyncPlanRequestParam;
import com.ss.android.ugc.aweme.usercenter.internal.model.api.SyncPlanResponse;
import com.ss.android.ugc.aweme.usercenter.internal.model.api.UCSyncMsgsRequestParam;
import com.ss.android.ugc.aweme.usercenter.internal.model.api.UCSyncMsgsResponse;
import com.ss.android.ugc.aweme.usercenter.internal.model.api.UCSyncRequestParam;
import com.ss.android.ugc.aweme.usercenter.internal.model.api.UCSyncResponse;
import java.util.Map;
import kotlin.coroutines.Continuation;
import retrofit2.http.Body;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Url;

/* loaded from: classes54.dex */
public interface IUserCenterApi {
    @POST("/aweme/v2/user/center/plan")
    Object getSyncPlan(@Header("x-tt-request-tag") String str, @Body SyncPlanRequestParam syncPlanRequestParam, Continuation<? super SyncPlanResponse> continuation);

    @POST("/aweme/v2/user/center/get")
    Call<UCGetResponse> getTableRows(@Header("x-tt-request-tag") String str, @Body GetRowsRequestParam getRowsRequestParam);

    @POST("/aweme/v2/user/center/row/get/")
    Call<GetRowsV2Response> getTableRowsV2(@Header("x-tt-request-tag") String str, @Body GetRowsV2RequestParam getRowsV2RequestParam);

    @POST
    Call<String> postRequest(@Header("x-tt-request-tag") String str, @Url String str2, @Body Map<String, Object> map);

    @POST("/aweme/v2/user/center/report")
    Object report(@Header("x-tt-request-tag") String str, @Body ReportParam reportParam, Continuation<? super ReportResponse> continuation);

    @POST("/aweme/v2/user/center/row/report/")
    Object reportRow(@Header("x-tt-request-tag") String str, @Body ReportRowParam reportRowParam, Continuation<? super BaseResponse> continuation);

    @POST("/aweme/v2/user/center/sync")
    Call<UCSyncResponse> sync(@Header("x-tt-request-tag") String str, @Body UCSyncRequestParam uCSyncRequestParam);

    @POST("/aweme/v2/user/center/sync/msgs/")
    Object syncMsgs(@Header("x-tt-request-tag") String str, @Body UCSyncMsgsRequestParam uCSyncMsgsRequestParam, Continuation<? super UCSyncMsgsResponse> continuation);
}
