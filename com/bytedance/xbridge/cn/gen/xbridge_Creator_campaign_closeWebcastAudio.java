package com.bytedance.xbridge.cn.gen;

import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.specact.common.CampaignBridgeHelperServiceImpl;
import com.ss.android.ugc.aweme.specact.common.ICampaignBridgeHelperService;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class xbridge_Creator_campaign_closeWebcastAudio {
    public static XBridgeMethod create() {
        return new XCoreBridgeMethod() { // from class: X.0fsf
            public final String a = "campaign.closeWebcastAudio";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final void handle(XReadableMap params, XBridgeMethod.Callback callback, XBridgePlatformType type) {
                ICampaignBridgeHelperService iCampaignBridgeHelperServiceLIZIZ;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                C20710515uG.LIZ(this.a);
                CampaignLogger.INSTANCE.i("LiveRoomMuteMethod", "make the live room muted");
                Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICampaignBridgeHelperService.class, false);
                if (serviceFromMap != null) {
                    iCampaignBridgeHelperServiceLIZIZ = (ICampaignBridgeHelperService) serviceFromMap;
                } else {
                    iCampaignBridgeHelperServiceLIZIZ = CampaignBridgeHelperServiceImpl.LIZIZ();
                }
                if (iCampaignBridgeHelperServiceLIZIZ != null && iCampaignBridgeHelperServiceLIZIZ.muteLivePlayer()) {
                    XCoreBridgeMethod.onSuccess$default(this, callback, new LinkedHashMap(), null, 4, null);
                } else {
                    XCoreBridgeMethod.onFailure$default(this, callback, -3, "the liveService is null", null, 8, null);
                }
            }
        };
    }
}
