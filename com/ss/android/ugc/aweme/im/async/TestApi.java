package com.ss.android.ugc.aweme.im.async;

import bolts.Task;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.im.service.model.FansDiggInfoResponse;
import io.reactivex.Observable;
import kotlin.coroutines.Continuation;
import retrofit2.http.GET;

/* loaded from: classes45.dex */
public interface TestApi {
    @GET("/aweme/v1/user/thanks/interaction/get/")
    Observable<FansDiggInfoResponse> getFansDiggInfo();

    @GET("/aweme/v1/user/thanks/interaction/get/")
    Task<FansDiggInfoResponse> getFansDiggInfo2();

    @GET("/aweme/v1/user/thanks/interaction/get/")
    ListenableFuture<FansDiggInfoResponse> getFansDiggInfo3();

    @GET("/aweme/v1/user/thanks/interaction/get/")
    Object getFansDiggInfo4(Continuation<? super FansDiggInfoResponse> continuation);
}
