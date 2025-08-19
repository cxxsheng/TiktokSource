package com.ss.android.ugc.aweme.video;

import X.C13N0;
import X.C19944712u2;
import X.InterfaceC20041413Mz;
import com.ss.android.ugc.aweme.player.sdk.smart.ISmartServiceProvider;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class SimSmartServiceProvider implements ISmartServiceProvider {
    @Override // com.ss.android.ugc.aweme.player.sdk.smart.ISmartServiceProvider
    public InterfaceC20041413Mz getSmartSrPredictor() {
        return C13N0.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.smart.ISmartServiceProvider
    public void notifyEventData(String str, JSONObject jSONObject) {
        C19944712u2.onAppLogEvent(str, jSONObject);
    }
}
