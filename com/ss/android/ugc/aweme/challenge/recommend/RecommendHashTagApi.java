package com.ss.android.ugc.aweme.challenge.recommend;

import bolts.Task;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes2.dex */
public final class RecommendHashTagApi {
    public static final HashTagApi LIZ = (HashTagApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(HashTagApi.class);

    /* loaded from: classes40.dex */
    public interface HashTagApi {
        @GET("/aweme/v1/challenge/history/intervene/")
        Task<RecommendHashTagResponse> fetchRecommendHashTags(@Query("zip_uri") String str, @Query("effect_ids") String str2, @Query("music_id") String str3, @Query("video_id") String str4, @Query("mac_address") String str5, @Query(MiPushMessage.KEY_EXTRA) String str6, @Query("req_source") Integer num, @Query("privacy_history_count") int i, @Query("understanding_info") String str7);
    }
}
