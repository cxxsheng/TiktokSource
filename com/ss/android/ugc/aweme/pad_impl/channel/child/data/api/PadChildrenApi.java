package com.ss.android.ugc.aweme.pad_impl.channel.child.data.api;

import X.C20983083u;
import kotlin.coroutines.Continuation;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes45.dex */
public interface PadChildrenApi {
    @FormUrlEncoded
    @POST("/aweme/v1/pad/click/report/")
    Object reportCoverClick(@Field("data_type") int i, @Field("page_key") String str, @Field("id") String str2, Continuation<? super C20983083u> continuation);
}
