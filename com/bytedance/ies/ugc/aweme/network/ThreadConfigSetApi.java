package com.bytedance.ies.ugc.aweme.network;

import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.http.Header;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes18.dex */
public interface ThreadConfigSetApi {
    @POST("/")
    Observable<SsResponse<String>> setThreadConfigDynamic(@Header("x-ttnet-protocol-handler") String str, @Header("x-ttnet-action-set-thread-config-thread-type") String str2, @Header("x-ttnet-action-set-thread-config-thread-priority") String str3);
}
