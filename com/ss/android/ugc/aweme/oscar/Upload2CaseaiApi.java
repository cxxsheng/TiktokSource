package com.ss.android.ugc.aweme.oscar;

import X.C1268030ize;
import X.C1268040izf;
import com.bytedance.oscar.api.director.AccountInfo;
import com.bytedance.oscar.api.director.AppGraphResponse;
import com.bytedance.oscar.api.director.MrCancelResponse;
import com.bytedance.oscar.api.director.MrInfo;
import com.bytedance.oscar.api.director.MrRecordResponse;
import com.bytedance.oscar.api.director.SaveAccountResponse;
import com.bytedance.oscar.channel.CaseInfoModel;
import com.bytedance.oscar.channel.NetFilterList;
import com.bytedance.oscar.channel.model.GetAccountResponse;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.ExtraInfo;
import com.bytedance.retrofit2.http.Header;
import com.bytedance.retrofit2.http.Path;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.Url;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.oscar.OscarInitLauncher;
import okhttp3.RequestBody;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

/* loaded from: classes21.dex */
public interface Upload2CaseaiApi {
    public static final C1268040izf LIZ = C1268040izf.LIZ;

    @POST("/api/core/device/op/bind")
    Call<Object> bindDevice(@Body RequestBody requestBody, @ExtraInfo Object obj);

    @GET("/api/case/case/{caseId}/{caseVersion}/stopRecord")
    ListenableFuture<MrCancelResponse> cancelMrRecord(@Path("caseId") String str, @Path("caseVersion") String str2, @Query("deviceId") String str3, @Query("user") String str4);

    @POST("/api/mr/{mrId}/case")
    ListenableFuture<MrRecordResponse> createMRRecord(@Path("mrId") String str, @Body RequestBody requestBody);

    @GET("/api/case/case/{caseId}/{caseVersion}")
    Call<CaseInfoModel> getCaseInfo(@Path("caseId") String str, @Path("caseVersion") String str2);

    @GET
    ListenableFuture<BuildInfoStruct> getMrId(@Url String str);

    @GET("/openapi/merge_request/info")
    ListenableFuture<MrInfo> getMrInfo(@Query("mr_id") String str, @Header("Authorization") String str2);

    @GET("/api/common/productRecordReplayConfig/8")
    Call<NetFilterList> getNetFilter();

    @GET("/api/case/account")
    ListenableFuture<AccountInfo> getPersonalAccountList(@Query("owner") String str);

    @GET("/api/case/account")
    ListenableFuture<AccountInfo> getPublicAccountList(@Query("is_public") int i);

    @GET("/api/case/account/")
    Call<GetAccountResponse> requestLoginInfo(@Query("caseId") String str, @Query("version") String str2);

    @POST("/api/case/account")
    ListenableFuture<SaveAccountResponse> saveAccountInfo(@Body RequestBody requestBody);

    @POST("/api/utils/file")
    Call<OscarInitLauncher.TosUrl> upload2Tos(@Body RequestBody requestBody, @ExtraInfo Object obj);

    @POST("/api/coco/connect_flight_and_case")
    Call<OscarInitLauncher.TosUrl> uploadAbKeys2CoCo(@Body RequestBody requestBody);

    @POST("/api/case/case/{caseId}/{caseVersion}/op/uploadGestures")
    Call<Object> uploadGestures(@Path("caseId") String str, @Path("caseVersion") String str2, @Body RequestBody requestBody, @ExtraInfo Object obj);

    @POST("/api/v2/knowledge/graph_build/upload")
    ListenableFuture<AppGraphResponse> uploadGraphData(@Body RequestBody requestBody);

    @POST("/api/coco/receive_ui_test_activity_callback")
    Call<Object> uploadPageInfo(@Body RequestBody requestBody);

    public static final class BuildInfoStruct extends BaseResponse {

        @SerializedName("extra_info")
        public C1268030ize a;

        public final C1268030ize LJJLIIIJLJLI() {
            return this.a;
        }
    }
}
