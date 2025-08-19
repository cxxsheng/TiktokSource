package com.ss.android.ugc.aweme.interaction.mention.api;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.friends.model.SugFriendsResponse;
import com.ss.android.ugc.aweme.services.RetrofitService;
import io.reactivex.Observable;

/* loaded from: classes2.dex */
public final class MentionSearchApi {
    public static final SugService LIZ = (SugService) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(CommonConstants.LIZIZ).create(SugService.class);

    public interface SugService {
        @GET("/api/suggest_words/?business_id=30059&pd=aweme_partially_visible_user&category_name=aweme_partially_visible_user&word_sources=aweme_partially_visible_user")
        Observable<SugFriendsResponse> searchFilterBlackList(@Query("query") String str, @Query("penetrate_params") String str2, @Query("count") long j);

        @GET("/api/suggest_words/?business_id=30066&pd=aweme_forbidden_user&category_name=aweme_forbidden_user&word_sources=aweme_forbidden_user")
        Observable<SugFriendsResponse> searchNotFilterBlackList(@Query("query") String str, @Query("penetrate_params") String str2, @Query("count") long j);
    }
}
