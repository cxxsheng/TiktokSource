package com.ss.android.ugc.aweme.comment.api;

import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.comment.model.GifEmojiResponse;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes47.dex */
public interface GifEmojiApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<GifEmojiApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(292));
    }

    @GET("aweme/v1/im/resources/sticker/collect/")
    Observable<BaseResponse> collectGifEmoji(@Query("action") int i, @Query("sticker_ids") String str, @Query("sticker_source") int i2);

    @GET("/aweme/v1/social/emoticon/recommend/")
    Observable<GifEmojiResponse> emojiCommentRecommend(@Query("source") String str, @Query("cursor") int i, @Query("aweme_id") String str2, @Query("aweme_uid") String str3, @Query("aweme_title") String str4, @Query("aweme_text") String str5);

    @GET("aweme/v1/im/resources/emoticon/search/")
    Observable<GifEmojiResponse> searchGifEmoji(@Query("keyword") String str, @Query("cursor") int i, @Query("source") String str2, @Query("group_id") String str3, @Query("aweme_id") String str4, @Query("aweme_uid") String str5, @Query("aweme_title") String str6, @Query("aweme_text") String str7, @Query("commend_id") String str8, @Query("comment_uid") String str9, @Query("comment_text") String str10, @Query("rec_age") int i2, @Query("gender") int i3);
}
