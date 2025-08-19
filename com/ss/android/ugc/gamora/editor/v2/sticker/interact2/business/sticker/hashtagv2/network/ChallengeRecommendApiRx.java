package com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.hashtagv2.network;

import X.C504570Jjo;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.shortvideo.AVRecommendHashTagResponse;
import com.ss.android.ugc.aweme.video.hashtag.SearchSugChallengeList;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;

/* loaded from: classes10.dex */
public interface ChallengeRecommendApiRx {
    public static final C504570Jjo LIZ = C504570Jjo.LIZ;

    @GET("/aweme/v1/check/ugc/challenge/")
    Observable<AVCheckHashTagResponse> checkHashtag(@Query("challenge_name") String str);

    @GET("aweme/v1/ugc/challenge/recommend/")
    Observable<AVRecommendHashTagResponse> getRecommendHashtag(@Query("zip_uri") String str, @Query("effect_ids") String str2, @Query("music_id") String str3, @Query("video_id") String str4, @Query(MiPushMessage.KEY_EXTRA) String str5, @Query("debug") String str6, @Query("req_source") Integer num, @Query("privacy_history_count") Integer num2, @Query("understanding_info") String str7);

    @GET("aweme/v1/ugc/challenge/sug/")
    Observable<SearchSugChallengeList> searchHashtag(@Query("keyword") String str, @Query("source") String str2);
}
