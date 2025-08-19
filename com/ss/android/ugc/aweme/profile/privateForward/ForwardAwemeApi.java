package com.ss.android.ugc.aweme.profile.privateForward;

import X.C410700Fwn;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes2.dex */
public interface ForwardAwemeApi {
    public static final C410700Fwn LIZ = C410700Fwn.LIZ;

    @GET("/aweme/v1/private/story/")
    ListenableFuture<ForwardAwemeList> queryForwardAwemeList(@Query("count") int i, @Query("cursor") int i2);
}
