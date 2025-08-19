package com.ss.android.ugc.aweme.discover.api;

import bolts.Task;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestChallengeResponse;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestMusicResponse;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestUserResponse;
import retrofit2.http.GET;

/* loaded from: classes.dex */
public interface SuggestApi$RealApi {
    @GET("/aweme/v1/challenge/suggested/")
    Task<SuggestChallengeResponse> getSuggestChallenges();

    @GET("/aweme/v1/music/suggested/")
    Task<SuggestMusicResponse> getSuggestMusics();

    @GET("/aweme/v1/user/suggested/")
    Task<SuggestUserResponse> getSuggestUsers();
}
