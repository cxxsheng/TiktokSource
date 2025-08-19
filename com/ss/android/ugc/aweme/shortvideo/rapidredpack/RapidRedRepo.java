package com.ss.android.ugc.aweme.shortvideo.rapidredpack;

import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes.dex */
public interface RapidRedRepo {
    @GET("/luckycat/aweme/v1/creation/get_guide_info")
    Observable<NewBaseResponse<RedGuideModel>> getGuideInfo(@Query("enter_from") String str, @Query("task_key") String str2);

    @GET("/luckycat/aweme/v1/creation/get_shot_info")
    Observable<NewBaseResponse<RedShootInfoModel>> getShotInfo(@Query("enter_from") String str, @Query("sticker_id") String str2);
}
