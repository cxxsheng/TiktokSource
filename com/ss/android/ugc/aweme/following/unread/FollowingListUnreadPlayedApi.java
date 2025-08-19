package com.ss.android.ugc.aweme.following.unread;

import X.C378120ElL;
import kotlinx.coroutines.Deferred;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes54.dex */
public interface FollowingListUnreadPlayedApi {
    public static final C378120ElL LIZ = C378120ElL.LIZ;

    @FormUrlEncoded
    @POST("/aweme/v1/following/list/item/seen/")
    Deferred<Object> playedAsync(@Field("item_id_list") String str, @Field("type") int i);
}
