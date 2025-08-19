package com.ss.android.ugc.aweme.comment.presenter;

import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes.dex */
public interface CommentReviewAccelerateApi {
    @GET("/aweme/v1/comment/accelerate/review/")
    Observable<CommentReviewAccelerateResp> accelerateReview(@Query("aweme_id") String str);
}
