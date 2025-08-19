package com.ss.android.ugc.aweme.useritem.api;

import X.C378140ElN;
import com.ss.android.ugc.aweme.useritem.bean.UserItemResponse;
import kotlin.coroutines.Continuation;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes54.dex */
public interface UserPostApi {
    public static final C378140ElN LIZ = C378140ElN.LIZ;

    @GET("/aweme/v1/social/user/item/rec/")
    Object getAwemeList(@Query("uid_list") String str, @Query("source") int i, @Query("need_show_story24") int i2, Continuation<? super UserItemResponse> continuation);
}
