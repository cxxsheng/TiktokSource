package com.ss.android.ugc.aweme.feed.api;

import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;
import retrofit2.http.Field;
import retrofit2.http.POST;

/* loaded from: classes45.dex */
public interface MusicCoverClickApi {
    @FormUrlEncoded
    @POST("/luckycat/aweme/v2/creation/publish_report")
    Observable<BaseResponse> postMusicCoverClickData(@Field(Scene.SCENE_SERVICE) String str);
}
