package com.ss.android.ugc.aweme.goldbooster.api;

import X.C021M;
import X.C1139710feg;
import X.C1GPX;
import com.bytedance.retrofit2.http.POST;
import com.google.gson.JsonObject;
import io.reactivex.Observable;
import retrofit2.http.Body;

/* loaded from: classes48.dex */
public interface TaskNativeRequest {
    @POST("/aweme/lite/social/done_social_task")
    Observable<C1139710feg<C021M>> doneSocialTask(@Body JsonObject jsonObject);

    @POST("/aweme/ug/lite/luckyapi/v1/awemelite/feed_fission/incentive_exit/")
    Observable<C1139710feg<Object>> feedFissionIncentiveExit(@Body JsonObject jsonObject);

    @POST("/aweme/ug/lite/luckyapi/v1/awemelite/feed_fission/invite_done/")
    Observable<C1139710feg<C1GPX>> feedFissionInviteDone(@Body JsonObject jsonObject);

    @POST("/aweme/lite/social/report_social_task")
    Observable<C1139710feg<String>> reportSocialTask(@Body JsonObject jsonObject);
}
