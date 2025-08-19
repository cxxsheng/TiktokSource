package com.bytedance.bdp.app.miniapp.cloudsync;

import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.unisus.uniservice.cloud.UnisusCloudSyncService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class MainCloudSyncProviderImpl implements MainCloudSyncProvider {
    @Override // com.bytedance.bdp.app.miniapp.cloudsync.MainCloudSyncProvider
    public void request(int i, String from, boolean z, int i2) {
        Intrinsics.checkNotNullParameter(from, "from");
        UnisusCloudSyncService.RequestType requestType = UnisusCloudSyncService.RequestType.Companion.fromInt(i);
        MiniAppCloudSync miniAppCloudSync = MiniAppCloudSync.INSTANCE;
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.runnable(new MiniAppCloudSync$requestDirectly$1(requestType, from, z, i2));
        builder.start();
    }
}
