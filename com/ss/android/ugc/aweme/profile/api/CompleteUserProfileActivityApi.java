package com.ss.android.ugc.aweme.profile.api;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.Deprecated;

/* loaded from: classes.dex */
public interface CompleteUserProfileActivityApi {
    @GET("/aweme/v1/familiar/activity/task/")
    Call<ActivityTaskResponse> getCompleteUserProfileActivityTask(@Query("activity_id") String str, @Query("order_by") int i);

    @Deprecated(message = "废弃，请使用 RelationActivityApi.familiarActivityTrigger()")
    @GET("/aweme/v1/familiar/activity/trigger/")
    Call<BaseResponse> triggerCompleteUserProfileActivity(@Query("activity_id") String str, @Query(MiPushMessage.KEY_TOPIC) String str2);
}
