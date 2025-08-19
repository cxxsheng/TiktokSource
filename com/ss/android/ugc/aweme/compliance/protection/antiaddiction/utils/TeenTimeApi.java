package com.ss.android.ugc.aweme.compliance.protection.antiaddiction.utils;

import com.bytedance.scene.Scene;
import io.reactivex.Observable;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes22.dex */
public interface TeenTimeApi {
    @FormUrlEncoded
    @POST("/aweme/v1/minor/screentime/record/")
    Observable<RecordResponse> teenTimeRecord(@Field(Scene.SCENE_SERVICE) int i, @Field("add_duration") long j);
}
