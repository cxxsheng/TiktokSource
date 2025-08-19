package com.ss.android.ugc.aweme.friend_video_share.net;

import X.C1139710feg;
import X.C1140330ffg;
import io.reactivex.Observable;
import retrofit2.http.POST;

/* loaded from: classes19.dex */
public interface IFriendVideoShareVisitApi {
    @POST("/luckycat/activity/i/api/v1/friend_video_share/gcall/visit_interval/")
    Observable<C1139710feg<C1140330ffg>> getVisitData();
}
