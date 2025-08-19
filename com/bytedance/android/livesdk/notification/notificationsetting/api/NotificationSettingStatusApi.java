package com.bytedance.android.livesdk.notification.notificationsetting.api;

import X.C1441320nV9;
import X.C941030aUE;
import X.C944220aZN;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes16.dex */
public interface NotificationSettingStatusApi {
    @GET("/webcast/user/push_status/list/")
    Observable<C941030aUE<C1441320nV9>> getFollowPushStatus(@Query("count") int i);

    @GET("/webcast/user/push_status/list/")
    Observable<C941030aUE<C1441320nV9>> getFollowPushStatus(@Query("count") int i, @Query("offset") int i2);

    @GET("/webcast/user/push_status/update/")
    Observable<C941030aUE<C944220aZN>> updateFollowPushStatus(@Query("uid") String str, @Query("sec_uid") String str2, @Query("push_status") int i);
}
