package com.ss.android.ugc.aweme.follow.api;

import X.C20136713ju;
import X.C412200FzD;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.scene.Scene;
import io.reactivex.Observable;
import retrofit2.http.Query;

/* loaded from: classes2.dex */
public interface FollowFeedIndicatorApi {
    public static final C412200FzD LIZ = C412200FzD.LIZ;

    @GET("/aweme/v1/follow/feed/stats/")
    Observable<C20136713ju> reportReachEnd(@Query(Scene.SCENE_SERVICE) int i);
}
