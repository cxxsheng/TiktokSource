package com.ss.android.ugc.aweme.tools.draft.security.api;

import X.C1FRI;
import io.reactivex.Observable;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* loaded from: classes47.dex */
public interface XBizAPIs {
    @POST("/aweme/v1/event/log/")
    Observable<XBizRsp> sendMsg(@Body C1FRI c1fri);
}
