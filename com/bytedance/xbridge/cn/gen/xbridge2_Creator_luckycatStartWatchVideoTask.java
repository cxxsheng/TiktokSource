package com.bytedance.xbridge.cn.gen;

import X.AbstractC1146330fpM;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import com.ss.android.ugc.aweme.watch_video_task.HomepageWatchVideoManager;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes19.dex */
public class xbridge2_Creator_luckycatStartWatchVideoTask {
    public static IDLXBridgeMethod create() {
        return new AbstractC1146330fpM() { // from class: X.0fpK
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                HomepageWatchVideoManager homepageWatchVideoManagerLIZ;
                InterfaceC1142890fjo watchVideoService;
                InterfaceC1146320fpL params = (InterfaceC1146320fpL) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                IGoldBoosterService iGoldBoosterService = (IGoldBoosterService) ServiceManagerExt.getOrNull(IGoldBoosterService.class);
                if (iGoldBoosterService != null && (watchVideoService = iGoldBoosterService.getWatchVideoService()) != null) {
                    homepageWatchVideoManagerLIZ = watchVideoService.LIZ();
                } else {
                    homepageWatchVideoManagerLIZ = null;
                }
                C1146340fpN c1146340fpN = new C1146340fpN(params.getTaskID(), params.getToken(), params.getTaskKey(), params.getMark(), (long) (params.getTotalTaskTime().doubleValue() * 1000.0d), (long) (params.getTimeInterval().doubleValue() * 1000.0d), params.getConsumeScenes(), "/luckycat/aweme/v1/task/done/read_video_bonus");
                if (homepageWatchVideoManagerLIZ != null && homepageWatchVideoManagerLIZ.LIZJ(c1146340fpN)) {
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1146350fpO.class)), null, 2, null);
                } else {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, null, null, 6, null);
                }
            }
        };
    }
}
