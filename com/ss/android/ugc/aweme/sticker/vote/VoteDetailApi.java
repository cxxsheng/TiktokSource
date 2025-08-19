package com.ss.android.ugc.aweme.sticker.vote;

import X.C1324200kSF;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes22.dex */
public interface VoteDetailApi {
    public static final C1324200kSF LIZ = C1324200kSF.LIZ;

    @GET("/aweme/v1/vote/option/userlist/")
    Observable<VoteDetailResponse> getVoteDetail(@Query("vote_id") long j, @Query("option_id") long j2, @Query("offset") int i);
}
