package com.ss.android.ugc.aweme.friends.remove;

import X.C10W0;
import io.reactivex.Observable;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes33.dex */
public interface IFamiliarMarkFriendApi {
    @FormUrlEncoded
    @POST("/aweme/v1/familiar/mark/friend/")
    Observable<C10W0> markFriend(@Field("to_user_id") String str, @Field("type") int i);
}
