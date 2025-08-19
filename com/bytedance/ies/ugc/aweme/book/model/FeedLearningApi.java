package com.bytedance.ies.ugc.aweme.book.model;

import X.C412160Fz9;
import io.reactivex.Observable;
import java.util.Map;
import kotlin.coroutines.Continuation;
import retrofit2.http.FieldMap;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes33.dex */
public interface FeedLearningApi {
    public static final C412160Fz9 LIZ = C412160Fz9.LIZ;

    @GET("/aweme/v1/book/feed/")
    Object fetchBookDetailVideo(@Query("from_book_id") String str, @Query("from_item_id") String str2, @Query("watch_book_id") String str3, @Query("book_offset") int i, @Query("watch_offset") int i2, @Query("count") int i3, Continuation<? super BookDetailRespose> continuation);

    @FormUrlEncoded
    @POST("/aweme/v1/book/comment/publish/")
    Observable<BookCommentResp> publishBookComment(@FieldMap Map<String, Object> map);
}
