package com.ss.android.ugc.aweme.follow.api;

import io.reactivex.Observable;
import retrofit2.http.GET;

/* loaded from: classes.dex */
public interface FollowBubbleApi {
    @GET("/aweme/v1/user/follow_bubble/")
    Observable<Object> getFollowBubbleStatus();
}
