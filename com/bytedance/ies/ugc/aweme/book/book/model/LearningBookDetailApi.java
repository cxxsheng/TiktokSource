package com.bytedance.ies.ugc.aweme.book.book.model;

import X.AnonymousClass1040;
import X.C103H;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.google.common.util.concurrent.ListenableFuture;
import kotlin.coroutines.Continuation;

/* loaded from: classes33.dex */
public interface LearningBookDetailApi {
    public static final C103H LIZ = C103H.LIZ;

    @GET("/aweme/v1/book/page/info/")
    Object fetchBookDetail(@Query("id") String str, @Query("default_tab") String str2, @Query("cid") String str3, @Query("is_split_module") int i, Continuation<? super AnonymousClass1040> continuation);

    @GET("/aweme/v1/book/comment/info/")
    Object fetchComment(@Query("book_id") String str, @Query("cid") String str2, Continuation<? super CommentTabResponse> continuation);

    @GET("/aweme/v1/book/comment/user/")
    Object fetchUserBookComment(@Query("book_id") String str, Continuation<? super BookUserCommentResponse> continuation);

    @GET("/aweme/v1/book/video/info/")
    Object fetchVideo(@Query("tab_id") String str, @Query("offset") int i, @Query("count") int i2, @Query("book_id") String str2, Continuation<? super VideoResponse> continuation);

    @GET("/aweme/v1/book/video/info/")
    ListenableFuture<VideoResponse> fetchVideoLoadMore(@Query("tab_id") String str, @Query("offset") int i, @Query("count") int i2, @Query("book_id") String str2);
}
