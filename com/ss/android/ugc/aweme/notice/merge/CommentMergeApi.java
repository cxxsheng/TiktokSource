package com.ss.android.ugc.aweme.notice.merge;

import X.C1078250e3Y;
import X.C407500Frd;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes18.dex */
public interface CommentMergeApi {
    public static final C1078250e3Y LIZ = C1078250e3Y.LIZ;

    @GET("/aweme/v1/comment/list/select/")
    Observable<Object> fetchCmtManagerList(@Query("aweme_id") String str, @Query("cursor") long j, @Query("count") int i, @Query("comment_select_options") String str2, @Query("keyword") String str3);

    @com.bytedance.retrofit2.http.GET("/aweme/v1/comment/list/aggregation/")
    Observable<C407500Frd> queryCommentMergeList(@com.bytedance.retrofit2.http.Query("notice_id") String str, @com.bytedance.retrofit2.http.Query("cursor") int i, @com.bytedance.retrofit2.http.Query("count") int i2, @com.bytedance.retrofit2.http.Query("agg_mode") int i3);
}
