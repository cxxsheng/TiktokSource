package com.ss.android.ugc.aweme.miniapp.bdp.service.aweme;

import com.ss.android.ugc.aweme.minigame_api.merge.services.IMiniAppEventService;
import com.tt.miniapphost.ad.ipc.AdIpcBridge;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public class MiniAppEventService implements IMiniAppEventService {
    public static volatile MiniAppEventService LIZ;

    public static MiniAppEventService LIZ() {
        if (LIZ == null) {
            synchronized (MiniAppEventService.class) {
                if (LIZ == null) {
                    LIZ = new MiniAppEventService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMiniAppEventService
    public final void onAppLogEventV3(String string, JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(string, "string");
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        AdIpcBridge.logAdEventV3(string, jsonObject);
    }
}
