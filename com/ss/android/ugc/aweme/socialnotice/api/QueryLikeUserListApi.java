package com.ss.android.ugc.aweme.socialnotice.api;

import X.C114T;
import com.ss.android.ugc.aweme.socialnotice.bean.LikeUserList;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes33.dex */
public interface QueryLikeUserListApi {
    public static final C114T LIZ = C114T.LIZ;

    @GET("/aweme/v1/notice/digg/list/")
    Observable<LikeUserList> obtainLikeUserList(@Query("notice_id") long j, @Query("min_time") long j2, @Query("max_time") long j3, @Query("count") int i, @Query("address_book_access") int i2, @Query("notice_type") int i3);
}
