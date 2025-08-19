package com.ss.android.ugc.aweme.discover.alading.video.hotspot.hot_comment.api;

import X.C1073460dvp;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.discover.alading.video.hotspot.hot_comment.data.SearchHotSpotCommentListModel;
import com.ss.android.ugc.aweme.discover.alading.video.hotspot.hot_comment.data.SearchHotSpotDiscussCommentCheckModel;
import io.reactivex.Observable;

/* loaded from: classes18.dex */
public interface SearchCommentApi {
    public static final C1073460dvp LIZ = C1073460dvp.LIZ;

    public interface SearchHotSpotDiscussApi {
        @GET("/aweme/v1/hotspot/discuss/validate/")
        Observable<SearchHotSpotDiscussCommentCheckModel> checkComment(@Query("comment_text") String str);

        @GET("/aweme/v1/hotspot/comment/list/")
        Observable<SearchHotSpotCommentListModel> getCommentList(@Query("hotword") String str, @Query("sentence_id") String str2, @Query("offset") Integer num, @Query("count") Integer num2);
    }
}
