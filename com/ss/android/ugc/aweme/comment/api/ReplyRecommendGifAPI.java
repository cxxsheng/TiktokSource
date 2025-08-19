package com.ss.android.ugc.aweme.comment.api;

import com.ss.android.ugc.aweme.comment.model.GifReplyResponse;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes18.dex */
public interface ReplyRecommendGifAPI {
    @GET("/aweme/v1/im/resources/reply_recommend/")
    Observable<GifReplyResponse> getReplyRecommendGif(@Query("to_uid") long j, @Query("sticker_uri") String str, @Query("sticker_type") int i, @Query("topK") int i2, @Query("source") String str2, @Query("sticker_url") String str3, @Query("aweme_id") String str4, @Query("comment_id") String str5, @Query("text") String str6);
}
