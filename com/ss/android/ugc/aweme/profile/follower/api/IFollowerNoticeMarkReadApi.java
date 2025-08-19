package com.ss.android.ugc.aweme.profile.follower.api;

import X.C471360ITr;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes13.dex */
public interface IFollowerNoticeMarkReadApi {
    @POST("/aweme/v1/social/profile_follower_notice/mark_read/")
    Observable<ProfileFollowerNoticeMarkReadResponse> markRead(@Body C471360ITr c471360ITr);
}
