package com.ss.android.ugc.aweme.miniapp_impl;

import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppMessageService;
import kotlin.jvm.internal.ALambdaS204S1100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class MiniAppMessageServiceImpl implements IMiniAppMessageService {
    public static volatile MiniAppMessageServiceImpl LIZ;

    public static MiniAppMessageServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (MiniAppMessageServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new MiniAppMessageServiceImpl();
                }
            }
        }
        return LIZ;
    }

    public static IMiniAppMessageService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMiniAppMessageService.class, false);
        if (serviceFromMap != null) {
            return (IMiniAppMessageService) serviceFromMap;
        }
        return LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppMessageService
    public final void sendJsBroadcastEventToMiniApp(String eventName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        BdpPool.execute(BdpTask.TaskType.IO, new ALambdaS204S1100000_28(eventName, jSONObject, 9));
    }
}
