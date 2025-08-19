package com.ss.android.ugc.aweme.sticker.vote;

import X.C1667830tOU;
import io.reactivex.Observable;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes28.dex */
public interface VoteApi {
    public static final C1667830tOU LIZ = C1667830tOU.LIZ;

    @FormUrlEncoded
    @POST("/aweme/v1/vote/option/")
    Observable<VoteResponse> vote(@Field("vote_id") long j, @Field("option_id") long j2);
}
