package com.bytedance.minigame.merge.appbase.service.protocol.interaction;

import com.bytedance.bdp.app.miniapp.pkg.app.MetaInvalidEvent;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.service.IBdpService;

/* loaded from: classes4.dex */
public interface BdpInteractionSdkService extends IBdpService {
    void cacheInteractionLaunchInfo(MiniAppMetaInfo miniAppMetaInfo, SchemaInfo schemaInfo, MetaInvalidEvent metaInvalidEvent);

    String getDebugInteractiveUrl();

    boolean isInteractionGame(String str);
}
