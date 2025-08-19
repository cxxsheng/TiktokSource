package com.ss.android.ugc.aweme.pad_impl.channel.child.skylight.data.api;

import X.C0G9G;
import X.C0G9H;
import X.C407860FsD;
import com.bytedance.retrofit2.http.POST;
import kotlin.coroutines.Continuation;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes2.dex */
public interface PadChildrenApiV2 {
    @GET("/aweme/v1/pad/child/info/")
    Object getChildInfo(Continuation<? super C0G9G> continuation);

    @GET("/aweme/v1/pad/child/skylight/")
    Object getSkyContent(@Query("ua") Integer num, @Query("ug") Integer num2, Continuation<? super C0G9H> continuation);

    @FormUrlEncoded
    @POST("/aweme/v1/pad/child/update_info")
    Object setChildInfo(@Field("birthday") String str, @Field("gender") Integer num, Continuation<? super C407860FsD> continuation);
}
