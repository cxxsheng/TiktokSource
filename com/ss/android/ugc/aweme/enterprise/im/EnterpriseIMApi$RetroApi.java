package com.ss.android.ugc.aweme.enterprise.im;

import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.enterprise.im.dto.IMResponse;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes2.dex */
public interface EnterpriseIMApi$RetroApi {
    @GET("/aweme/v1/saiyan/im/menubar/outward/detail")
    ListenableFuture<IMResponse> getIMSettings(@Query("to_uid") String str, @Query("sec_to_uid") String str2);
}
