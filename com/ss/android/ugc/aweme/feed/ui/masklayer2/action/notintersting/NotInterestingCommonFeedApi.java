package com.ss.android.ugc.aweme.feed.ui.masklayer2.action.notintersting;

import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes2.dex */
public interface NotInterestingCommonFeedApi {
    @FormUrlEncoded
    @POST("/aweme/v1/commit/dislike/item/")
    Observable<BaseResponse> disLikeAweme(@Query("aweme_id") String str, @Field("author_id") String str2, @Field("music_id") Long l, @Field("video_tag") String str3, @Field("button_type") int i);
}
