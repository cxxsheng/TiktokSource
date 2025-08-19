package com.ss.android.ugc.aweme.sticker.infoSticker.interact.consume.api;

import com.ss.android.ugc.aweme.sticker.infoSticker.interact.consume.data.VoteResponse;
import io.reactivex.Observable;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes22.dex */
public interface VoteApi {
    @FormUrlEncoded
    @POST("/aweme/v1/vote/option/")
    Observable<VoteResponse> vote(@Field("vote_id") long j, @Field("option_id") long j2);
}
