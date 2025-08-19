package com.ss.android.ugc.aweme.specact.common;

import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes19.dex */
public final class CampaignBridgeHelperServiceImpl implements ICampaignBridgeHelperService {
    public static volatile CampaignBridgeHelperServiceImpl LIZ;

    public static CampaignBridgeHelperServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (CampaignBridgeHelperServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new CampaignBridgeHelperServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.specact.common.ICampaignBridgeHelperService
    public final boolean LIZ() {
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        ILiveService iLiveService = (ILiveService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(ILiveService.class));
        if (iLiveService != null) {
            iLiveService.closeRoom("CloseLiveRoomMethod");
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.specact.common.ICampaignBridgeHelperService
    public final boolean muteLivePlayer() {
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        ILiveService iLiveService = (ILiveService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(ILiveService.class));
        if (iLiveService != null) {
            iLiveService.muteLivePlayer();
            return true;
        }
        return false;
    }
}
