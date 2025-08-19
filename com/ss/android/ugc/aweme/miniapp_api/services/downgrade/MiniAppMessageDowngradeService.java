package com.ss.android.ugc.aweme.miniapp_api.services.downgrade;

import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppMessageService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class MiniAppMessageDowngradeService implements IMiniAppMessageService {
    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppMessageService
    public void sendJsBroadcastEventToMiniApp(String eventName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }
}
