package com.bytedance.timon.network.trans.detect;

import com.bytedance.timon.network.api.INetworkComplianceApiService;
import com.google.gson.JsonObject;

/* loaded from: classes21.dex */
public final class NetworkComplianceTransDetectServiceImpl implements INetworkComplianceApiService {
    public static volatile NetworkComplianceTransDetectServiceImpl LIZ;

    public static NetworkComplianceTransDetectServiceImpl LIZLLL() {
        if (LIZ == null) {
            synchronized (NetworkComplianceTransDetectServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new NetworkComplianceTransDetectServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.timon.network.api.INetworkComplianceApiService
    public final String LIZ() {
        return "timon_transmission_content_detection";
    }

    @Override // com.bytedance.timon.network.api.INetworkComplianceApiService
    public final String LIZIZ() {
        return "enable";
    }

    @Override // com.bytedance.timon.network.api.INetworkComplianceApiService
    public final void LIZJ(JsonObject jsonObject) {
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003b  */
    @Override // com.bytedance.timon.network.api.INetworkComplianceApiService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void init() {
        /*
            Method dump skipped, instructions count: 821
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.timon.network.trans.detect.NetworkComplianceTransDetectServiceImpl.init():void");
    }
}
