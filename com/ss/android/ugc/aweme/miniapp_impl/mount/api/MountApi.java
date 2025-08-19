package com.ss.android.ugc.aweme.miniapp_impl.mount.api;

import X.C21030085p;
import X.C968190bC2;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes36.dex */
public interface MountApi {
    @POST("/api/apps/share/share_message")
    ListenableFuture<C21030085p> getShareMessage(@Body C968190bC2 c968190bC2);
}
