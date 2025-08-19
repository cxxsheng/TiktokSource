package com.bytedance.push.interfaze;

import X.C443810HLs;
import X.C448040Hap;
import X.C448430HbS;

/* loaded from: classes3.dex */
public interface IClientIntelligenceService extends com.bytedance.android.service.manager.push.client.intelligence.IClientIntelligenceService {
    boolean curIsLowCtr();

    boolean enableClientIntelligencePushShow();

    C448040Hap getClientIntelligenceSettings();

    void onPushStart();

    C448430HbS showPushWithClientIntelligenceStrategy(C443810HLs c443810HLs, boolean z);
}
