package com.ss.android.ugc.pendant_base.api;

import X.C1129750fOc;
import X.C1133640fUt;
import X.C1133700fUz;
import X.C1139710feg;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.Header;
import com.google.gson.JsonObject;
import io.reactivex.Observable;
import retrofit2.http.Body;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;
import retrofit2.http.Url;

/* loaded from: classes19.dex */
public interface PendantRequest {
    @POST
    Observable<String> activeProgressBar(@Url String str);

    @POST
    Observable<C1139710feg<Object>> doneExternalGoldTask(@Url String str, @Query("task_key") String str2);

    @POST("/aweme/ug/lite/read/done/swipe_task")
    Observable<C1139710feg<C1133700fUz>> doneSwipeTask(@Body JsonObject jsonObject);

    @POST("/aweme/ug/lite/read/done/swipe_task")
    Observable<C1139710feg<C1133700fUz>> doneSwipeTaskOnIo(@Body JsonObject jsonObject);

    @GET
    Observable<C1139710feg<Object>> initExternalGoldWidget(@Url String str, @Query("req_from") String str2);

    @FormUrlEncoded
    @POST("/aweme/ug/lite/allowance/newbie_task_accomplish")
    Observable<C1139710feg<Object>> newbieTaskAccomplish(@Field("enter_from") String str);

    @POST("/aweme/ug/lite/allowance/done/read")
    Observable<C1139710feg<C1133640fUt>> postAllowanceWatchTaskDone(@Body JsonObject jsonObject);

    @FormUrlEncoded
    @POST("{api_path}")
    Observable<Object> postShoppingInnerWatchTaskDone(@Path("api_path") String str, @Field("enter_from") String str2, @Field("enter_method") String str3, @Field("task_token") String str4, @Field("pendant_version") int i, @Field("content_idx") int i2, @Field("active_temporary_widget_list") String str5);

    @FormUrlEncoded
    @POST("{api_path}")
    Observable<Object> postShoppingWatchTaskDone(@Path("api_path") String str, @Field("enter_from") String str2, @Field("task_token") String str3, @Field("pendant_version") int i, @Field("scm_version") String str4, @Field("active_temporary_widget_list") String str5);

    @POST("/aweme/ug/lite/allowance/pendant_type_switch")
    Observable<C1139710feg<Object>> switchPendantType(@Body JsonObject jsonObject);

    @POST
    Observable<C1139710feg<C1129750fOc>> watchAdTaskDone(@Url String str);

    @POST("/aweme/ug/lite/read/done/incentive_page_to_feed")
    Observable<C1139710feg<Object>> watchScheduleTaskDone(@Body JsonObject jsonObject);

    @POST
    Observable<C1139710feg<C1133640fUt>> watchVideoTaskDone(@Url String str, @Body JsonObject jsonObject, @Header("x-tt-request-tag") String str2);
}
