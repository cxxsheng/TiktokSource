package com.ss.android.ugc.aweme.im.incentive_chat.impl.network;

import X.C0KA0;
import X.C1844440xzL;
import X.C1844470xzO;
import X.C1844500xzR;
import X.C1844510xzS;
import com.google.gson.JsonObject;
import io.reactivex.Observable;
import kotlin.Deprecated;
import retrofit2.http.Body;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes31.dex */
public interface IncentiveChatRequest {
    @POST("/aweme/ug/general/incentive_chat/invite/approve")
    Observable<C1844510xzS<C0KA0>> approveIncentive(@Query("enter_from") String str, @Body JsonObject jsonObject);

    @POST("/aweme/ug/general/incentive_chat/invite/cancel")
    Observable<C1844510xzS<C0KA0>> cancelInvite(@Body JsonObject jsonObject);

    @Deprecated(message = "此接口已废弃，请不要再调用")
    @POST("/aweme/ug/general/done/task/feed_send_pop_task")
    Observable<C1844510xzS<Object>> completeFeedShareTask(@Body JsonObject jsonObject);

    @POST("/aweme/ug/general/task/normal_task_done")
    Observable<C1844510xzS<C1844470xzO>> completeNormalTask(@Body JsonObject jsonObject);

    @POST("/aweme/ug/general/done/task/open_msg_notify_task")
    Observable<C1844510xzS<Object>> completePushTask(@Body JsonObject jsonObject);

    @POST("/aweme/ug/general/incentive_chat/invite/share_token_info")
    Observable<C1844510xzS<C1844440xzL>> fetchIncentiveShareInfo(@Body JsonObject jsonObject);

    @POST("/aweme/ug/general/incentive_chat/group/invite/send")
    Observable<C1844510xzS<C1844500xzR>> sendGroupInvite(@Body JsonObject jsonObject);

    @POST("/aweme/ug/general/incentive_chat/private/invite/send")
    Observable<C1844510xzS<C1844500xzR>> sendPrivateInvite(@Body JsonObject jsonObject);
}
