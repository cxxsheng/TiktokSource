package com.ss.android.ugc.aweme.im.business.chat.platform;

import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.im.business.chat.platform.bullet.xbridge.idlbridges.CheckSourceResponse;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes45.dex */
public interface BulletNetApi {
    @GET("/aweme/v1/im/infra/jsb_source/check/")
    ListenableFuture<CheckSourceResponse> checkJsbSendMsgSource(@Query("source") String str);
}
