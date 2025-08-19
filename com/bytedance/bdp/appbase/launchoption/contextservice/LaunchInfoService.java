package com.bytedance.bdp.appbase.launchoption.contextservice;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.launchoption.contextservice.entity.ColdLaunchOptionEntity;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public class LaunchInfoService extends ContextService<BdpAppContext> {
    public ColdLaunchOptionEntity mColdLaunchOption;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public final ColdLaunchOptionEntity getMColdLaunchOption() {
        return this.mColdLaunchOption;
    }

    public synchronized ColdLaunchOptionEntity getColdLaunchOption() {
        ColdLaunchOptionEntity coldLaunchOptionEntity = this.mColdLaunchOption;
        if (coldLaunchOptionEntity == null) {
            BdpLogger.logOrThrow("launch option is null", new Object[0]);
            return new ColdLaunchOptionEntity(null, null, null, null, null, null, null, null);
        }
        Intrinsics.checkNotNull(coldLaunchOptionEntity);
        return coldLaunchOptionEntity.copy(coldLaunchOptionEntity.path, coldLaunchOptionEntity.query, coldLaunchOptionEntity.scene, coldLaunchOptionEntity.subScene, coldLaunchOptionEntity.shareTicket, coldLaunchOptionEntity.groupId, coldLaunchOptionEntity.awemeId, coldLaunchOptionEntity.refererInfo);
    }

    public final void setMColdLaunchOption(ColdLaunchOptionEntity coldLaunchOptionEntity) {
        this.mColdLaunchOption = coldLaunchOptionEntity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LaunchInfoService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
