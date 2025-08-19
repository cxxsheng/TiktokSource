package com.ss.android.ugc.aweme.following;

import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes2.dex */
public interface AnnouncementUserApi {
    @GET("/aweme/v1/user/follow/live/preview/")
    Observable<AnnouncementUserResponse> fetch(@Query("user_id_list") String str);
}
