package com.ss.android.ugc.aweme.localize.data.network;

import X.C08D8;
import X.C376860EjJ;
import X.C377190Ejq;
import X.C377220Ejt;
import X.C377230Eju;
import com.ss.android.ugc.aweme.localize.data.network.model.LocalizeSingleSyncResponse;
import com.ss.android.ugc.aweme.localize.data.network.model.LocalizeSyncPlanResponse;
import kotlin.coroutines.Continuation;
import retrofit2.http.Body;
import retrofit2.http.Header;
import retrofit2.http.POST;

/* loaded from: classes54.dex */
public interface ILocalizeNetApi {
    @POST("/aweme/v2/user/center/plan")
    Object getSyncPlan(@Header("x-tt-request-tag") String str, @Body C08D8 c08d8, Continuation<? super LocalizeSyncPlanResponse> continuation);

    @POST("/aweme/v2/user/center/get")
    Object getTableRows(@Header("x-tt-request-tag") String str, @Body C377220Ejt c377220Ejt, Continuation<? super String> continuation);

    @POST("/aweme/v2/user/center/report")
    Object report(@Header("x-tt-request-tag") String str, @Body C377230Eju c377230Eju, Continuation<? super C376860EjJ> continuation);

    @POST("/aweme/v2/user/center/sync")
    Object sync(@Header("x-tt-request-tag") String str, @Body C377190Ejq c377190Ejq, Continuation<? super LocalizeSingleSyncResponse> continuation);
}
