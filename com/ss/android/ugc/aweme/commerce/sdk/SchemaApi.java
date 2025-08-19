package com.ss.android.ugc.aweme.commerce.sdk;

import X.C778300UYf;
import io.reactivex.Observable;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* loaded from: classes2.dex */
public interface SchemaApi {
    @POST("https://cloudapi.bytedance.net/faas/services/ttkua8/invoke/monitor/")
    Observable<String> uploadSchema(@Body C778300UYf c778300UYf);
}
