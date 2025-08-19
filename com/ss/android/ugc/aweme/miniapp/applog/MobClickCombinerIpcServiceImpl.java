package com.ss.android.ugc.aweme.miniapp.applog;

import android.content.Context;
import com.ss.android.ugc.aweme.miniapp_api.services.IMobClickCombinerIpcService;
import com.tt.miniapphost.process.HostProcessBridge;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class MobClickCombinerIpcServiceImpl implements IMobClickCombinerIpcService {
    public boolean LIZ;

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMobClickCombinerIpcService
    public final boolean isEnabled() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMobClickCombinerIpcService
    public final void enable(boolean z) {
        this.LIZ = z;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMobClickCombinerIpcService
    public final void onEventV3(String str, JSONObject jSONObject) {
        HostProcessBridge.logEvent(str, jSONObject);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMobClickCombinerIpcService
    public void onEvent(Context context, String str, String str2, String str3, long j, long j2, JSONObject jSONObject) {
        HostProcessBridge.sendLogV1(str, str2, str3, j, j2, jSONObject);
    }
}
