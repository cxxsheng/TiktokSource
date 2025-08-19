package com.ss.android.ugc.aweme.im.sdk.chat.net;

import X.C1430760nE7;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserExtra;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.live.response.Response;
import io.reactivex.Observable;

/* loaded from: classes52.dex */
public interface NotificationSettingApi {
    @GET("/webcast/user/announcement/query/")
    Observable<Response<AnnounceTime>> queryAnnounceTime(@Query("sec_anchor_user_id") String str);

    @GET("/webcast/user/")
    Observable<C1430760nE7<User, UserExtra>> queryUser(@Query("target_uid") long j, @Query("packed_level") long j2, @Query("sec_target_uid") String str, @Query("request_from") String str2);
}
