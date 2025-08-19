package com.ss.android.ugc.aweme.familiar.friends_story.api;

import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes.dex */
public interface FamiliarNoticeApi {
    @GET("/aweme/v1/notice/recommend/")
    Observable<NoticeRecommendResponse> noticeRecommend(@Query("group_id") int i, @Query("source") int i2, @Query("count") int i3, @Query("offset") int i4);
}
