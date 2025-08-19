package com.ss.android.ugc.aweme.sticker.live;

import X.C946320acl;
import com.ss.android.ugc.aweme.feed.model.live.AppointmentSubscribeList;
import com.ss.android.ugc.aweme.live.response.Response;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes16.dex */
public interface AppointmentSubscribeListApi {
    public static final C946320acl LIZ = C946320acl.LIZ;

    @GET("/webcast/appointment/get_subscribe_list/")
    Observable<Response<AppointmentSubscribeList>> fetch(@Query("offset") long j, @Query("count") long j2, @Query("typ") int i, @Query("appointment_id") String str, @Query("anchor_id") long j3);
}
