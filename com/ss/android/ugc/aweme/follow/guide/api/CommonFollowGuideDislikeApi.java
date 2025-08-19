package com.ss.android.ugc.aweme.follow.guide.api;

import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes.dex */
public interface CommonFollowGuideDislikeApi {
    @GET("/aweme/v1/commit/following/dislike/")
    Observable<BaseResponse> disLikeWithUser(@Query("to_user_id") String str, @Query("to_sec_user_id") String str2, @Query("follow_button_tag") int i);
}
