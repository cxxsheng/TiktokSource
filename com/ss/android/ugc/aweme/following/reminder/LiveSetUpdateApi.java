package com.ss.android.ugc.aweme.following.reminder;

import X.C2238911CdK;
import com.ss.android.ugc.aweme.following.reminder.bean.LivePushStatusUpdateResp;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes44.dex */
public interface LiveSetUpdateApi {
    public static final C2238911CdK LIZ = C2238911CdK.LIZ;

    @GET("/webcast/user/push_status/update/")
    Observable<LivePushStatusUpdateResp> setLiveBellPushStatus(@Query("uid") long j, @Query("sec_uid") String str, @Query("push_status") String str2);
}
