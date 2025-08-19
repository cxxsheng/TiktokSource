package com.ss.android.ugc.aweme.profile.follower.api;

import com.bytedance.retrofit2.http.Query;
import com.bytedance.scene.Scene;
import io.reactivex.Observable;
import retrofit2.http.GET;

/* loaded from: classes13.dex */
public interface IFollowerNoticeApi {
    @GET("/aweme/v1/social/profile_follower_notice/")
    Observable<ProfileFollowerNoticeResponse> getFollowerNotice(@Query(Scene.SCENE_SERVICE) int i);
}
