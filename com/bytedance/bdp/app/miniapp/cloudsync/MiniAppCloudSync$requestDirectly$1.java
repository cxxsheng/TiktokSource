package com.bytedance.bdp.app.miniapp.cloudsync;

import com.bytedance.unisus.uniservice.cloud.UnisusCloudSyncService;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class MiniAppCloudSync$requestDirectly$1 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ String $from;
    public final /* synthetic */ boolean $isAuto;
    public final /* synthetic */ UnisusCloudSyncService.RequestType $requestType;
    public final /* synthetic */ int $targetVersion;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniAppCloudSync$requestDirectly$1(UnisusCloudSyncService.RequestType requestType, String str, boolean z, int i) {
        super(0);
        this.$requestType = requestType;
        this.$from = str;
        this.$isAuto = z;
        this.$targetVersion = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        MiniAppCloudSync.INSTANCE.getClass();
        UnisusCloudSyncService unisusCloudSyncServiceLIZLLL = MiniAppCloudSync.LIZLLL();
        if (unisusCloudSyncServiceLIZLLL != null) {
            unisusCloudSyncServiceLIZLLL.request(this.$requestType, this.$from, this.$isAuto, this.$targetVersion);
        }
        return Unit.INSTANCE;
    }
}
