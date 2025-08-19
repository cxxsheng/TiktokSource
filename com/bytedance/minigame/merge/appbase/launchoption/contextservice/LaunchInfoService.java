package com.bytedance.minigame.merge.appbase.launchoption.contextservice;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.minigame.merge.appbase.launchoption.contextservice.entity.ColdLaunchOptionEntity;
import com.minigame.merge.miniapp.game.DiversionTool;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public class LaunchInfoService extends ContextService<BdpAppContext> {
    public ColdLaunchOptionEntity mColdLaunchOption;

    public void modifyColdLaunchOption(ColdLaunchOptionEntity coldLaunchOption) {
        Intrinsics.checkNotNullParameter(coldLaunchOption, "coldLaunchOption");
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public synchronized ColdLaunchOptionEntity getColdLaunchOption() {
        ColdLaunchOptionEntity coldLaunchOptionEntity;
        if (this.mColdLaunchOption == null) {
            ColdLaunchOptionEntity coldLaunchOptionEntity2 = new ColdLaunchOptionEntity(null, null, null, null, null, null, null, null, true, null, false);
            modifyColdLaunchOption(coldLaunchOptionEntity2);
            this.mColdLaunchOption = coldLaunchOptionEntity2;
        }
        ColdLaunchOptionEntity coldLaunchOptionEntity3 = this.mColdLaunchOption;
        if (coldLaunchOptionEntity3 != null) {
            coldLaunchOptionEntity3.awemeId = ((DiversionTool) getAppContext().getService(DiversionTool.class)).getAwemeId();
        }
        coldLaunchOptionEntity = this.mColdLaunchOption;
        Intrinsics.checkNotNull(coldLaunchOptionEntity);
        return coldLaunchOptionEntity.copy(coldLaunchOptionEntity.path, coldLaunchOptionEntity.query, coldLaunchOptionEntity.scene, coldLaunchOptionEntity.subScene, coldLaunchOptionEntity.shareTicket, coldLaunchOptionEntity.groupId, coldLaunchOptionEntity.refererInfo, coldLaunchOptionEntity.extra, coldLaunchOptionEntity.isSticky, coldLaunchOptionEntity.awemeId, coldLaunchOptionEntity.suggestCreateRoomAutomatically);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LaunchInfoService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public synchronized void initColdLaunchOption(ColdLaunchOptionEntity coldLaunchOptionEntity) {
        if (this.mColdLaunchOption != null) {
            return;
        }
        if (coldLaunchOptionEntity != null) {
            this.mColdLaunchOption = coldLaunchOptionEntity;
            return;
        }
        this.mColdLaunchOption = new ColdLaunchOptionEntity(null, null, null, null, null, null, null, null, true, null, false);
        ColdLaunchOptionEntity coldLaunchOptionEntity2 = this.mColdLaunchOption;
        Intrinsics.checkNotNull(coldLaunchOptionEntity2);
        modifyColdLaunchOption(coldLaunchOptionEntity2);
    }
}
